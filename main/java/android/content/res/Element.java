package android.content.res;

import android.util.Pools;
import android.util.Slog;
import java.util.function.Supplier;

/* loaded from: classes.dex */
public class Element {
    private static final String BAD_COMPONENT_NAME_CHARS = ";,[](){}:?%^*|/\\";
    private static final int DEFAULT_MAX_STRING_ATTR_LENGTH = 32768;
    private static final int MAX_ATTR_LEN_MIMETYPE = 255;
    private static final int MAX_ATTR_LEN_NAME = 1024;
    private static final int MAX_ATTR_LEN_PACKAGE = 256;
    private static final int MAX_ATTR_LEN_PATH = 4000;
    private static final int MAX_ATTR_LEN_PERMISSION_GROUP = 256;
    private static final int MAX_ATTR_LEN_URL_COMPONENT = 256;
    private static final int MAX_ATTR_LEN_VALUE = 32768;
    private static final int MAX_POOL_SIZE = 128;
    private static final int MAX_TOTAL_META_DATA_SIZE = 262144;
    private static final String TAG = "PackageParsing";
    protected static final String TAG_ACTION = "action";
    protected static final String TAG_ACTIVITY = "activity";
    protected static final String TAG_ACTIVITY_ALIAS = "activity-alias";
    protected static final String TAG_ADOPT_PERMISSIONS = "adopt-permissions";
    protected static final String TAG_APPLICATION = "application";
    protected static final String TAG_ATTRIBUTION = "attribution";
    protected static final String TAG_ATTR_BACKUP_AGENT = "backupAgent";
    protected static final String TAG_ATTR_CATEGORY = "category";
    protected static final String TAG_ATTR_FRAGMENT = "fragment";
    protected static final String TAG_ATTR_FRAGMENT_ADVANCED_PATTERN = "fragmentAdvancedPattern";
    protected static final String TAG_ATTR_FRAGMENT_PATTERN = "fragmentPattern";
    protected static final String TAG_ATTR_FRAGMENT_PREFIX = "fragmentPrefix";
    protected static final String TAG_ATTR_FRAGMENT_SUFFIX = "fragmentSuffix";
    protected static final String TAG_ATTR_HOST = "host";
    protected static final String TAG_ATTR_MANAGE_SPACE_ACTIVITY = "manageSpaceActivity";
    protected static final String TAG_ATTR_MIMEGROUP = "mimeGroup";
    protected static final String TAG_ATTR_MIMETYPE = "mimeType";
    protected static final String TAG_ATTR_NAME = "name";
    protected static final String TAG_ATTR_PACKAGE = "package";
    protected static final String TAG_ATTR_PARENT_ACTIVITY_NAME = "parentActivityName";
    protected static final String TAG_ATTR_PATH = "path";
    protected static final String TAG_ATTR_PATH_ADVANCED_PATTERN = "pathAdvancedPattern";
    protected static final String TAG_ATTR_PATH_PATTERN = "pathPattern";
    protected static final String TAG_ATTR_PATH_PREFIX = "pathPrefix";
    protected static final String TAG_ATTR_PATH_SUFFIX = "pathSuffix";
    protected static final String TAG_ATTR_PERMISSION = "permission";
    protected static final String TAG_ATTR_PERMISSION_GROUP = "permissionGroup";
    protected static final String TAG_ATTR_PORT = "port";
    protected static final String TAG_ATTR_PROCESS = "process";
    protected static final String TAG_ATTR_QUERY = "query";
    protected static final String TAG_ATTR_QUERY_ADVANCED_PATTERN = "queryAdvancedPattern";
    protected static final String TAG_ATTR_QUERY_PATTERN = "queryPattern";
    protected static final String TAG_ATTR_QUERY_PREFIX = "queryPrefix";
    protected static final String TAG_ATTR_QUERY_SUFFIX = "querySuffix";
    protected static final String TAG_ATTR_READ_PERMISSION = "readPermission";
    protected static final String TAG_ATTR_REQUIRED_ACCOUNT_TYPE = "requiredAccountType";
    protected static final String TAG_ATTR_REQUIRED_SYSTEM_PROPERTY_NAME = "requiredSystemPropertyName";
    protected static final String TAG_ATTR_REQUIRED_SYSTEM_PROPERTY_VALUE = "requiredSystemPropertyValue";
    protected static final String TAG_ATTR_RESTRICTED_ACCOUNT_TYPE = "restrictedAccountType";
    protected static final String TAG_ATTR_SCHEME = "scheme";
    protected static final String TAG_ATTR_SHARED_USER_ID = "sharedUserId";
    protected static final String TAG_ATTR_TARGET_ACTIVITY = "targetActivity";
    protected static final String TAG_ATTR_TARGET_NAME = "targetName";
    protected static final String TAG_ATTR_TARGET_PACKAGE = "targetPackage";
    protected static final String TAG_ATTR_TARGET_PROCESSES = "targetProcesses";
    protected static final String TAG_ATTR_TASK_AFFINITY = "taskAffinity";
    protected static final String TAG_ATTR_VALUE = "value";
    protected static final String TAG_ATTR_VERSION_NAME = "versionName";
    protected static final String TAG_ATTR_WRITE_PERMISSION = "writePermission";
    protected static final String TAG_ATTR_ZYGOTE_PRELOAD_NAME = "zygotePreloadName";
    protected static final String TAG_CATEGORY = "category";
    protected static final String TAG_COMPATIBLE_SCREENS = "compatible-screens";
    protected static final String TAG_DATA = "data";
    protected static final String TAG_EAT_COMMENT = "eat-comment";
    protected static final String TAG_FEATURE_GROUP = "feature-group";
    protected static final String TAG_GRANT_URI_PERMISSION = "grant-uri-permission";
    protected static final String TAG_INSTRUMENTATION = "instrumentation";
    protected static final String TAG_INTENT = "intent";
    protected static final String TAG_INTENT_FILTER = "intent-filter";
    protected static final String TAG_KEY_SETS = "key-sets";
    protected static final String TAG_LAYOUT = "layout";
    protected static final String TAG_MANIFEST = "manifest";
    protected static final String TAG_META_DATA = "meta-data";
    protected static final String TAG_ORIGINAL_PACKAGE = "original-package";
    protected static final String TAG_OVERLAY = "overlay";
    protected static final String TAG_PACKAGE = "package";
    protected static final String TAG_PACKAGE_VERIFIER = "package-verifier";
    protected static final String TAG_PATH_PERMISSION = "path-permission";
    protected static final String TAG_PERMISSION = "permission";
    protected static final String TAG_PERMISSION_GROUP = "permission-group";
    protected static final String TAG_PERMISSION_TREE = "permission-tree";
    protected static final String TAG_PROFILEABLE = "profileable";
    protected static final String TAG_PROPERTY = "property";
    protected static final String TAG_PROTECTED_BROADCAST = "protected-broadcast";
    protected static final String TAG_PROVIDER = "provider";
    protected static final String TAG_QUERIES = "queries";
    protected static final String TAG_RECEIVER = "receiver";
    protected static final String TAG_RESTRICT_UPDATE = "restrict-update";
    protected static final String TAG_SCREEN = "screen";
    protected static final String TAG_SERVICE = "service";
    protected static final String TAG_SUPPORTS_GL_TEXTURE = "supports-gl-texture";
    protected static final String TAG_SUPPORTS_INPUT = "supports-input";
    protected static final String TAG_SUPPORTS_SCREENS = "supports-screens";
    protected static final String TAG_SUPPORT_SCREENS = "supports-screens";
    protected static final String TAG_URI_RELATIVE_FILTER_GROUP = "uri-relative-filter-group";
    protected static final String TAG_USES_CONFIGURATION = "uses-configuration";
    protected static final String TAG_USES_FEATURE = "uses-feature";
    protected static final String TAG_USES_GL_TEXTURE = "uses-gl-texture";
    protected static final String TAG_USES_LIBRARY = "uses-library";
    protected static final String TAG_USES_NATIVE_LIBRARY = "uses-native-library";
    protected static final String TAG_USES_PERMISSION = "uses-permission";
    protected static final String TAG_USES_PERMISSION_SDK_23 = "uses-permission-sdk-23";
    protected static final String TAG_USES_PERMISSION_SDK_M = "uses-permission-sdk-m";
    protected static final String TAG_USES_SDK = "uses-sdk";
    protected static final String TAG_USES_SPLIT = "uses-split";
    private static final ThreadLocal<Pools.SimplePool<Element>> sPool = ThreadLocal.withInitial(new Supplier() { // from class: android.content.res.Element$$ExternalSyntheticLambda0
        @Override // java.util.function.Supplier
        public final Object get() {
            return Element.lambda$static$0();
        }
    });
    String mTag;
    private final TagCounter[] mTagCounters = new TagCounter[35];
    private long mChildTagMask = 0;
    private int mTotalComponentMetadataSize = 0;

