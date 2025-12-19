package android.util;

import android.content.Context;
import android.content.res.Resources;
import com.vivo.adapter.FrameworkAdapterFactory;
import com.vivo.adapter.cpuinfo.AbsCpuInfo;
import com.vivo.common.utils.VLog;

/* loaded from: classes4.dex */
public class FtCpuInfo {
    private static final int DEFAULT_INVALID_VALUE_INT = 0;
    private static final long DEFAULT_INVALID_VALUE_LONG = 0;
    private static final String TAG = "FtCpuInfo";
    private static AbsCpuInfo mCpuinfoImpl;
    private static int mCpuNumber = 0;
    private static long mMaxCpuRate = 0;
    private static String mDisplayMaxCpuRate = null;

    private static synchronized void createConcreteCpuinfoImpl() {
        FrameworkAdapterFactory faf;
        if (mCpuinfoImpl == null && (faf = FrameworkAdapterFactory.getFrameworkAdapterFactory()) != null) {
            mCpuinfoImpl = faf.getCpuInfoImpl();
        }
    }

    public static String getCpuModel(Context context) throws Resources.NotFoundException {
        createConcreteCpuinfoImpl();
        if (mCpuinfoImpl != null) {
            if (FtFeature.isFeatureSupport("vivo.software.overcpuname")) {
                String overName = context.getResources().getString(51249310);
                VLog.e(TAG, " overcpunameFeature is true!overName is " + overName);
                if (!"default".equals(overName)) {
                    return overName;
                }
                return mCpuinfoImpl.getCpuModel(context);
            }
            VLog.e(TAG, " overcpunameFeature is false!");
            return mCpuinfoImpl.getCpuModel(context);
        }
        return null;
    }

    public static long getMaxCpuRate() {
        if (0 == mMaxCpuRate) {
            createConcreteCpuinfoImpl();
            if (mCpuinfoImpl != null) {
                mMaxCpuRate = mCpuinfoImpl.getMaxCpuRate();
            }
        }
        return mMaxCpuRate;
    }

    public static int getCPUCoreNumber() {
        if (mCpuNumber == 0) {
            createConcreteCpuinfoImpl();
            if (mCpuinfoImpl != null) {
                mCpuNumber = mCpuinfoImpl.getCPUCoreNumber();
            }
        }
        return mCpuNumber;
    }

    public static String getDisplayMaxCpuRate() {
        if (mDisplayMaxCpuRate == null) {
            createConcreteCpuinfoImpl();
            if (mCpuinfoImpl != null) {
                mDisplayMaxCpuRate = mCpuinfoImpl.getDisplayMaxCpuRate();
            }
        }
        return mDisplayMaxCpuRate;
    }
}
