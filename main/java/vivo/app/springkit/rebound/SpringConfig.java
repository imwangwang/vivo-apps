package vivo.app.springkit.rebound;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import vivo.app.springkit.utils.converter.AfterEffectValueConversion;
import vivo.app.springkit.utils.converter.BouncyConversion;
import vivo.app.springkit.utils.converter.GoogleValueConversion;
import vivo.app.springkit.utils.converter.OrigamiValueConverter;
import vivo.app.springkit.utils.converter.ReboundValueConversion;

/* loaded from: classes5.dex */
public class SpringConfig {
    public static SpringConfig defaultConfig = new SpringConfig(176.0d, 26.0d);
    public double damping;
    public double decay;
    public double freq;
    public double friction;
    public double stiffness;
    public double tension;

    public SpringConfig(double tension, double friction) {
        this.tension = tension;
        this.friction = friction;
    }

    public SpringConfig(double stiffness, double damping, int flag) {
        this.stiffness = stiffness;
        this.damping = damping;
    }

    public SpringConfig(double freq, double decay, float flag) {
        this.freq = freq;
        this.decay = decay;
    }

    public String toString() {
        StringBuilder s = new StringBuilder();
        s.append("tension,friction=").append(NavigationBarInflaterView.SIZE_MOD_START).append(this.tension).append(",").append(this.friction).append(NavigationBarInflaterView.SIZE_MOD_END).append("stiffness,damping=").append(NavigationBarInflaterView.SIZE_MOD_START).append(this.stiffness).append(",").append(this.damping).append(NavigationBarInflaterView.SIZE_MOD_END);
        return s.toString();
    }

    public static SpringConfig fromOrigamiTensionAndFriction(double qcTension, double qcFriction) {
        return new SpringConfig(OrigamiValueConverter.tensionFromOrigamiValue(qcTension), OrigamiValueConverter.frictionFromOrigamiValue(qcFriction));
    }

    public static SpringConfig fromBouncinessAndSpeed(double bounciness, double speed) {
        BouncyConversion bouncyConversion = new BouncyConversion(speed, bounciness);
        return fromOrigamiTensionAndFriction(bouncyConversion.getBouncyTension(), bouncyConversion.getBouncyFriction());
    }

    public static SpringConfig fromGoogleDampingRatioAndStiffness(double dampingRatio, double stiffness) {
        SpringConfig springConfig = new SpringConfig(dampingRatio, stiffness, 1);
        springConfig.decay = AfterEffectValueConversion.decayFromGoogle(springConfig.stiffness, springConfig.damping);
        springConfig.freq = AfterEffectValueConversion.freqFromGoogle(springConfig.stiffness, springConfig.decay);
        springConfig.tension = ReboundValueConversion.tensionFromStiffness(springConfig.stiffness);
        springConfig.friction = ReboundValueConversion.frictionFromDampingRatio(springConfig.damping, springConfig.stiffness);
        return springConfig;
    }

    public static SpringConfig fromAfterEffectFreqAndDecay(double freq, double decay) {
        SpringConfig springConfig = new SpringConfig(freq, decay, 1.0f);
        springConfig.stiffness = GoogleValueConversion.stiffnessFromAfterEffect(freq, decay);
        springConfig.damping = GoogleValueConversion.dampingRatioFromAfterEffect(decay);
        springConfig.tension = ReboundValueConversion.tensionFromStiffness(springConfig.stiffness);
        springConfig.friction = ReboundValueConversion.frictionFromDampingRatio(springConfig.damping, springConfig.stiffness);
        return springConfig;
    }

    public static SpringConfig fromReboundTensionAndFriction(double tension, double friction) {
        SpringConfig springConfig = new SpringConfig(tension, friction);
        springConfig.stiffness = GoogleValueConversion.stiffnessFromRebound(tension);
        springConfig.damping = GoogleValueConversion.dampingRatioFromRebound(tension, friction);
        springConfig.decay = AfterEffectValueConversion.decayFromGoogle(springConfig.stiffness, springConfig.damping);
        springConfig.freq = AfterEffectValueConversion.freqFromGoogle(springConfig.stiffness, springConfig.decay);
        return springConfig;
    }
}
