package vivo.app.timezone;

/* loaded from: classes5.dex */
public abstract class AbsCity {
    protected String city;
    protected String cityID;

    public abstract String getCity();

    public abstract String getCityID();

    public abstract void setCity(String str);

    public abstract void setCityID(String str);

    public AbsCity() {
    }

    public AbsCity(String cityID, String city) {
        this.cityID = cityID;
        this.city = city;
    }

    public String toString() {
        return "City : \ncityID=" + this.cityID + "||city=" + this.city;
    }
}