    static /* synthetic */ Pools.SimplePool lambda$static$0() {
        return new Pools.SimplePool(128);
    }

    static Element obtain(String tag) {
        Element element = sPool.get().acquire();
        if (element == null) {
            element = new Element();
        }
        element.init(tag);
        return element;
    }

    void recycle() {
        this.mTag = null;
        sPool.get().release(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int getCounterIdx(java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.res.Element.getCounterIdx(java.lang.String):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean shouldValidate(java.lang.String r3) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.res.Element.shouldValidate(java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void init(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.res.Element.init(java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:137:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int getAttrStrMaxLen(java.lang.String r3) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.res.Element.getAttrStrMaxLen(java.lang.String):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int getResStrMaxLen(int r3) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.res.Element.getResStrMaxLen(int):int");
    }

    private static int getActionResStrMaxLen(int index) {
        switch (index) {
            case 0:
                return 1024;
            default:
                return 32768;
        }
    }

    private static int getActivityResStrMaxLen(int index) {
        switch (index) {
            case 3:
            case 4:
            case 7:
            case 8:
            case 27:
                return 1024;
            default:
                return 32768;
        }
    }

    private static int getActivityAliasResStrMaxLen(int index) {
        switch (index) {
            case 2:
            case 3:
            case 7:
                return 1024;
            default:
                return 32768;
        }
    }

    private static int getApplicationResStrMaxLen(int index) {
        switch (index) {
            case 3:
            case 4:
            case 6:
            case 11:
            case 12:
            case 16:
            case 28:
            case 29:
            case 52:
                return 1024;
            default:
                return 32768;
        }
    }

    private static int getCategoryResStrMaxLen(int index) {
        switch (index) {
            case 0:
                return 1024;
            default:
                return 32768;
        }
    }

    private static int getDataResStrMaxLen(int index) {
        switch (index) {
            case 0:
                return 255;
            case 1:
            case 2:
            case 3:
                return 256;
            case 4:
            case 5:
            case 6:
            case 7:
            case 12:
            case 14:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
                return 4000;
            case 8:
            case 9:
            case 10:
            case 13:
            case 15:
            default:
                return 32768;
            case 11:
                return 1024;
        }
    }

    private static int getGrantUriPermissionResStrMaxLen(int index) {
        switch (index) {
            case 0:
            case 1:
            case 2:
                return 4000;
            default:
                return 32768;
        }
    }

    private static int getInstrumentationResStrMaxLen(int index) {
        switch (index) {
            case 2:
            case 9:
                return 1024;
            case 3:
                return 256;
            default:
                return 32768;
        }
    }

    private static int getManifestResStrMaxLen(int index) {
        switch (index) {
            case 0:
                return 256;
            case 1:
            default:
                return 32768;
            case 2:
                return 1024;
        }
    }

    private static int getMetaDataResStrMaxLen(int index) {
        switch (index) {
        }
        return 32768;
    }

    private static int getOverlayResStrMaxLen(int index) {
        switch (index) {
            case 1:
                return 256;
            case 2:
            case 3:
            case 5:
                return 1024;
            case 4:
            default:
                return 32768;
            case 6:
                return 91;
        }
    }

    private static int getPathPermissionResStrMaxLen(int index) {
        switch (index) {
            case 0:
            case 1:
            case 2:
                return 1024;
            case 3:
            case 4:
            case 5:
                return 4000;
            default:
                return 32768;
        }
    }

    private static int getPermissionResStrMaxLen(int index) {
        switch (index) {
            case 2:
                return 1024;
            case 3:
            default:
                return 32768;
            case 4:
                return 256;
        }
    }

    private static int getPermissionGroupResStrMaxLen(int index) {
        switch (index) {
            case 2:
                return 1024;
            default:
                return 32768;
        }
    }

    private static int getPermissionTreeResStrMaxLen(int index) {
        switch (index) {
            case 2:
                return 1024;
            default:
                return 32768;
        }
    }

    private static int getPropertyResStrMaxLen(int index) {
        switch (index) {
        }
        return 32768;
    }

    private static int getProviderResStrMaxLen(int index) {
        switch (index) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
                return 1024;
            case 6:
            case 7:
            default:
                return 32768;
        }
    }

    private static int getReceiverResStrMaxLen(int index) {
        switch (index) {
            case 2:
            case 3:
            case 6:
                return 1024;
            case 4:
            case 5:
            default:
                return 32768;
        }
    }

    private static int getServiceResStrMaxLen(int index) {
        switch (index) {
            case 2:
            case 3:
            case 6:
                return 1024;
            case 4:
            case 5:
            default:
                return 32768;
        }
    }

    private static int getUsesFeatureResStrMaxLen(int index) {
        switch (index) {
            case 0:
                return 1024;
            default:
                return 32768;
        }
    }

    private static int getUsesLibraryResStrMaxLen(int index) {
        switch (index) {
            case 0:
                return 1024;
            default:
                return 32768;
        }
    }

    private static int getUsesNativeLibraryResStrMaxLen(int index) {
        switch (index) {
            case 0:
                return 1024;
            default:
                return 32768;
        }
    }

    private static int getUsesPermissionResStrMaxLen(int index) {
        switch (index) {
            case 0:
                return 1024;
            default:
                return 32768;
        }
    }

    private void initializeCounter(String tag, int max) {
        int idx = getCounterIdx(tag);
        if (this.mTagCounters[idx] == null) {
            this.mTagCounters[idx] = new TagCounter();
        }
        this.mTagCounters[idx].reset(max);
        this.mChildTagMask |= 1 << idx;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean isComponentNameAttr(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = r6.mTag
            int r1 = r0.hashCode()
            r2 = 2
            r3 = 1
            r4 = 0
            r5 = -1
            switch(r1) {
                case -1655966961: goto L4e;
                case -987494927: goto L43;
                case -808719889: goto L38;
                case 544550766: goto L2d;
                case 790287890: goto L23;
                case 1554253136: goto L19;
                case 1984153269: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L58
        Le:
            java.lang.String r1 = "service"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = 6
            goto L59
        L19:
            java.lang.String r1 = "application"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = r2
            goto L59
        L23:
            java.lang.String r1 = "activity-alias"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = r3
            goto L59
        L2d:
            java.lang.String r1 = "instrumentation"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = 3
            goto L59
        L38:
            java.lang.String r1 = "receiver"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = 5
            goto L59
        L43:
            java.lang.String r1 = "provider"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = 4
            goto L59
        L4e:
            java.lang.String r1 = "activity"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = r4
            goto L59
        L58:
            r0 = r5
        L59:
            java.lang.String r1 = "name"
            switch(r0) {
                case 0: goto Lb5;
                case 1: goto L9e;
                case 2: goto L74;
                case 3: goto L60;
                case 4: goto L60;
                case 5: goto L60;
                case 6: goto L60;
                default: goto L5f;
            }
        L5f:
            return r4
        L60:
            int r0 = r7.hashCode()
            switch(r0) {
                case 3373707: goto L68;
                default: goto L67;
            }
        L67:
            goto L6f
        L68:
            boolean r0 = r7.equals(r1)
            if (r0 == 0) goto L67
            r5 = r4
        L6f:
            switch(r5) {
                case 0: goto L73;
                default: goto L72;
            }
        L72:
            return r4
        L73:
            return r3
        L74:
            int r0 = r7.hashCode()
            switch(r0) {
                case 3373707: goto L90;
                case 1091642979: goto L86;
                case 2130173948: goto L7c;
                default: goto L7b;
            }
        L7b:
            goto L98
        L7c:
            java.lang.String r0 = "zygotePreloadName"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L7b
            goto L99
        L86:
            java.lang.String r0 = "backupAgent"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L7b
            r2 = r4
            goto L99
        L90:
            boolean r0 = r7.equals(r1)
            if (r0 == 0) goto L7b
            r2 = r3
            goto L99
        L98:
            r2 = r5
        L99:
            switch(r2) {
                case 0: goto L9d;
                case 1: goto L9d;
                case 2: goto L9d;
                default: goto L9c;
            }
        L9c:
            return r4
        L9d:
            return r3
        L9e:
            int r0 = r7.hashCode()
            switch(r0) {
                case 1046915008: goto La6;
                default: goto La5;
            }
        La5:
            goto Lb0
        La6:
            java.lang.String r0 = "targetActivity"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto La5
            r5 = r4
        Lb0:
            switch(r5) {
                case 0: goto Lb4;
                default: goto Lb3;
            }
        Lb3:
            return r4
        Lb4:
            return r3
        Lb5:
            int r0 = r7.hashCode()
            switch(r0) {
                case 3373707: goto Lc8;
                case 37711876: goto Lbd;
                default: goto Lbc;
            }
        Lbc:
            goto Lcf
        Lbd:
            java.lang.String r0 = "parentActivityName"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto Lbc
            r5 = r3
            goto Lcf
        Lc8:
            boolean r0 = r7.equals(r1)
            if (r0 == 0) goto Lbc
            r5 = r4
        Lcf:
            switch(r5) {
                case 0: goto Ld3;
                case 1: goto Ld3;
                default: goto Ld2;
            }
        Ld2:
            return r4
        Ld3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.res.Element.isComponentNameAttr(java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean isComponentNameAttr(int r7) {
        /*
            r6 = this;
            java.lang.String r0 = r6.mTag
            int r1 = r0.hashCode()
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            switch(r1) {
                case -1655966961: goto L4e;
                case -987494927: goto L43;
                case -808719889: goto L38;
                case 544550766: goto L2d;
                case 790287890: goto L23;
                case 1554253136: goto L19;
                case 1984153269: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L58
        Le:
            java.lang.String r1 = "service"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = 6
            goto L59
        L19:
            java.lang.String r1 = "application"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = r3
            goto L59
        L23:
            java.lang.String r1 = "activity-alias"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = r4
            goto L59
        L2d:
            java.lang.String r1 = "instrumentation"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = r2
            goto L59
        L38:
            java.lang.String r1 = "receiver"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = 5
            goto L59
        L43:
            java.lang.String r1 = "provider"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = 4
            goto L59
        L4e:
            java.lang.String r1 = "activity"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Ld
            r0 = r5
            goto L59
        L58:
            r0 = -1
        L59:
            switch(r0) {
                case 0: goto L84;
                case 1: goto L7e;
                case 2: goto L71;
                case 3: goto L6c;
                case 4: goto L67;
                case 5: goto L62;
                case 6: goto L5d;
                default: goto L5c;
            }
        L5c:
            return r5
        L5d:
            if (r7 != r3) goto L60
            goto L61
        L60:
            r4 = r5
        L61:
            return r4
        L62:
            if (r7 != r3) goto L65
            goto L66
        L65:
            r4 = r5
        L66:
            return r4
        L67:
            if (r7 != r3) goto L6a
            goto L6b
        L6a:
            r4 = r5
        L6b:
            return r4
        L6c:
            if (r7 != r3) goto L6f
            goto L70
        L6f:
            r4 = r5
        L70:
            return r4
        L71:
            r0 = 16
            if (r7 == r0) goto L7d
            if (r7 == r2) goto L7d
            r0 = 52
            if (r7 != r0) goto L7c
            goto L7d
        L7c:
            r4 = r5
        L7d:
            return r4
        L7e:
            r0 = 7
            if (r7 != r0) goto L82
            goto L83
        L82:
            r4 = r5
        L83:
            return r4
        L84:
            if (r7 == r2) goto L8c
            r0 = 27
            if (r7 != r0) goto L8b
            goto L8c
        L8b:
            r4 = r5
        L8c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: android.content.res.Element.isComponentNameAttr(int):boolean");
    }

    boolean hasChild(String tag) {
        return (this.mChildTagMask & ((long) (1 << getCounterIdx(tag)))) != 0;
    }

    void validateComponentName(CharSequence name) {
        for (int i = 0; i < name.length(); i++) {
            if (BAD_COMPONENT_NAME_CHARS.indexOf(name.charAt(i)) >= 0) {
                Slog.e("PackageParsing", ((Object) name) + " is not a valid Java class name");
                throw new SecurityException(((Object) name) + " is not a valid Java class name");
            }
        }
    }

    void validateStrAttr(String attrName, String attrValue) {
        if (attrValue != null && attrValue.length() > getAttrStrMaxLen(attrName)) {
            throw new SecurityException("String length limit exceeded for attribute " + attrName + " in " + this.mTag);
        }
        if (isComponentNameAttr(attrName)) {
            validateComponentName(attrValue);
        }
    }

    void validateResStrAttr(int index, CharSequence stringValue) {
        if (stringValue != null && stringValue.length() > getResStrMaxLen(index)) {
            throw new SecurityException("String length limit exceeded for attribute in " + this.mTag);
        }
        if (isComponentNameAttr(index)) {
            validateComponentName(stringValue);
        }
    }

    void validateComponentMetadata(String value) {
        this.mTotalComponentMetadataSize += value.length();
        if (this.mTotalComponentMetadataSize > 262144) {
            throw new SecurityException("Max total meta data size limit exceeded for " + this.mTag);
        }
    }

    void seen(Element element) {
        TagCounter counter = this.mTagCounters[getCounterIdx(element.mTag)];
        if (counter != null) {
            counter.increment();
            if (!counter.isValid()) {
                throw new SecurityException("The number of child " + element.mTag + " elements exceeded the max allowed in " + this.mTag);
            }
        }
    }
}
