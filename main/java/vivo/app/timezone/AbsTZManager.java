package vivo.app.timezone;

import android.content.Context;
import java.util.List;

/* loaded from: classes5.dex */
public abstract class AbsTZManager {
    public abstract List<AbsCountryTimezones> getCombinedTimezoneList(Context context);

    public abstract AbsCountryTimezones getCountryTimezonesByCityIDInner(String str, Context context);

    public abstract String locationToTimeZone(double d, double d2);

    public abstract void plmnUpdateTimeZone(String str);
}
