package com.vivo.adapter;

import android.util.Log;
import com.vivo.adapter.aee.AbsExceptionLogAdapter;
import com.vivo.adapter.app.AbsAnrAppManagerAdapter;
import com.vivo.adapter.boost.AbsBoostFwkAdapter;
import com.vivo.adapter.cpuinfo.AbsCpuInfo;
import com.vivo.adapter.hello.AbsHello;
import com.vivo.adapter.internal.os.AbsZygoteConfigAdapter;

/* loaded from: classes5.dex */
public abstract class FrameworkAdapterFactory {
    private static final String TAG = "FrameworkAdapterFactory";
    private static FrameworkAdapterFactory factoryImpl;

    public abstract AbsAnrAppManagerAdapter getAbsAnrAppManagerAdapter();

    public abstract AbsBoostFwkAdapter getBoostFwkAdapter();

    public abstract AbsCpuInfo getCpuInfoImpl();

    public abstract AbsExceptionLogAdapter getExceptionLogAdapter();

    public abstract AbsHello getHello();

    public abstract AbsZygoteConfigAdapter getZygoteConfigAdapter();

    public static FrameworkAdapterFactory getFrameworkAdapterFactory() {
        synchronized (FrameworkAdapterFactory.class) {
            if (factoryImpl != null) {
                return factoryImpl;
            }
            try {
                factoryImpl = (FrameworkAdapterFactory) Class.forName("com.vivo.adapter.FrameworkAdapterFactoryImpl").newInstance();
                return factoryImpl;
            } catch (Exception e) {
                Log.d(TAG, "getFrameworkAdapterFactory get error!!!");
                factoryImpl = null;
                return null;
            }
        }
    }
}
