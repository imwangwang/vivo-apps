package android.nfc.cardemulation;

import android.annotation.SystemApi;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.util.proto.ProtoOutputStream;
import com.android.internal.R;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParserException;

@SystemApi
/* loaded from: classes3.dex */
public final class ApduServiceInfo implements Parcelable {
    private static final String TAG = "ApduServiceInfo";
    private final Map<String, Boolean> mAutoTransact;
    private final Map<Pattern, Boolean> mAutoTransactPatterns;
    private final int mBannerResourceId;
    private boolean mCategoryOtherServiceEnabled;
    private final String mDescription;
    private final HashMap<String, AidGroup> mDynamicAidGroups;
    private String mOffHostName;
    private final boolean mOnHost;
    private final boolean mRequiresDeviceScreenOn;
    private final boolean mRequiresDeviceUnlock;
    private final ResolveInfo mService;
    private final String mSettingsActivityName;
    private boolean mShouldDefaultToObserveMode;
    private final HashMap<String, AidGroup> mStaticAidGroups;
    private final String mStaticOffHostName;
    private final int mUid;
    public static final Parcelable.Creator<ApduServiceInfo> CREATOR = new Parcelable.Creator<ApduServiceInfo>() { // from class: android.nfc.cardemulation.ApduServiceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApduServiceInfo createFromParcel(Parcel source) throws ClassNotFoundException, IOException {
            ResolveInfo info = ResolveInfo.CREATOR.createFromParcel(source);
            String description = source.readString();
            boolean onHost = source.readInt() != 0;
            String offHostName = source.readString();
            String staticOffHostName = source.readString();
            ArrayList<AidGroup> staticAidGroups = new ArrayList<>();
            int numStaticGroups = source.readInt();
            if (numStaticGroups > 0) {
                source.readTypedList(staticAidGroups, AidGroup.CREATOR);
            }
            ArrayList<AidGroup> dynamicAidGroups = new ArrayList<>();
            int numDynamicGroups = source.readInt();
            if (numDynamicGroups > 0) {
                source.readTypedList(dynamicAidGroups, AidGroup.CREATOR);
            }
            boolean requiresUnlock = source.readInt() != 0;
            boolean requiresScreenOn = source.readInt() != 0;
            int bannerResource = source.readInt();
            int uid = source.readInt();
            String settingsActivityName = source.readString();
            boolean isEnabled = source.readInt() != 0;
            int autoTransactSize = source.readInt();
            HashMap<String, Boolean> autoTransact = new HashMap<>(autoTransactSize);
            source.readMap(autoTransact, getClass().getClassLoader(), String.class, Boolean.class);
            source.readInt();
            HashMap<Pattern, Boolean> autoTransactPatterns = new HashMap<>(autoTransactSize);
            source.readMap(autoTransactPatterns, getClass().getClassLoader(), Pattern.class, Boolean.class);
            return new ApduServiceInfo(info, onHost, description, staticAidGroups, dynamicAidGroups, requiresUnlock, requiresScreenOn, bannerResource, uid, settingsActivityName, offHostName, staticOffHostName, isEnabled, autoTransact, autoTransactPatterns);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ApduServiceInfo[] newArray(int size) {
            return new ApduServiceInfo[size];
        }
    };
    private static final Pattern AID_PATTERN = Pattern.compile("[0-9A-Fa-f]{10,32}\\*?\\#?");

    public ApduServiceInfo(ResolveInfo info, boolean onHost, String description, ArrayList<AidGroup> staticAidGroups, ArrayList<AidGroup> dynamicAidGroups, boolean requiresUnlock, int bannerResource, int uid, String settingsActivityName, String offHost, String staticOffHost) {
        this(info, onHost, description, staticAidGroups, dynamicAidGroups, requiresUnlock, bannerResource, uid, settingsActivityName, offHost, staticOffHost, false);
    }

