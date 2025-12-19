package com.android.internal.content.om;

import android.content.pm.PackagePartitions;
import android.os.Build;
import android.os.FileUtils;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import com.android.internal.content.om.OverlayScanner;
import com.android.internal.util.Preconditions;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes4.dex */
public final class OverlayConfigParser {
    private static final String CONFIG_DEFAULT_FILENAME = "config/config.xml";
    private static final String CONFIG_DIRECTORY = "config";
    static final boolean DEFAULT_ENABLED_STATE = false;
    static final boolean DEFAULT_MUTABILITY = true;
    private static final int MAXIMUM_MERGE_DEPTH = 5;

    @FunctionalInterface
    public interface SysPropWrapper {
        String get(String str);
    }

    public static class ParsedConfigFile {
        public final int line;
        public final String path;
        public final String xml;

        ParsedConfigFile(String path, int line, String xml) {
            this.path = path;
            this.line = line;
            this.xml = xml;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(getClass().getSimpleName());
            sb.append("{path=");
            sb.append(this.path);
            sb.append(", line=");
            sb.append(this.line);
            if (this.xml != null) {
                sb.append(", xml=");
                sb.append(this.xml);
            }
            sb.append("}");
            return sb.toString();
        }
    }

    public static class ParsedConfiguration {
        public final boolean enabled;
        public final boolean mutable;
        public final String packageName;
        public final ParsedConfigFile parsedConfigFile;
        public final OverlayScanner.ParsedOverlayInfo parsedInfo;
        public final String policy;

        ParsedConfiguration(String packageName, boolean enabled, boolean mutable, String policy, OverlayScanner.ParsedOverlayInfo parsedInfo, ParsedConfigFile parsedConfigFile) {
            this.packageName = packageName;
            this.enabled = enabled;
            this.mutable = mutable;
            this.policy = policy;
            this.parsedInfo = parsedInfo;
            this.parsedConfigFile = parsedConfigFile;
        }

        public String toString() {
            return getClass().getSimpleName() + String.format("{packageName=%s, enabled=%s, mutable=%s, policy=%s, parsedInfo=%s, parsedConfigFile=%s}", this.packageName, Boolean.valueOf(this.enabled), Boolean.valueOf(this.mutable), this.policy, this.parsedInfo, this.parsedConfigFile);
        }
    }

    public static class OverlayPartition extends PackagePartitions.SystemPartition {
        static final String POLICY_ODM = "odm";
        static final String POLICY_OEM = "oem";
        static final String POLICY_PRODUCT = "product";
        static final String POLICY_PUBLIC = "public";
        static final String POLICY_SYSTEM = "system";
        static final String POLICY_VENDOR = "vendor";
        static final String POLICY_VGC = "vgc";
        public final String policy;

        public OverlayPartition(PackagePartitions.SystemPartition partition) {
            super(partition);
            this.policy = policyForPartition(partition);
        }

        OverlayPartition(File folder, PackagePartitions.SystemPartition original) {
            super(folder, original);
            this.policy = policyForPartition(original);
        }

        private static String policyForPartition(PackagePartitions.SystemPartition partition) {
            switch (partition.type) {
                case 0:
                case 5:
                case 7:
                    return "system";
                case 1:
                    return "vendor";
                case 2:
                    return "odm";
                case 3:
                    return "oem";
                case 4:
                    return "product";
                case 6:
                    return "vgc";
                default:
                    throw new IllegalStateException("Unable to determine policy for " + partition.getFolder());
            }
        }
    }

    private static class ParsingContext {
        private final ArraySet<String> mConfiguredOverlays;
        private boolean mFoundMutableOverlay;
        private int mMergeDepth;
        private final ArrayList<ParsedConfiguration> mOrderedConfigurations;
        private final OverlayPartition mPartition;

        /* synthetic */ ParsingContext(OverlayPartition overlayPartition, ParsingContextIA parsingContextIA) {
            this(overlayPartition);
        }

