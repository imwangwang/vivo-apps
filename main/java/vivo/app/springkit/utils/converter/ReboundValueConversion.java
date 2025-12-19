package vivo.app.springkit.utils.converter;

/* loaded from: classes5.dex */
public class ReboundValueConversion {
    public static double frictionFromDampingRatio(double dampingRatio, double stiffness) {
        double friction = Math.sqrt(stiffness) * 2.0d * dampingRatio;
        return friction;
    }

    public static double tensionFromStiffness(double stiffness) {
        return stiffness;
    }
}
