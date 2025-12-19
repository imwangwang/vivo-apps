package android.view.animation;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes4.dex */
public interface IVivoAnimationUtils {
    Animation createAnimationFromXml(Context context, AttributeSet attributeSet, String str);

    BaseInterpolator createInterpolatorFromXml(String str);

    void dummy();
}
