package com.android.internal.protolog;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.MediaMetrics;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Slog;
import android.util.proto.ProtoOutputStream;
import com.android.internal.protolog.common.IProtoLogGroup;
import com.android.internal.protolog.common.LogDataType;
import com.android.internal.util.TraceBuffer;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.TreeMap;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToLongFunction;
import java.util.stream.Collectors;

/* loaded from: classes5.dex */
public class BaseProtoLogImpl {
    private static final int DEFAULT_PER_CHUNK_SIZE = 0;
    private static final long MAGIC_NUMBER_VALUE = 5138409603453637200L;
    static final String PROTOLOG_VERSION = "1.0.0";
    private static final String TAG = "ProtoLog";
    private final TraceBuffer mBuffer;
    private final File mLogFile;
    private final int mPerChunkSize;
    private boolean mProtoLogEnabled;
    private final Object mProtoLogEnabledLock;
    private boolean mProtoLogEnabledLockFree;
    protected final ProtoLogViewerConfigReader mViewerConfig;
    private final String mViewerConfigFilename;
    protected static final TreeMap<String, IProtoLogGroup> LOG_GROUPS = new TreeMap<>();
    public static Runnable sCacheUpdater = new Runnable() { // from class: com.android.internal.protolog.BaseProtoLogImpl$$ExternalSyntheticLambda3
        @Override // java.lang.Runnable
        public final void run() {
            BaseProtoLogImpl.lambda$static$0();
        }
    };

    public enum LogLevel {
        DEBUG,
        VERBOSE,
        INFO,
        WARN,
        ERROR,
        WTF
    }

    static /* synthetic */ void lambda$static$0() {
    }

    protected static void addLogGroupEnum(IProtoLogGroup[] config) {
        for (IProtoLogGroup group : config) {
            LOG_GROUPS.put(group.name(), group);
        }
    }

    public void log(LogLevel level, IProtoLogGroup group, int messageHash, int paramsMask, String messageString, Object[] args) {
        if (group.isLogToProto()) {
            logToProto(messageHash, paramsMask, args);
        }
        if (group.isLogToLogcat()) {
            logToLogcat(group.getTag(), level, messageHash, messageString, args);
        }
    }

    private void logToLogcat(String tag, LogLevel level, int messageHash, String messageString, Object[] args) {
        String message = null;
        if (messageString == null) {
            messageString = this.mViewerConfig.getViewerString(messageHash);
        }
        if (messageString != null) {
            if (args != null) {
                try {
                    message = TextUtils.formatSimple(messageString, args);
                } catch (Exception ex) {
                    Slog.w(TAG, "Invalid ProtoLog format string.", ex);
                }
            } else {
                message = messageString;
            }
        }
        if (message == null) {
            StringBuilder builder = new StringBuilder("UNKNOWN MESSAGE (" + messageHash + NavigationBarInflaterView.KEY_CODE_END);
            for (Object o : args) {
                builder.append(" ").append(o);
            }
            message = builder.toString();
        }
        passToLogcat(tag, level, message);
    }

    public void passToLogcat(String tag, LogLevel level, String message) {
        switch (level) {
            case DEBUG:
                Slog.d(tag, message);
                break;
            case VERBOSE:
                Slog.v(tag, message);
                break;
            case INFO:
                Slog.i(tag, message);
                break;
            case WARN:
                Slog.w(tag, message);
                break;
            case ERROR:
                Slog.e(tag, message);
                break;
            case WTF:
                Slog.wtf(tag, message);
                break;
        }
    }

