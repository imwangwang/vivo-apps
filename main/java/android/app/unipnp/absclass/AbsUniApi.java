package android.app.unipnp.absclass;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.window.SplashScreenView;

/* loaded from: classes.dex */
public class AbsUniApi {
    public static final String TAG = AbsUniApi.class.getSimpleName();

    public boolean isScrollableView(ViewGroup viewGroup) {
        return false;
    }

    public boolean hasAddSnapshotView(Context context, ActivityInfo info, SplashScreenView splashScreenView, ImageView snapshotImageView) {
        return false;
    }

    public void recycleImageView(ImageView imageView) {
    }
}
