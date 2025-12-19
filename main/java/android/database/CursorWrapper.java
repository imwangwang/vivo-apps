package android.database;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import java.util.List;

/* loaded from: classes.dex */
public class CursorWrapper implements Cursor {
    private static final String URI_READ_CALENDAR = "com.android.calendar";
    private static final String URI_READ_CALL_LOG = "call_log";
    private static final String URI_READ_CONTACTS = "com.android.contacts";
    private static final String URI_READ_MMS = "mms";
    private static final String URI_READ_MMS_SMS = "mms-sms";
    private static final String URI_READ_SMS = "sms";
    boolean mBlankPermission;
    protected final Cursor mCursor;
    public Uri mUri;

    public CursorWrapper(Cursor cursor) {
        this.mBlankPermission = false;
        this.mCursor = cursor;
    }

    public CursorWrapper(Cursor cursor, Uri uri) {
        this.mBlankPermission = false;
        this.mUri = uri;
        this.mCursor = cursor;
        this.mBlankPermission = checkVivoBlankPermission();
    }

    public Cursor getWrappedCursor() {
        return this.mCursor;
    }

    @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mCursor.close();
    }

    @Override // android.database.Cursor
    public boolean isClosed() {
        return this.mCursor.isClosed();
    }

    @Override // android.database.Cursor
    public int getCount() {
        return this.mCursor.getCount();
    }

    @Override // android.database.Cursor
    @Deprecated
    public void deactivate() {
        this.mCursor.deactivate();
    }

    @Override // android.database.Cursor
    public boolean moveToFirst() {
        return this.mCursor.moveToFirst();
    }

    @Override // android.database.Cursor
    public int getColumnCount() {
        return this.mCursor.getColumnCount();
    }

    @Override // android.database.Cursor
    public int getColumnIndex(String columnName) {
        return this.mCursor.getColumnIndex(columnName);
    }

    @Override // android.database.Cursor
    public int getColumnIndexOrThrow(String columnName) throws IllegalArgumentException {
        return this.mCursor.getColumnIndexOrThrow(columnName);
    }

    @Override // android.database.Cursor
    public String getColumnName(int columnIndex) {
        return this.mCursor.getColumnName(columnIndex);
    }

    @Override // android.database.Cursor
    public String[] getColumnNames() {
        return this.mCursor.getColumnNames();
    }

    @Override // android.database.Cursor
    public double getDouble(int columnIndex) {
        if (this.mBlankPermission) {
            return 0.0d;
        }
        return this.mCursor.getDouble(columnIndex);
    }

    @Override // android.database.Cursor
    public void setExtras(Bundle extras) {
        this.mCursor.setExtras(extras);
    }

    @Override // android.database.Cursor
    public Bundle getExtras() {
        return this.mCursor.getExtras();
    }

    @Override // android.database.Cursor
    public float getFloat(int columnIndex) {
        if (this.mBlankPermission) {
            return 0.0f;
        }
        return this.mCursor.getFloat(columnIndex);
    }

    @Override // android.database.Cursor
    public int getInt(int columnIndex) {
        if (this.mBlankPermission) {
            return 0;
        }
        return this.mCursor.getInt(columnIndex);
    }

    @Override // android.database.Cursor
    public long getLong(int columnIndex) {
        if (this.mBlankPermission) {
            return 0L;
        }
        return this.mCursor.getLong(columnIndex);
    }

    @Override // android.database.Cursor
    public short getShort(int columnIndex) {
        if (this.mBlankPermission) {
            return (short) 0;
        }
        return this.mCursor.getShort(columnIndex);
    }

    @Override // android.database.Cursor
    public String getString(int columnIndex) {
        if (this.mBlankPermission) {
            return "00000000000";
        }
        return this.mCursor.getString(columnIndex);
    }

    @Override // android.database.Cursor
    public void copyStringToBuffer(int columnIndex, CharArrayBuffer buffer) {
        this.mCursor.copyStringToBuffer(columnIndex, buffer);
    }

    @Override // android.database.Cursor
    public byte[] getBlob(int columnIndex) {
        return this.mCursor.getBlob(columnIndex);
    }

    @Override // android.database.Cursor
    public boolean getWantsAllOnMoveCalls() {
        return this.mCursor.getWantsAllOnMoveCalls();
    }

    @Override // android.database.Cursor
    public boolean isAfterLast() {
        return this.mCursor.isAfterLast();
    }

    @Override // android.database.Cursor
    public boolean isBeforeFirst() {
        return this.mCursor.isBeforeFirst();
    }

    @Override // android.database.Cursor
    public boolean isFirst() {
        return this.mCursor.isFirst();
    }

    @Override // android.database.Cursor
    public boolean isLast() {
        return this.mCursor.isLast();
    }

    @Override // android.database.Cursor
    public int getType(int columnIndex) {
        return this.mCursor.getType(columnIndex);
    }

    @Override // android.database.Cursor
    public boolean isNull(int columnIndex) {
        if (this.mBlankPermission) {
            return true;
        }
        return this.mCursor.isNull(columnIndex);
    }

    @Override // android.database.Cursor
    public boolean moveToLast() {
        return this.mCursor.moveToLast();
    }

    @Override // android.database.Cursor
    public boolean move(int offset) {
        return this.mCursor.move(offset);
    }

    @Override // android.database.Cursor
    public boolean moveToPosition(int position) {
        return this.mCursor.moveToPosition(position);
    }

    @Override // android.database.Cursor
    public boolean moveToNext() {
        return this.mCursor.moveToNext();
    }

    @Override // android.database.Cursor
    public int getPosition() {
        return this.mCursor.getPosition();
    }

    @Override // android.database.Cursor
    public boolean moveToPrevious() {
        return this.mCursor.moveToPrevious();
    }

    @Override // android.database.Cursor
    public void registerContentObserver(ContentObserver observer) {
        this.mCursor.registerContentObserver(observer);
    }

    @Override // android.database.Cursor
    public void registerDataSetObserver(DataSetObserver observer) {
        this.mCursor.registerDataSetObserver(observer);
    }

    @Override // android.database.Cursor
    @Deprecated
    public boolean requery() {
        return this.mCursor.requery();
    }

    @Override // android.database.Cursor
    public Bundle respond(Bundle extras) {
        return this.mCursor.respond(extras);
    }

    @Override // android.database.Cursor
    public void setNotificationUri(ContentResolver cr, Uri uri) {
        this.mCursor.setNotificationUri(cr, uri);
    }

    @Override // android.database.Cursor
    public void setNotificationUris(ContentResolver cr, List<Uri> uris) {
        this.mCursor.setNotificationUris(cr, uris);
    }

    @Override // android.database.Cursor
    public Uri getNotificationUri() {
        return this.mCursor.getNotificationUri();
    }

    @Override // android.database.Cursor
    public List<Uri> getNotificationUris() {
        return this.mCursor.getNotificationUris();
    }

    @Override // android.database.Cursor
    public void unregisterContentObserver(ContentObserver observer) {
        this.mCursor.unregisterContentObserver(observer);
    }

    @Override // android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver observer) {
        this.mCursor.unregisterDataSetObserver(observer);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean checkVivoBlankPermission() {
        /*
            r7 = this;
            android.net.Uri r0 = r7.mUri
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            r0 = 0
            long r2 = android.os.Binder.clearCallingIdentity()
            android.net.Uri r4 = r7.mUri     // Catch: java.lang.Throwable -> L93
            java.lang.String r4 = r4.getAuthority()     // Catch: java.lang.Throwable -> L93
            int r5 = r4.hashCode()     // Catch: java.lang.Throwable -> L93
            r6 = 1
            switch(r5) {
                case -845193793: goto L4f;
                case -456066902: goto L45;
                case -172298781: goto L3b;
                case 108243: goto L30;
                case 114009: goto L25;
                case 1181890399: goto L1a;
                default: goto L19;
            }     // Catch: java.lang.Throwable -> L93
        L19:
            goto L59
        L1a:
            java.lang.String r5 = "mms-sms"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L93
            if (r4 == 0) goto L19
            r4 = 3
            goto L5a
        L25:
            java.lang.String r5 = "sms"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L93
            if (r4 == 0) goto L19
            r4 = r6
            goto L5a
        L30:
            java.lang.String r5 = "mms"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L93
            if (r4 == 0) goto L19
            r4 = 2
            goto L5a
        L3b:
            java.lang.String r5 = "call_log"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L93
            if (r4 == 0) goto L19
            r4 = 4
            goto L5a
        L45:
            java.lang.String r5 = "com.android.calendar"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L93
            if (r4 == 0) goto L19
            r4 = 5
            goto L5a
        L4f:
            java.lang.String r5 = "com.android.contacts"
            boolean r4 = r4.equals(r5)     // Catch: java.lang.Throwable -> L93
            if (r4 == 0) goto L19
            r4 = r1
            goto L5a
        L59:
            r4 = -1
        L5a:
            switch(r4) {
                case 0: goto L76;
                case 1: goto L6e;
                case 2: goto L6e;
                case 3: goto L6e;
                case 4: goto L66;
                case 5: goto L5e;
                default: goto L5d;
            }     // Catch: java.lang.Throwable -> L93
        L5d:
            goto L7e
        L5e:
            java.lang.String r4 = "android.permission.READ_CALENDAR"
            int r4 = com.vivo.services.security.client.VivoPermissionManager.checkCallingVivoBlankPermission(r4)     // Catch: java.lang.Throwable -> L93
            r0 = r4
            goto L7e
        L66:
            java.lang.String r4 = "android.permission.READ_CALL_LOG"
            int r4 = com.vivo.services.security.client.VivoPermissionManager.checkCallingVivoBlankPermission(r4)     // Catch: java.lang.Throwable -> L93
            r0 = r4
            goto L7e
        L6e:
            java.lang.String r4 = "android.permission.READ_SMS"
            int r4 = com.vivo.services.security.client.VivoPermissionManager.checkCallingVivoBlankPermission(r4)     // Catch: java.lang.Throwable -> L93
            r0 = r4
            goto L7e
        L76:
            java.lang.String r4 = "android.permission.READ_CONTACTS"
            int r4 = com.vivo.services.security.client.VivoPermissionManager.checkCallingVivoBlankPermission(r4)     // Catch: java.lang.Throwable -> L93
            r0 = r4
        L7e:
            android.os.Binder.restoreCallingIdentity(r2)
            boolean r4 = com.vivo.services.security.client.VivoPermissionManager.isSupportNewBlankPermission()
            if (r4 == 0) goto L8e
            r4 = 1048576(0x100000, float:1.469368E-39)
            if (r0 != r4) goto L8d
            r1 = r6
        L8d:
            return r1
        L8e:
            r4 = 7
            if (r0 != r4) goto L92
            r1 = r6
        L92:
            return r1
        L93:
            r1 = move-exception
            android.os.Binder.restoreCallingIdentity(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.database.CursorWrapper.checkVivoBlankPermission():boolean");
    }
}
