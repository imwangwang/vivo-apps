package vivo.app.systemdefence;

import java.util.List;

/* loaded from: classes5.dex */
public abstract class AbsSystemDefenceManager {
    public static final int FLAG_UNSET = -1;
    public static final int FLAG_WECHAT_ENTER_KEY = 1;
    public static final String SETTINGS_SYSTEM_NAME = "sys_def_flags";
    public static final int defaultFlags = -1;

    public abstract List<String> getUseArt2AppList();

    public abstract boolean isUseArt2(String str);
}
