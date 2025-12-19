package vivo.app.timezone;

import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class AbsCountryTimezones {
    protected String country;
    protected String countryCode;
    protected Map<String, List<AbsCity>> idCityMap;

    public abstract String getCountry();

    public abstract String getCountryCode();

    public abstract Map getIDCityMap();

    public abstract void setCountry(String str);

    public abstract void setCountryCode(String str);

    public abstract void setIDCityMap(Map map);

    public AbsCountryTimezones() {
    }

    public AbsCountryTimezones(String countryCode, String country, Map idCityMap) {
        this.countryCode = countryCode;
        this.country = country;
        this.idCityMap = idCityMap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CountryTimezones : \n");
        sb.append("countryCode=");
        sb.append(this.countryCode);
        sb.append("||country=");
        sb.append(this.country);
        sb.append("\n");
        if (this.idCityMap != null) {
            for (Map.Entry<String, List<AbsCity>> entry : this.idCityMap.entrySet()) {
                List<AbsCity> cities = entry.getValue();
                sb.append("TimezoneID=");
                sb.append(entry.getKey());
                sb.append("\n cities");
                sb.append("\n {");
                if (cities != null) {
                    for (AbsCity city : cities) {
                        sb.append(city.getCityID());
                        sb.append("--");
                        sb.append(city.getCity());
                        sb.append(" \n");
                    }
                }
                sb.append("} \n");
            }
        }
        return sb.toString();
    }
}
