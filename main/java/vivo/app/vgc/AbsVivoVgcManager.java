package vivo.app.vgc;

import android.content.ContentValues;
import android.os.Bundle;
import java.util.List;

/* loaded from: classes5.dex */
public abstract class AbsVivoVgcManager {
    public static final int LEVEL_100 = 100;
    public static final int LEVEL_90 = 90;

    public abstract boolean getBool(String str, boolean z);

    public abstract ContentValues getContentValues(String str, ContentValues contentValues);

    public abstract int getDPlevel();

    public abstract String getFile(String str, String str2);

    public abstract String getFileBySlotId(String str, int i, String str2);

    public abstract String getFileBySubId(String str, int i, String str2);

    public abstract List<String> getFileList(String str, List<String> list);

    public abstract List<String> getFileListBySlotId(String str, int i, List<String> list);

    public abstract List<String> getFileListBySubId(String str, int i, List<String> list);

    public abstract int getInt(String str, int i);

    public abstract Bundle getParam(String str, Bundle bundle);

    public abstract String getRemotePostCustVersion();

    public abstract int getSimCardFlag();

    public abstract String getString(String str, String str2);

    public abstract List<String> getStringList(String str, List<String> list);

    public abstract VgcParcelable getValueAidl(String str, VgcParcelable vgcParcelable);

    public abstract VgcParcelable getValueBySlotIdAidl(String str, int i, VgcParcelable vgcParcelable);

    public abstract VgcParcelable getValueBySubIdAidl(String str, int i, VgcParcelable vgcParcelable);

    public abstract String getVgcVersion();

    public abstract boolean hasParam(String str, Bundle bundle);

    @Deprecated
    public abstract boolean isModuleNeedChange(String str);

    public abstract boolean isVgcActivated();

    @Deprecated
    public abstract void moduleChangeComplete(String str);

    public abstract int setOnBootPhaseListener(IVgcBootPhaseListener iVgcBootPhaseListener);

    public abstract void setParam(String str, Bundle bundle);

    public <T> T getValue(String str, T t) {
        return (T) getValueAidl(str, new VgcParcelable(t)).getValue();
    }

    public <T> T getValueBySubId(String str, int i, T t) {
        return (T) getValueBySubIdAidl(str, i, new VgcParcelable(t)).getValue();
    }

    public <T> T getValueBySlotId(String str, int i, T t) {
        return (T) getValueBySlotIdAidl(str, i, new VgcParcelable(t)).getValue();
    }
}
