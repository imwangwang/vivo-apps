package android.media.tv.interactive;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Xml;
import com.android.internal.R;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
public final class TvInteractiveAppServiceInfo implements Parcelable {
    public static final Parcelable.Creator<TvInteractiveAppServiceInfo> CREATOR = new Parcelable.Creator<TvInteractiveAppServiceInfo>() { // from class: android.media.tv.interactive.TvInteractiveAppServiceInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TvInteractiveAppServiceInfo createFromParcel(Parcel in) {
            return new TvInteractiveAppServiceInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TvInteractiveAppServiceInfo[] newArray(int size) {
            return new TvInteractiveAppServiceInfo[size];
        }
    };
    private static final boolean DEBUG = false;
    public static final int INTERACTIVE_APP_TYPE_ATSC = 2;
    public static final int INTERACTIVE_APP_TYPE_GINGA = 4;
    public static final int INTERACTIVE_APP_TYPE_HBBTV = 1;
    public static final int INTERACTIVE_APP_TYPE_OTHER = Integer.MIN_VALUE;
    public static final int INTERACTIVE_APP_TYPE_TARGETED_AD = 8;
    private static final String TAG = "TvInteractiveAppServiceInfo";
    private static final String XML_START_TAG_NAME = "tv-interactive-app";
    private final List<String> mExtraTypes;
    private final String mId;
    private final ResolveInfo mService;
    private int mTypes;

    @Retention(RetentionPolicy.SOURCE)
    public @interface InteractiveAppType {
    }

    public TvInteractiveAppServiceInfo(Context context, ComponentName component) {
        this.mExtraTypes = new ArrayList();
        if (context == null) {
            throw new IllegalArgumentException("context cannot be null.");
        }
        Intent intent = new Intent(TvInteractiveAppService.SERVICE_INTERFACE).setComponent(component);
        ResolveInfo resolveInfo = context.getPackageManager().resolveService(intent, 132);
        if (resolveInfo == null) {
            throw new IllegalArgumentException("Invalid component. Can't find the service.");
        }
        ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
        String id = generateInteractiveAppServiceId(componentName);
        List<String> types = new ArrayList<>();
        parseServiceMetadata(resolveInfo, context, types);
        this.mService = resolveInfo;
        this.mId = id;
        toTypesFlag(types);
    }

    private TvInteractiveAppServiceInfo(ResolveInfo service, String id, int types, List<String> extraTypes) {
        this.mExtraTypes = new ArrayList();
        this.mService = service;
        this.mId = id;
        this.mTypes = types;
        this.mExtraTypes.addAll(extraTypes);
    }

    private TvInteractiveAppServiceInfo(Parcel in) {
        this.mExtraTypes = new ArrayList();
        this.mService = ResolveInfo.CREATOR.createFromParcel(in);
        this.mId = in.readString();
        this.mTypes = in.readInt();
        in.readStringList(this.mExtraTypes);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        this.mService.writeToParcel(dest, flags);
        dest.writeString(this.mId);
        dest.writeInt(this.mTypes);
        dest.writeStringList(this.mExtraTypes);
    }

    public String getId() {
        return this.mId;
    }

    public ComponentName getComponent() {
        return new ComponentName(this.mService.serviceInfo.packageName, this.mService.serviceInfo.name);
    }

    public ServiceInfo getServiceInfo() {
        return this.mService.serviceInfo;
    }

    public int getSupportedTypes() {
        return this.mTypes;
    }

    public List<String> getCustomSupportedTypes() {
        return this.mExtraTypes;
    }

    private static String generateInteractiveAppServiceId(ComponentName name) {
        return name.flattenToShortString();
    }

    private static void parseServiceMetadata(ResolveInfo resolveInfo, Context context, List<String> types) {
        int type;
        ServiceInfo si = resolveInfo.serviceInfo;
        PackageManager pm = context.getPackageManager();
        try {
            try {
                XmlResourceParser parser = si.loadXmlMetaData(pm, TvInteractiveAppService.SERVICE_META_DATA);
                try {
                    if (parser == null) {
                        throw new IllegalStateException("No android.media.tv.interactive.app meta-data found for " + si.name);
                    }
                    Resources res = pm.getResourcesForApplication(si.applicationInfo);
                    AttributeSet attrs = Xml.asAttributeSet(parser);
                    do {
                        type = parser.next();
                        if (type == 1) {
                            break;
                        }
                    } while (type != 2);
                    String nodeName = parser.getName();
                    if (!XML_START_TAG_NAME.equals(nodeName)) {
                        throw new IllegalStateException("Meta-data does not start with tv-interactive-app tag for " + si.name);
                    }
                    TypedArray sa = res.obtainAttributes(attrs, R.styleable.TvInteractiveAppService);
                    CharSequence[] textArr = sa.getTextArray(0);
                    for (CharSequence cs : textArr) {
                        types.add(cs.toString().toLowerCase());
                    }
                    sa.recycle();
                    if (parser != null) {
                        parser.close();
                    }
                } catch (Throwable th) {
                    if (parser != null) {
                        try {
                            parser.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException | XmlPullParserException e) {
                throw new IllegalStateException("Failed reading meta-data for " + si.packageName, e);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalStateException("No resources found for " + si.packageName, e2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void toTypesFlag(java.util.List<java.lang.String> r7) {
        /*
            r6 = this;
            r0 = 0
            r6.mTypes = r0
            java.util.List<java.lang.String> r1 = r6.mExtraTypes
            r1.clear()
            java.util.Iterator r1 = r7.iterator()
        Lc:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L79
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            int r3 = r2.hashCode()
            r4 = 2
            r5 = 1
            switch(r3) {
                case -2079519534: goto L42;
                case 3004867: goto L38;
                case 98359718: goto L2d;
                case 99063594: goto L22;
                default: goto L21;
            }
        L21:
            goto L4d
        L22:
            java.lang.String r3 = "hbbtv"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L21
            r3 = r0
            goto L4e
        L2d:
            java.lang.String r3 = "ginga"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L21
            r3 = r4
            goto L4e
        L38:
            java.lang.String r3 = "atsc"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L21
            r3 = r5
            goto L4e
        L42:
            java.lang.String r3 = "targeted_ad"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L21
            r3 = 3
            goto L4e
        L4d:
            r3 = -1
        L4e:
            switch(r3) {
                case 0: goto L66;
                case 1: goto L60;
                case 2: goto L59;
                case 3: goto L52;
                default: goto L51;
            }
        L51:
            goto L6c
        L52:
            int r3 = r6.mTypes
            r3 = r3 | 8
            r6.mTypes = r3
            goto L6c
        L59:
            int r3 = r6.mTypes
            r3 = r3 | 4
            r6.mTypes = r3
            goto L78
        L60:
            int r3 = r6.mTypes
            r3 = r3 | r4
            r6.mTypes = r3
            goto L78
        L66:
            int r3 = r6.mTypes
            r3 = r3 | r5
            r6.mTypes = r3
            goto L78
        L6c:
            int r3 = r6.mTypes
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r4
            r6.mTypes = r3
            java.util.List<java.lang.String> r3 = r6.mExtraTypes
            r3.add(r2)
        L78:
            goto Lc
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.media.tv.interactive.TvInteractiveAppServiceInfo.toTypesFlag(java.util.List):void");
    }
}