        private ParsingContext(OverlayPartition partition) {
            this.mOrderedConfigurations = new ArrayList<>();
            this.mConfiguredOverlays = new ArraySet<>();
            this.mPartition = partition;
        }
    }

    static ArrayList<ParsedConfiguration> getConfigurations(OverlayPartition partition, OverlayScanner scanner, Map<String, OverlayScanner.ParsedOverlayInfo> packageManagerOverlayInfos, List<String> activeApexes) {
        if (scanner != null) {
            if (partition.getOverlayFolder() != null) {
                scanner.scanDir(partition.getOverlayFolder());
            }
            for (String apex : activeApexes) {
                scanner.scanDir(new File("/apex/" + apex + "/overlay/"));
            }
        }
        if (partition.getOverlayFolder() == null) {
            return null;
        }
        File configFile = new File(partition.getOverlayFolder(), CONFIG_DEFAULT_FILENAME);
        if (!configFile.exists()) {
            return null;
        }
        ParsingContext parsingContext = new ParsingContext(partition);
        readConfigFile(configFile, scanner, packageManagerOverlayInfos, parsingContext);
        return parsingContext.mOrderedConfigurations;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void readConfigFile(java.io.File r7, com.android.internal.content.om.OverlayScanner r8, java.util.Map<java.lang.String, com.android.internal.content.om.OverlayScanner.ParsedOverlayInfo> r9, com.android.internal.content.om.OverlayConfigParser.ParsingContext r10) {
        /*
            java.lang.String r0 = "OverlayConfig"
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.io.FileNotFoundException -> L71
            r1.<init>(r7)     // Catch: java.io.FileNotFoundException -> L71
            org.xmlpull.v1.XmlPullParser r2 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            r2.setInput(r1)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            java.lang.String r3 = "config"
            com.android.internal.util.XmlUtils.beginDocument(r2, r3)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            int r3 = r2.getDepth()     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
        L18:
            boolean r4 = com.android.internal.util.XmlUtils.nextElementWithin(r2, r3)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            if (r4 == 0) goto L5e
            java.lang.String r4 = r2.getName()     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            int r5 = r4.hashCode()     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            switch(r5) {
                case -1091287984: goto L34;
                case 103785528: goto L2a;
                default: goto L29;
            }     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
        L29:
            goto L3f
        L2a:
            java.lang.String r5 = "merge"
            boolean r5 = r4.equals(r5)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            if (r5 == 0) goto L29
            r5 = 0
            goto L40
        L34:
            java.lang.String r5 = "overlay"
            boolean r5 = r4.equals(r5)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            if (r5 == 0) goto L29
            r5 = 1
            goto L40
        L3f:
            r5 = -1
        L40:
            switch(r5) {
                case 0: goto L48;
                case 1: goto L44;
                default: goto L43;
            }     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
        L43:
            goto L4c
        L44:
            parseOverlay(r7, r2, r8, r9, r10)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            goto L5d
        L48:
            parseMerge(r7, r2, r8, r9, r10)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            goto L5d
        L4c:
            java.lang.String r5 = "Tag %s is unknown in %s at %s"
            java.lang.String r6 = r2.getPositionDescription()     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            java.lang.Object[] r6 = new java.lang.Object[]{r4, r7, r6}     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            java.lang.String r5 = java.lang.String.format(r5, r6)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
            android.util.Log.w(r0, r5)     // Catch: java.lang.Throwable -> L5f java.lang.Throwable -> L61
        L5d:
            goto L18
        L5e:
            goto L68
        L5f:
            r0 = move-exception
            goto L6d
        L61:
            r2 = move-exception
            java.lang.String r3 = "Got exception parsing overlay configuration."
            android.util.Log.w(r0, r3, r2)     // Catch: java.lang.Throwable -> L5f
        L68:
            libcore.io.IoUtils.closeQuietly(r1)
            return
        L6d:
            libcore.io.IoUtils.closeQuietly(r1)
            throw r0
        L71:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Couldn't find or open overlay configuration file "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.String r2 = r2.toString()
            android.util.Log.w(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.content.om.OverlayConfigParser.readConfigFile(java.io.File, com.android.internal.content.om.OverlayScanner, java.util.Map, com.android.internal.content.om.OverlayConfigParser$ParsingContext):void");
    }

    public static String expandProperty(String configPath, SysPropWrapper sysPropWrapper) {
        if (configPath == null) {
            return null;
        }
        int propStartPos = configPath.indexOf("${");
        if (propStartPos == -1) {
            return configPath;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(configPath.substring(0, propStartPos));
        int propEndPos = configPath.indexOf("}", propStartPos);
        if (propEndPos != -1) {
            if (configPath.indexOf("${", propStartPos + 2) != -1) {
                throw new IllegalStateException("Only a single property supported in path: " + configPath);
            }
            String propertyName = configPath.substring(propStartPos + 2, propEndPos);
            if (!propertyName.startsWith("ro.")) {
                throw new IllegalStateException("Only read only properties can be used when merging RRO config files: " + propertyName);
            }
            String propertyValue = sysPropWrapper.get(propertyName);
            if (TextUtils.isEmpty(propertyValue)) {
                throw new IllegalStateException("Property is empty or doesn't exist: " + propertyName);
            }
            Log.d("OverlayConfig", String.format("Using property in overlay config path: \"%s\"", propertyName));
            sb.append(propertyValue);
            int propEndPos2 = propEndPos + 1;
            if (propEndPos2 < configPath.length()) {
                sb.append(configPath.substring(propEndPos2));
            }
            return sb.toString();
        }
        throw new IllegalStateException("Malformed property, unmatched braces, in: " + configPath);
    }

    private static void parseMerge(File configFile, XmlPullParser parser, OverlayScanner scanner, Map<String, OverlayScanner.ParsedOverlayInfo> packageManagerOverlayInfos, ParsingContext parsingContext) throws IOException {
        try {
            SysPropWrapper sysPropWrapper = new SysPropWrapper() { // from class: com.android.internal.content.om.OverlayConfigParser$$ExternalSyntheticLambda0
                @Override // com.android.internal.content.om.OverlayConfigParser.SysPropWrapper
                public final String get(String str) {
                    return SystemProperties.get(str, "");
                }
            };
            String path = expandProperty(parser.getAttributeValue(null, "path"), sysPropWrapper);
            if (path == null) {
                throw new IllegalStateException(String.format("<merge> without path in %s at %s", configFile, parser.getPositionDescription()));
            }
            if (path.startsWith("/")) {
                throw new IllegalStateException(String.format("Path %s must be relative to the directory containing overlay configurations  files in %s at %s ", path, configFile, parser.getPositionDescription()));
            }
            int i = parsingContext.mMergeDepth;
            parsingContext.mMergeDepth = i + 1;
            if (i == 5) {
                throw new IllegalStateException(String.format("Maximum <merge> depth exceeded in %s at %s", configFile, parser.getPositionDescription()));
            }
            try {
                File configDirectory = new File(parsingContext.mPartition.getOverlayFolder(), CONFIG_DIRECTORY).getCanonicalFile();
                File includedConfigFile = new File(configDirectory, path).getCanonicalFile();
                if (!includedConfigFile.exists()) {
                    throw new IllegalStateException(String.format("Merged configuration file %s does not exist in %s at %s", path, configFile, parser.getPositionDescription()));
                }
                if (!FileUtils.contains(configDirectory, includedConfigFile)) {
                    throw new IllegalStateException(String.format("Merged file %s outside of configuration directory in %s at %s", includedConfigFile.getAbsolutePath(), includedConfigFile, parser.getPositionDescription()));
                }
                readConfigFile(includedConfigFile, scanner, packageManagerOverlayInfos, parsingContext);
                parsingContext.mMergeDepth--;
            } catch (IOException e) {
                throw new IllegalStateException(String.format("Couldn't find or open merged configuration file %s in %s at %s", path, configFile, parser.getPositionDescription()), e);
            }
        } catch (IllegalStateException e2) {
            throw new IllegalStateException(String.format("<merge> path expand error in %s at %s", configFile, parser.getPositionDescription()), e2);
        }
    }

    private static void parseOverlay(File configFile, XmlPullParser parser, OverlayScanner scanner, Map<String, OverlayScanner.ParsedOverlayInfo> packageManagerOverlayInfos, ParsingContext parsingContext) {
        OverlayScanner.ParsedOverlayInfo info;
        boolean isEnabled;
        boolean isMutable;
        Preconditions.checkArgument((scanner == null) != (packageManagerOverlayInfos == null), "scanner and packageManagerOverlayInfos cannot be both null or both non-null");
        String packageName = parser.getAttributeValue(null, "package");
        if (packageName == null) {
            throw new IllegalStateException(String.format("\"<overlay> without package in %s at %s", configFile, parser.getPositionDescription()));
        }
        if (scanner != null) {
            OverlayScanner.ParsedOverlayInfo info2 = scanner.getParsedInfo(packageName);
            if (info2 == null && scanner.isExcludedOverlayPackage(packageName, parsingContext.mPartition)) {
                Log.d("OverlayConfig", "overlay " + packageName + " in partition " + parsingContext.mPartition.getOverlayFolder() + " is ignored.");
                return;
            } else {
                if (info2 == null || !parsingContext.mPartition.containsOverlay(info2.path)) {
                    throw new IllegalStateException(String.format("overlay %s not present in partition %s in %s at %s", packageName, parsingContext.mPartition.getOverlayFolder(), configFile, parser.getPositionDescription()));
                }
                info = info2;
            }
        } else if (packageManagerOverlayInfos.get(packageName) != null) {
            info = null;
        } else {
            Log.d("OverlayConfig", "overlay " + packageName + " in partition " + parsingContext.mPartition.getOverlayFolder() + " is ignored.");
            return;
        }
        if (parsingContext.mConfiguredOverlays.contains(packageName)) {
            throw new IllegalStateException(String.format("overlay %s configured multiple times in a single partition in %s at %s", packageName, configFile, parser.getPositionDescription()));
        }
        String enabled = parser.getAttributeValue(null, "enabled");
        if (enabled == null) {
            isEnabled = false;
        } else {
            boolean isEnabled2 = !"false".equals(enabled);
            isEnabled = isEnabled2;
        }
        String mutable = parser.getAttributeValue(null, "mutable");
        if (mutable == null) {
            isMutable = true;
        } else {
            boolean isMutable2 = !"false".equals(mutable);
            if (!isMutable2 && parsingContext.mFoundMutableOverlay) {
                throw new IllegalStateException(String.format("immutable overlays must precede mutable overlays: found in %s at %s", configFile, parser.getPositionDescription()));
            }
            isMutable = isMutable2;
        }
        if (isMutable) {
            parsingContext.mFoundMutableOverlay = true;
        } else if (!isEnabled) {
            Log.w("OverlayConfig", "found default-disabled immutable overlay " + packageName);
        }
        ParsedConfigFile parsedConfigFile = new ParsedConfigFile(configFile.getPath().intern(), parser.getLineNumber(), (Build.IS_ENG || Build.IS_USERDEBUG) ? currentParserContextToString(parser) : null);
        ParsedConfiguration config = new ParsedConfiguration(packageName, isEnabled, isMutable, parsingContext.mPartition.policy, info, parsedConfigFile);
        parsingContext.mConfiguredOverlays.add(packageName);
        parsingContext.mOrderedConfigurations.add(config);
    }

    private static String currentParserContextToString(XmlPullParser parser) {
        StringBuilder sb = new StringBuilder("<");
        sb.append(parser.getName());
        sb.append(" ");
        for (int i = 0; i < parser.getAttributeCount(); i++) {
            sb.append(parser.getAttributeName(i));
            sb.append("=\"");
            sb.append(parser.getAttributeValue(i));
            sb.append("\" ");
        }
        sb.append("/>");
        return sb.toString();
    }
}
