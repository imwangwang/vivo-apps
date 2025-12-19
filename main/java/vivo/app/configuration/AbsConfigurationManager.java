package vivo.app.configuration;

/* loaded from: classes5.dex */
public abstract class AbsConfigurationManager {
    public abstract ContentValuesList getContentValuesList(String str, String str2);

    public abstract RawFileContent getRawFileContent(String str);

    public abstract StringList getStringList(String str, String str2);

    public abstract Switch getSwitch(String str, String str2);

    public abstract boolean registerObserver(Object obj, ConfigurationObserver configurationObserver);

    public abstract boolean registerReportObserver(ConfigurationReportObserver configurationReportObserver);

    public abstract void unregisterObserver(Object obj, ConfigurationObserver configurationObserver);
}
