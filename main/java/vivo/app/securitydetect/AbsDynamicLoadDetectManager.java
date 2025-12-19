package vivo.app.securitydetect;

import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public abstract class AbsDynamicLoadDetectManager {
    public abstract void registerDynamicLoadCallback(IDynamicLoadListener iDynamicLoadListener);

    public abstract void reportCommondExec(Map<String, Object> map);

    public abstract void reportDexLoaded(String str);

    public abstract void reportDexLoaded(ByteBuffer[] byteBufferArr);

    public abstract void reportElfLoaded(String str);

    public abstract boolean shutdown();

    public abstract boolean startDetect();

    public abstract void updateDetectAppList(List<String> list);
}
