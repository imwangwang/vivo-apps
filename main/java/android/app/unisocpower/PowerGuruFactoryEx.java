package android.app.unisocpower;

import android.content.Context;

/* loaded from: classes.dex */
public class PowerGuruFactoryEx extends PowerGuruFactory {
    @Override // android.app.unisocpower.PowerGuruFactory
    public AbsPowerGuru createExtraPowerGuru(IPowerGuru service, Context context) {
        return new PowerGuru(service, context);
    }
}