    private void logToProto(int messageHash, int paramsMask, Object[] args) {
        Object[] objArr = args;
        if (!isProtoEnabled()) {
            return;
        }
        try {
            ProtoOutputStream os = new ProtoOutputStream(this.mPerChunkSize);
            long token = os.start(2246267895812L);
            try {
                os.write(ProtoLogMessage.MESSAGE_HASH, messageHash);
                os.write(ProtoLogMessage.ELAPSED_REALTIME_NANOS, SystemClock.elapsedRealtimeNanos());
                if (objArr != null) {
                    try {
                        ArrayList<Long> longParams = new ArrayList<>();
                        ArrayList<Double> doubleParams = new ArrayList<>();
                        ArrayList<Boolean> booleanParams = new ArrayList<>();
                        int length = objArr.length;
                        int i = 0;
                        int argIndex = 0;
                        while (i < length) {
                            Object o = objArr[i];
                            int type = LogDataType.bitmaskToLogDataType(paramsMask, argIndex);
                            switch (type) {
                                case 0:
                                    os.write(2237677961219L, o.toString());
                                    break;
                                case 1:
                                    longParams.add(Long.valueOf(((Number) o).longValue()));
                                    break;
                                case 2:
                                    doubleParams.add(Double.valueOf(((Number) o).doubleValue()));
                                    break;
                                case 3:
                                    try {
                                        booleanParams.add(Boolean.valueOf(((Boolean) o).booleanValue()));
                                        break;
                                    } catch (ClassCastException ex) {
                                        os.write(2237677961219L, "(INVALID PARAMS_MASK) " + o.toString());
                                        Slog.e(TAG, "Invalid ProtoLog paramsMask", ex);
                                        break;
                                    }
                            }
                            argIndex++;
                            i++;
                            objArr = args;
                        }
                        if (longParams.size() > 0) {
                            os.writePackedSInt64(ProtoLogMessage.SINT64_PARAMS, longParams.stream().mapToLong(new ToLongFunction() { // from class: com.android.internal.protolog.BaseProtoLogImpl$$ExternalSyntheticLambda4
                                @Override // java.util.function.ToLongFunction
                                public final long applyAsLong(Object obj) {
                                    return ((Long) obj).longValue();
                                }
                            }).toArray());
                        }
                        if (doubleParams.size() > 0) {
                            os.writePackedDouble(ProtoLogMessage.DOUBLE_PARAMS, doubleParams.stream().mapToDouble(new ToDoubleFunction() { // from class: com.android.internal.protolog.BaseProtoLogImpl$$ExternalSyntheticLambda5
                                @Override // java.util.function.ToDoubleFunction
                                public final double applyAsDouble(Object obj) {
                                    return ((Double) obj).doubleValue();
                                }
                            }).toArray());
                        }
                        if (booleanParams.size() > 0) {
                            boolean[] arr = new boolean[booleanParams.size()];
                            for (int i2 = 0; i2 < booleanParams.size(); i2++) {
                                arr[i2] = booleanParams.get(i2).booleanValue();
                            }
                            os.writePackedBool(ProtoLogMessage.BOOLEAN_PARAMS, arr);
                        }
                    } catch (Exception e) {
                        e = e;
                        Slog.e(TAG, "Exception while logging to proto", e);
                        return;
                    }
                }
                os.end(token);
                this.mBuffer.add(os);
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public BaseProtoLogImpl(File file, String viewerConfigFilename, int bufferCapacity, ProtoLogViewerConfigReader viewerConfig) {
        this(file, viewerConfigFilename, bufferCapacity, viewerConfig, 0);
    }

    public BaseProtoLogImpl(File file, String viewerConfigFilename, int bufferCapacity, ProtoLogViewerConfigReader viewerConfig, int perChunkSize) {
        this.mProtoLogEnabledLock = new Object();
        this.mLogFile = file;
        this.mBuffer = new TraceBuffer(bufferCapacity);
        this.mViewerConfigFilename = viewerConfigFilename;
        this.mViewerConfig = viewerConfig;
        this.mPerChunkSize = perChunkSize;
    }

    public void startProtoLog(PrintWriter pw) {
        if (isProtoEnabled()) {
            return;
        }
        synchronized (this.mProtoLogEnabledLock) {
            logAndPrintln(pw, "Start logging to " + this.mLogFile + MediaMetrics.SEPARATOR);
            this.mBuffer.resetBuffer();
            this.mProtoLogEnabled = true;
            this.mProtoLogEnabledLockFree = true;
        }
        sCacheUpdater.run();
    }

    public void stopProtoLog(PrintWriter pw, boolean writeToFile) {
        if (!isProtoEnabled()) {
            return;
        }
        synchronized (this.mProtoLogEnabledLock) {
            logAndPrintln(pw, "Stop logging to " + this.mLogFile + ". Waiting for log to flush.");
            this.mProtoLogEnabledLockFree = false;
            this.mProtoLogEnabled = false;
            if (writeToFile) {
                writeProtoLogToFileLocked();
                logAndPrintln(pw, "Log written to " + this.mLogFile + MediaMetrics.SEPARATOR);
                this.mBuffer.resetBuffer();
            }
            if (this.mProtoLogEnabled) {
                logAndPrintln(pw, "ERROR: logging was re-enabled while waiting for flush.");
                throw new IllegalStateException("logging enabled while waiting for flush.");
            }
        }
        sCacheUpdater.run();
    }

    public boolean isProtoEnabled() {
        return this.mProtoLogEnabledLockFree;
    }

    protected int setLogging(boolean setTextLogging, boolean value, PrintWriter pw, String... groups) {
        for (String group : groups) {
            IProtoLogGroup g = LOG_GROUPS.get(group);
            if (g != null) {
                if (setTextLogging) {
                    g.setLogToLogcat(value);
                } else {
                    g.setLogToProto(value);
                }
            } else {
                logAndPrintln(pw, "No IProtoLogGroup named " + group);
                return -1;
            }
        }
        sCacheUpdater.run();
        return 0;
    }

    private int unknownCommand(PrintWriter pw) {
        pw.println("Unknown command");
        pw.println("Window manager logging options:");
        pw.println("  start: Start proto logging");
        pw.println("  stop: Stop proto logging");
        pw.println("  enable [group...]: Enable proto logging for given groups");
        pw.println("  disable [group...]: Disable proto logging for given groups");
        pw.println("  enable-text [group...]: Enable logcat logging for given groups");
        pw.println("  disable-text [group...]: Disable logcat logging for given groups");
        return -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int onShellCommand(android.os.ShellCommand r9) {
        /*
            r8 = this;
            java.io.PrintWriter r0 = r9.getOutPrintWriter()
            java.lang.String r1 = r9.getNextArg()
            if (r1 != 0) goto Lf
            int r2 = r8.unknownCommand(r0)
            return r2
        Lf:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L14:
            java.lang.String r3 = r9.getNextArg()
            r4 = r3
            if (r3 == 0) goto L1f
            r2.add(r4)
            goto L14
        L1f:
            int r3 = r2.size()
            java.lang.String[] r3 = new java.lang.String[r3]
            java.lang.Object[] r3 = r2.toArray(r3)
            java.lang.String[] r3 = (java.lang.String[]) r3
            int r5 = r1.hashCode()
            r6 = 1
            r7 = 0
            switch(r5) {
                case -1475003593: goto L74;
                case -1298848381: goto L6a;
                case -1032071950: goto L60;
                case -892481550: goto L55;
                case 3540994: goto L4a;
                case 109757538: goto L3f;
                case 1671308008: goto L35;
                default: goto L34;
            }
        L34:
            goto L7e
        L35:
            java.lang.String r5 = "disable"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L34
            r5 = 5
            goto L7f
        L3f:
            java.lang.String r5 = "start"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L34
            r5 = r7
            goto L7f
        L4a:
            java.lang.String r5 = "stop"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L34
            r5 = r6
            goto L7f
        L55:
            java.lang.String r5 = "status"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L34
            r5 = 2
            goto L7f
        L60:
            java.lang.String r5 = "disable-text"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L34
            r5 = 6
            goto L7f
        L6a:
            java.lang.String r5 = "enable"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L34
            r5 = 3
            goto L7f
        L74:
            java.lang.String r5 = "enable-text"
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L34
            r5 = 4
            goto L7f
        L7e:
            r5 = -1
        L7f:
            switch(r5) {
                case 0: goto La7;
                case 1: goto La3;
                case 2: goto L9b;
                case 3: goto L96;
                case 4: goto L91;
                case 5: goto L8c;
                case 6: goto L87;
                default: goto L82;
            }
        L82:
            int r5 = r8.unknownCommand(r0)
            return r5
        L87:
            int r5 = r8.setLogging(r6, r7, r0, r3)
            return r5
        L8c:
            int r5 = r8.setLogging(r7, r7, r0, r3)
            return r5
        L91:
            int r5 = r8.setLogging(r6, r6, r0, r3)
            return r5
        L96:
            int r5 = r8.setLogging(r7, r6, r0, r3)
            return r5
        L9b:
            java.lang.String r5 = r8.getStatus()
            logAndPrintln(r0, r5)
            return r7
        La3:
            r8.stopProtoLog(r0, r6)
            return r7
        La7:
            r8.startProtoLog(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.protolog.BaseProtoLogImpl.onShellCommand(android.os.ShellCommand):int");
    }

    public void enableText(PrintWriter pw) {
    }

    public String getStatus() {
        return "ProtoLog status: " + (isProtoEnabled() ? "Enabled" : "Disabled") + "\nEnabled log groups: \n  Proto: " + ((String) LOG_GROUPS.values().stream().filter(new Predicate() { // from class: com.android.internal.protolog.BaseProtoLogImpl$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return BaseProtoLogImpl.lambda$getStatus$3((IProtoLogGroup) obj);
            }
        }).map(new BaseProtoLogImpl$$ExternalSyntheticLambda1()).collect(Collectors.joining(" "))) + "\n  Logcat: " + ((String) LOG_GROUPS.values().stream().filter(new Predicate() { // from class: com.android.internal.protolog.BaseProtoLogImpl$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return BaseProtoLogImpl.lambda$getStatus$4((IProtoLogGroup) obj);
            }
        }).map(new BaseProtoLogImpl$$ExternalSyntheticLambda1()).collect(Collectors.joining(" "))) + "\nLogging definitions loaded: ";
    }

    static /* synthetic */ boolean lambda$getStatus$3(IProtoLogGroup it) {
        return it.isEnabled() && it.isLogToProto();
    }

    static /* synthetic */ boolean lambda$getStatus$4(IProtoLogGroup it) {
        return it.isEnabled() && it.isLogToLogcat();
    }

    private void writeProtoLogToFileLocked() {
        try {
            long offset = System.currentTimeMillis() - (SystemClock.elapsedRealtimeNanos() / 1000000);
            ProtoOutputStream proto = new ProtoOutputStream(this.mPerChunkSize);
            proto.write(1125281431553L, MAGIC_NUMBER_VALUE);
            proto.write(1138166333442L, PROTOLOG_VERSION);
            proto.write(1125281431555L, offset);
            this.mBuffer.writeTraceToFile(this.mLogFile, proto);
        } catch (IOException e) {
            Slog.e(TAG, "Unable to write buffer to file", e);
        }
    }

    static void logAndPrintln(PrintWriter pw, String msg) {
        Slog.i(TAG, msg);
        if (pw != null) {
            pw.println(msg);
            pw.flush();
        }
    }
}
