package vivo.app.adaptiveui.strategy;

import android.content.Context;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.util.NtpTrustedTime;
import android.view.View;
import dalvik.system.DexClassLoader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import vivo.app.adaptiveui.config.DebugConfig;
import vivo.app.adaptiveui.config.ServiceHelper;
import vivo.app.adaptiveui.manager.AdaptiveUiManager;
import vivo.app.adaptiveui.utils.ViewHelper;

/* loaded from: classes5.dex */
public class PluginInvoker {
    private static final String NAME_METHOD_DISPATCH = "dispatch";
    private static final String NAME_METHOD_UPDATE_CAR_DPI_RADIO = "updatePluginParam";
    private static final String NAME_PLUGIN_HELPER = "vivo.app.adaptiveui.plugin.helper.AdaptiveUiHelper";
    private static Object sPluginHelper = null;
    private static Method sDispatchMethod = null;
    private static Method sUpdatePluginParamMethod = null;
    private static final List<String> mExceptionList = new ArrayList();
    private static boolean needUpload = false;
    private static boolean hasUploaded = false;
    private static final Consumer<Object[]> mCallback = new Consumer() { // from class: vivo.app.adaptiveui.strategy.PluginInvoker$$ExternalSyntheticLambda0
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            PluginInvoker.lambda$static$0((Object[]) obj);
        }
    };

    private static void loadPluginHelper(Context context) throws Exception {
        String pluginPath;
        if (sPluginHelper == null && (pluginPath = ServiceHelper.getPluginPath()) != null) {
            String[] dir = pluginPath.split(":");
            if (context != null) {
                DexClassLoader pluginDexLoader = new DexClassLoader(dir[0], dir[1], null, context.getClassLoader());
                sPluginHelper = pluginDexLoader.loadClass(NAME_PLUGIN_HELPER).getConstructor(float[].class, int[].class, String.class, Consumer.class).newInstance(new float[]{AdaptiveUiManager.getInstance().getFoldableCompressionRatio(), AdaptiveUiManager.getInstance().getFoldableDeviceWidthRatio()}, new int[]{AdaptiveUiManager.getInstance().getCompressWidthPixel(), AdaptiveUiManager.getInstance().getCompressHeightPixel(), AdaptiveUiManager.getInstance().getDisplayWidthPixel(), AdaptiveUiManager.getInstance().getDisplayHeightPixel()}, context.getPackageName(), mCallback);
            }
        }
    }

    static /* synthetic */ void lambda$static$0(Object[] objects) {
        if (objects.length < 1) {
            return;
        }
        View target = (View) objects[0];
        ViewFlag flag = ViewHelper.getViewFlag(target);
        flag.setChangeProperty(true);
    }

    public static void init(Context context) {
        invoke(null, context, "init", "", "", null);
    }

    public static void invoke(View view, Context context, String type, String param, String time, int[] size) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            loadPluginHelper(context);
        } catch (Exception exception) {
            addAppException("FindPluginClassException", exception);
        }
        if (sDispatchMethod == null && sPluginHelper != null) {
            try {
                sDispatchMethod = sPluginHelper.getClass().getDeclaredMethod(NAME_METHOD_DISPATCH, Context.class, View.class, String.class, String.class, String.class, int[].class);
            } catch (Exception e) {
                addAppException("FindPluginMethodException", e);
            }
        }
        if (sPluginHelper != null && sDispatchMethod != null) {
            try {
                sDispatchMethod.invoke(sPluginHelper, context, view, type, param, time, size);
            } catch (Exception e2) {
                addAppException("InvokePluginMethodException:" + type, e2);
            }
        }
        if (needUpload && !hasUploaded) {
            uploadException();
        }
    }

    public static void updatePluginParam(Context context, String paramKey, String paramValue) {
        try {
            loadPluginHelper(context);
        } catch (Exception exception) {
            addAppException("FindPluginClassException", exception);
        }
        if (sUpdatePluginParamMethod == null && sPluginHelper != null) {
            try {
                sUpdatePluginParamMethod = sPluginHelper.getClass().getDeclaredMethod(NAME_METHOD_UPDATE_CAR_DPI_RADIO, String.class, String.class);
            } catch (Exception e) {
                addAppException("FindPluginMethodException", e);
            }
        }
        if (sPluginHelper != null && sUpdatePluginParamMethod != null) {
            try {
                sUpdatePluginParamMethod.invoke(sPluginHelper, paramKey, paramValue);
            } catch (Exception e2) {
                addAppException("InvokePluginMethodException:" + paramValue, e2);
            }
        }
    }

    private static void addAppException(String exceptionSuffix, Exception e) {
        if (DebugConfig.ENABLE_LOG) {
            DebugConfig.debugConfig("loadPlugin error, pkg=" + AdaptiveUiManager.getInstance().getPkgName() + ", " + e);
        }
        mExceptionList.add(exceptionSuffix);
        needUpload = true;
    }

    private static void uploadException() {
        StringBuilder builder = new StringBuilder();
        for (String message : mExceptionList) {
            builder.append(message).append(NavigationBarInflaterView.GRAVITY_SEPARATOR);
        }
        ServiceHelper.reportPluginException("AppPlugin." + AdaptiveUiManager.getInstance().getPkgName() + NtpTrustedTime.NTP_SETTING_SERVER_NAME_DELIMITER + ((Object) builder));
        hasUploaded = true;
    }
}
