package com.android.internal.pm.pkg.component;

import android.aconfig.nano.Aconfig;
import android.content.res.Flags;
import android.content.res.XmlResourceParser;
import android.media.MediaMetrics;
import android.os.Process;
import android.util.ArrayMap;
import android.util.Slog;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class AconfigFlags {
    private static final String LOG_TAG = "AconfigFlags";
    private static final List<String> sTextProtoFilesOnDevice = List.of("/system/etc/aconfig_flags.pb", "/system_ext/etc/aconfig_flags.pb", "/product/etc/aconfig_flags.pb", "/vendor/etc/aconfig_flags.pb");
    private final ArrayMap<String, Boolean> mFlagValues = new ArrayMap<>();

    public AconfigFlags() throws Throwable {
        if (!Flags.manifestFlagging()) {
            Slog.v(LOG_TAG, "Feature disabled, skipped all loading");
            return;
        }
        for (String fileName : sTextProtoFilesOnDevice) {
            try {
                FileInputStream inputStream = new FileInputStream(fileName);
                try {
                    loadAconfigDefaultValues(inputStream.readAllBytes());
                    inputStream.close();
                } catch (Throwable th) {
                    try {
                        inputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                Slog.e(LOG_TAG, "Failed to read Aconfig values from " + fileName, e);
            }
        }
        if (Process.myUid() == 1000) {
            loadServerOverrides();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a5 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void loadServerOverrides() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.pm.pkg.component.AconfigFlags.loadServerOverrides():void");
    }

    private static String parseFlagPackageAndName(String fullName, String separator) {
        int index = fullName.indexOf(separator);
        if (index < 0) {
            return null;
        }
        return fullName.substring(index + 1);
    }

    private void loadAconfigDefaultValues(byte[] fileContents) throws IOException {
        Aconfig.parsed_flags parsedFlags = Aconfig.parsed_flags.parseFrom(fileContents);
        for (Aconfig.parsed_flag flag : parsedFlags.parsedFlag) {
            String flagPackageAndName = flag.package_ + MediaMetrics.SEPARATOR + flag.name;
            boolean z = true;
            if (flag.state != 1) {
                z = false;
            }
            boolean flagValue = z;
            Slog.v(LOG_TAG, "Read Aconfig default flag value " + flagPackageAndName + " = " + flagValue);
            this.mFlagValues.put(flagPackageAndName, Boolean.valueOf(flagValue));
        }
    }

    public Boolean getFlagValue(String flagPackageAndName) {
        Boolean value = this.mFlagValues.get(flagPackageAndName);
        Slog.d(LOG_TAG, "Aconfig flag value for " + flagPackageAndName + " = " + value);
        return value;
    }

    public boolean skipCurrentElement(XmlResourceParser parser) {
        String featureFlag;
        if (!Flags.manifestFlagging() || (featureFlag = parser.getAttributeValue("http://schemas.android.com/apk/res/android", "featureFlag")) == null) {
            return false;
        }
        String featureFlag2 = featureFlag.strip();
        boolean negated = false;
        if (featureFlag2.startsWith("!")) {
            negated = true;
            featureFlag2 = featureFlag2.substring(1).strip();
        }
        Boolean flagValue = getFlagValue(featureFlag2);
        if (flagValue == null) {
            Slog.w(LOG_TAG, "Skipping element " + parser.getName() + " due to unknown feature flag " + featureFlag2);
            return true;
        }
        if (flagValue.booleanValue() != negated) {
            return false;
        }
        Slog.v(LOG_TAG, "Skipping element " + parser.getName() + " behind feature flag " + featureFlag2 + " = " + flagValue);
        return true;
    }

    public void addFlagValuesForTesting(Map<String, Boolean> flagValues) {
        this.mFlagValues.putAll(flagValues);
    }
}
