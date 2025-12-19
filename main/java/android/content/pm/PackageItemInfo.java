package android.content.pm;

import android.annotation.SystemApi;
import android.app.ActivityThread;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Trace;
import android.text.TextUtils;
import android.util.FtFeature;
import android.util.Printer;
import android.util.proto.ProtoOutputStream;
import android.widget.IVigourTierConfig;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.common.utils.VLog;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;

/* loaded from: classes.dex */
public class PackageItemInfo {
    public static final float DEFAULT_MAX_LABEL_SIZE_PX = 1000.0f;
    public static final int DUMP_FLAG_ALL = 3;
    public static final int DUMP_FLAG_APPLICATION = 2;
    public static final int DUMP_FLAG_DETAILS = 1;
    private static final int GET_BOTHTHEMEICON_MODE = 3;
    private static final int GET_NOTHEMEICON_MODE = 0;
    private static final int GET_THEMEACTIVITYICON_MODE = 2;
    private static final int GET_THEMEPACKAGEICON_MODE = 1;
    public static final int MAX_SAFE_LABEL_LENGTH = 1000;

    @SystemApi
    @Deprecated
    public static final int SAFE_LABEL_FLAG_FIRST_LINE = 4;

    @SystemApi
    @Deprecated
    public static final int SAFE_LABEL_FLAG_SINGLE_LINE = 2;

    @SystemApi
    @Deprecated
    public static final int SAFE_LABEL_FLAG_TRIM = 1;
    private static volatile boolean sForceSafeLabels;
    public int banner;
    public int icon;
    public boolean isArchived;
    public int labelRes;
    public int logo;
    private IVivoPackageItemInfo mVivoPackageItemInfo;
    public Bundle metaData;
    public String name;
    public CharSequence nonLocalizedLabel;
    public String packageName;
    public int showUserIcon;
    private static final boolean mSupportGlobalTheme = FtFeature.isFeatureSupport(FtFeature.FEATURE_GLOBAL_THEME);
    private static final ArrayList<String> NO_ICON_RESOURCE_INTERCEPT_PACKAGE = new ArrayList<>();
    private static final ArrayList<String> NO_ICON_RESOURCE_INTERCEPT_ACTIVITY = new ArrayList<>();

    static {
        NO_ICON_RESOURCE_INTERCEPT_ACTIVITY.add("com.android.settings.FontSizeSettingsForSetupWizardActivity");
        NO_ICON_RESOURCE_INTERCEPT_ACTIVITY.add("com.android.settings.TextReadingForSetupWizardActivity");
        NO_ICON_RESOURCE_INTERCEPT_ACTIVITY.add("com.android.gallery3d.vivo.recommend.GalleryWidgetSettingActivity");
        NO_ICON_RESOURCE_INTERCEPT_ACTIVITY.add("com.vivo.appstore.desktopfolder.DesktopFolderNewGameActivity");
        NO_ICON_RESOURCE_INTERCEPT_ACTIVITY.add("com.vivo.appstore.desktopfolder.DesktopFolderNewAppActivity");
        NO_ICON_RESOURCE_INTERCEPT_ACTIVITY.add("com.vivo.apprecommend.desktopfolder.DesktopFolderNewAppActivity");
        NO_ICON_RESOURCE_INTERCEPT_ACTIVITY.add("com.vivo.apprecommend.desktopfolder.DesktopFolderNewGameActivity");
        NO_ICON_RESOURCE_INTERCEPT_ACTIVITY.add("com.vivo.weather.SelectWeatherActivity");
        NO_ICON_RESOURCE_INTERCEPT_ACTIVITY.add("com.android.settings.biometrics.fingerprint.FingerprintSuggestionActivity");
        NO_ICON_RESOURCE_INTERCEPT_ACTIVITY.add("com.android.settings.SetupRedactionInterstitial");
        sForceSafeLabels = false;
    }

    @SystemApi
    public static void forceSafeLabels() {
        sForceSafeLabels = true;
    }

    public PackageItemInfo() {
        this.mVivoPackageItemInfo = null;
        this.showUserIcon = -10000;
    }