    public ApduServiceInfo(ResolveInfo info, boolean onHost, String description, ArrayList<AidGroup> staticAidGroups, ArrayList<AidGroup> dynamicAidGroups, boolean requiresUnlock, int bannerResource, int uid, String settingsActivityName, String offHost, String staticOffHost, boolean isEnabled) {
        this(info, onHost, description, staticAidGroups, dynamicAidGroups, requiresUnlock, onHost, bannerResource, uid, settingsActivityName, offHost, staticOffHost, isEnabled);
    }

    public ApduServiceInfo(ResolveInfo info, boolean onHost, String description, List<AidGroup> staticAidGroups, List<AidGroup> dynamicAidGroups, boolean requiresUnlock, boolean requiresScreenOn, int bannerResource, int uid, String settingsActivityName, String offHost, String staticOffHost, boolean isEnabled) {
        this(info, onHost, description, staticAidGroups, dynamicAidGroups, requiresUnlock, requiresScreenOn, bannerResource, uid, settingsActivityName, offHost, staticOffHost, isEnabled, new HashMap(), new HashMap());
    }

    public ApduServiceInfo(ResolveInfo info, boolean onHost, String description, List<AidGroup> staticAidGroups, List<AidGroup> dynamicAidGroups, boolean requiresUnlock, boolean requiresScreenOn, int bannerResource, int uid, String settingsActivityName, String offHost, String staticOffHost, boolean isEnabled, Map<String, Boolean> autoTransact, Map<Pattern, Boolean> autoTransactPatterns) {
        this.mService = info;
        this.mDescription = description;
        this.mStaticAidGroups = new HashMap<>();
        this.mDynamicAidGroups = new HashMap<>();
        this.mAutoTransact = autoTransact;
        this.mAutoTransactPatterns = autoTransactPatterns;
        this.mOffHostName = offHost;
        this.mStaticOffHostName = staticOffHost;
        this.mOnHost = onHost;
        this.mRequiresDeviceUnlock = requiresUnlock;
        this.mRequiresDeviceScreenOn = requiresScreenOn;
        for (AidGroup aidGroup : staticAidGroups) {
            this.mStaticAidGroups.put(aidGroup.getCategory(), aidGroup);
        }
        for (AidGroup aidGroup2 : dynamicAidGroups) {
            this.mDynamicAidGroups.put(aidGroup2.getCategory(), aidGroup2);
        }
        this.mBannerResourceId = bannerResource;
        this.mUid = uid;
        this.mSettingsActivityName = settingsActivityName;
        this.mCategoryOtherServiceEnabled = isEnabled;
    }

