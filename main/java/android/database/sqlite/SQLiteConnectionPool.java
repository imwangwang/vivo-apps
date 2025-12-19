package android.database.sqlite;

import android.database.sqlite.SQLiteDebug;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.OperationCanceledException;
import android.util.Log;
import dalvik.annotation.optimization.NeverCompile;
import dalvik.system.CloseGuard;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

/* loaded from: classes.dex */
public final class SQLiteConnectionPool implements Closeable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CONNECTION_FLAG_INTERACTIVE = 4;
    public static final int CONNECTION_FLAG_PRIMARY_CONNECTION_AFFINITY = 2;
    public static final int CONNECTION_FLAG_READ_ONLY = 1;
    private static final long CONNECTION_POOL_BUSY_MILLIS = 30000;
    private static final String TAG = "SQLiteConnectionPool";
    private SQLiteConnection mAvailablePrimaryConnection;
    private final SQLiteDatabaseConfiguration mConfiguration;
    private ConnectionWaiter mConnectionWaiterPool;
    private ConnectionWaiter mConnectionWaiterQueue;
    private IdleConnectionHandler mIdleConnectionHandler;
    private boolean mIsOpen;
    private int mMaxConnectionPoolSize;
    private int mNextConnectionId;
    private final CloseGuard mCloseGuard = CloseGuard.get();
    private final Object mLock = new Object();
    private final AtomicBoolean mConnectionLeaked = new AtomicBoolean();
    private final ArrayList<SQLiteConnection> mAvailableNonPrimaryConnections = new ArrayList<>();
    public int mTotalPrepareStatementCacheMiss = 0;
    public int mTotalPrepareStatements = 0;
    private long mDatabaseSeqNum = 1;
    private final AtomicLong mTotalStatementsTime = new AtomicLong(0);
    private final AtomicLong mTotalStatementsCount = new AtomicLong(0);
    private final WeakHashMap<SQLiteConnection, AcquiredConnectionStatus> mAcquiredConnections = new WeakHashMap<>();

    enum AcquiredConnectionStatus {
        NORMAL,
        RECONFIGURE,
        DISCARD
    }

    private SQLiteConnectionPool(SQLiteDatabaseConfiguration configuration) {
        this.mConfiguration = new SQLiteDatabaseConfiguration(configuration);
        setMaxConnectionPoolSizeLocked();
        if (this.mConfiguration.idleConnectionTimeoutMs != Long.MAX_VALUE) {
            setupIdleConnectionHandler(Looper.getMainLooper(), this.mConfiguration.idleConnectionTimeoutMs, null);
        }
    }

    protected void finalize() throws Throwable {
        try {
            dispose(true);
        } finally {
            super.finalize();
        }
    }

    public static SQLiteConnectionPool open(SQLiteDatabaseConfiguration configuration) {
        if (configuration == null) {
            throw new IllegalArgumentException("configuration must not be null.");
        }
        SQLiteConnectionPool pool = new SQLiteConnectionPool(configuration);
        pool.open();
        return pool;
    }

    private void open() {
        this.mAvailablePrimaryConnection = openConnectionLocked(this.mConfiguration, true);
        synchronized (this.mLock) {
            if (this.mIdleConnectionHandler != null) {
                this.mIdleConnectionHandler.connectionReleased(this.mAvailablePrimaryConnection);
            }
        }
        this.mIsOpen = true;
        this.mCloseGuard.open("SQLiteConnectionPool.close");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        dispose(false);
    }

    private void dispose(boolean finalized) {
        if (this.mCloseGuard != null) {
            if (finalized) {
                this.mCloseGuard.warnIfOpen();
            }
            this.mCloseGuard.close();
        }
        if (!finalized) {
            synchronized (this.mLock) {
                throwIfClosedLocked();
                this.mIsOpen = false;
                closeAvailableConnectionsAndLogExceptionsLocked();
                int pendingCount = this.mAcquiredConnections.size();
                if (pendingCount != 0) {
                    Log.i(TAG, "The connection pool for " + this.mConfiguration.label + " has been closed but there are still " + pendingCount + " connections in use.  They will be closed as they are released back to the pool.");
                }
                wakeConnectionWaitersLocked();
            }
        }
    }

    public void reconfigure(SQLiteDatabaseConfiguration configuration) {
        if (configuration == null) {
            throw new IllegalArgumentException("configuration must not be null.");
        }
        synchronized (this.mLock) {
            throwIfClosedLocked();
            boolean isWalCurrentMode = this.mConfiguration.resolveJournalMode().equalsIgnoreCase(SQLiteDatabase.JOURNAL_MODE_WAL);
            boolean isWalNewMode = configuration.resolveJournalMode().equalsIgnoreCase(SQLiteDatabase.JOURNAL_MODE_WAL);
            boolean walModeChanged = isWalCurrentMode ^ isWalNewMode;
            if (walModeChanged) {
                if (!this.mAcquiredConnections.isEmpty()) {
                    throw new IllegalStateException("Write Ahead Logging (WAL) mode cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
                }
                closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked();
            }
            boolean foreignKeyModeChanged = configuration.foreignKeyConstraintsEnabled != this.mConfiguration.foreignKeyConstraintsEnabled;
            if (foreignKeyModeChanged && !this.mAcquiredConnections.isEmpty()) {
                throw new IllegalStateException("Foreign Key Constraints cannot be enabled or disabled while there are transactions in progress.  Finish all transactions and release all active database connections first.");
            }
            boolean onlyCompatWalChanged = (this.mConfiguration.openFlags ^ configuration.openFlags) == Integer.MIN_VALUE;
            if (!onlyCompatWalChanged && this.mConfiguration.openFlags != configuration.openFlags) {
                if (walModeChanged) {
                    closeAvailableConnectionsAndLogExceptionsLocked();
                }
                SQLiteConnection newPrimaryConnection = openConnectionLocked(configuration, true);
                closeAvailableConnectionsAndLogExceptionsLocked();
                discardAcquiredConnectionsLocked();
                this.mAvailablePrimaryConnection = newPrimaryConnection;
                this.mConfiguration.updateParametersFrom(configuration);
                setMaxConnectionPoolSizeLocked();
            } else {
                this.mConfiguration.updateParametersFrom(configuration);
                setMaxConnectionPoolSizeLocked();
                closeExcessConnectionsAndLogExceptionsLocked();
                reconfigureAllConnectionsLocked();
            }
            wakeConnectionWaitersLocked();
        }
    }

    public SQLiteConnection acquireConnection(String sql, int connectionFlags, CancellationSignal cancellationSignal) throws Throwable {
        SQLiteConnection con = waitForConnection(sql, connectionFlags, cancellationSignal);
        synchronized (this.mLock) {
            if (this.mIdleConnectionHandler != null) {
                this.mIdleConnectionHandler.connectionAcquired(con);
            }
        }
        return con;
    }

    public void releaseConnection(SQLiteConnection connection) {
        synchronized (this.mLock) {
            if (this.mIdleConnectionHandler != null) {
                this.mIdleConnectionHandler.connectionReleased(connection);
            }
            AcquiredConnectionStatus status = this.mAcquiredConnections.remove(connection);
            if (status == null) {
                throw new IllegalStateException("Cannot perform this operation because the specified connection was not acquired from this pool or has already been released.");
            }
            if (!this.mIsOpen) {
                closeConnectionAndLogExceptionsLocked(connection);
            } else if (connection.isPrimaryConnection()) {
                if (recycleConnectionLocked(connection, status)) {
                    this.mAvailablePrimaryConnection = connection;
                }
                wakeConnectionWaitersLocked();
            } else if (this.mAvailableNonPrimaryConnections.size() >= this.mMaxConnectionPoolSize) {
                closeConnectionAndLogExceptionsLocked(connection);
            } else {
                if (recycleConnectionLocked(connection, status)) {
                    this.mAvailableNonPrimaryConnections.add(connection);
                }
                wakeConnectionWaitersLocked();
            }
        }
    }

    private boolean recycleConnectionLocked(SQLiteConnection connection, AcquiredConnectionStatus status) {
        if (status == AcquiredConnectionStatus.RECONFIGURE) {
            try {
                connection.reconfigure(this.mConfiguration);
            } catch (RuntimeException ex) {
                Log.e(TAG, "Failed to reconfigure released connection, closing it: " + connection, ex);
                status = AcquiredConnectionStatus.DISCARD;
            }
        }
        if (status == AcquiredConnectionStatus.DISCARD) {
            closeConnectionAndLogExceptionsLocked(connection);
            return false;
        }
        return true;
    }

    public boolean hasAnyAvailableNonPrimaryConnection() {
        return this.mAvailableNonPrimaryConnections.size() > 0;
    }

    public boolean shouldYieldConnection(SQLiteConnection connection, int connectionFlags) {
        synchronized (this.mLock) {
            if (!this.mAcquiredConnections.containsKey(connection)) {
                throw new IllegalStateException("Cannot perform this operation because the specified connection was not acquired from this pool or has already been released.");
            }
            if (!this.mIsOpen) {
                return false;
            }
            return isSessionBlockingImportantConnectionWaitersLocked(connection.isPrimaryConnection(), connectionFlags);
        }
    }

    public void collectDbStats(ArrayList<SQLiteDebug.DbStats> dbStatsList) {
        synchronized (this.mLock) {
            if (this.mAvailablePrimaryConnection != null) {
                this.mAvailablePrimaryConnection.collectDbStats(dbStatsList);
            }
            Iterator<SQLiteConnection> it = this.mAvailableNonPrimaryConnections.iterator();
            while (it.hasNext()) {
                SQLiteConnection connection = it.next();
                connection.collectDbStats(dbStatsList);
            }
            for (SQLiteConnection connection2 : this.mAcquiredConnections.keySet()) {
                connection2.collectDbStatsUnsafe(dbStatsList);
            }
            SQLiteDebug.DbStats poolStats = new SQLiteDebug.DbStats(this.mConfiguration.path, 0L, 0L, 0, this.mTotalPrepareStatements - this.mTotalPrepareStatementCacheMiss, this.mTotalPrepareStatementCacheMiss, this.mTotalPrepareStatements, true);
            dbStatsList.add(poolStats);
        }
    }

    private SQLiteConnection openConnectionLocked(SQLiteDatabaseConfiguration configuration, boolean primaryConnection) {
        int connectionId = this.mNextConnectionId;
        this.mNextConnectionId = connectionId + 1;
        return SQLiteConnection.open(this, configuration, connectionId, primaryConnection);
    }

    void onConnectionLeaked() {
        Log.w(TAG, "A SQLiteConnection object for database '" + this.mConfiguration.label + "' was leaked!  Please fix your application to end transactions in progress properly and to close the database when it is no longer needed.");
        this.mConnectionLeaked.set(true);
    }

    void onStatementExecuted(long executionTimeMs) {
        this.mTotalStatementsTime.addAndGet(executionTimeMs);
        this.mTotalStatementsCount.incrementAndGet();
    }

    private void closeAvailableConnectionsAndLogExceptionsLocked() {
        closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked();
        if (this.mAvailablePrimaryConnection != null) {
            closeConnectionAndLogExceptionsLocked(this.mAvailablePrimaryConnection);
            this.mAvailablePrimaryConnection = null;
        }
    }

    public boolean closeAvailableConnectionLocked(int connectionId) {
        int count = this.mAvailableNonPrimaryConnections.size();
        for (int i = count - 1; i >= 0; i--) {
            SQLiteConnection c = this.mAvailableNonPrimaryConnections.get(i);
            if (c.getConnectionId() == connectionId) {
                closeConnectionAndLogExceptionsLocked(c);
                this.mAvailableNonPrimaryConnections.remove(i);
                return true;
            }
        }
        if (this.mAvailablePrimaryConnection != null && this.mAvailablePrimaryConnection.getConnectionId() == connectionId) {
            closeConnectionAndLogExceptionsLocked(this.mAvailablePrimaryConnection);
            this.mAvailablePrimaryConnection = null;
            return true;
        }
        return false;
    }

    private void closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked() {
        int count = this.mAvailableNonPrimaryConnections.size();
        for (int i = 0; i < count; i++) {
            closeConnectionAndLogExceptionsLocked(this.mAvailableNonPrimaryConnections.get(i));
        }
        this.mAvailableNonPrimaryConnections.clear();
    }

    void closeAvailableNonPrimaryConnectionsAndLogExceptions() {
        synchronized (this.mLock) {
            closeAvailableNonPrimaryConnectionsAndLogExceptionsLocked();
        }
    }

    private void closeExcessConnectionsAndLogExceptionsLocked() {
        int availableCount = this.mAvailableNonPrimaryConnections.size();
        while (true) {
            int availableCount2 = availableCount - 1;
            if (availableCount > this.mMaxConnectionPoolSize - 1) {
                SQLiteConnection connection = this.mAvailableNonPrimaryConnections.remove(availableCount2);
                closeConnectionAndLogExceptionsLocked(connection);
                availableCount = availableCount2;
            } else {
                return;
            }
        }
    }

    private void closeConnectionAndLogExceptionsLocked(SQLiteConnection connection) {
        try {
            connection.close();
            if (this.mIdleConnectionHandler != null) {
                this.mIdleConnectionHandler.connectionClosed(connection);
            }
        } catch (RuntimeException ex) {
            Log.e(TAG, "Failed to close connection, its fate is now in the hands of the merciful GC: " + connection, ex);
        }
    }

    private void discardAcquiredConnectionsLocked() {
        markAcquiredConnectionsLocked(AcquiredConnectionStatus.DISCARD);
    }

    private void reconfigureAllConnectionsLocked() {
        if (this.mAvailablePrimaryConnection != null) {
            try {
                this.mAvailablePrimaryConnection.reconfigure(this.mConfiguration);
            } catch (RuntimeException ex) {
                Log.e(TAG, "Failed to reconfigure available primary connection, closing it: " + this.mAvailablePrimaryConnection, ex);
                closeConnectionAndLogExceptionsLocked(this.mAvailablePrimaryConnection);
                this.mAvailablePrimaryConnection = null;
            }
        }
        int count = this.mAvailableNonPrimaryConnections.size();
        int i = 0;
        while (i < count) {
            SQLiteConnection connection = this.mAvailableNonPrimaryConnections.get(i);
            try {
                connection.reconfigure(this.mConfiguration);
            } catch (RuntimeException ex2) {
                Log.e(TAG, "Failed to reconfigure available non-primary connection, closing it: " + connection, ex2);
                closeConnectionAndLogExceptionsLocked(connection);
                this.mAvailableNonPrimaryConnections.remove(i);
                count--;
                i--;
            }
            i++;
        }
        markAcquiredConnectionsLocked(AcquiredConnectionStatus.RECONFIGURE);
    }

    private void markAcquiredConnectionsLocked(AcquiredConnectionStatus status) {
        if (!this.mAcquiredConnections.isEmpty()) {
            ArrayList<SQLiteConnection> keysToUpdate = new ArrayList<>(this.mAcquiredConnections.size());
            for (Map.Entry<SQLiteConnection, AcquiredConnectionStatus> entry : this.mAcquiredConnections.entrySet()) {
                AcquiredConnectionStatus oldStatus = entry.getValue();
                if (status != oldStatus && oldStatus != AcquiredConnectionStatus.DISCARD) {
                    keysToUpdate.add(entry.getKey());
                }
            }
            int updateCount = keysToUpdate.size();
            for (int i = 0; i < updateCount; i++) {
                this.mAcquiredConnections.put(keysToUpdate.get(i), status);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:215:? -> B:199:0x00e2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.database.sqlite.SQLiteConnection waitForConnection(java.lang.String r22, int r23, android.os.CancellationSignal r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.database.sqlite.SQLiteConnectionPool.waitForConnection(java.lang.String, int, android.os.CancellationSignal):android.database.sqlite.SQLiteConnection");
    }

    /* renamed from: android.database.sqlite.SQLiteConnectionPool$1 */
    class AnonymousClass1 implements CancellationSignal.OnCancelListener {
        final /* synthetic */ int val$nonce;
        final /* synthetic */ ConnectionWaiter val$waiter;

        AnonymousClass1(ConnectionWaiter connectionWaiter, int i) {
            connectionWaiter = connectionWaiter;
            i = i;
        }

        @Override // android.os.CancellationSignal.OnCancelListener
        public void onCancel() {
            synchronized (SQLiteConnectionPool.this.mLock) {
                if (connectionWaiter.mNonce == i) {
                    SQLiteConnectionPool.this.cancelConnectionWaiterLocked(connectionWaiter);
                }
            }
        }
    }

    public void cancelConnectionWaiterLocked(ConnectionWaiter waiter) {
        if (waiter.mAssignedConnection != null || waiter.mException != null) {
            return;
        }
        ConnectionWaiter predecessor = null;
        for (ConnectionWaiter current = this.mConnectionWaiterQueue; current != waiter; current = current.mNext) {
            predecessor = current;
        }
        if (predecessor != null) {
            predecessor.mNext = waiter.mNext;
        } else {
            this.mConnectionWaiterQueue = waiter.mNext;
        }
        waiter.mException = new OperationCanceledException();
        LockSupport.unpark(waiter.mThread);
        wakeConnectionWaitersLocked();
    }

    private void logConnectionPoolBusyLocked(long waitMillis, int connectionFlags) {
        Thread thread = Thread.currentThread();
        StringBuilder msg = new StringBuilder();
        msg.append("The connection pool for database '").append(this.mConfiguration.label);
        msg.append("' has been unable to grant a connection to thread ");
        msg.append(thread.getId()).append(" (").append(thread.getName()).append(") ");
        msg.append("with flags 0x").append(Integer.toHexString(connectionFlags));
        msg.append(" for ").append(waitMillis * 0.001f).append(" seconds.\n");
        ArrayList<String> requests = new ArrayList<>();
        int activeConnections = 0;
        int idleConnections = 0;
        if (!this.mAcquiredConnections.isEmpty()) {
            for (SQLiteConnection connection : this.mAcquiredConnections.keySet()) {
                String description = connection.describeCurrentOperationUnsafe();
                if (description != null) {
                    requests.add(description);
                    activeConnections++;
                } else {
                    idleConnections++;
                }
            }
        }
        int availableConnections = this.mAvailableNonPrimaryConnections.size();
        if (this.mAvailablePrimaryConnection != null) {
            availableConnections++;
        }
        msg.append("Connections: ").append(activeConnections).append(" active, ");
        msg.append(idleConnections).append(" idle, ");
        msg.append(availableConnections).append(" available.\n");
        if (!requests.isEmpty()) {
            msg.append("\nRequests in progress:\n");
            Iterator<String> it = requests.iterator();
            while (it.hasNext()) {
                String request = it.next();
                msg.append("  ").append(request).append("\n");
            }
        }
        Log.w(TAG, msg.toString());
    }

    private void wakeConnectionWaitersLocked() {
        ConnectionWaiter predecessor = null;
        ConnectionWaiter waiter = this.mConnectionWaiterQueue;
        boolean primaryConnectionNotAvailable = false;
        boolean nonPrimaryConnectionNotAvailable = false;
        while (waiter != null) {
            boolean unpark = false;
            if (!this.mIsOpen) {
                unpark = true;
            } else {
                SQLiteConnection connection = null;
                try {
                    if (!waiter.mWantPrimaryConnection && !nonPrimaryConnectionNotAvailable && (connection = tryAcquireNonPrimaryConnectionLocked(waiter.mSql, waiter.mConnectionFlags)) == null) {
                        nonPrimaryConnectionNotAvailable = true;
                    }
                    if (connection == null && !primaryConnectionNotAvailable && (connection = tryAcquirePrimaryConnectionLocked(waiter.mConnectionFlags)) == null) {
                        primaryConnectionNotAvailable = true;
                    }
                    if (connection != null) {
                        waiter.mAssignedConnection = connection;
                        unpark = true;
                    } else if (nonPrimaryConnectionNotAvailable && primaryConnectionNotAvailable) {
                        return;
                    }
                } catch (RuntimeException ex) {
                    waiter.mException = ex;
                    unpark = true;
                }
            }
            ConnectionWaiter successor = waiter.mNext;
            if (unpark) {
                if (predecessor != null) {
                    predecessor.mNext = successor;
                } else {
                    this.mConnectionWaiterQueue = successor;
                }
                waiter.mNext = null;
                LockSupport.unpark(waiter.mThread);
            } else {
                predecessor = waiter;
            }
            waiter = successor;
        }
    }

    private SQLiteConnection tryAcquirePrimaryConnectionLocked(int connectionFlags) {
        SQLiteConnection connection = this.mAvailablePrimaryConnection;
        if (connection != null) {
            this.mAvailablePrimaryConnection = null;
            finishAcquireConnectionLocked(connection, connectionFlags);
            return connection;
        }
        for (SQLiteConnection acquiredConnection : this.mAcquiredConnections.keySet()) {
            if (acquiredConnection.isPrimaryConnection()) {
                return null;
            }
        }
        SQLiteConnection connection2 = openConnectionLocked(this.mConfiguration, true);
        finishAcquireConnectionLocked(connection2, connectionFlags);
        return connection2;
    }

    private SQLiteConnection tryAcquireNonPrimaryConnectionLocked(String sql, int connectionFlags) {
        int availableCount = this.mAvailableNonPrimaryConnections.size();
        if (availableCount > 1 && sql != null) {
            for (int i = 0; i < availableCount; i++) {
                SQLiteConnection connection = this.mAvailableNonPrimaryConnections.get(i);
                if (connection.isPreparedStatementInCache(sql)) {
                    this.mAvailableNonPrimaryConnections.remove(i);
                    finishAcquireConnectionLocked(connection, connectionFlags);
                    return connection;
                }
            }
        }
        if (availableCount > 0) {
            SQLiteConnection connection2 = this.mAvailableNonPrimaryConnections.remove(availableCount - 1);
            finishAcquireConnectionLocked(connection2, connectionFlags);
            return connection2;
        }
        int openConnections = this.mAcquiredConnections.size();
        if (this.mAvailablePrimaryConnection != null) {
            openConnections++;
        }
        if (openConnections >= this.mMaxConnectionPoolSize) {
            return null;
        }
        SQLiteConnection connection3 = openConnectionLocked(this.mConfiguration, false);
        finishAcquireConnectionLocked(connection3, connectionFlags);
        return connection3;
    }

    private void finishAcquireConnectionLocked(SQLiteConnection connection, int connectionFlags) {
        boolean readOnly = (connectionFlags & 1) != 0;
        try {
            connection.setOnlyAllowReadOnlyOperations(readOnly);
            this.mAcquiredConnections.put(connection, AcquiredConnectionStatus.NORMAL);
        } catch (RuntimeException ex) {
            Log.e(TAG, "Failed to prepare acquired connection for session, closing it: " + connection + ", connectionFlags=" + connectionFlags);
            closeConnectionAndLogExceptionsLocked(connection);
            throw ex;
        }
    }

    private boolean isSessionBlockingImportantConnectionWaitersLocked(boolean holdingPrimaryConnection, int connectionFlags) {
        ConnectionWaiter waiter = this.mConnectionWaiterQueue;
        if (waiter != null) {
            int priority = getPriority(connectionFlags);
            while (priority <= waiter.mPriority) {
                if (holdingPrimaryConnection || !waiter.mWantPrimaryConnection) {
                    return true;
                }
                waiter = waiter.mNext;
                if (waiter == null) {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    private static int getPriority(int connectionFlags) {
        return (connectionFlags & 4) != 0 ? 1 : 0;
    }

    private void setMaxConnectionPoolSizeLocked() {
        if (this.mConfiguration.resolveJournalMode().equalsIgnoreCase(SQLiteDatabase.JOURNAL_MODE_WAL)) {
            this.mMaxConnectionPoolSize = SQLiteGlobal.getWALConnectionPoolSize();
        } else {
            this.mMaxConnectionPoolSize = 1;
        }
    }

    public void setupIdleConnectionHandler(Looper looper, long timeoutMs, Runnable onAllConnectionsIdle) {
        synchronized (this.mLock) {
            this.mIdleConnectionHandler = new IdleConnectionHandler(looper, timeoutMs, onAllConnectionsIdle);
        }
    }

    void disableIdleConnectionHandler() {
        synchronized (this.mLock) {
            this.mIdleConnectionHandler = null;
        }
    }

    private void throwIfClosedLocked() {
        if (!this.mIsOpen) {
            throw new IllegalStateException("Cannot perform this operation because the connection pool has been closed.");
        }
    }

    private ConnectionWaiter obtainConnectionWaiterLocked(Thread thread, long startTime, int priority, boolean wantPrimaryConnection, String sql, int connectionFlags) {
        ConnectionWaiter waiter = this.mConnectionWaiterPool;
        if (waiter != null) {
            this.mConnectionWaiterPool = waiter.mNext;
            waiter.mNext = null;
        } else {
            waiter = new ConnectionWaiter();
        }
        waiter.mThread = thread;
        waiter.mStartTime = startTime;
        waiter.mPriority = priority;
        waiter.mWantPrimaryConnection = wantPrimaryConnection;
        waiter.mSql = sql;
        waiter.mConnectionFlags = connectionFlags;
        return waiter;
    }

    private void recycleConnectionWaiterLocked(ConnectionWaiter waiter) {
        waiter.mNext = this.mConnectionWaiterPool;
        waiter.mThread = null;
        waiter.mSql = null;
        waiter.mAssignedConnection = null;
        waiter.mException = null;
        waiter.mNonce++;
        this.mConnectionWaiterPool = waiter;
    }

    void clearAcquiredConnectionsPreparedStatementCache() {
        synchronized (this.mLock) {
            this.mDatabaseSeqNum++;
            if (!this.mAcquiredConnections.isEmpty()) {
                for (SQLiteConnection connection : this.mAcquiredConnections.keySet()) {
                    connection.setDatabaseSeqNum(this.mDatabaseSeqNum);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x029e A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00af A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013c A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015e A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0193 A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b6 A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01bc A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ce A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e6 A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f8 A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0233 A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0241 A[Catch: all -> 0x02a5, TryCatch #0 {, blocks: (B:61:0x000b, B:63:0x001a, B:64:0x001d, B:66:0x00af, B:67:0x00d2, B:69:0x013c, B:70:0x0156, B:72:0x015e, B:73:0x0186, B:75:0x0193, B:76:0x01ad, B:78:0x01b6, B:80:0x01c1, B:82:0x01ce, B:84:0x01d7, B:87:0x01eb, B:89:0x01f8, B:90:0x0202, B:92:0x0208, B:95:0x0238, B:97:0x0241, B:99:0x024a, B:102:0x02a3, B:101:0x029e, B:94:0x0233, B:86:0x01e6, B:79:0x01bc), top: B:107:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void dump(android.util.Printer r11, boolean r12, android.util.ArraySet<java.lang.String> r13) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.database.sqlite.SQLiteConnectionPool.dump(android.util.Printer, boolean, android.util.ArraySet):void");
    }

    @NeverCompile
    public double getStatementCacheMissRate() {
        if (this.mTotalPrepareStatements == 0) {
            return 0.0d;
        }
        return this.mTotalPrepareStatementCacheMiss / this.mTotalPrepareStatements;
    }

    public long getTotalStatementsTime() {
        return this.mTotalStatementsTime.get();
    }

    public long getTotalStatementsCount() {
        return this.mTotalStatementsCount.get();
    }

    public String toString() {
        return "SQLiteConnectionPool: " + this.mConfiguration.path;
    }

    public String getPath() {
        return this.mConfiguration.path;
    }

    private static final class ConnectionWaiter {
        public SQLiteConnection mAssignedConnection;
        public int mConnectionFlags;
        public RuntimeException mException;
        public ConnectionWaiter mNext;
        public int mNonce;
        public int mPriority;
        public String mSql;
        public long mStartTime;
        public Thread mThread;
        public boolean mWantPrimaryConnection;

        /* synthetic */ ConnectionWaiter(ConnectionWaiterIA connectionWaiterIA) {
            this();
        }

        private ConnectionWaiter() {
        }
    }

    private class IdleConnectionHandler extends Handler {
        private final Runnable mOnAllConnectionsIdle;
        private final long mTimeout;

        IdleConnectionHandler(Looper looper, long timeout, Runnable onAllConnectionsIdle) {
            super(looper);
            this.mTimeout = timeout;
            this.mOnAllConnectionsIdle = onAllConnectionsIdle;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            synchronized (SQLiteConnectionPool.this.mLock) {
                if (this != SQLiteConnectionPool.this.mIdleConnectionHandler) {
                    return;
                }
                if (SQLiteConnectionPool.this.closeAvailableConnectionLocked(msg.what) && Log.isLoggable(SQLiteConnectionPool.TAG, 3)) {
                    Log.d(SQLiteConnectionPool.TAG, "Closed idle connection " + SQLiteConnectionPool.this.mConfiguration.label + " " + msg.what + " after " + this.mTimeout);
                }
                if (this.mOnAllConnectionsIdle != null) {
                    this.mOnAllConnectionsIdle.run();
                }
            }
        }

        void connectionReleased(SQLiteConnection con) {
            sendEmptyMessageDelayed(con.getConnectionId(), this.mTimeout);
        }

        void connectionAcquired(SQLiteConnection con) {
            removeMessages(con.getConnectionId());
        }

        void connectionClosed(SQLiteConnection con) {
            removeMessages(con.getConnectionId());
        }
    }
}