    public PackageItemInfo(PackageItemInfo orig) {
        this.mVivoPackageItemInfo = null;
        this.name = orig.name;
        if (this.name != null) {
            this.name = this.name.trim();
        }
        this.packageName = orig.packageName;
        this.labelRes = orig.labelRes;
        this.nonLocalizedLabel = orig.nonLocalizedLabel;
        if (this.nonLocalizedLabel != null) {
            this.nonLocalizedLabel = this.nonLocalizedLabel.toString().trim();
        }
        this.icon = orig.icon;
        this.banner = orig.banner;
        this.logo = orig.logo;
        this.metaData = orig.metaData;
        this.showUserIcon = orig.showUserIcon;
        this.isArchived = orig.isArchived;
    }

    public CharSequence loadLabel(PackageManager pm) {
        if (sForceSafeLabels && !Objects.equals(this.packageName, ActivityThread.currentPackageName())) {
            return loadSafeLabel(pm, 1000.0f, 5);
        }
        return TextUtils.trimToSize(loadUnsafeLabel(pm), 1000);
    }

    public CharSequence loadUnsafeLabel(PackageManager pm) {
        CharSequence label;
        if (this.nonLocalizedLabel != null) {
            return this.nonLocalizedLabel;
        }
        if (this.labelRes != 0 && (label = pm.getText(this.packageName, this.labelRes, getApplicationInfo())) != null) {
            return label.toString().trim();
        }
        if (this.name != null) {
            return this.name;
        }
        return this.packageName;
    }

    @SystemApi
    @Deprecated
    public CharSequence loadSafeLabel(PackageManager pm) {
        return loadSafeLabel(pm, 1000.0f, 5);
    }

    @SystemApi
    public CharSequence loadSafeLabel(PackageManager pm, float ellipsizeDip, int flags) {
        Objects.requireNonNull(pm);
        return TextUtils.makeSafeForPresentation(loadUnsafeLabel(pm).toString(), 1000, ellipsizeDip, flags);
    }

    public Drawable loadIcon(PackageManager pm) {
        return loadIcon(pm, true);
    }

    public Drawable loadIcon(PackageManager pm, boolean isIconIntercept) {
        return loadIcon(pm, isIconIntercept ? 3 : 0);
    }

    public Drawable loadIcon(PackageManager pm, int mode) {
        boolean loadIconMetaData = true;
        if (this.metaData != null) {
            loadIconMetaData = this.metaData.getBoolean("android.vivo_globaltheme_loadthemeicon", true);
        }
        if (IVigourTierConfig.RESOURCES_DEBUG) {
            VLog.d("PackageItemInfo", "loadIcon packageName = " + this.packageName + ", name = " + this.name + ", mode = " + String.valueOf(mode) + ", loadIconMetaData = " + String.valueOf(loadIconMetaData) + ", supportGlobalTheme = " + String.valueOf(mSupportGlobalTheme));
        }
        if (mode >= 1 && mode <= 3 && mSupportGlobalTheme && loadIconMetaData && !NO_ICON_RESOURCE_INTERCEPT_PACKAGE.contains(this.packageName) && !NO_ICON_RESOURCE_INTERCEPT_ACTIVITY.contains(this.name)) {
            if (this.mVivoPackageItemInfo == null) {
                this.mVivoPackageItemInfo = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl() != null ? VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl().createVivoPackageItemInfo() : null;
            }
            if (this.mVivoPackageItemInfo != null) {
                Trace.traceBegin(8192L, "PackageItemInfo#loadIcon");
                Drawable drawable = this.mVivoPackageItemInfo.loadIcon(pm, this.packageName, this.icon, this.name, mode);
                Trace.traceEnd(8192L);
                if (drawable != null) {
                    return drawable;
                }
            }
        }
        return pm.loadItemIcon(this, getApplicationInfo());
    }

    public Drawable loadUnbadgedIcon(PackageManager pm) {
        return pm.loadUnbadgedItemIcon(this, getApplicationInfo());
    }

    public Drawable loadBanner(PackageManager pm) {
        Drawable dr;
        if (this.banner != 0 && (dr = pm.getDrawable(this.packageName, this.banner, getApplicationInfo())) != null) {
            return dr;
        }
        return loadDefaultBanner(pm);
    }

