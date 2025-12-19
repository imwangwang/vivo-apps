package android.view;

import android.content.ContentResolver;
import android.content.Context;

/* loaded from: classes4.dex */
public abstract class TransactionCallerTracer {
    abstract void anrLog(String str, SurfaceControl surfaceControl, String str2);

    abstract DebugMode loadDebugMode(SurfaceControl surfaceControl);

    abstract void log(String str, SurfaceControl surfaceControl, String str2);

    public abstract void register(ContentResolver contentResolver, String str, Context context);

    static class DebugMode {
        DebugMode() {
        }
    }

    public static final class Empty extends TransactionCallerTracer {
        @Override // android.view.TransactionCallerTracer
        public void register(ContentResolver contentResolver, String moduleName, Context context) {
        }

        @Override // android.view.TransactionCallerTracer
        void anrLog(String call, SurfaceControl sc, String details) {
        }

        @Override // android.view.TransactionCallerTracer
        void log(String call, SurfaceControl sc, String details) {
        }

        @Override // android.view.TransactionCallerTracer
        DebugMode loadDebugMode(SurfaceControl sc) {
            return new DebugMode();
        }
    }
}
