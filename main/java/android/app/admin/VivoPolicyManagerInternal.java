package android.app.admin;

/* loaded from: classes.dex */
public abstract class VivoPolicyManagerInternal {

    public interface VivoPolicyListener {
        void onVivoPolicyChanged(int i);
    }

    public abstract void setVivoPolicyListener(VivoPolicyListener vivoPolicyListener);
}
