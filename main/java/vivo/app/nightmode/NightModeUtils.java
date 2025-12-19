package vivo.app.nightmode;

import android.content.ComponentName;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.vivo.smartmultiwindow.VivoSplitScreenConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public class NightModeUtils {
    public static final ColorMatrixColorFilter DARKER_COLOR_FILTER;
    public static final ColorMatrix DARKER_MATRIX;
    public static final ColorMatrix DARK_MATRIX_FOR_INVERT;
    public static final ColorMatrixColorFilter DIM_COLOR_FILTER;
    public static final ColorMatrixColorFilter FORCE_BLACK_COLOR_FILTER;
    static final ColorMatrix FORCE_TO_BLACK_MATRIX;
    public static final ColorMatrixColorFilter INVERT_COLOR_FILTER;
    public static ColorMatrixColorFilter INVERT_DARKER_COLOR_FILTER = null;
    public static ColorMatrix INVERT_DARKER_MATRIX_LIGHTEST = null;
    public static ColorMatrixColorFilter INVERT_LIGHTER_COLOR_FILTER = null;
    public static ColorMatrix INVERT_LIGHTER_MATRIX_LIGHTEST = null;
    public static final float INVERT_MATRIX_OFFSET_DARKEST = 127.5f;
    public static final ColorMatrixColorFilter KEEP_PATCH_COLOR_FILTER;
    public static final ColorMatrix LIGHTER_MATRIX;
    public static final ColorMatrix LIGHT_MATRIX_FOR_INVERT;
    public static final ColorMatrixColorFilter LOW_ALPHA_COLOR_FILTER;
    public static final int NIGHT_MODE_BBKTILE_INVERT = 20;
    public static final int NIGHT_MODE_INVERT = 10;
    public static final int NIGHT_MODE_INVERT_TO_BLACK = 22;
    public static final int NIGHT_MODE_INVERT_TO_DARK = 21;
    public static final int NIGHT_MODE_INVERT_TO_LIGHT = 12;
    public static final int NIGHT_MODE_REASON_LOTTIE = 0;
    public static final int NIGHT_MODE_TO_DARK = 11;
    public static final ArrayList<String> SPECIAL_TEXT_LIST;
    private static final List<String> SPLASH_WHITE_WHEN_MULTILANDS;
    public static final String TAG = "NightModeController";
    public static final ColorMatrixColorFilter TEXT_INVERT_COLOR_FILTER;
    public static final ColorMatrix TEXT_INVERT_LIGHTER_MATRIX;
    public static final ColorMatrix TEXT_INVERT_MATRIX;
    public static final float TEXT_INVERT_MATRIX_OFFSET_DARKEST = 204.0f;
    public static final float TEXT_INVERT_MATRIX_OFFSET_LIGHTEST = 235.0f;
    static final ColorMatrix TEXT_TO_DARKER_MATRIX;
    private static final ArrayList<String> TEXT_WHITE_APP_LIST;
    public static final ColorMatrixColorFilter TO_DARKER_COLOR_FILTER;
    public static final ColorMatrixColorFilter TO_LIGHTER_COLOR_FILTER;
    public static final ColorMatrixColorFilter TRANSPARENT_COLOR_FILTER;
    public static final ColorMatrix TRANSPARENT_MATRIX;
    private static final ArrayList<ComponentName> WHITE_ACTIVITY_LIST;
    public static final ColorMatrix DIM_MATRIX = new ColorMatrix(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    public static final ColorMatrix INVERT_MATRIX = new ColorMatrix(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    public static final ColorMatrix DIM_ALPHA_MATRIX = new ColorMatrix(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.9f, 0.0f});
    public static final ColorMatrix LOW_ALPHA_MATRIX = new ColorMatrix(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.6f, 0.0f});
    public static float INVERT_MATRIX_OFFSET_LIGHTEST = 150.0f;

    static {
        float f = INVERT_MATRIX_OFFSET_LIGHTEST;
        INVERT_LIGHTER_MATRIX_LIGHTEST = new ColorMatrix(new float[]{-0.5f, 0.0f, 0.0f, 0.0f, f, 0.0f, -0.5f, 0.0f, 0.0f, f, 0.0f, 0.0f, -0.5f, 0.0f, f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        TEXT_INVERT_LIGHTER_MATRIX = new ColorMatrix(new float[]{-0.5f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -0.5f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -0.5f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        INVERT_DARKER_MATRIX_LIGHTEST = INVERT_LIGHTER_MATRIX_LIGHTEST;
        DARK_MATRIX_FOR_INVERT = new ColorMatrix(new float[]{0.8f, 0.0f, 0.0f, 0.0f, 28.0f, 0.0f, 0.8f, 0.0f, 0.0f, 28.0f, 0.0f, 0.0f, 0.8f, 0.0f, 28.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        DARKER_MATRIX = DARK_MATRIX_FOR_INVERT;
        LIGHT_MATRIX_FOR_INVERT = new ColorMatrix(new float[]{0.5f, 0.0f, 0.0f, 0.0f, 32.0f, 0.0f, 0.5f, 0.0f, 0.0f, 32.0f, 0.0f, 0.0f, 0.5f, 0.0f, 32.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        LIGHTER_MATRIX = DIM_MATRIX;
        TRANSPARENT_MATRIX = new ColorMatrix(new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
        TRANSPARENT_COLOR_FILTER = new ColorMatrixColorFilter(TRANSPARENT_MATRIX);
        TEXT_INVERT_MATRIX = new ColorMatrix(new float[]{-0.5f, 0.0f, 0.0f, 0.0f, 235.0f, 0.0f, -0.5f, 0.0f, 0.0f, 235.0f, 0.0f, 0.0f, -0.5f, 0.0f, 235.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        TEXT_INVERT_COLOR_FILTER = new ColorMatrixColorFilter(TEXT_INVERT_MATRIX);
        INVERT_COLOR_FILTER = new ColorMatrixColorFilter(INVERT_MATRIX);
        DARKER_COLOR_FILTER = new ColorMatrixColorFilter(DARKER_MATRIX);
        INVERT_DARKER_COLOR_FILTER = new ColorMatrixColorFilter(INVERT_DARKER_MATRIX_LIGHTEST);
        INVERT_LIGHTER_COLOR_FILTER = new ColorMatrixColorFilter(INVERT_LIGHTER_MATRIX_LIGHTEST);
        KEEP_PATCH_COLOR_FILTER = new ColorMatrixColorFilter(DIM_MATRIX);
        TO_DARKER_COLOR_FILTER = new ColorMatrixColorFilter(DIM_MATRIX);
        TO_LIGHTER_COLOR_FILTER = new ColorMatrixColorFilter(LIGHTER_MATRIX);
        DIM_COLOR_FILTER = new ColorMatrixColorFilter(DIM_ALPHA_MATRIX);
        LOW_ALPHA_COLOR_FILTER = new ColorMatrixColorFilter(LOW_ALPHA_MATRIX);
        TEXT_TO_DARKER_MATRIX = new ColorMatrix(new float[]{0.4f, 0.0f, 0.0f, 0.0f, 128.0f, 0.0f, 0.4f, 0.0f, 0.0f, 128.0f, 0.0f, 0.0f, 0.4f, 0.0f, 128.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        FORCE_TO_BLACK_MATRIX = new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        FORCE_BLACK_COLOR_FILTER = new ColorMatrixColorFilter(FORCE_TO_BLACK_MATRIX);
        SPECIAL_TEXT_LIST = new ArrayList<>();
        TEXT_WHITE_APP_LIST = new ArrayList<>();
        WHITE_ACTIVITY_LIST = new ArrayList<>();
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.qzone", "com.qzonex.module.login.ui.QZoneLoginActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.tencent.karaoke", "com.tencent.karaoke.module.recording.ui.main.RecordingActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.baidu.BaiduMap", "com.baidu.swan.apps.SwanAppActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.viber.voip", "com.viber.voip.MyQRCodeActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.xingin.xhs", "com.xingin.capa.lib.entrance.CapaEntranceActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.android.camera", "com.android.camera.CameraActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.android.mms", "com.android.mms.ui.SmartSmsProtocolActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.viber.voip", "com.viber.voip.camrecorder.preview.MediaPreviewActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.sina.weibo", "com.sina.weibo.photoalbum.imageviewer.ImageViewer"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.campmobile.snowcamera", "com.linecorp.b612.android.activity.gallery.GalleryActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.shuqi.controller", "com.shuqi.activity.SplashActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.sina.weibo", "com.sina.weibo.PrivacyAndProtocolActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.imo.android.imoim", "com.imo.android.imoim.activities.FullScreenProfileActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.dianping.v1", "com.dianping.gcmrn.ssr.GCMRNSSRActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.taobao.taobao", "com.taobao.android.auth.AuthEntranceActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.immomo.momo", "com.immomo.android.mvvm.phonelogin.presentation.view.PhoneLoginActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.dianping.v1", "com.dianping.food.dealdetailv2.FoodDealDetailActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.wuba", "com.wuba.activity.publish.HomePublishActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.sina.weibo", "com.sina.weibo.page.FragmentBottomTabsActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.wuba", "com.wuba.activity.launch.LaunchActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.zhongduomei.rrmj.society", "com.rrtv.login.presentation.LoginHalfActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.sina.weibo", "com.sina.weibo.browser.WeiboBrowser"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.dianping.v1", "com.dianping.main.login.picassologin.LoginLiteActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.dianping.v1", "com.meituan.android.mrn.container.MRNBaseActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.chinamworld.main", "com.ccb.framework.security.transecurityverify.TransSecurityVerifyDialogAct"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.taobao.taobao", "com.taobao.weex.WXActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.taobao.taobao", "com.taobao.browser.BrowserActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.Qunar", "com.mqunar.atom.uc.access.activity.UCLoginByPhoneActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.tmri.app.main", "com.tmri.app.ui.activity.login.LoginNewActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.sankuai.meituan.takeoutnew", "com.sankuai.waimai.business.knb.KNBWebViewActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("cn.xuexi.android", "com.alibaba.android.rimet.biz.SplashActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("cn.xuexi.android", "cn.xuexi.android.flutter.activity.FlutterActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.taobao.taobao", "com.taobao.taolive.room.TaoLiveVideoActivity"));
        WHITE_ACTIVITY_LIST.add(new ComponentName("com.immomo.momo", "com.immomo.android.mvvm.luaview.view.LoginVerifyLuaActivity"));
        SPECIAL_TEXT_LIST.add("com.chaozh.iReader");
        SPECIAL_TEXT_LIST.add("com.shuqi.controller");
        SPECIAL_TEXT_LIST.add("com.tencent.weread");
        SPECIAL_TEXT_LIST.add("com.ushaqi.zhuishushenqi");
        SPECIAL_TEXT_LIST.add("com.qq.reader");
        SPECIAL_TEXT_LIST.add("cc.quanben.novel");
        SPECIAL_TEXT_LIST.add("com.lechuan.midunovel");
        SPECIAL_TEXT_LIST.add("com.chaozh.iReaderFree");
        SPECIAL_TEXT_LIST.add("com.ophone.reader.ui");
        SPECIAL_TEXT_LIST.add("com.sogou.novel");
        SPECIAL_TEXT_LIST.add("com.qiyi.video.reader");
        SPECIAL_TEXT_LIST.add("com.esbook.reader");
        SPECIAL_TEXT_LIST.add("com.martian.ttbook");
        SPECIAL_TEXT_LIST.add("com.qidian.QDReader");
        SPLASH_WHITE_WHEN_MULTILANDS = new ArrayList();
        SPLASH_WHITE_WHEN_MULTILANDS.add("com.android.mms");
        SPLASH_WHITE_WHEN_MULTILANDS.add("com.android.bbkcalculator");
        SPLASH_WHITE_WHEN_MULTILANDS.add("com.bbk.calendar");
        SPLASH_WHITE_WHEN_MULTILANDS.add("com.android.filemanager");
        SPLASH_WHITE_WHEN_MULTILANDS.add("com.bbk.iqoo.feedback");
    }

    public static int getFilterColor(int color, ColorMatrix colorMatrix) {
        if (colorMatrix == null) {
            return color;
        }
        int r = Color.red(color);
        int g = Color.green(color);
        int b = Color.blue(color);
        int a = Color.alpha(color);
        float[] arr = colorMatrix.getArray();
        if (arr.length != 20) {
            return color;
        }
        return Color.argb((int) ((arr[15] * r) + (arr[16] * g) + (arr[17] * b) + (arr[18] * a) + arr[19]), (int) ((arr[0] * r) + (arr[1] * g) + (arr[2] * b) + (arr[3] * a) + arr[4]), (int) ((arr[5] * r) + (arr[6] * g) + (arr[7] * b) + (arr[8] * a) + arr[9]), (int) ((arr[10] * r) + (arr[11] * g) + (arr[12] * b) + (arr[13] * a) + arr[14]));
    }

    public static int invertStatusbarColor(int color) {
        if (haveSaturation(true, color)) {
            return getFilterColor(color, DIM_MATRIX);
        }
        if (!isLightColor(color)) {
            return getFilterColor(color, LIGHTER_MATRIX);
        }
        return getFilterColor(color, INVERT_MATRIX);
    }

    public static boolean isSaturationBitmap(int pixel, RectF dst) {
        boolean isIcon = checkIconRect(dst);
        float[] hsv = new float[3];
        if (Color.alpha(pixel) == 0) {
            return false;
        }
        Color.colorToHSV(pixel, hsv);
        return isIcon ? hsv[1] > 0.3f && hsv[2] > 0.3f : hsv[1] > 0.05f && hsv[2] > 0.05f;
    }

    public static boolean haveSaturation(boolean isText, int color) {
        float[] hsv = new float[3];
        if (Color.alpha(color) == 0) {
            return false;
        }
        Color.colorToHSV(color, hsv);
        return isText ? hsv[1] > 0.3f && hsv[2] > 0.3f : hsv[1] > 0.2f && hsv[2] > 0.2f;
    }

    public static boolean isTextWhiteApp() {
        return TEXT_WHITE_APP_LIST.contains(NightModeController.getPackageName());
    }

    public static boolean haveSaturation(int[] colors) {
        int saturationColor = 0;
        int visableColor = 0;
        if (colors != null) {
            for (int color : colors) {
                if (Color.alpha(color) > 0 && haveSaturation(false, color)) {
                    saturationColor++;
                }
                if (Color.alpha(color) > 0) {
                    visableColor++;
                }
            }
        }
        if (visableColor <= 0 || saturationColor / visableColor <= 0.2f) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x03de A[Catch: all -> 0x04db, Exception -> 0x04dd, TryCatch #16 {Exception -> 0x04dd, all -> 0x04db, blocks: (B:158:0x0375, B:161:0x0380, B:166:0x03ab, B:174:0x03c7, B:175:0x03ca, B:177:0x03de, B:178:0x03e3, B:180:0x03f1, B:183:0x03f8, B:214:0x046b, B:219:0x047d, B:220:0x0480, B:224:0x048f, B:225:0x0493, B:226:0x0496, B:228:0x049f, B:230:0x04a5, B:231:0x04a9, B:233:0x04b8, B:236:0x04d3, B:217:0x0477, B:186:0x0404, B:188:0x040b, B:190:0x0412, B:192:0x0419, B:195:0x0426, B:197:0x042c, B:199:0x0432, B:202:0x0439, B:204:0x0444, B:209:0x0456, B:207:0x044e, B:210:0x045a, B:211:0x0460, B:170:0x03b5, B:172:0x03bf, B:159:0x0379), top: B:301:0x0364 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03f1 A[Catch: all -> 0x04db, Exception -> 0x04dd, TryCatch #16 {Exception -> 0x04dd, all -> 0x04db, blocks: (B:158:0x0375, B:161:0x0380, B:166:0x03ab, B:174:0x03c7, B:175:0x03ca, B:177:0x03de, B:178:0x03e3, B:180:0x03f1, B:183:0x03f8, B:214:0x046b, B:219:0x047d, B:220:0x0480, B:224:0x048f, B:225:0x0493, B:226:0x0496, B:228:0x049f, B:230:0x04a5, B:231:0x04a9, B:233:0x04b8, B:236:0x04d3, B:217:0x0477, B:186:0x0404, B:188:0x040b, B:190:0x0412, B:192:0x0419, B:195:0x0426, B:197:0x042c, B:199:0x0432, B:202:0x0439, B:204:0x0444, B:209:0x0456, B:207:0x044e, B:210:0x045a, B:211:0x0460, B:170:0x03b5, B:172:0x03bf, B:159:0x0379), top: B:301:0x0364 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x049f A[Catch: all -> 0x04db, Exception -> 0x04dd, TryCatch #16 {Exception -> 0x04dd, all -> 0x04db, blocks: (B:158:0x0375, B:161:0x0380, B:166:0x03ab, B:174:0x03c7, B:175:0x03ca, B:177:0x03de, B:178:0x03e3, B:180:0x03f1, B:183:0x03f8, B:214:0x046b, B:219:0x047d, B:220:0x0480, B:224:0x048f, B:225:0x0493, B:226:0x0496, B:228:0x049f, B:230:0x04a5, B:231:0x04a9, B:233:0x04b8, B:236:0x04d3, B:217:0x0477, B:186:0x0404, B:188:0x040b, B:190:0x0412, B:192:0x0419, B:195:0x0426, B:197:0x042c, B:199:0x0432, B:202:0x0439, B:204:0x0444, B:209:0x0456, B:207:0x044e, B:210:0x045a, B:211:0x0460, B:170:0x03b5, B:172:0x03bf, B:159:0x0379), top: B:301:0x0364 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:322:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void readBitmap(android.graphics.Bitmap r51) {
        /*
            Method dump skipped, instructions count: 1462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vivo.app.nightmode.NightModeUtils.readBitmap(android.graphics.Bitmap):void");
    }

    public static RectF getRect(Bitmap bitmap) {
        return new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
    }

    public static RectF getRect(Rect rect) {
        return new RectF(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static RectF getRect(float l, float t, float r, float b) {
        return new RectF(l, t, r, b);
    }

    public static boolean checkRectangle(RectF erea) {
        return erea.height() < NightModeController.sDensity * 40.0f && erea.width() < NightModeController.sDensity * 40.0f;
    }

    static boolean checkIconRect(RectF erea) {
        return erea.height() < NightModeController.sDensity * 80.0f && erea.width() < NightModeController.sDensity * 80.0f;
    }

    static boolean checkDotRect(RectF erea) {
        if (erea.height() > NightModeController.sDensity * 24.0f || erea.width() > NightModeController.sDensity * 24.0f) {
            return false;
        }
        return true;
    }

    public static boolean isRectEqual(RectF area, int width, int height) {
        return area != null && area.height() == ((float) height) * NightModeController.sDensity && area.width() == ((float) width) * NightModeController.sDensity;
    }

    public static boolean checkRect(RectF erea, int size) {
        return erea.height() < ((float) size) * NightModeController.sDensity && erea.width() < ((float) size) * NightModeController.sDensity;
    }

    public static boolean checkRect(RectF erea, int width, int height) {
        return erea.height() < ((float) height) * NightModeController.sDensity && erea.width() < ((float) width) * NightModeController.sDensity;
    }

    public static boolean checkRects(RectF erea, int offset, int... arrays) {
        boolean res = false;
        if (arrays == null || arrays.length % 2 != 0) {
            return false;
        }
        for (int i = 0; i < arrays.length; i += 2) {
            res |= checkRect(erea, arrays[i], arrays[i + 1], offset);
        }
        return res;
    }

    public static boolean checkRect(RectF erea, int width, int height, int offset) {
        return checkRectForDensity(erea, 3.0f, width, height, offset);
    }

    public static boolean checkRectForDensity(RectF erea, float density, int width, int height, int offset) {
        return erea.height() <= ((float) (height + offset)) * density && erea.height() >= ((float) (height - offset)) * density && erea.width() <= ((float) (width + offset)) * density && erea.width() >= ((float) (width - offset)) * density;
    }

    static boolean checkDotRect(RectF erea, boolean textviewBackground, boolean arc) {
        if (arc && !textviewBackground && checkDotRect(erea)) {
            return true;
        }
        return false;
    }

    static boolean checkLineRect(RectF erea) {
        float lineWidth = NightModeController.sDensity != 2.75f ? 2.0f : 2.2f;
        if (erea.height() <= NightModeController.sDensity * lineWidth || erea.width() <= NightModeController.sDensity * lineWidth) {
            return true;
        }
        return false;
    }

    static boolean checkLineRect(RectF erea, int width, int height) {
        int ereaWidth = (int) erea.width();
        int ereaHeight = (int) erea.height();
        if (ereaWidth > ereaHeight && ereaHeight <= height * NightModeController.sDensity && ereaWidth >= width * NightModeController.sDensity) {
            return true;
        }
        return false;
    }

    static boolean checkSliptLineRect(RectF erea) {
        if (erea.height() <= NightModeController.sDensity * 1.0f || erea.width() <= NightModeController.sDensity * 1.0f) {
            return true;
        }
        return false;
    }

    public static boolean isLightColor(int color) {
        return isLightColor(false, color);
    }

    public static boolean isLightColor(boolean isIcon, int color) {
        double darkness = 1.0d - ((((Color.red(color) * 0.299d) + (Color.green(color) * 0.587d)) + (Color.blue(color) * 0.114d)) / 255.0d);
        if (Color.alpha(color) == 0) {
            return true;
        }
        return isIcon ? darkness < 0.5d : darkness < 0.36d;
    }

    public static boolean isDarkColor(int color, int expect) {
        int red = Color.red(color);
        int green = Color.green(color);
        int blue = Color.blue(color);
        return (blue <= expect) && (green <= expect) && red <= expect;
    }

    public static boolean isWhiteColor(int color, int expect) {
        int red = Color.red(color);
        int green = Color.green(color);
        int blue = Color.blue(color);
        return (blue >= expect) && (green >= expect) && red >= expect;
    }

    public static boolean isGrayColor(int color) {
        int red = Color.red(color);
        int green = Color.green(color);
        int blue = Color.blue(color);
        return blue == green && green == red;
    }

    public static boolean isActivityIgnoreInNightMode(ComponentName activity) {
        if (activity != null) {
            String activityString = activity.toString();
            String activityString2 = activityString.substring(0, activityString.length() - 1);
            Iterator<ComponentName> it = WHITE_ACTIVITY_LIST.iterator();
            while (it.hasNext()) {
                ComponentName comp = it.next();
                String compString = comp.toString();
                String compString2 = compString.substring(0, compString.length() - 1);
                if (activityString2 != null && activityString2.contains(compString2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void setResDrawable(Drawable dr) {
        Bitmap bmp;
        if (dr != null && (dr instanceof BitmapDrawable) && (bmp = ((BitmapDrawable) dr).getBitmap()) != null && !bmp.isRecycled()) {
            bmp.addNightModeFlag(2048);
        }
    }

    static int getColorOfNinePatch(NinePatch patch) {
        byte[] chunk;
        Bitmap bm = patch.getBitmap();
        if (bm == null || bm.isRecycled() || (chunk = bm.getNinePatchChunk()) == null) {
            return 0;
        }
        int xLen = chunk[1];
        int yLen = chunk[2];
        int cLen = chunk[3];
        if (cLen == 9) {
            return getInt(chunk, (xLen * 4) + (yLen * 4) + 32 + 16);
        }
        ArrayList<Integer> xInfo = new ArrayList<>();
        ArrayList<Integer> yInfo = new ArrayList<>();
        for (int i = 0; i < xLen; i++) {
            int value = getInt(chunk, (i * 4) + 32);
            xInfo.add(Integer.valueOf(value));
        }
        for (int i2 = 0; i2 < yLen; i2++) {
            int value2 = getInt(chunk, (xLen * 4) + 32 + (i2 * 4));
            yInfo.add(Integer.valueOf(value2));
        }
        int i3 = xInfo.size();
        int centerX = ((((i3 / 2) + 1) / 2) - 1) * 2;
        int centerY = ((((yInfo.size() / 2) + 1) / 2) - 1) * 2;
        if (centerX < 0 || centerY < 0 || centerX >= xInfo.size() || centerY >= yInfo.size()) {
            return 0;
        }
        int x = (xInfo.get(centerX).intValue() + xInfo.get(centerX + 1).intValue()) / 2;
        int y = (yInfo.get(centerY).intValue() + yInfo.get(centerY + 1).intValue()) / 2;
        if (x < 0 || y < 0) {
            return 0;
        }
        int color = bm.getPixel(x, y);
        return color;
    }

    private static int getInt(byte[] bs, int from) {
        int b1 = bs[from + 0];
        int b2 = bs[from + 1];
        int b3 = bs[from + 2];
        int b4 = bs[from + 3];
        int i = (b2 << 8) | b1 | (b3 << 16) | (b4 << 24);
        return i;
    }

    public static boolean isSplashWhitePkg(String pkgName) {
        if (SPLASH_WHITE_WHEN_MULTILANDS != null && !SPLASH_WHITE_WHEN_MULTILANDS.isEmpty()) {
            return SPLASH_WHITE_WHEN_MULTILANDS.contains(pkgName);
        }
        return false;
    }

    public static boolean isDisableInvert(String packageName, String activityName, int mode, int desiredMode, int reason) {
        switch (reason) {
            case 0:
                if (mode == desiredMode && VivoSplitScreenConstants.APPS_PACKAGE.equals(packageName)) {
                    if ("com.vivo.smartmultiwindow.activities.aboutSetting.AboutFreeformGestureGuide".equals(activityName) || "com.vivo.smartmultiwindow.activities.aboutSetting.AboutSplitScreenGestureGuide".equals(activityName)) {
                    }
                }
                break;
        }
        return false;
    }
}