    public ApduServiceInfo(PackageManager pm, ResolveInfo info, boolean onHost) throws XmlPullParserException, IOException {
        XmlResourceParser parser;
        int i;
        ServiceInfo si = info.serviceInfo;
        XmlResourceParser parser2 = null;
        try {
            try {
                if (onHost) {
                    parser = si.loadXmlMetaData(pm, "android.nfc.cardemulation.host_apdu_service");
                    if (parser == null) {
                        throw new XmlPullParserException("No android.nfc.cardemulation.host_apdu_service meta-data");
                    }
                } else {
                    parser = si.loadXmlMetaData(pm, "android.nfc.cardemulation.off_host_apdu_service");
                    if (parser == null) {
                        throw new XmlPullParserException("No android.nfc.cardemulation.off_host_apdu_service meta-data");
                    }
                }
                int eventType = parser2.getEventType();
                while (true) {
                    i = 1;
                    if (eventType == 2 || eventType == 1) {
                        break;
                    } else {
                        eventType = parser2.next();
                    }
                }
                String tagName = parser2.getName();
                if (onHost && !"host-apdu-service".equals(tagName)) {
                    throw new XmlPullParserException("Meta-data does not start with <host-apdu-service> tag");
                }
                if (!onHost && !"offhost-apdu-service".equals(tagName)) {
                    throw new XmlPullParserException("Meta-data does not start with <offhost-apdu-service> tag");
                }
                Resources res = pm.getResourcesForApplication(si.applicationInfo);
                AttributeSet attrs = Xml.asAttributeSet(parser2);
                if (onHost) {
                    TypedArray sa = res.obtainAttributes(attrs, R.styleable.HostApduService);
                    this.mService = info;
                    this.mDescription = sa.getString(0);
                    this.mRequiresDeviceUnlock = sa.getBoolean(2, false);
                    this.mRequiresDeviceScreenOn = sa.getBoolean(4, true);
                    this.mBannerResourceId = sa.getResourceId(3, -1);
                    this.mSettingsActivityName = sa.getString(1);
                    this.mOffHostName = null;
                    this.mStaticOffHostName = this.mOffHostName;
                    this.mShouldDefaultToObserveMode = sa.getBoolean(5, false);
                    sa.recycle();
                } else {
                    TypedArray sa2 = res.obtainAttributes(attrs, R.styleable.OffHostApduService);
                    this.mService = info;
                    this.mDescription = sa2.getString(0);
                    this.mRequiresDeviceUnlock = sa2.getBoolean(2, false);
                    this.mRequiresDeviceScreenOn = sa2.getBoolean(5, false);
                    this.mBannerResourceId = sa2.getResourceId(3, -1);
                    this.mSettingsActivityName = sa2.getString(1);
                    this.mOffHostName = sa2.getString(4);
                    this.mShouldDefaultToObserveMode = sa2.getBoolean(5, false);
                    if (this.mOffHostName != null) {
                        if (this.mOffHostName.equals("eSE")) {
                            this.mOffHostName = "eSE1";
                        } else if (this.mOffHostName.equals("SIM")) {
                            this.mOffHostName = "SIM1";
                        }
                    }
                    this.mStaticOffHostName = this.mOffHostName;
                    sa2.recycle();
                }
                this.mStaticAidGroups = new HashMap<>();
                this.mDynamicAidGroups = new HashMap<>();
                this.mAutoTransact = new HashMap();
                this.mAutoTransactPatterns = new HashMap();
                this.mOnHost = onHost;
                int depth = parser2.getDepth();
                AidGroup currentGroup = null;
                while (true) {
                    int eventType2 = parser2.next();
                    if ((eventType2 == 3 && parser2.getDepth() <= depth) || eventType2 == i) {
                        break;
                    }
                    String tagName2 = parser2.getName();
                    if (eventType2 != 2 || !"aid-group".equals(tagName2) || currentGroup != null) {
                        if (eventType2 == 3 && "aid-group".equals(tagName2) && currentGroup != null) {
                            if (currentGroup.getAids().size() > 0) {
                                if (!this.mStaticAidGroups.containsKey(currentGroup.getCategory())) {
                                    this.mStaticAidGroups.put(currentGroup.getCategory(), currentGroup);
                                }
                            } else {
                                Log.e(TAG, "Not adding <aid-group> with empty or invalid AIDs");
                            }
                            currentGroup = null;
                            i = 1;
                        } else {
                            if (eventType2 == 2 && "aid-filter".equals(tagName2) && currentGroup != null) {
                                TypedArray a = res.obtainAttributes(attrs, R.styleable.AidFilter);
                                String aid = a.getString(0).toUpperCase();
                                if (!isValidAid(aid) || currentGroup.getAids().contains(aid)) {
                                    Log.e(TAG, "Ignoring invalid or duplicate aid: " + aid);
                                } else {
                                    currentGroup.getAids().add(aid);
                                }
                                a.recycle();
                            } else if (eventType2 == 2 && "aid-prefix-filter".equals(tagName2) && currentGroup != null) {
                                TypedArray a2 = res.obtainAttributes(attrs, R.styleable.AidFilter);
                                String aid2 = a2.getString(0).toUpperCase().concat("*");
                                if (!isValidAid(aid2) || currentGroup.getAids().contains(aid2)) {
                                    Log.e(TAG, "Ignoring invalid or duplicate aid: " + aid2);
                                } else {
                                    currentGroup.getAids().add(aid2);
                                }
                                a2.recycle();
                            } else if (eventType2 == 2 && tagName2.equals("aid-suffix-filter") && currentGroup != null) {
                                TypedArray a3 = res.obtainAttributes(attrs, R.styleable.AidFilter);
                                String aid3 = a3.getString(0).toUpperCase().concat("#");
                                if (!isValidAid(aid3) || currentGroup.getAids().contains(aid3)) {
                                    Log.e(TAG, "Ignoring invalid or duplicate aid: " + aid3);
                                } else {
                                    currentGroup.getAids().add(aid3);
                                }
                                a3.recycle();
                            } else if (eventType2 == 2 && "polling-loop-filter".equals(tagName2) && currentGroup == null) {
                                TypedArray a4 = res.obtainAttributes(attrs, R.styleable.PollingLoopFilter);
                                String plf = a4.getString(0).toUpperCase(Locale.ROOT);
                                boolean autoTransact = a4.getBoolean(1, false);
                                if (!this.mOnHost && !autoTransact) {
                                    Log.e(TAG, "Ignoring polling-loop-filter " + plf + " for offhost service that isn't autoTransact");
                                } else {
                                    this.mAutoTransact.put(plf, Boolean.valueOf(autoTransact));
                                }
                                a4.recycle();
                            } else if (eventType2 == 2 && "polling-loop-pattern-filter".equals(tagName2) && currentGroup == null) {
                                TypedArray a5 = res.obtainAttributes(attrs, R.styleable.PollingLoopPatternFilter);
                                String plf2 = a5.getString(0).toUpperCase(Locale.ROOT);
                                boolean autoTransact2 = a5.getBoolean(1, false);
                                if (!this.mOnHost && !autoTransact2) {
                                    Log.e(TAG, "Ignoring polling-loop-filter " + plf2 + " for offhost service that isn't autoTransact");
                                } else {
                                    this.mAutoTransactPatterns.put(Pattern.compile(plf2), Boolean.valueOf(autoTransact2));
                                }
                                a5.recycle();
                            }
                            i = 1;
                        }
                    } else {
                        TypedArray groupAttrs = res.obtainAttributes(attrs, R.styleable.AidGroup);
                        String groupCategory = groupAttrs.getString(i);
                        String groupDescription = groupAttrs.getString(0);
                        groupCategory = "payment".equals(groupCategory) ? groupCategory : "other";
                        AidGroup currentGroup2 = this.mStaticAidGroups.get(groupCategory);
                        if (currentGroup2 != null) {
                            if ("other".equals(groupCategory)) {
                                currentGroup = currentGroup2;
                            } else {
                                Log.e(TAG, "Not allowing multiple aid-groups in the " + groupCategory + " category");
                                currentGroup = null;
                            }
                        } else {
                            AidGroup currentGroup3 = new AidGroup(groupCategory, groupDescription);
                            currentGroup = currentGroup3;
                        }
                        groupAttrs.recycle();
                        i = 1;
                    }
                }
                this.mUid = si.applicationInfo.uid;
                this.mCategoryOtherServiceEnabled = true;
            } catch (PackageManager.NameNotFoundException e) {
                throw new XmlPullParserException("Unable to create context for: " + si.packageName);
            }
        } finally {
            if (parser2 != null) {
                parser2.close();
            }
        }
    }

