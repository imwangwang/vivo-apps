package android.mtp;

import android.content.Context;
import java.io.File;

/* loaded from: classes3.dex */
public class UnisocMtpDatabase {

    private static class InstanceUnisocMtpDatabase {
        private static final UnisocMtpDatabase INSTANCE = new UnisocMtpDatabase();

        private InstanceUnisocMtpDatabase() {
        }
    }

    public static synchronized UnisocMtpDatabase getInstance() {
        return InstanceUnisocMtpDatabase.INSTANCE;
    }

    public void initUpdateMediaThread(Context context) {
    }

    public void addFile(File file) {
    }
}
