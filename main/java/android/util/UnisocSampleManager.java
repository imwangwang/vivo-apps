package android.util;

/* loaded from: classes4.dex */
public class UnisocSampleManager {
    private static UnisocSampleManager sInstance;

    public static UnisocSampleManager getInstance() {
        if (sInstance == null) {
            sInstance = UniFrameworkComponentFactory.getInstance().makeUnisocSampleManager();
        }
        return sInstance;
    }

    public void foo() {
    }

    public int bar() {
        return 0;
    }
}
