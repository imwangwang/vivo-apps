package android.hardware.camera2.vivo_ext;

import android.content.Context;
import android.hardware.camera2.vivo_ext.VivoJavaJsonOperate;
import com.vivo.common.utils.VLog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class PackageLimited {
    private static final int CLOSE_MODE = 0;
    private static final String EXTENSION_PROXY_SERVICE_PACKAGE = "com.android.cameraextensions";
    private static final String FILE_PATH = "data/bbkcore/extension_package.json";
    private static final int FULL_MODE = 2;
    private static final int LIMIT_MODE = 1;
    private static final String OPEN_MODE = "openMode";
    private static final String SUPER_APP = "superApp";
    private static final String TAG = "PackageLimited";
    private int mCurrentMode = 1;
    public static final PackageLimited INSTATNCE = new PackageLimited();
    private static final List<String> SUPER_APP_NO_LIMITED = new ArrayList();
    private static boolean sInitList = false;

    private PackageLimited() {
    }

    public void genList() {
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0087 -> B:93:0x00c9). Please report as a decompilation issue!!! */
    public void initList() throws IOException {
        int i;
        File configFile = new File(FILE_PATH);
        if (!configFile.exists() || sInitList) {
            return;
        }
        sInitList = true;
        FileInputStream fileInputStream = null;
        InputStreamReader inputStreamReader = null;
        BufferedReader bufferedReader = null;
        try {
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            try {
                try {
                    StringBuilder stringBuilder = new StringBuilder();
                    fileInputStream = new FileInputStream(configFile);
                    inputStreamReader = new InputStreamReader(fileInputStream, StandardCharsets.UTF_8);
                    bufferedReader = new BufferedReader(inputStreamReader, 4096);
                    char[] buffer = new char[4096];
                    while (true) {
                        int len = bufferedReader.read(buffer, 0, 4096);
                        if (len == -1) {
                            break;
                        } else {
                            stringBuilder.append(buffer, 0, len);
                        }
                    }
                    String jsonString = stringBuilder.toString();
                    JSONObject jsonObject = new JSONObject(jsonString);
                    this.mCurrentMode = jsonObject.getInt(OPEN_MODE);
                    String superAppString = jsonObject.getString(SUPER_APP);
                    String[] superApps = superAppString.split(",");
                    for (String sua : superApps) {
                        SUPER_APP_NO_LIMITED.add(sua);
                    }
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    try {
                        inputStreamReader.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    fileInputStream.close();
                } catch (JSONException e4) {
                    e4.printStackTrace();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    if (inputStreamReader != null) {
                        try {
                            inputStreamReader.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                }
            } catch (IOException e7) {
                e7.printStackTrace();
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                }
                if (inputStreamReader != null) {
                    try {
                        inputStreamReader.close();
                    } catch (IOException e9) {
                        e9.printStackTrace();
                    }
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            }
        } finally {
        }
    }

    public void enable(Context context, int extension) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        VLog.d(TAG, "enable extension:" + extension);
        if (4 == extension) {
            CamExtensionUtil.getInstance().setValue(1);
            return;
        }
        boolean supportSupper = supportSuperExtension(context);
        VLog.d(TAG, "enable supportSupper:" + supportSupper);
        if (supportSupper) {
            CamExtensionUtil.getInstance().setValue(1);
        }
    }

    public void disable() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        CamExtensionUtil.getInstance().setValue(0);
    }

    private boolean supportSuperExtension(Context context) {
        if (this.mCurrentMode == 0) {
            return false;
        }
        if (this.mCurrentMode != 1) {
            return this.mCurrentMode == 2;
        }
        String packageName = context.getApplicationContext().getPackageName();
        VLog.d(TAG, "supportSuperExtension packageName:" + packageName);
        if (SUPER_APP_NO_LIMITED.isEmpty()) {
            VivoJavaJsonOperate.getInstance();
            VivoJavaJsonOperate.jsonConfigData cfg = VivoJavaJsonOperate.jsonConfigCache.defaultSuperApps;
            for (int i = 0; i < cfg.size(); i++) {
                if (cfg.getString(i).equals(packageName)) {
                    VLog.d(TAG, "this is packageName:" + cfg.getString(i));
                    return true;
                }
            }
        } else if (SUPER_APP_NO_LIMITED.contains(packageName)) {
            return true;
        }
        return false;
    }
}