    public ComponentName getComponent() {
        return new ComponentName(this.mService.serviceInfo.packageName, this.mService.serviceInfo.name);
    }

    public String getOffHostSecureElement() {
        return this.mOffHostName;
    }

    public List<String> getAids() {
        ArrayList<String> aids = new ArrayList<>();
        for (AidGroup group : getAidGroups()) {
            aids.addAll(group.getAids());
        }
        return aids;
    }

    public List<String> getPollingLoopFilters() {
        return new ArrayList(this.mAutoTransact.keySet());
    }

    public boolean getShouldAutoTransact(final String plf) {
        if (this.mAutoTransact.getOrDefault(plf.toUpperCase(Locale.ROOT), false).booleanValue()) {
            return true;
        }
        List<Pattern> patternMatches = this.mAutoTransactPatterns.keySet().stream().filter(new Predicate() { // from class: android.nfc.cardemulation.ApduServiceInfo$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Pattern) obj).matcher(plf).matches();
            }
        }).toList();
        if (patternMatches == null || patternMatches.size() == 0) {
            return false;
        }
        for (Pattern patternMatch : patternMatches) {
            if (this.mAutoTransactPatterns.get(patternMatch).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public List<Pattern> getPollingLoopPatternFilters() {
        return new ArrayList(this.mAutoTransactPatterns.keySet());
    }

    public List<String> getPrefixAids() {
        ArrayList<String> prefixAids = new ArrayList<>();
        for (AidGroup group : getAidGroups()) {
            for (String aid : group.getAids()) {
                if (aid.endsWith("*")) {
                    prefixAids.add(aid);
                }
            }
        }
        return prefixAids;
    }

    public List<String> getSubsetAids() {
        ArrayList<String> subsetAids = new ArrayList<>();
        for (AidGroup group : getAidGroups()) {
            for (String aid : group.getAids()) {
                if (aid.endsWith("#")) {
                    subsetAids.add(aid);
                }
            }
        }
        return subsetAids;
    }

    public AidGroup getDynamicAidGroupForCategory(String category) {
        return this.mDynamicAidGroups.get(category);
    }

    public boolean removeDynamicAidGroupForCategory(String category) {
        return this.mDynamicAidGroups.remove(category) != null;
    }

    public List<AidGroup> getAidGroups() {
        ArrayList<AidGroup> groups = new ArrayList<>();
        Iterator<Map.Entry<String, AidGroup>> it = this.mDynamicAidGroups.entrySet().iterator();
        while (it.hasNext()) {
            groups.add(it.next().getValue());
        }
        for (Map.Entry<String, AidGroup> entry : this.mStaticAidGroups.entrySet()) {
            if (!this.mDynamicAidGroups.containsKey(entry.getKey())) {
                groups.add(entry.getValue());
            }
        }
        return groups;
    }

    public String getCategoryForAid(String aid) {
        List<AidGroup> groups = getAidGroups();
        for (AidGroup group : groups) {
            if (group.getAids().contains(aid.toUpperCase())) {
                return group.getCategory();
            }
        }
        return null;
    }

    public boolean hasCategory(String category) {
        return this.mStaticAidGroups.containsKey(category) || this.mDynamicAidGroups.containsKey(category);
    }

    public boolean isOnHost() {
        return this.mOnHost;
    }

    public boolean requiresUnlock() {
        return this.mRequiresDeviceUnlock;
    }

    public boolean requiresScreenOn() {
        return this.mRequiresDeviceScreenOn;
    }

    public boolean shouldDefaultToObserveMode() {
        return this.mShouldDefaultToObserveMode;
    }

    public void setShouldDefaultToObserveMode(boolean shouldDefaultToObserveMode) {
        this.mShouldDefaultToObserveMode = shouldDefaultToObserveMode;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public int getUid() {
        return this.mUid;
    }

    public void setDynamicAidGroup(AidGroup aidGroup) {
        this.mDynamicAidGroups.put(aidGroup.getCategory(), aidGroup);
    }

    public void addPollingLoopFilter(String pollingLoopFilter, boolean autoTransact) {
        if (!this.mOnHost && !autoTransact) {
            return;
        }
        this.mAutoTransact.put(pollingLoopFilter, Boolean.valueOf(autoTransact));
    }

    public void removePollingLoopFilter(String pollingLoopFilter) {
        this.mAutoTransact.remove(pollingLoopFilter.toUpperCase(Locale.ROOT));
    }

    public void addPollingLoopPatternFilter(String pollingLoopPatternFilter, boolean autoTransact) {
        if (!this.mOnHost && !autoTransact) {
            return;
        }
        this.mAutoTransactPatterns.put(Pattern.compile(pollingLoopPatternFilter), Boolean.valueOf(autoTransact));
    }

    public void removePollingLoopPatternFilter(String pollingLoopPatternFilter) {
        this.mAutoTransactPatterns.remove(Pattern.compile(pollingLoopPatternFilter.toUpperCase(Locale.ROOT)));
    }

    public void setOffHostSecureElement(String offHost) {
        this.mOffHostName = offHost;
    }

    public void resetOffHostSecureElement() {
        this.mOffHostName = this.mStaticOffHostName;
    }

    public CharSequence loadLabel(PackageManager pm) {
        return this.mService.loadLabel(pm);
    }

    public CharSequence loadAppLabel(PackageManager pm) {
        try {
            return pm.getApplicationLabel(pm.getApplicationInfo(this.mService.resolvePackageName, 128));
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }

    public Drawable loadIcon(PackageManager pm) {
        return this.mService.loadIcon(pm);
    }

    public Drawable loadBanner(PackageManager pm) {
        try {
            Resources res = pm.getResourcesForApplication(this.mService.serviceInfo.packageName);
            Drawable banner = res.getDrawable(this.mBannerResourceId);
            return banner;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "Could not load banner.");
            return null;
        } catch (Resources.NotFoundException e2) {
            Log.e(TAG, "Could not load banner.");
            return null;
        }
    }

    public String getSettingsActivityName() {
        return this.mSettingsActivityName;
    }

    public String toString() {
        StringBuilder out = new StringBuilder("ApduService: ");
        out.append(getComponent());
        out.append(", UID: " + this.mUid);
        out.append(", description: " + this.mDescription);
        out.append(", Static AID Groups: ");
        for (AidGroup aidGroup : this.mStaticAidGroups.values()) {
            out.append(aidGroup.toString());
        }
        out.append(", Dynamic AID Groups: ");
        for (AidGroup aidGroup2 : this.mDynamicAidGroups.values()) {
            out.append(aidGroup2.toString());
        }
        return out.toString();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ApduServiceInfo)) {
            return false;
        }
        ApduServiceInfo thatService = (ApduServiceInfo) o;
        return thatService.getComponent().equals(getComponent()) && thatService.getUid() == getUid();
    }

    public int hashCode() {
        return getComponent().hashCode();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        this.mService.writeToParcel(parcel, i);
        parcel.writeString(this.mDescription);
        parcel.writeInt(this.mOnHost ? 1 : 0);
        parcel.writeString(this.mOffHostName);
        parcel.writeString(this.mStaticOffHostName);
        parcel.writeInt(this.mStaticAidGroups.size());
        if (this.mStaticAidGroups.size() > 0) {
            parcel.writeTypedList(new ArrayList(this.mStaticAidGroups.values()));
        }
        parcel.writeInt(this.mDynamicAidGroups.size());
        if (this.mDynamicAidGroups.size() > 0) {
            parcel.writeTypedList(new ArrayList(this.mDynamicAidGroups.values()));
        }
        parcel.writeInt(this.mRequiresDeviceUnlock ? 1 : 0);
        parcel.writeInt(this.mRequiresDeviceScreenOn ? 1 : 0);
        parcel.writeInt(this.mBannerResourceId);
        parcel.writeInt(this.mUid);
        parcel.writeString(this.mSettingsActivityName);
        parcel.writeInt(this.mCategoryOtherServiceEnabled ? 1 : 0);
        parcel.writeInt(this.mAutoTransact.size());
        parcel.writeMap(this.mAutoTransact);
        parcel.writeInt(this.mAutoTransactPatterns.size());
        parcel.writeMap(this.mAutoTransactPatterns);
    }

    public void dump(ParcelFileDescriptor fd, PrintWriter pw, String[] args) {
        pw.println("    " + getComponent() + " (Description: " + getDescription() + ") (UID: " + getUid() + NavigationBarInflaterView.KEY_CODE_END);
        if (this.mOnHost) {
            pw.println("    On Host Service");
        } else {
            pw.println("    Off-host Service");
            pw.println("        Current off-host SE:" + this.mOffHostName + " static off-host SE:" + this.mStaticOffHostName);
        }
        pw.println("    Static AID groups:");
        for (AidGroup group : this.mStaticAidGroups.values()) {
            pw.println("        Category: " + group.getCategory() + "(enabled: " + this.mCategoryOtherServiceEnabled + NavigationBarInflaterView.KEY_CODE_END);
            for (String aid : group.getAids()) {
                pw.println("            AID: " + aid);
            }
        }
        pw.println("    Dynamic AID groups:");
        for (AidGroup group2 : this.mDynamicAidGroups.values()) {
            pw.println("        Category: " + group2.getCategory() + "(enabled: " + this.mCategoryOtherServiceEnabled + NavigationBarInflaterView.KEY_CODE_END);
            for (String aid2 : group2.getAids()) {
                pw.println("            AID: " + aid2);
            }
        }
        pw.println("    Settings Activity: " + this.mSettingsActivityName);
        pw.println("    Requires Device Unlock: " + this.mRequiresDeviceUnlock);
        pw.println("    Requires Device ScreenOn: " + this.mRequiresDeviceScreenOn);
        pw.println("    Should Default to Observe Mode: " + this.mShouldDefaultToObserveMode);
        pw.println("    Auto-Transact Mapping: " + this.mAutoTransact);
        pw.println("    Auto-Transact Patterns: " + this.mAutoTransactPatterns);
    }

    public void setCategoryOtherServiceEnabled(boolean enabled) {
        this.mCategoryOtherServiceEnabled = enabled;
    }

    public boolean isCategoryOtherServiceEnabled() {
        return this.mCategoryOtherServiceEnabled;
    }

    public void dumpDebug(ProtoOutputStream proto) {
        getComponent().dumpDebug(proto, 1146756268033L);
        proto.write(1138166333442L, getDescription());
        proto.write(1133871366147L, this.mOnHost);
        if (!this.mOnHost) {
            proto.write(1138166333444L, this.mOffHostName);
            proto.write(1138166333445L, this.mStaticOffHostName);
        }
        for (AidGroup group : this.mStaticAidGroups.values()) {
            long token = proto.start(2246267895814L);
            group.dump(proto);
            proto.end(token);
        }
        for (AidGroup group2 : this.mDynamicAidGroups.values()) {
            long token2 = proto.start(2246267895814L);
            group2.dump(proto);
            proto.end(token2);
        }
        proto.write(1138166333448L, this.mSettingsActivityName);
        proto.write(1133871366153L, this.mShouldDefaultToObserveMode);
        long token3 = proto.start(2246267895818L);
        for (Map.Entry<String, Boolean> entry : this.mAutoTransact.entrySet()) {
            proto.write(1138166333441L, entry.getKey());
            proto.write(1133871366146L, entry.getValue().booleanValue());
        }
        proto.end(token3);
        long token4 = proto.start(2246267895819L);
        for (Map.Entry<Pattern, Boolean> entry2 : this.mAutoTransactPatterns.entrySet()) {
            proto.write(1138166333441L, entry2.getKey().pattern());
            proto.write(1133871366146L, entry2.getValue().booleanValue());
        }
        proto.end(token4);
    }

    private static boolean isValidAid(String aid) {
        if (aid == null) {
            return false;
        }
        if ((aid.endsWith("*") || aid.endsWith("#")) && aid.length() % 2 == 0) {
            Log.e(TAG, "AID " + aid + " is not a valid AID.");
            return false;
        }
        if (!aid.endsWith("*") && !aid.endsWith("#") && aid.length() % 2 != 0) {
            Log.e(TAG, "AID " + aid + " is not a valid AID.");
            return false;
        }
        if (!AID_PATTERN.matcher(aid).matches()) {
            Log.e(TAG, "AID " + aid + " is not a valid AID.");
            return false;
        }
        return true;
    }
}
