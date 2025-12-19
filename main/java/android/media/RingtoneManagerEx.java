package android.media;

import android.content.ContentProvider;
import android.net.Uri;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public class RingtoneManagerEx {
    public static final String DEFAULT_RINGTONE_SETTING = "ringtone_set1";
    public static final String RINGTONE1 = "ringtone1";
    public static final Uri RINGTONE1URI = Settings.System.getUriFor(RINGTONE1);
    private static final String RINGTONE_SEPARATOR = ",";
    private static final String RINGTONE_SLOT = "1";
    public static final int TYPE_RINGTONE1 = 8;

    public static Uri getRingtoneCacheForUser(int userId) {
        return ContentProvider.maybeAddUserId(Settings.System.getUriFor("ringtone_cache1"), userId);
    }

    public static String getDefaultRingtoneFilename(int type) {
        String defaultRingtoneProp = SystemProperties.get("ro.config.ringtone");
        int len = type == 1 ? 0 : 1;
        return (TextUtils.isEmpty(defaultRingtoneProp) || defaultRingtoneProp.split(",").length <= len) ? "" : defaultRingtoneProp.split(",")[len];
    }

    public int getType() {
        return 8;
    }
}
