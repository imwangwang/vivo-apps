package android.os.unisocpower;

import android.app.AppGlobals;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.media.tv.SignalingDataInfo;
import android.os.Environment;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.util.AtomicFile;
import android.util.Slog;
import android.util.Xml;
import com.android.internal.util.FastXmlSerializer;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes3.dex */
public class AppPowerSaveConfig implements Parcelable {
    private static final String APPCONFIG_FILENAME = "appPowerSaveConfig.xml";
    public static final Parcelable.Creator<AppPowerSaveConfig> CREATOR;
    public static final int MASK_ALARM = 2;
    public static final int MASK_AUTOLAUNCH = 16;
    public static final int MASK_EXEMPTSOURCE = 256;
    public static final int MASK_GPS = 512;
    public static final int MASK_LOCKSCRRENCLEANUP = 64;
    public static final int MASK_NETWORK = 8;
    public static final int MASK_NULL = 0;
    public static final int MASK_OPTIMIZE = 1;
    public static final int MASK_POWERCONSUMERTYPE = 128;
    public static final int MASK_SECONDARYLAUNCH = 32;
    public static final int MASK_WAKELOCK = 4;
    public static final int POWER_CONSUMER_TYPE_ALARM = 1;
    public static final int POWER_CONSUMER_TYPE_GPS = 4;
    public static final int POWER_CONSUMER_TYPE_NONE = 0;
    public static final int POWER_CONSUMER_TYPE_WAKELOCK = 2;
    static final String TAG = "PowerController.Config";
    public static final int VALUE_AUTO = 0;
    public static final int VALUE_EXEMPTSOURCE_UNKNOWN = 0;
    public static final int VALUE_EXEMPTSOURCE_USER = 2;
    public static final int VALUE_EXEMPTSOURCE_WHITELIST = 1;
    public static final int VALUE_INVALID = -1;
    public static final int VALUE_NO_OPTIMIZE = 2;
    public static final int VALUE_OPTIMIZE = 1;
    private static final String XML_ATTRIBUTE_PKG_ALARM = "alarm";
    private static final String XML_ATTRIBUTE_PKG_AUTOLAUNCH = "autolaunch";
    private static final String XML_ATTRIBUTE_PKG_EXEMPTSOURCE = "exemptsource";
    private static final String XML_ATTRIBUTE_PKG_GPS = "gps";
    private static final String XML_ATTRIBUTE_PKG_LOCKSCREENCLEANUP = "lockscreencleanup";
    private static final String XML_ATTRIBUTE_PKG_NAME = "name";
    private static final String XML_ATTRIBUTE_PKG_NETWORK = "network";
    private static final String XML_ATTRIBUTE_PKG_OPTIMIZE = "optimize";
    private static final String XML_ATTRIBUTE_PKG_POWERCONSUMERTYPE = "consumertype";
    private static final String XML_ATTRIBUTE_PKG_SECONDARYLAUNCH = "secondarylaunch";
    private static final String XML_ATTRIBUTE_PKG_WAKELOCK = "wakelock";
    private static final String XML_TAG_FILE = "app_powersave_config";
    private static final String XML_TAG_PKG = "package";
    public int alarm;
    public int autoLaunch;
    public int exemptSource;
    public int gps;
    public int lockscreenCleanup;
    public int network;
    public int optimize;
    public int powerConsumerType;
    public int secondaryLaunch;
    public int wakelock;
    public static int[] mMaskArray = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512};
    private static final String AUTOLAUNCH_DEF_PROP = "persist.sys.pwctl.auto";
    private static final int AUTOLAUNCH_DEF = SystemProperties.getInt(AUTOLAUNCH_DEF_PROP, 2);
    private static final String SECONDARYLAUNCH_DEF_PROP = "persist.sys.pwctl.secondary";
    private static final int SECONDARYLAUNCH_DEF = SystemProperties.getInt(SECONDARYLAUNCH_DEF_PROP, 2);
    private static int[] mDefConfig = {1, 0, 0, 0, 2, 2, 0, 0, 0, 0};

    public enum ConfigType {
        TYPE_NULL(-1),
        TYPE_OPTIMIZE(0),
        TYPE_ALARM(1),
        TYPE_WAKELOCK(2),
        TYPE_NETWORK(3),
        TYPE_AUTOLAUNCH(4),
        TYPE_SECONDARYLAUNCH(5),
        TYPE_LOCKSCREENCLEANUP(6),
        TYPE_POWERCONSUMERTYPE(7),
        TYPE_EXEMPTSOURCE(8),
        TYPE_GPS(9),
        TYPE_MAX(10);

        public final int value;

        ConfigType(int value) {
            this.value = value;
        }
    }

    public static String ConfigType2Str(int configType) {
        String[] typeStr = {"TYPE_OPTIMIZE", "TYPE_ALARM", "TYPE_WAKELOCK", "TYPE_NETWORK", "TYPE_AUTOLAUNCH", "TYPE_SECONDARYLAUNCH", "TYPE_LOCKSCREENCLEANUP", "TYPE_POWERCONSUMERTYPE", "TYPE_EXEMPTSOURCE", "TYPE_GPS"};
        if (configType >= 0 && configType < typeStr.length) {
            return typeStr[configType];
        }
        return "Unknown type: " + configType;
    }

    static {
        mDefConfig[ConfigType.TYPE_AUTOLAUNCH.value] = AUTOLAUNCH_DEF;
        mDefConfig[ConfigType.TYPE_SECONDARYLAUNCH.value] = SECONDARYLAUNCH_DEF;
        CREATOR = new Parcelable.Creator<AppPowerSaveConfig>() { // from class: android.os.unisocpower.AppPowerSaveConfig.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AppPowerSaveConfig createFromParcel(Parcel in) {
                return new AppPowerSaveConfig(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AppPowerSaveConfig[] newArray(int size) {
                return new AppPowerSaveConfig[size];
            }
        };
    }

    public static String ConfigValue2Str(int configValue) {
        String[] typeStr = {"VALUE_AUTO", "VALUE_OPTIMIZE", "VALUE_NO_OPTIMIZE"};
        if (configValue >= 0 && configValue < typeStr.length) {
            return typeStr[configValue];
        }
        return "Unknown value: " + configValue;
    }

    public static boolean isDefault(int type, int value) {
        return mDefConfig[type] == value;
    }

    public static int getDefaultValue(int type) {
        return mDefConfig[type];
    }

    public AppPowerSaveConfig() {
        this.optimize = 1;
        this.alarm = 0;
        this.wakelock = 0;
        this.network = 0;
        this.autoLaunch = 0;
        this.secondaryLaunch = 0;
        this.lockscreenCleanup = 0;
        this.powerConsumerType = 0;
        this.exemptSource = 0;
        this.gps = 0;
        for (int i = 0; i < ConfigType.TYPE_MAX.value; i++) {
            setConfigWithType(this, i, mDefConfig[i]);
        }
    }

    AppPowerSaveConfig(Parcel in) {
        this.optimize = 1;
        this.alarm = 0;
        this.wakelock = 0;
        this.network = 0;
        this.autoLaunch = 0;
        this.secondaryLaunch = 0;
        this.lockscreenCleanup = 0;
        this.powerConsumerType = 0;
        this.exemptSource = 0;
        this.gps = 0;
        this.optimize = in.readInt();
        this.alarm = in.readInt();
        this.wakelock = in.readInt();
        this.network = in.readInt();
        this.autoLaunch = in.readInt();
        this.secondaryLaunch = in.readInt();
        this.lockscreenCleanup = in.readInt();
        this.powerConsumerType = in.readInt();
        this.gps = in.readInt();
    }

    public static int getConfigValue(AppPowerSaveConfig config, int configType) {
        if (configType == ConfigType.TYPE_OPTIMIZE.value) {
            return config.optimize;
        }
        if (configType == ConfigType.TYPE_ALARM.value) {
            return config.alarm;
        }
        if (configType == ConfigType.TYPE_WAKELOCK.value) {
            return config.wakelock;
        }
        if (configType == ConfigType.TYPE_NETWORK.value) {
            return config.network;
        }
        if (configType == ConfigType.TYPE_AUTOLAUNCH.value) {
            return config.autoLaunch;
        }
        if (configType == ConfigType.TYPE_SECONDARYLAUNCH.value) {
            return config.secondaryLaunch;
        }
        if (configType == ConfigType.TYPE_LOCKSCREENCLEANUP.value) {
            return config.lockscreenCleanup;
        }
        if (configType == ConfigType.TYPE_POWERCONSUMERTYPE.value) {
            return config.powerConsumerType;
        }
        if (configType == ConfigType.TYPE_EXEMPTSOURCE.value) {
            return config.exemptSource;
        }
        if (configType == ConfigType.TYPE_GPS.value) {
            return config.gps;
        }
        return -1;
    }

    public static boolean setConfigWithType(AppPowerSaveConfig config, int configType, int value) {
        if (configType == ConfigType.TYPE_POWERCONSUMERTYPE.value) {
            config.powerConsumerType = value;
            return true;
        }
        if (value < 0 || value > 2) {
            return false;
        }
        if (configType == ConfigType.TYPE_OPTIMIZE.value) {
            config.optimize = value;
        } else if (configType == ConfigType.TYPE_ALARM.value) {
            config.alarm = value;
        } else if (configType == ConfigType.TYPE_WAKELOCK.value) {
            config.wakelock = value;
        } else if (configType == ConfigType.TYPE_NETWORK.value) {
            config.network = value;
        } else if (configType == ConfigType.TYPE_AUTOLAUNCH.value) {
            config.autoLaunch = value;
        } else if (configType == ConfigType.TYPE_SECONDARYLAUNCH.value) {
            config.secondaryLaunch = value;
        } else if (configType == ConfigType.TYPE_LOCKSCREENCLEANUP.value) {
            config.lockscreenCleanup = value;
        } else if (configType == ConfigType.TYPE_EXEMPTSOURCE.value) {
            config.exemptSource = value;
        } else if (configType == ConfigType.TYPE_GPS.value) {
            config.gps = value;
        }
        return true;
    }

    public boolean isValid() {
        return this.alarm >= 0 && this.alarm <= 2 && this.wakelock >= 0 && this.wakelock <= 2 && this.network >= 0 && this.network <= 2 && this.autoLaunch >= 0 && this.autoLaunch <= 2 && this.secondaryLaunch >= 0 && this.secondaryLaunch <= 2 && this.lockscreenCleanup >= 0 && this.lockscreenCleanup <= 2 && this.gps >= 0 && this.gps <= 2;
    }

    public boolean isReset() {
        return false;
    }

    private static void writeItem(XmlSerializer serializer, String tag, String value) throws IllegalStateException, IOException, IllegalArgumentException {
        serializer.startTag(null, tag);
        if (value == null) {
            serializer.text("null");
        } else {
            serializer.text(value);
        }
        serializer.endTag(null, tag);
    }

    public static boolean writeConfig(Map<String, AppPowerSaveConfig> appConfigMap) throws IllegalStateException, IOException, IllegalArgumentException {
        AtomicFile aFile = new AtomicFile(new File(new File(Environment.getDataDirectory(), "system"), APPCONFIG_FILENAME));
        try {
            FileOutputStream stream = aFile.startWrite();
            try {
                XmlSerializer serializer = new FastXmlSerializer();
                serializer.setOutput(stream, "utf-8");
                serializer.startDocument(null, true);
                serializer.startTag(null, XML_TAG_FILE);
                if (appConfigMap != null) {
                    for (Map.Entry<String, AppPowerSaveConfig> cur : appConfigMap.entrySet()) {
                        String appName = cur.getKey();
                        if (appName != null) {
                            AppPowerSaveConfig config = cur.getValue();
                            if (!config.isReset()) {
                                serializer.startTag(null, "package");
                                serializer.attribute(null, "name", appName);
                                serializer.attribute(null, XML_ATTRIBUTE_PKG_OPTIMIZE, String.valueOf(config.optimize));
                                serializer.attribute(null, "alarm", String.valueOf(config.alarm));
                                serializer.attribute(null, XML_ATTRIBUTE_PKG_WAKELOCK, String.valueOf(config.wakelock));
                                serializer.attribute(null, XML_ATTRIBUTE_PKG_NETWORK, String.valueOf(config.network));
                                serializer.attribute(null, XML_ATTRIBUTE_PKG_AUTOLAUNCH, String.valueOf(config.autoLaunch));
                                serializer.attribute(null, XML_ATTRIBUTE_PKG_SECONDARYLAUNCH, String.valueOf(config.secondaryLaunch));
                                serializer.attribute(null, XML_ATTRIBUTE_PKG_LOCKSCREENCLEANUP, String.valueOf(config.lockscreenCleanup));
                                serializer.attribute(null, XML_ATTRIBUTE_PKG_POWERCONSUMERTYPE, String.valueOf(config.powerConsumerType));
                                serializer.attribute(null, XML_ATTRIBUTE_PKG_EXEMPTSOURCE, String.valueOf(config.exemptSource));
                                serializer.attribute(null, XML_ATTRIBUTE_PKG_GPS, String.valueOf(config.gps));
                                serializer.endTag(null, "package");
                            }
                        }
                    }
                }
                serializer.endTag(null, XML_TAG_FILE);
                serializer.endDocument();
                aFile.finishWrite(stream);
                return true;
            } catch (IOException e) {
                Slog.e(TAG, "Failed to write state, restoring backup.exp:\n" + e);
                aFile.failWrite(stream);
                return false;
            } catch (NullPointerException e2) {
                Slog.e(TAG, "Failed to write state, restoring backup.exp:\n" + e2);
                aFile.failWrite(stream);
                return false;
            }
        } catch (IOException e3) {
            Slog.e(TAG, "Failed to write state: " + e3);
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean readConfig(Map<String, AppPowerSaveConfig> appConfigMap) throws Throwable {
        InputStream stream;
        String str;
        String str2;
        String str3;
        InputStream stream2;
        Throwable th;
        String str4;
        Exception e;
        StringBuilder sb;
        Exception e2;
        StringBuilder sb2;
        IOException e3;
        String str5;
        String str6;
        String str7;
        XmlPullParserException e4;
        String str8;
        String str9;
        String str10;
        NumberFormatException e5;
        String str11;
        String str12;
        String str13;
        NullPointerException e6;
        String str14;
        String str15;
        String str16;
        IllegalStateException e7;
        String str17;
        String str18;
        String str19;
        IOException e8;
        Throwable th2;
        String str20;
        String str21;
        IndexOutOfBoundsException e9;
        String str22;
        String str23;
        String str24;
        String str25;
        Map<String, AppPowerSaveConfig> map = appConfigMap;
        String str26 = SignalingDataInfo.CONTENT_ENCODING_UTF_8;
        String str27 = "Fail to close stream ";
        String str28 = "Failed parsing ";
        String str29 = "Fail to close stream2 ";
        String str30 = "exception at last,e: ";
        String str31 = TAG;
        AtomicFile aFile_data = new AtomicFile(new File(new File(Environment.getDataDirectory(), "system"), APPCONFIG_FILENAME));
        InputStream stream3 = null;
        AtomicFile aFile_system = new AtomicFile(new File(new File(Environment.getProductDirectory(), "etc"), APPCONFIG_FILENAME));
        try {
            InputStream stream4 = aFile_data.openRead();
            stream3 = stream4;
        } catch (FileNotFoundException exp) {
            Slog.e(TAG, ">>>file not found," + exp);
        }
        try {
            boolean isUpgrade = AppGlobals.getPackageManager().isDeviceUpgrading();
            Slog.d(TAG, "OTA upgrade state: " + isUpgrade);
            String str32 = ">>>default file not found,";
            if (stream3 == null) {
                try {
                    stream = aFile_system.openRead();
                } catch (FileNotFoundException exp2) {
                    Slog.e(TAG, ">>>default file not found," + exp2);
                    return false;
                }
            } else {
                stream = stream3;
            }
            String appName = null;
            try {
                XmlPullParser pullParser = Xml.newPullParser();
                pullParser.setInput(stream, SignalingDataInfo.CONTENT_ENCODING_UTF_8);
                int event = pullParser.getEventType();
                AppPowerSaveConfig appConfig = null;
                while (true) {
                    String str33 = str27;
                    String str34 = XML_ATTRIBUTE_PKG_LOCKSCREENCLEANUP;
                    String str35 = str32;
                    String str36 = str28;
                    String str37 = XML_ATTRIBUTE_PKG_AUTOLAUNCH;
                    String str38 = str29;
                    String str39 = str30;
                    String str40 = str26;
                    String str41 = "alarm";
                    AtomicFile aFile_system2 = aFile_system;
                    String str42 = str31;
                    boolean isUpgrade2 = isUpgrade;
                    stream2 = stream;
                    if (event != 1) {
                        switch (event) {
                            case 0:
                            case 1:
                            default:
                                event = pullParser.next();
                                stream = stream2;
                                str27 = str33;
                                str32 = str35;
                                str28 = str36;
                                str29 = str38;
                                str30 = str39;
                                str26 = str40;
                                aFile_system = aFile_system2;
                                str31 = str42;
                                isUpgrade = isUpgrade2;
                            case 2:
                                if ("package".equals(pullParser.getName())) {
                                    appConfig = new AppPowerSaveConfig();
                                    String appName2 = pullParser.getAttributeValue(null, "name");
                                    appConfig.optimize = Integer.parseInt(pullParser.getAttributeValue(null, XML_ATTRIBUTE_PKG_OPTIMIZE));
                                    appConfig.alarm = Integer.parseInt(pullParser.getAttributeValue(null, "alarm"));
                                    appConfig.wakelock = Integer.parseInt(pullParser.getAttributeValue(null, XML_ATTRIBUTE_PKG_WAKELOCK));
                                    appConfig.network = Integer.parseInt(pullParser.getAttributeValue(null, XML_ATTRIBUTE_PKG_NETWORK));
                                    appConfig.autoLaunch = Integer.parseInt(pullParser.getAttributeValue(null, XML_ATTRIBUTE_PKG_AUTOLAUNCH));
                                    appConfig.secondaryLaunch = Integer.parseInt(pullParser.getAttributeValue(null, XML_ATTRIBUTE_PKG_SECONDARYLAUNCH));
                                    appConfig.lockscreenCleanup = Integer.parseInt(pullParser.getAttributeValue(null, XML_ATTRIBUTE_PKG_LOCKSCREENCLEANUP));
                                    appConfig.powerConsumerType = Integer.parseInt(pullParser.getAttributeValue(null, XML_ATTRIBUTE_PKG_POWERCONSUMERTYPE));
                                    if (pullParser.getAttributeValue(null, XML_ATTRIBUTE_PKG_EXEMPTSOURCE) != null) {
                                        appConfig.exemptSource = Integer.parseInt(pullParser.getAttributeValue(null, XML_ATTRIBUTE_PKG_EXEMPTSOURCE));
                                    }
                                    if (pullParser.getAttributeValue(null, XML_ATTRIBUTE_PKG_GPS) != null) {
                                        appConfig.gps = Integer.parseInt(pullParser.getAttributeValue(null, XML_ATTRIBUTE_PKG_GPS));
                                    }
                                    appName = appName2;
                                }
                                event = pullParser.next();
                                stream = stream2;
                                str27 = str33;
                                str32 = str35;
                                str28 = str36;
                                str29 = str38;
                                str30 = str39;
                                str26 = str40;
                                aFile_system = aFile_system2;
                                str31 = str42;
                                isUpgrade = isUpgrade2;
                            case 3:
                                try {
                                    if ("package".equals(pullParser.getName())) {
                                        map.put(appName, appConfig);
                                        appConfig = null;
                                    }
                                    event = pullParser.next();
                                    stream = stream2;
                                    str27 = str33;
                                    str32 = str35;
                                    str28 = str36;
                                    str29 = str38;
                                    str30 = str39;
                                    str26 = str40;
                                    aFile_system = aFile_system2;
                                    str31 = str42;
                                    isUpgrade = isUpgrade2;
                                } catch (IOException | IllegalStateException | IndexOutOfBoundsException | NullPointerException | NumberFormatException | XmlPullParserException e10) {
                                    e = e10;
                                    str = str33;
                                    str4 = str36;
                                    str2 = str39;
                                    str3 = str42;
                                    try {
                                        Slog.e(str3, str4 + e);
                                        try {
                                            stream2.close();
                                            return false;
                                        } catch (IOException e11) {
                                            Slog.e(str3, str + e11);
                                            return false;
                                        } catch (Exception e12) {
                                            Slog.e(str3, str2 + e12);
                                            return false;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            stream2.close();
                                            throw th;
                                        } catch (IOException e13) {
                                            e3 = e13;
                                            sb2 = new StringBuilder();
                                            Slog.e(str3, sb2.append(str).append(e3).toString());
                                            return false;
                                        } catch (Exception e14) {
                                            e2 = e14;
                                            sb = new StringBuilder();
                                            Slog.e(str3, sb.append(str2).append(e2).toString());
                                            return false;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    str = str33;
                                    str2 = str39;
                                    str3 = str42;
                                    stream2.close();
                                    throw th;
                                }
                        }
                    } else {
                        try {
                            stream2.close();
                            if (!isUpgrade2) {
                                return true;
                            }
                            Slog.d(str42, "the system do OTA upgrade!!");
                            try {
                                InputStream stream22 = aFile_system2.openRead();
                                InputStream stream23 = null;
                                try {
                                    try {
                                        try {
                                            XmlPullParser pullParser2 = Xml.newPullParser();
                                            String str43 = XML_ATTRIBUTE_PKG_GPS;
                                            try {
                                                pullParser2.setInput(stream22, str40);
                                                int event2 = pullParser2.getEventType();
                                                String str44 = XML_ATTRIBUTE_PKG_EXEMPTSOURCE;
                                                AppPowerSaveConfig appConfig2 = null;
                                                stream23 = stream22;
                                                String appName3 = null;
                                                while (true) {
                                                    String str45 = str34;
                                                    if (event2 == 1) {
                                                        try {
                                                            stream23.close();
                                                            return true;
                                                        } catch (IOException e15) {
                                                            Slog.e(str42, str38 + e15);
                                                            return false;
                                                        } catch (Exception e16) {
                                                            Slog.e(str42, str39 + e16);
                                                            return false;
                                                        }
                                                    }
                                                    switch (event2) {
                                                        case 0:
                                                            str22 = str45;
                                                            str23 = str41;
                                                            str24 = str43;
                                                            event2 = pullParser2.next();
                                                            str34 = str22;
                                                            str43 = str24;
                                                            str41 = str23;
                                                            map = appConfigMap;
                                                        case 1:
                                                        default:
                                                            str22 = str45;
                                                            str23 = str41;
                                                            str24 = str43;
                                                            event2 = pullParser2.next();
                                                            str34 = str22;
                                                            str43 = str24;
                                                            str41 = str23;
                                                            map = appConfigMap;
                                                        case 2:
                                                            if ("package".equals(pullParser2.getName())) {
                                                                AppPowerSaveConfig appConfig3 = new AppPowerSaveConfig();
                                                                appName3 = pullParser2.getAttributeValue(null, "name");
                                                                if (map != null) {
                                                                    Iterator<Map.Entry<String, AppPowerSaveConfig>> it = appConfigMap.entrySet().iterator();
                                                                    while (true) {
                                                                        if (it.hasNext()) {
                                                                            Map.Entry<String, AppPowerSaveConfig> cur = it.next();
                                                                            String packageName = cur.getKey();
                                                                            if (packageName.equals(appName3)) {
                                                                                Slog.e(str42, "app already exist!");
                                                                                appConfig3 = null;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                if (appConfig3 != null) {
                                                                    appConfig3.optimize = Integer.parseInt(pullParser2.getAttributeValue(null, XML_ATTRIBUTE_PKG_OPTIMIZE));
                                                                    appConfig3.alarm = Integer.parseInt(pullParser2.getAttributeValue(null, str41));
                                                                    appConfig3.wakelock = Integer.parseInt(pullParser2.getAttributeValue(null, XML_ATTRIBUTE_PKG_WAKELOCK));
                                                                    appConfig3.network = Integer.parseInt(pullParser2.getAttributeValue(null, XML_ATTRIBUTE_PKG_NETWORK));
                                                                    appConfig3.autoLaunch = Integer.parseInt(pullParser2.getAttributeValue(null, XML_ATTRIBUTE_PKG_AUTOLAUNCH));
                                                                    appConfig3.secondaryLaunch = Integer.parseInt(pullParser2.getAttributeValue(null, XML_ATTRIBUTE_PKG_SECONDARYLAUNCH));
                                                                    str25 = str45;
                                                                    appConfig3.lockscreenCleanup = Integer.parseInt(pullParser2.getAttributeValue(null, str25));
                                                                    str23 = str41;
                                                                    appConfig3.powerConsumerType = Integer.parseInt(pullParser2.getAttributeValue(null, XML_ATTRIBUTE_PKG_POWERCONSUMERTYPE));
                                                                    String str46 = str44;
                                                                    appConfig3.exemptSource = Integer.parseInt(pullParser2.getAttributeValue(null, str46));
                                                                    str44 = str46;
                                                                    str24 = str43;
                                                                    if (pullParser2.getAttributeValue(null, str24) != null) {
                                                                        appConfig3.gps = Integer.parseInt(pullParser2.getAttributeValue(null, str24));
                                                                    }
                                                                } else {
                                                                    str25 = str45;
                                                                    str23 = str41;
                                                                    str24 = str43;
                                                                }
                                                                str22 = str25;
                                                                appConfig2 = appConfig3;
                                                            } else {
                                                                str22 = str45;
                                                                str23 = str41;
                                                                str24 = str43;
                                                            }
                                                            event2 = pullParser2.next();
                                                            str34 = str22;
                                                            str43 = str24;
                                                            str41 = str23;
                                                            map = appConfigMap;
                                                        case 3:
                                                            try {
                                                                if (!"package".equals(pullParser2.getName()) || appConfig2 == null) {
                                                                    str22 = str45;
                                                                    str23 = str41;
                                                                    str24 = str43;
                                                                } else {
                                                                    map.put(appName3, appConfig2);
                                                                    appConfig2 = null;
                                                                    str22 = str45;
                                                                    str23 = str41;
                                                                    str24 = str43;
                                                                }
                                                                event2 = pullParser2.next();
                                                                str34 = str22;
                                                                str43 = str24;
                                                                str41 = str23;
                                                                map = appConfigMap;
                                                            } catch (IOException e17) {
                                                                e8 = e17;
                                                                str17 = str36;
                                                                str18 = str38;
                                                                str19 = str39;
                                                                Slog.e(str42, str17 + e8);
                                                                try {
                                                                    stream23.close();
                                                                    return false;
                                                                } catch (IOException e18) {
                                                                    Slog.e(str42, str18 + e18);
                                                                    return false;
                                                                } catch (Exception e19) {
                                                                    Slog.e(str42, str19 + e19);
                                                                    return false;
                                                                }
                                                            } catch (IllegalStateException e20) {
                                                                e7 = e20;
                                                                str14 = str36;
                                                                str15 = str38;
                                                                str16 = str39;
                                                                Slog.e(str42, str14 + e7);
                                                                try {
                                                                    stream23.close();
                                                                    return false;
                                                                } catch (IOException e21) {
                                                                    Slog.e(str42, str15 + e21);
                                                                    return false;
                                                                } catch (Exception e22) {
                                                                    Slog.e(str42, str16 + e22);
                                                                    return false;
                                                                }
                                                            } catch (IndexOutOfBoundsException e23) {
                                                                e9 = e23;
                                                                str20 = str38;
                                                                str21 = str39;
                                                                Slog.e(str42, str36 + e9);
                                                                try {
                                                                    stream23.close();
                                                                    return false;
                                                                } catch (IOException e24) {
                                                                    Slog.e(str42, str20 + e24);
                                                                    return false;
                                                                } catch (Exception e25) {
                                                                    Slog.e(str42, str21 + e25);
                                                                    return false;
                                                                }
                                                            } catch (NullPointerException e26) {
                                                                e6 = e26;
                                                                str11 = str36;
                                                                str12 = str38;
                                                                str13 = str39;
                                                                Slog.e(str42, str11 + e6);
                                                                try {
                                                                    stream23.close();
                                                                    return false;
                                                                } catch (IOException e27) {
                                                                    Slog.e(str42, str12 + e27);
                                                                    return false;
                                                                } catch (Exception e28) {
                                                                    Slog.e(str42, str13 + e28);
                                                                    return false;
                                                                }
                                                            } catch (NumberFormatException e29) {
                                                                e5 = e29;
                                                                str8 = str36;
                                                                str9 = str38;
                                                                str10 = str39;
                                                                Slog.e(str42, str8 + e5);
                                                                try {
                                                                    stream23.close();
                                                                    return false;
                                                                } catch (IOException e30) {
                                                                    Slog.e(str42, str9 + e30);
                                                                    return false;
                                                                } catch (Exception e31) {
                                                                    Slog.e(str42, str10 + e31);
                                                                    return false;
                                                                }
                                                            } catch (XmlPullParserException e32) {
                                                                e4 = e32;
                                                                str5 = str36;
                                                                str6 = str38;
                                                                str7 = str39;
                                                                Slog.e(str42, str5 + e4);
                                                                try {
                                                                    stream23.close();
                                                                    return false;
                                                                } catch (IOException e33) {
                                                                    Slog.e(str42, str6 + e33);
                                                                    return false;
                                                                } catch (Exception e34) {
                                                                    Slog.e(str42, str7 + e34);
                                                                    return false;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th2 = th5;
                                                                str37 = str38;
                                                                str34 = str39;
                                                                try {
                                                                    stream23.close();
                                                                    throw th2;
                                                                } catch (IOException e35) {
                                                                    Slog.e(str42, str37 + e35);
                                                                    return false;
                                                                } catch (Exception e36) {
                                                                    Slog.e(str42, str34 + e36);
                                                                    return false;
                                                                }
                                                            }
                                                    }
                                                }
                                            } catch (IOException e37) {
                                                stream23 = stream22;
                                                str18 = str38;
                                                str19 = str39;
                                                e8 = e37;
                                                str17 = str36;
                                            } catch (IllegalStateException e38) {
                                                stream23 = stream22;
                                                str15 = str38;
                                                str16 = str39;
                                                e7 = e38;
                                                str14 = str36;
                                            } catch (NullPointerException e39) {
                                                stream23 = stream22;
                                                str12 = str38;
                                                str13 = str39;
                                                e6 = e39;
                                                str11 = str36;
                                            } catch (NumberFormatException e40) {
                                                stream23 = stream22;
                                                str9 = str38;
                                                str10 = str39;
                                                e5 = e40;
                                                str8 = str36;
                                            } catch (XmlPullParserException e41) {
                                                stream23 = stream22;
                                                str6 = str38;
                                                str7 = str39;
                                                e4 = e41;
                                                str5 = str36;
                                            }
                                        } catch (IOException e42) {
                                            stream23 = stream22;
                                            str17 = str36;
                                            str18 = str38;
                                            str19 = str39;
                                            e8 = e42;
                                        } catch (IllegalStateException e43) {
                                            stream23 = stream22;
                                            str14 = str36;
                                            str15 = str38;
                                            str16 = str39;
                                            e7 = e43;
                                        } catch (NullPointerException e44) {
                                            stream23 = stream22;
                                            str11 = str36;
                                            str12 = str38;
                                            str13 = str39;
                                            e6 = e44;
                                        } catch (NumberFormatException e45) {
                                            stream23 = stream22;
                                            str8 = str36;
                                            str9 = str38;
                                            str10 = str39;
                                            e5 = e45;
                                        } catch (XmlPullParserException e46) {
                                            stream23 = stream22;
                                            str5 = str36;
                                            str6 = str38;
                                            str7 = str39;
                                            e4 = e46;
                                        }
                                    } catch (IndexOutOfBoundsException e47) {
                                        stream23 = stream22;
                                        str20 = str38;
                                        str21 = str39;
                                        e9 = e47;
                                    } catch (Throwable th6) {
                                        stream23 = stream22;
                                        str37 = str38;
                                        str34 = str39;
                                        th2 = th6;
                                    }
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            } catch (FileNotFoundException exp3) {
                                Slog.e(str42, str35 + exp3);
                                return false;
                            }
                        } catch (IOException e48) {
                            str3 = str42;
                            e3 = e48;
                            sb2 = new StringBuilder();
                            str = str33;
                            Slog.e(str3, sb2.append(str).append(e3).toString());
                            return false;
                        } catch (Exception e49) {
                            str2 = str39;
                            str3 = str42;
                            e2 = e49;
                            sb = new StringBuilder();
                            Slog.e(str3, sb.append(str2).append(e2).toString());
                            return false;
                        }
                    }
                }
            } catch (IOException | IllegalStateException | IndexOutOfBoundsException | NullPointerException | NumberFormatException | XmlPullParserException e50) {
                str4 = "Failed parsing ";
                str3 = TAG;
                stream2 = stream;
                str = "Fail to close stream ";
                str2 = "exception at last,e: ";
                e = e50;
            } catch (Throwable th8) {
                str = "Fail to close stream ";
                str2 = "exception at last,e: ";
                str3 = TAG;
                stream2 = stream;
                th = th8;
            }
        } catch (RemoteException e51) {
            Slog.e(TAG, "get OTA upgrade state failed!!");
            throw e51.rethrowFromSystemServer();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.optimize);
        dest.writeInt(this.alarm);
        dest.writeInt(this.wakelock);
        dest.writeInt(this.network);
        dest.writeInt(this.autoLaunch);
        dest.writeInt(this.secondaryLaunch);
        dest.writeInt(this.lockscreenCleanup);
        dest.writeInt(this.powerConsumerType);
        dest.writeInt(this.gps);
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append(TAG);
        result.append("{ optimize: " + this.optimize + ", alarm: " + ConfigValue2Str(this.alarm) + NavigationBarInflaterView.KEY_CODE_START + this.alarm + "), wakelock: " + ConfigValue2Str(this.wakelock) + NavigationBarInflaterView.KEY_CODE_START + this.wakelock + "), network: " + ConfigValue2Str(this.network) + NavigationBarInflaterView.KEY_CODE_START + this.network + "), autoLaunch: " + ConfigValue2Str(this.autoLaunch) + NavigationBarInflaterView.KEY_CODE_START + this.autoLaunch + "), secondaryLaunch: " + ConfigValue2Str(this.secondaryLaunch) + NavigationBarInflaterView.KEY_CODE_START + this.secondaryLaunch + "), lockscreenCleanup: " + ConfigValue2Str(this.lockscreenCleanup) + NavigationBarInflaterView.KEY_CODE_START + this.lockscreenCleanup + "), gps: " + ConfigValue2Str(this.gps) + NavigationBarInflaterView.KEY_CODE_START + this.gps + ") }");
        return result.toString();
    }
}