    public Drawable loadDefaultIcon(PackageManager pm) {
        return pm.getDefaultActivityIcon();
    }

    protected Drawable loadDefaultBanner(PackageManager pm) {
        return null;
    }

    public Drawable loadLogo(PackageManager pm) {
        Drawable d;
        if (this.logo != 0 && (d = pm.getDrawable(this.packageName, this.logo, getApplicationInfo())) != null) {
            return d;
        }
        return loadDefaultLogo(pm);
    }

    protected Drawable loadDefaultLogo(PackageManager pm) {
        return null;
    }

    public XmlResourceParser loadXmlMetaData(PackageManager pm, String name) {
        return loadXmlMetaData(pm, name, 1);
    }

    public XmlResourceParser loadXmlMetaData(PackageManager pm, String name, int initMode) {
        int resid;
        if (this.metaData != null && (resid = this.metaData.getInt(name)) != 0) {
            return pm.getXmlInternal(this.packageName, resid, getApplicationInfo(), initMode);
        }
        return null;
    }

    protected void dumpFront(Printer pw, String prefix) {
        if (this.name != null) {
            pw.println(prefix + "name=" + this.name);
        }
        pw.println(prefix + "packageName=" + this.packageName);
        if (this.labelRes != 0 || this.nonLocalizedLabel != null || this.icon != 0 || this.banner != 0) {
            pw.println(prefix + "labelRes=0x" + Integer.toHexString(this.labelRes) + " nonLocalizedLabel=" + ((Object) this.nonLocalizedLabel) + " icon=0x" + Integer.toHexString(this.icon) + " banner=0x" + Integer.toHexString(this.banner));
        }
    }

    protected void dumpBack(Printer pw, String prefix) {
    }

    public void writeToParcel(Parcel dest, int parcelableFlags) {
        dest.writeString8(this.name);
        dest.writeString8(this.packageName);
        dest.writeInt(this.labelRes);
        TextUtils.writeToParcel(this.nonLocalizedLabel, dest, parcelableFlags);
        dest.writeInt(this.icon);
        dest.writeInt(this.logo);
        dest.writeBundle(this.metaData);
        dest.writeInt(this.banner);
        dest.writeInt(this.showUserIcon);
        dest.writeBoolean(this.isArchived);
    }

    public void dumpDebug(ProtoOutputStream proto, long fieldId, int dumpFlags) {
        long token = proto.start(fieldId);
        if (this.name != null) {
            proto.write(1138166333441L, this.name);
        }
        proto.write(1138166333442L, this.packageName);
        proto.write(1120986464259L, this.labelRes);
        if (this.nonLocalizedLabel != null) {
            proto.write(1138166333444L, this.nonLocalizedLabel.toString());
        }
        proto.write(1120986464261L, this.icon);
        proto.write(1120986464262L, this.banner);
        proto.write(1133871366151L, this.isArchived);
        proto.end(token);
    }

    protected PackageItemInfo(Parcel source) {
        this.mVivoPackageItemInfo = null;
        this.name = source.readString8();
        this.packageName = source.readString8();
        this.labelRes = source.readInt();
        this.nonLocalizedLabel = TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(source);
        this.icon = source.readInt();
        this.logo = source.readInt();
        this.metaData = source.readBundle();
        this.banner = source.readInt();
        this.showUserIcon = source.readInt();
        this.isArchived = source.readBoolean();
    }

    public ApplicationInfo getApplicationInfo() {
        return null;
    }

    public static class DisplayNameComparator implements Comparator<PackageItemInfo> {
        private final PackageManager mPM;
        private final Collator sCollator = Collator.getInstance();

        public DisplayNameComparator(PackageManager pm) {
            this.mPM = pm;
        }

        @Override // java.util.Comparator
        public final int compare(PackageItemInfo aa, PackageItemInfo ab) {
            CharSequence sa = aa.loadLabel(this.mPM);
            if (sa == null) {
                sa = aa.name;
            }
            CharSequence sb = ab.loadLabel(this.mPM);
            if (sb == null) {
                sb = ab.name;
            }
            return this.sCollator.compare(sa.toString(), sb.toString());
        }
    }
}
