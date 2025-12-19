package com.vivo.content;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaMetrics;
import android.os.FtBuild;
import android.os.SystemProperties;
import android.provider.Settings;
import android.telephony.ModemStatusTracker;
import android.telephony.ims.RcsContactPresenceTuple;
import android.util.DisplayMetrics;
import com.vivo.common.utils.VLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.SAXException;

/* loaded from: classes5.dex */
public class ImageUtil {
    private static final int BOTTOMDIRECTION = 1004;
    private static final int LEFTDIRECTION = 1001;
    private static final int RIGHTDIRECTION = 1002;
    private static final String TAG = "FrameworksImageUtil";
    private static final int TOPDIRECTION = 1003;
    private static ImageUtil mInstance;
    private static int mOldThemeId;
    private final int DEBUG_BITMAP_BORDER;
    private final float MIN_OS_VERSION;
    private final float SCALE_RATIO;
    private Path mClipPath;
    private Context mContext;
    private RectF mPaddings;
    int sColorIndex;
    int[] sColors;
    private static final Object sLock = new Object();
    private static float mDensity = 1.0f;
    private static int sAlphaThreshold = 100;
    private static float sIconZoomFactor = 1.045f;
    public static boolean isStandardShape = false;
    private static boolean isOpenTheme = false;
    private static int sVariableIconRadius = -1000;
    private static int sVariableIconMinRadius = -1;
    private static int sVariableIconMaxRadius = -1;
    private static int sVariableIconMaxRadius2 = -1;
    private static int sDefaultVariableIconRadius = 45;
    private static float sIconBorderWidth = 1.5f;
    public static boolean variableIconInitFlag = false;
    private static boolean sThemeSupportIconRaduisChange = false;
    private static boolean sIconsNeedRedraw = false;
    private static String sVariableiconradiusthemenum = null;
    private static int sRoundIconRadius = 71;
    private static Rect sDefaultMaskRect = new Rect();
    private static String sProductName = SystemProperties.get("ro.product.model.bbk", "unknown");
    private static int[] mTLPoint = new int[2];
    private static int[] mLTPoint = new int[2];
    private static int[] mRTPoint = new int[2];
    private static int[] mBLPoint = new int[2];
    private boolean DEBUG = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));
    private boolean sInit = false;
    private int sIconBgWidth = -1;
    private int sIconBgHeight = -1;
    private int sIconWithBgWidth = -1;
    private int sIconWithBgHeight = -1;
    private int sIconWidth = -1;
    private int sIconHeight = -1;
    private int sIconTextureWidth = -1;
    private int sIconTextureHeight = -1;
    private int sIconLeftOffset = 0;
    private int sIconTopOffset = 0;
    private final int ALPHA_REF = 200;
    private final Rect sOldBounds = new Rect();
    private final Canvas sCanvas = new Canvas();
    private int sIconBgRadius = -1;
    private Rect sIconBgRect = new Rect();
    private int sMaskRadius = -1;
    private Bitmap sMaskBitmap = null;
    private Bitmap sIconBorderBitmap = null;
    private Bitmap sIconMonsterBorderBitmap = null;
    private Rect sMaskRect = new Rect();
    private boolean sNeedRedraw = false;
    private Drawable sIconBg = null;

    public static ImageUtil getInstance(Context context) {
        if (mInstance == null || mDensity != context.getResources().getDisplayMetrics().density) {
            synchronized (sLock) {
                if (mInstance == null || mDensity != context.getResources().getDisplayMetrics().density) {
                    mInstance = new ImageUtil(context);
                }
            }
        }
        isOpenTheme = isOpenThemeStyle();
        return mInstance;
    }

    private ImageUtil(Context context) {
        this.sCanvas.setDrawFilter(new PaintFlagsDrawFilter(4, 2));
        this.sColors = new int[]{-65536, Color.GREEN, -16776961};
        this.sColorIndex = 0;
        this.MIN_OS_VERSION = 2.0f;
        this.SCALE_RATIO = 0.7352941f;
        this.DEBUG_BITMAP_BORDER = SystemProperties.getInt("persist.sys.bitmap.border", 0);
        this.mClipPath = null;
        this.mPaddings = new RectF();
        this.mContext = context;
    }

    public Bitmap createIconBitmap(Drawable icon, Resources res, int id, boolean haveBorder) {
        return createIconBitmap(icon, null, this.mContext, true, false, res, id, haveBorder);
    }

    public Bitmap createIconBitmap(Drawable icon, Resources res, int id) {
        if (this.DEBUG_BITMAP_BORDER == 0) {
            return createIconBitmap(icon, res, id, false);
        }
        return createIconBitmap(icon, res, id, true);
    }

    public Bitmap createRedrawIconBitmap(Drawable srcIconDrawable, boolean haveBorder) {
        if (isExport() && isOpenTheme) {
            return createOpenIconBitmap(srcIconDrawable, this.mContext);
        }
        return createIconBitmap(srcIconDrawable, null, 0, haveBorder);
    }

    public Bitmap createRedrawIconBitmap(Drawable srcIconDrawable) {
        if (this.DEBUG_BITMAP_BORDER == 0) {
            return createRedrawIconBitmap(srcIconDrawable, false);
        }
        return createRedrawIconBitmap(srcIconDrawable, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0105 A[Catch: all -> 0x015b, TryCatch #0 {, blocks: (B:54:0x0007, B:56:0x000c, B:58:0x0014, B:60:0x002d, B:67:0x0055, B:69:0x008d, B:71:0x0091, B:73:0x00aa, B:80:0x00c5, B:82:0x00d6, B:87:0x0101, B:89:0x0105, B:92:0x010f, B:93:0x0159, B:91:0x0109, B:83:0x00e0, B:61:0x0037, B:63:0x003b, B:65:0x0048), top: B:98:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0109 A[Catch: all -> 0x015b, TryCatch #0 {, blocks: (B:54:0x0007, B:56:0x000c, B:58:0x0014, B:60:0x002d, B:67:0x0055, B:69:0x008d, B:71:0x0091, B:73:0x00aa, B:80:0x00c5, B:82:0x00d6, B:87:0x0101, B:89:0x0105, B:92:0x010f, B:93:0x0159, B:91:0x0109, B:83:0x00e0, B:61:0x0037, B:63:0x003b, B:65:0x0048), top: B:98:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap createOpenIconBitmap(android.graphics.drawable.Drawable r26, android.content.Context r27) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.content.ImageUtil.createOpenIconBitmap(android.graphics.drawable.Drawable, android.content.Context):android.graphics.Bitmap");
    }

    public Bitmap createIconBitmap(Drawable srcIconDrawable, Bitmap icon, Context context, boolean isScale, boolean isRedraw, Resources res, int id) {
        if (this.DEBUG_BITMAP_BORDER == 0) {
            return createIconBitmap(srcIconDrawable, icon, context, isScale, isRedraw, res, id, false);
        }
        return createIconBitmap(srcIconDrawable, icon, context, isScale, isRedraw, res, id, true);
    }

    public Bitmap createIconBitmap(Drawable srcIconDrawable, Bitmap icon, Context context, boolean isScale, boolean isRedraw, Resources res, int id, boolean haveBorder) throws Throwable {
        synchronized (sLock) {
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                Resources resources = context.getResources();
                Configuration config = resources.getConfiguration();
                if (config == null) {
                    clearInitFlags(-1);
                } else {
                    int mNewThemeId = config.hashCode();
                    if (mNewThemeId != mOldThemeId) {
                        clearInitFlags(mNewThemeId);
                    }
                }
                if (getSupportIconRaduisChange()) {
                    int raduisNum = getRaduisNum(context);
                    if (raduisNum != sVariableIconRadius) {
                        clearInitFlags(mOldThemeId);
                    }
                    if (this.DEBUG) {
                        VLog.d(TAG, "createIconBitmap raduisNum:" + raduisNum + " sVariableIconRadius:" + sVariableIconRadius);
                    }
                }
                if (!this.sInit || this.sMaskBitmap == null || this.sIconBg == null) {
                    initStatics(context);
                    if (!this.sInit) {
                        return drawableToBitmap(srcIconDrawable);
                    }
                }
                if (res != null && res.getResourcePackageName(id) != null) {
                    String pkg = res.getResourcePackageName(id);
                    DynamicIcon dyIcon = null;
                    int iconSize = (int) res.getDimension(51118400);
                    if (pkg.equals("com.bbk.calendar")) {
                        dyIcon = DynamicIcon.createDynamicIcon(DynamicIcon.CALENDAR_COMP, this.mContext, VivoTheme.getThemePath(), getUserid(), iconSize);
                    }
                    if (dyIcon != null) {
                        Bitmap temBitmap = dyIcon.getIcon(this.mContext);
                        if (temBitmap == null) {
                            temBitmap = drawableToBitmap(srcIconDrawable);
                        }
                        if (getSupportIconRaduisChange() && sIconsNeedRedraw) {
                            temBitmap = createIconBitmap(new BitmapDrawable(context.getResources(), temBitmap), context, haveBorder);
                        }
                        return temBitmap;
                    }
                }
                return createIconBitmap(srcIconDrawable, context, haveBorder);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    public Bitmap createGreyBitmap(Bitmap b) {
        Bitmap greyBitmap;
        synchronized (sLock) {
            greyBitmap = Bitmap.createBitmap(b.getWidth(), b.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas c = this.sCanvas;
            c.setBitmap(greyBitmap);
            Paint paint = new Paint(1);
            ColorMatrix greyColorMatrix = new ColorMatrix();
            greyColorMatrix.reset();
            greyColorMatrix.setSaturation(0.0f);
            ColorMatrixColorFilter colorFilter = new ColorMatrixColorFilter(greyColorMatrix);
            paint.setColorFilter(colorFilter);
            paint.setAlpha(255);
            c.drawBitmap(b, 0.0f, 0.0f, paint);
            c.setBitmap(null);
        }
        return greyBitmap;
    }

    private void initStatics(Context context) {
        Bitmap temap;
        boolean z;
        synchronized (sLock) {
            Resources resources = context.getResources();
            DisplayMetrics metrics = resources.getDisplayMetrics();
            float density = metrics.density;
            mDensity = density;
            sDefaultVariableIconRadius = resources.getInteger(50987031);
            readThemeAppIconSize();
            if (this.sMaskBitmap == null || this.sIconBg == null) {
                String icon_mask = VivoTheme.getThemePath() + "launcher/icon_mask.png";
                String icon_bg_one = VivoTheme.getThemePath() + "launcher/icon_bg_one.png";
                if (!getSupportIconRaduisChange()) {
                    this.sMaskBitmap = BitmapFactory.decodeFile(icon_mask);
                    temap = BitmapFactory.decodeFile(icon_bg_one);
                } else {
                    sIconBorderWidth = resources.getDimension(51119245);
                    sDefaultMaskRect = getMaskRect();
                    sVariableIconRadius = getRaduisNum(context);
                    this.sMaskBitmap = createIconMask();
                    temap = createIconBg();
                    VLog.d(TAG, "SupportIconRaduisChange createIconMask and createIconBg sVariableIconRadius:" + sVariableIconRadius + " sIconBorderWidth" + sIconBorderWidth);
                }
                this.sIconBorderBitmap = createIconBorder();
                if (isIqooNewTheme()) {
                    this.sIconMonsterBorderBitmap = createMonsterBorder();
                }
                if (temap != null && this.sMaskBitmap != null) {
                    int iconSize = (int) resources.getDimension(51118400);
                    int maskWidth = this.sMaskBitmap.getWidth();
                    float maskDensity = mDensity;
                    VLog.d(TAG, "maskDensity = " + maskDensity + " maskWidth = " + maskWidth + " iconSize =" + iconSize);
                    if (iconSize != maskWidth) {
                        switch (maskWidth) {
                            case 136:
                                maskDensity = 2.0f;
                                break;
                            case 198:
                            case 204:
                                maskDensity = 3.0f;
                                break;
                            case 250:
                                maskDensity = 4.0f;
                                break;
                        }
                    }
                    float scale = (iconSize * 1.0f) / maskWidth;
                    if (this.sIconWithBgWidth != -1 && this.sIconWithBgHeight != -1) {
                        this.sIconWithBgWidth = (int) (this.sIconWithBgWidth * maskDensity * scale);
                        this.sIconWithBgHeight = (int) (this.sIconWithBgHeight * maskDensity * scale);
                        this.sIconTopOffset = (int) (this.sIconTopOffset * maskDensity * scale);
                        this.sIconLeftOffset = (int) (this.sIconLeftOffset * maskDensity * scale);
                    } else {
                        int dimension = (int) resources.getDimension(51118099);
                        this.sIconWithBgHeight = dimension;
                        this.sIconWithBgWidth = dimension;
                    }
                    this.sMaskBitmap = Bitmap.createScaledBitmap(this.sMaskBitmap, iconSize, iconSize, true);
                    Bitmap temap2 = Bitmap.createScaledBitmap(temap, iconSize, iconSize, true);
                    if (this.sIconBorderBitmap != null) {
                        this.sIconBorderBitmap = Bitmap.createScaledBitmap(this.sIconBorderBitmap, iconSize, iconSize, true);
                    }
                    this.sIconBg = new BitmapDrawable(context.getResources(), temap2);
                    Bitmap iconBg = drawableToBitmap(this.sIconBg);
                    int width = iconBg.getWidth();
                    this.sIconWidth = width;
                    this.sIconBgWidth = width;
                    int height = iconBg.getHeight();
                    this.sIconHeight = height;
                    this.sIconBgHeight = height;
                    int i = this.sIconWidth;
                    this.sIconTextureHeight = i;
                    this.sIconTextureWidth = i;
                    VLog.d(TAG, "iconSize : " + iconSize + "  sIconWidth : " + this.sIconWidth + "  sIconHeight:" + this.sIconHeight);
                    this.sMaskRadius = getRadius(this.sMaskBitmap, this.sMaskRect, true);
                    this.sIconBgRadius = getRadius(iconBg, this.sIconBgRect, true);
                    if (!isStandardShape && (this.sMaskBitmap == null || this.sMaskRadius < 0 || this.sMaskRadius >= this.sMaskRect.height() / 3 || this.sMaskRadius >= this.sMaskRect.width() / 3 || this.sIconBgRadius < 0 || this.sIconBgRadius >= this.sIconBgRect.width() / 3 || this.sIconBgRadius >= this.sIconBgRect.height() / 3 || this.sMaskRect.left != this.sIconBgRect.left || this.sMaskRect.right != this.sIconBgRect.right || this.sMaskRect.top != this.sIconBgRect.top || this.sMaskRect.bottom != this.sIconBgRect.bottom)) {
                        this.sNeedRedraw = false;
                        z = true;
                    } else {
                        z = true;
                        this.sNeedRedraw = true;
                    }
                    this.sInit = z;
                    VLog.d(TAG, "the sNeedRedraw " + this.sNeedRedraw + "   maskWidth " + this.sMaskBitmap.getWidth() + " the mask rect = " + this.sMaskRect + " sMaskRadius = " + this.sMaskRadius + " the bg rect = " + this.sIconBgRect + " sIconBgRadius = " + this.sIconBgRadius + " sVariableIconRadius=" + sVariableIconRadius);
                }
                VLog.w(TAG, "icon_bg_one or icon_mask is null. exist?");
            }
        }
    }

    private void readThemeAppIconSize() throws ParserConfigurationException, SAXException, IOException {
        String themePath = VivoTheme.getThemePath() + "launcher/iconsize.xml";
        File iconFile = new File(themePath);
        this.sIconWithBgHeight = -1;
        this.sIconWithBgWidth = -1;
        if (!iconFile.exists()) {
            return;
        }
        try {
            InputStream inS = new FileInputStream(iconFile);
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser parser = factory.newSAXParser();
            XmlFileReadHandler s = new XmlFileReadHandler();
            parser.parse(inS, s);
            HashMap<String, String> themeInfo = s.getThemeInfo();
            try {
                if (themeInfo.size() == 3) {
                    this.sIconWithBgWidth = Integer.parseInt(themeInfo.get("width"));
                    this.sIconWithBgHeight = Integer.parseInt(themeInfo.get("height"));
                    this.sIconLeftOffset = 0;
                    this.sIconTopOffset = 0;
                    if (this.sIconWithBgWidth != this.sIconWithBgHeight) {
                        this.sIconWithBgWidth = -1;
                        this.sIconWithBgHeight = -1;
                        return;
                    }
                    return;
                }
                this.sIconWithBgWidth = Integer.parseInt(themeInfo.get("width"));
                this.sIconWithBgHeight = Integer.parseInt(themeInfo.get("height"));
                this.sIconLeftOffset = Integer.parseInt(themeInfo.get("leftoffset"));
                this.sIconTopOffset = Integer.parseInt(themeInfo.get("topoffset"));
                isStandardShape = ModemStatusTracker.MODEM_RESET_ENABLE.equals(themeInfo.get(XmlFileReadHandler.SHAPE));
                if (this.sIconWithBgWidth != this.sIconWithBgHeight) {
                    this.sIconWithBgWidth = -1;
                    this.sIconWithBgHeight = -1;
                }
                sThemeSupportIconRaduisChange = ModemStatusTracker.MODEM_RESET_ENABLE.equals(themeInfo.get(XmlFileReadHandler.SUPPORTICONRADUISCHANGE));
                sIconsNeedRedraw = ModemStatusTracker.MODEM_RESET_ENABLE.equals(themeInfo.get(XmlFileReadHandler.ICONSNEEDREDRAW));
                if (themeInfo.get(XmlFileReadHandler.DEFAULTVARIABLEICONRADIUS) != null) {
                    sDefaultVariableIconRadius = Integer.parseInt(themeInfo.get(XmlFileReadHandler.DEFAULTVARIABLEICONRADIUS));
                }
                sVariableiconradiusthemenum = themeInfo.get(XmlFileReadHandler.VARIABLEICONRADIUSTHEMENUM);
                if (themeInfo.get(XmlFileReadHandler.ROUNDICONRADIUS) != null) {
                    sRoundIconRadius = Integer.parseInt(themeInfo.get(XmlFileReadHandler.ROUNDICONRADIUS));
                }
                if (themeInfo.get(XmlFileReadHandler.VARIABLEICONMINRADIUS) != null) {
                    sVariableIconMinRadius = Integer.parseInt(themeInfo.get(XmlFileReadHandler.VARIABLEICONMINRADIUS));
                }
                if (themeInfo.get(XmlFileReadHandler.VARIABLEICONMAXRADIUS) != null) {
                    sVariableIconMaxRadius = Integer.parseInt(themeInfo.get(XmlFileReadHandler.VARIABLEICONMAXRADIUS));
                    sVariableIconMaxRadius2 = (sVariableIconMaxRadius * 60) / 45;
                }
                if (this.DEBUG) {
                    VLog.d(TAG, "sVariableiconradiusthemenum:" + sVariableiconradiusthemenum + " sRoundIconRadius:" + sRoundIconRadius + " sVariableIconMinRadius:" + sVariableIconMinRadius + " sVariableIconMaxRadius:" + sVariableIconMaxRadius + " sVariableIconMaxRadius2" + sVariableIconMaxRadius2);
                }
                String productName = FtBuild.getProductName();
                if (("PD1821".equals(productName) || "PD1821F_EX".equals(productName)) && isStandardShape && !themeInfo.containsKey(XmlFileReadHandler.SUPPORTICONRADUISCHANGE) && !themeInfo.containsKey(XmlFileReadHandler.ICONSNEEDREDRAW)) {
                    sThemeSupportIconRaduisChange = true;
                    sIconsNeedRedraw = true;
                }
            } catch (Exception e) {
                e = e;
                VLog.d(TAG, "read theme exception: " + e);
                this.sIconWithBgWidth = -1;
                this.sIconWithBgHeight = -1;
                this.sIconLeftOffset = -1;
                this.sIconTopOffset = -1;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private Bitmap drawableToBitmap(Drawable drawable) {
        int w = drawable.getIntrinsicWidth();
        int h = drawable.getIntrinsicHeight();
        if (w <= 0 || h <= 0) {
            VLog.w(TAG, "drawableToBitmap error : get drawable width and height error!");
            w = this.sIconWidth;
            h = this.sIconHeight;
        }
        if (this.sIconWidth > 0 && this.sIconHeight > 0 && w * h > this.sIconWidth * this.sIconHeight * 1.5d) {
            w = this.sIconWidth;
            h = this.sIconHeight;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmap = Bitmap.createBitmap(w, h, config);
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, w, h);
        drawable.draw(canvas);
        return bitmap;
    }

    static void computeOutlineRect(Bitmap bitmap, Rect rect) {
        int[] pixels = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(pixels, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int left = 0;
        int right = width;
        int top = 0;
        int bottom = height;
        boolean keepGoing = true;
        for (int i = 0; i < height && keepGoing; i++) {
            for (int j = 0; j < width && keepGoing; j++) {
                int alpha = Color.alpha(pixels[(width * i) + j]);
                if (alpha > sAlphaThreshold) {
                    top = i;
                    mTLPoint[0] = j;
                    mTLPoint[1] = i;
                    keepGoing = false;
                }
            }
        }
        boolean keepGoing2 = true;
        for (int i2 = 0; i2 < width && keepGoing2; i2++) {
            for (int j2 = 0; j2 < height && keepGoing2; j2++) {
                int alpha2 = Color.alpha(pixels[(width * j2) + i2]);
                if (alpha2 > sAlphaThreshold) {
                    left = i2;
                    mLTPoint[0] = i2;
                    mLTPoint[1] = j2;
                    keepGoing2 = false;
                }
            }
        }
        boolean keepGoing3 = true;
        for (int i3 = width - 1; i3 >= 0 && keepGoing3; i3--) {
            for (int j3 = 0; j3 < height && keepGoing3; j3++) {
                int alpha3 = Color.alpha(pixels[(width * j3) + i3]);
                if (alpha3 > sAlphaThreshold) {
                    right = i3;
                    mRTPoint[0] = i3;
                    mRTPoint[1] = j3;
                    keepGoing3 = false;
                }
            }
        }
        boolean keepGoing4 = true;
        for (int i4 = height - 1; i4 >= 0 && keepGoing4; i4--) {
            for (int j4 = 0; j4 <= width - 1 && keepGoing4; j4++) {
                int alpha4 = Color.alpha(pixels[(width * i4) + j4]);
                if (alpha4 > sAlphaThreshold) {
                    bottom = i4;
                    mBLPoint[0] = j4;
                    mBLPoint[1] = i4;
                    keepGoing4 = false;
                }
            }
        }
        rect.set(left, top, right, bottom);
    }

    private static int comfirmRadius(Bitmap bitmap) {
        int[] pixels = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(pixels, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] mTRPoint = new int[2];
        int[] mLBPoint = new int[2];
        int[] mRBPoint = new int[2];
        int[] mBRPoint = new int[2];
        boolean keepGoing = true;
        for (int i = 0; i < height && keepGoing; i++) {
            for (int j = width - 1; j >= 0 && keepGoing; j--) {
                int alpha = Color.alpha(pixels[(width * i) + j]);
                if (alpha > sAlphaThreshold) {
                    mTRPoint[0] = j;
                    mTRPoint[1] = i;
                    keepGoing = false;
                }
            }
        }
        boolean keepGoing2 = true;
        for (int i2 = 0; i2 < width && keepGoing2; i2++) {
            for (int j2 = height - 1; j2 >= 0 && keepGoing2; j2--) {
                int alpha2 = Color.alpha(pixels[(width * j2) + i2]);
                if (alpha2 > sAlphaThreshold) {
                    mLBPoint[0] = i2;
                    mLBPoint[1] = j2;
                    keepGoing2 = false;
                }
            }
        }
        boolean keepGoing3 = true;
        for (int i3 = width - 1; i3 >= 0 && keepGoing3; i3--) {
            for (int j3 = height - 1; j3 >= 0 && keepGoing3; j3--) {
                int alpha3 = Color.alpha(pixels[(width * j3) + i3]);
                if (alpha3 > sAlphaThreshold) {
                    mRBPoint[0] = i3;
                    mRBPoint[1] = j3;
                    keepGoing3 = false;
                }
            }
        }
        boolean keepGoing4 = true;
        for (int i4 = height - 1; i4 >= 0 && keepGoing4; i4--) {
            for (int j4 = width - 1; j4 >= 0 && keepGoing4; j4--) {
                int alpha4 = Color.alpha(pixels[(width * i4) + j4]);
                if (alpha4 > sAlphaThreshold) {
                    mBRPoint[0] = j4;
                    mBRPoint[1] = i4;
                    keepGoing4 = false;
                }
            }
        }
        int ltRadius = Math.max(Math.abs(mTLPoint[0] - mLTPoint[0]), Math.abs(mTLPoint[1] - mLTPoint[1]));
        int rtRadius = Math.max(Math.abs(mTRPoint[0] - mRTPoint[0]), Math.abs(mTRPoint[1] - mRTPoint[1]));
        int lbRadius = Math.max(Math.abs(mLBPoint[0] - mBLPoint[0]), Math.abs(mLBPoint[1] - mBLPoint[1]));
        int rbRadius = Math.max(Math.abs(mRBPoint[0] - mBRPoint[0]), Math.abs(mRBPoint[1] - mBRPoint[1]));
        int temRadius = Math.max(ltRadius, Math.max(rtRadius, Math.max(lbRadius, rbRadius)));
        return temRadius;
    }

    private static int computeRadius(int[] pixels, Bitmap bitmap, Rect rect, boolean maskOrBg) {
        int radiusX;
        int width = rect.width();
        int height = rect.height();
        if (width == 0 && height == 0) {
            width = bitmap.getWidth();
            height = bitmap.getHeight();
        }
        double[] diagonals = new double[2];
        boolean isSymmetrical = false;
        computeOutlineRect(bitmap, rect);
        computeDiagonals(diagonals, rect, pixels, bitmap);
        double d = (diagonals[0] + diagonals[1]) / 2.0d;
        if (Math.abs(diagonals[0] - diagonals[1]) < 10.0d) {
            isSymmetrical = true;
        }
        int radiusX2 = -1;
        int radiusY = -1;
        if (isSymmetrical) {
            int radiusX3 = Math.abs(mTLPoint[0] - mLTPoint[0]);
            int radiusY2 = Math.abs(mTLPoint[1] - mLTPoint[1]);
            int radius = Math.max(radiusX3, radiusY2);
            radiusX2 = radiusX3;
            radiusY = radiusY2;
            radiusX = radius;
        } else {
            int radius2 = comfirmRadius(bitmap);
            radiusX = radius2;
        }
        int iWidth = rect.width();
        int right = rect.height();
        float ratio = iWidth > right ? (rect.width() * 1.0f) / rect.height() : (rect.height() * 1.0f) / rect.width();
        if (ratio < 1.1f) {
            if (((radiusX < width / 2.7d && radiusX < height / 2.7d) || IconRoundAndBgRound(width, height, radiusX) || maskOrBg) && Math.abs(radiusX2 - radiusY) < 11) {
                return radiusX;
            }
            return -1;
        }
        return -1;
    }

    private static void computeDiagonals(double[] diagonals, Rect outline, int[] pixels, Bitmap bitmap) {
        int left = outline.left;
        int right = outline.right;
        int top = outline.top;
        int bottom = outline.bottom;
        int[] LTPoint = new int[2];
        int[] RTPoint = new int[2];
        int[] BRPoint = new int[2];
        int[] BLPoint = new int[2];
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] pixels2 = new int[width * height];
        bitmap.getPixels(pixels2, 0, width, 0, 0, width, height);
        int i = left;
        int j = top;
        while (true) {
            if (i >= right || j >= bottom) {
                break;
            }
            int alpha = (pixels2[(j * width) + i] >> 24) & 255;
            if (alpha > sAlphaThreshold) {
                LTPoint[0] = i;
                LTPoint[1] = j;
                break;
            } else {
                i++;
                j++;
            }
        }
        int i2 = right - 1;
        int j2 = bottom - 1;
        while (true) {
            if (i2 < left || j2 < top) {
                break;
            }
            int alpha2 = (pixels2[(j2 * width) + i2] >> 24) & 255;
            if (alpha2 > sAlphaThreshold) {
                BRPoint[0] = i2;
                BRPoint[1] = j2;
                break;
            } else {
                i2--;
                j2--;
            }
        }
        int i3 = right - 1;
        int j3 = top;
        while (true) {
            if (i3 < left || j3 >= bottom) {
                break;
            }
            int alpha3 = (pixels2[(j3 * width) + i3] >> 24) & 255;
            if (alpha3 > sAlphaThreshold) {
                RTPoint[0] = i3;
                RTPoint[1] = j3;
                break;
            } else {
                i3--;
                j3++;
            }
        }
        int i4 = left;
        int j4 = bottom - 1;
        while (true) {
            if (i4 >= right || j4 < top) {
                break;
            }
            int alpha4 = (pixels2[(j4 * width) + i4] >> 24) & 255;
            if (alpha4 > sAlphaThreshold) {
                BLPoint[0] = i4;
                BLPoint[1] = j4;
                break;
            } else {
                i4++;
                j4--;
            }
        }
        double diagonalP = Math.sqrt(((BRPoint[0] - LTPoint[0]) * (BRPoint[0] - LTPoint[0])) + ((BRPoint[1] - LTPoint[1]) * (BRPoint[1] - LTPoint[1])));
        double diagonalN = Math.sqrt(((BLPoint[0] - RTPoint[0]) * (BLPoint[0] - RTPoint[0])) + ((BLPoint[1] - RTPoint[1]) * (BLPoint[1] - RTPoint[1])));
        diagonals[0] = diagonalP;
        diagonals[1] = diagonalN;
    }

    private Bitmap createIconBitmap(Drawable srcIconDrawable, Context context, boolean haveBorder) throws Resources.NotFoundException {
        this.mContext = context;
        Bitmap iconBitmap = drawableToBitmap(srcIconDrawable);
        Rect iconRect = new Rect();
        computeOutlineRect(iconBitmap, iconRect);
        int iconRadius = getRadius(iconBitmap, iconRect);
        if (!this.sNeedRedraw) {
            Bitmap mOut = createNonDefalutBitmap(context, srcIconDrawable, iconRect, this.sMaskBitmap, this.sIconBg, 0.0f, iconRadius);
            return mOut;
        }
        if (getSupportIconRaduisChange() && isStandardShape && iconRadius == 0) {
            if ((iconBitmap.getWidth() == 198 || iconBitmap.getWidth() == 136) && ((this.sMaskBitmap.getWidth() == 198 || this.sMaskBitmap.getWidth() == 184 || this.sMaskBitmap.getWidth() == 136) && iconBitmap.getWidth() - iconRect.width() > 20)) {
                Bitmap mOut2 = createThemePackageBitmap(iconBitmap, haveBorder);
                return mOut2;
            }
        }
        Bitmap mOut3 = createNormalBitmap(context, iconBitmap, srcIconDrawable, iconRect, drawableToBitmap(this.sIconBg), iconRadius, haveBorder);
        return mOut3;
    }

    private Bitmap createThemePackageBitmap(Bitmap iconBitmap, boolean haveBorder) {
        Bitmap iconBitmap2 = Bitmap.createScaledBitmap(iconBitmap, this.sMaskBitmap.getWidth(), this.sMaskBitmap.getHeight(), true);
        Bitmap clipBitmap = Bitmap.createBitmap(iconBitmap2.getWidth(), iconBitmap2.getHeight(), iconBitmap2.getConfig());
        Canvas canvas = new Canvas(clipBitmap);
        Paint paint = new Paint();
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        canvas.setBitmap(clipBitmap);
        canvas.save();
        canvas.drawBitmap(this.sMaskBitmap, 0.0f, 0.0f, paint);
        canvas.restore();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(iconBitmap2, 0.0f, 0.0f, paint);
        if (haveBorder) {
            canvas.setBitmap(clipBitmap);
            Paint borderPaint = new Paint();
            borderPaint.setColor(-1184275);
            borderPaint.setStyle(Paint.Style.STROKE);
            borderPaint.setStrokeWidth(sIconBorderWidth);
            borderPaint.setAntiAlias(true);
            if (this.sIconBorderBitmap != null) {
                canvas.drawBitmap(this.sIconBorderBitmap, 0.0f, 0.0f, borderPaint);
            }
        }
        return clipBitmap;
    }

    private static int getRadius(Bitmap iconBitmap, Rect iconRect, boolean maskOrBg) {
        int[] iconPixels = new int[iconBitmap.getWidth() * iconBitmap.getHeight()];
        iconBitmap.getPixels(iconPixels, 0, iconBitmap.getWidth(), 0, 0, iconBitmap.getWidth(), iconBitmap.getHeight());
        return computeRadius(iconPixels, iconBitmap, iconRect, maskOrBg);
    }

    private static int getRadius(Bitmap iconBitmap, Rect iconRect) {
        return getRadius(iconBitmap, iconRect, false);
    }

    private Bitmap createNormalBitmap(Context context, Bitmap iconBitmap, Drawable srcIconDrawable, Rect iconRect, Bitmap iconBgBitmap, int iconRadius, boolean haveBorder) {
        int[] iconBgCenter;
        Bitmap iconBitmap2;
        Bitmap finalIcon;
        Drawable srcIconDrawable2 = srcIconDrawable;
        Canvas canvas = new Canvas();
        int canvasStatus1 = canvas.save();
        Paint mPaint = new Paint(1);
        int[] iconCenter = new int[2];
        int[] iconBgCenter2 = new int[2];
        int[] maskCenter = new int[2];
        if (iconRadius == -1) {
            getRadius(iconBitmap, iconRect);
        }
        if (iconRadius == -1) {
            float scale = ((this.sMaskRect.width() * 1.0f) / this.sMaskBitmap.getWidth()) * 0.85f;
            iconBgCenter = iconBgCenter2;
            Bitmap icon = Bitmap.createBitmap((int) (iconBgBitmap.getWidth() * scale), (int) (iconBgBitmap.getHeight() * scale), Bitmap.Config.ARGB_8888);
            canvas.setBitmap(icon);
            this.sOldBounds.set(srcIconDrawable.getBounds());
            srcIconDrawable2.setBounds(0, 0, (int) (this.sMaskBitmap.getWidth() * scale), (int) (this.sMaskBitmap.getHeight() * scale));
            srcIconDrawable2.draw(canvas);
            srcIconDrawable2.setBounds(this.sOldBounds);
            if (this.DEBUG) {
                VLog.d(TAG, "createNormalBitmap scale = " + scale + " createNormalBitmap sOldBounds = " + this.sOldBounds);
            }
            computeOutlineRect(icon, iconRect);
            iconCenter[0] = iconRect.left + (iconRect.width() / 2);
            iconCenter[1] = iconRect.top + (iconRect.height() / 2);
            maskCenter[0] = this.sMaskRect.left + (this.sMaskRect.width() / 2);
            maskCenter[1] = this.sMaskRect.top + (this.sMaskRect.height() / 2);
            int offsetX = iconCenter[0] - maskCenter[0];
            int offsetY = iconCenter[1] - maskCenter[1];
            finalIcon = Bitmap.createBitmap(this.sMaskBitmap.getWidth(), this.sMaskBitmap.getHeight(), Bitmap.Config.ARGB_8888);
            canvas.restoreToCount(canvasStatus1);
            canvas.setBitmap(finalIcon);
            canvas.drawBitmap(icon, 0.0f, 0.0f, mPaint);
            mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.drawBitmap(this.sMaskBitmap, offsetX, offsetY, mPaint);
        } else {
            iconBgCenter = iconBgCenter2;
            float scaleX = (this.sIconBgRect.width() * sIconZoomFactor) / iconRect.width();
            float scaleY = (this.sIconBgRect.height() * sIconZoomFactor) / iconRect.height();
            if ((iconRadius * scaleX > this.sIconBgRadius || iconRadius * scaleY > this.sIconBgRadius) && sVariableIconRadius != sVariableIconMaxRadius) {
                iconBitmap2 = restoreBitmap(iconBitmap);
                srcIconDrawable2 = new BitmapDrawable(context.getResources(), iconBitmap2);
            } else {
                iconBitmap2 = iconBitmap;
            }
            Bitmap icon2 = Bitmap.createBitmap((int) (iconBitmap2.getWidth() * scaleX), (int) (iconBitmap2.getHeight() * scaleY), Bitmap.Config.ARGB_8888);
            canvas.setBitmap(icon2);
            this.sOldBounds.set(srcIconDrawable2.getBounds());
            if (this.DEBUG) {
                VLog.d(TAG, "createNormalBitmap scaleX = " + scaleX + " scaleY = " + scaleY + " createNormalBitmap sOldBounds = " + this.sOldBounds);
            }
            srcIconDrawable2.setBounds(0, 0, (int) (iconBitmap2.getWidth() * scaleX), (int) (iconBitmap2.getHeight() * scaleY));
            srcIconDrawable2.draw(canvas);
            srcIconDrawable2.setBounds(this.sOldBounds);
            computeOutlineRect(icon2, iconRect);
            iconCenter[0] = iconRect.left + (iconRect.width() / 2);
            iconCenter[1] = iconRect.top + (iconRect.height() / 2);
            maskCenter[0] = this.sMaskRect.left + (this.sMaskRect.width() / 2);
            maskCenter[1] = this.sMaskRect.top + (this.sMaskRect.height() / 2);
            int offsetX2 = maskCenter[0] - iconCenter[0];
            int offsetY2 = maskCenter[1] - iconCenter[1];
            Bitmap finalIcon2 = Bitmap.createBitmap(this.sMaskBitmap.getWidth(), this.sMaskBitmap.getHeight(), Bitmap.Config.ARGB_8888);
            canvas.restoreToCount(canvasStatus1);
            canvas.setBitmap(finalIcon2);
            canvas.drawBitmap(this.sMaskBitmap, 0.0f, 0.0f, mPaint);
            mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(icon2, offsetX2, offsetY2, mPaint);
            finalIcon = finalIcon2;
        }
        computeOutlineRect(finalIcon, iconRect);
        iconCenter[0] = iconRect.left + (iconRect.width() / 2);
        iconCenter[1] = iconRect.top + (iconRect.height() / 2);
        iconBgCenter[0] = this.sIconBgRect.left + (this.sIconBgRect.width() / 2);
        iconBgCenter[1] = this.sIconBgRect.top + (this.sIconBgRect.height() / 2);
        int offsetX3 = iconBgCenter[0] - iconCenter[0];
        int offsetX4 = iconBgCenter[1];
        int offsetY3 = offsetX4 - iconCenter[1];
        Bitmap mOut = Bitmap.createBitmap(iconBgBitmap.getWidth(), iconBgBitmap.getHeight(), Bitmap.Config.ARGB_8888);
        canvas.restoreToCount(canvasStatus1);
        canvas.setBitmap(mOut);
        mPaint.reset();
        mPaint.setAntiAlias(true);
        mPaint.setFilterBitmap(true);
        if (iconRadius != -1) {
            canvas.drawBitmap(finalIcon, offsetX3, offsetY3, mPaint);
        } else {
            canvas.drawBitmap(iconBgBitmap, 0.0f, 0.0f, mPaint);
            canvas.drawBitmap(finalIcon, offsetX3, offsetY3, mPaint);
        }
        if (VivoTheme.isMonster() && this.sIconMonsterBorderBitmap != null) {
            return getMonsterBitmap(mOut);
        }
        if (haveBorder) {
            canvas.restoreToCount(canvasStatus1);
            canvas.setBitmap(mOut);
            Paint paint = new Paint();
            paint.setColor(-1184275);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(sIconBorderWidth);
            paint.setAntiAlias(true);
            if (this.sIconBorderBitmap != null) {
                canvas.drawBitmap(this.sIconBorderBitmap, 0.0f, 0.0f, paint);
            }
        }
        return mOut;
    }

    public Bitmap getMonsterBitmap(Bitmap srcBitmap) {
        if (sVariableIconRadius == sVariableIconMaxRadius) {
        }
        Bitmap srcBitmap2 = scaleBitmap(srcBitmap, 0.91f);
        Bitmap mOut = Bitmap.createBitmap(198, 198, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas();
        canvas.setBitmap(mOut);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        canvas.drawBitmap(this.sIconMonsterBorderBitmap, 0.0f, 0.0f, paint);
        canvas.translate(9, 9);
        canvas.drawBitmap(srcBitmap2, 0.0f, 0.0f, paint);
        return mOut;
    }

    private Bitmap scaleBitmap(Bitmap origin, float ratio) {
        if (origin == null) {
            return null;
        }
        int width = origin.getWidth();
        int height = origin.getHeight();
        Matrix matrix = new Matrix();
        matrix.preScale(ratio, ratio);
        Bitmap newBM = Bitmap.createBitmap(origin, 0, 0, width, height, matrix, true);
        if (newBM.equals(origin)) {
            return newBM;
        }
        origin.recycle();
        return newBM;
    }

    private Bitmap restoreBitmap(Bitmap bitmap) {
        int[] pixels = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(pixels, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        for (int i = 0; i < height; i++) {
            int j = 0;
            while (true) {
                if (j < width / 2) {
                    int alpha = Color.alpha(pixels[(width * i) + j]);
                    if (alpha <= 200) {
                        j++;
                    } else {
                        int index = j;
                        if (j + 3 < width) {
                            index = j + 3;
                        }
                        int color = pixels[(width * i) + index];
                        for (int k = 0; k < index; k++) {
                            pixels[(width * i) + k] = color;
                        }
                    }
                }
            }
        }
        for (int i2 = 0; i2 < height; i2++) {
            int j2 = width - 1;
            while (true) {
                if (j2 >= width / 2) {
                    int alpha2 = Color.alpha(pixels[(width * i2) + j2]);
                    if (alpha2 <= 200) {
                        j2--;
                    } else {
                        int index2 = j2;
                        if (j2 - 3 > 0) {
                            index2 = j2 - 3;
                        }
                        int color2 = pixels[(width * i2) + index2];
                        for (int k2 = width - 1; k2 > index2; k2--) {
                            pixels[(width * i2) + k2] = color2;
                        }
                    }
                }
            }
        }
        return Bitmap.createBitmap(pixels, width, height, Bitmap.Config.ARGB_8888);
    }

    private Bitmap createNonDefalutBitmap(Context context, Drawable srcIcon, Rect iconRect, Bitmap maskBitmap, Drawable iconBg, float scale, float iconRadius) throws Resources.NotFoundException {
        float factScale;
        Bitmap maskedBitmap = Bitmap.createBitmap(this.sIconBgWidth, this.sIconBgHeight, Bitmap.Config.ARGB_8888);
        Canvas maskCanvas = new Canvas();
        maskCanvas.setBitmap(maskedBitmap);
        float maskWidthScale = (this.sIconBgWidth * 1.0f) / maskBitmap.getWidth();
        float maskHeightScale = (this.sIconBgWidth * 1.0f) / maskBitmap.getHeight();
        Rect maskRect = new Rect();
        maskRect.set((int) (this.sMaskRect.left * maskWidthScale), (int) (this.sMaskRect.top * maskHeightScale), (int) (this.sMaskRect.right * maskWidthScale), (int) (this.sMaskRect.bottom * maskHeightScale));
        if (this.sMaskRect.width() * maskWidthScale > this.sIconWithBgWidth && this.sMaskRect.height() * maskHeightScale > this.sIconWithBgHeight) {
            int left = ((this.sIconBgWidth - this.sIconWithBgWidth) / 2) + this.sIconLeftOffset;
            int top = ((this.sIconBgHeight - this.sIconWithBgHeight) / 2) + this.sIconTopOffset;
            maskRect.set(left, top, this.sIconWithBgWidth + left, this.sIconWithBgHeight + top);
        }
        float scale2 = iconRadius != -1.0f ? scale > 0.0f ? scale : 1.1f : scale > 0.0f ? scale : 0.85f;
        if (scale2 == 1.05d) {
            factScale = Math.max((maskRect.height() * scale2) / iconRect.height(), (maskRect.width() * scale2) / iconRect.width());
        } else {
            factScale = Math.min((maskRect.height() * scale2) / iconRect.height(), (maskRect.width() * scale2) / iconRect.width());
        }
        float marginLeft = ((maskRect.width() / 2) + maskRect.left) - (((iconRect.width() / 2) + iconRect.left) * factScale);
        float marginTop = ((maskRect.height() / 2) + maskRect.top) - (((iconRect.height() / 2) + iconRect.top) * factScale);
        Bitmap iconBitmap = drawableToBitmap(srcIcon);
        int iconWidth = iconBitmap.getWidth();
        int iconHeight = iconBitmap.getHeight();
        if (this.DEBUG) {
            VLog.d(TAG, "createNonDefalutBitmap factScale = " + factScale + " createNonDefalutBitmap iconWidth = " + iconWidth + " iconHeight = " + iconHeight);
        }
        float targetWidth = iconWidth * factScale;
        float targetHeight = iconHeight * factScale;
        this.sOldBounds.set(srcIcon.getBounds());
        srcIcon.setBounds((int) marginLeft, (int) marginTop, (int) Math.ceil(marginLeft + targetWidth), (int) Math.ceil(marginTop + targetHeight));
        srcIcon.draw(maskCanvas);
        srcIcon.setBounds(this.sOldBounds);
        Matrix matrix = new Matrix();
        Paint paint = new Paint(1);
        matrix.postScale(maskWidthScale, maskHeightScale);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        maskCanvas.drawBitmap(maskBitmap, matrix, paint);
        Bitmap bitmap = Bitmap.createBitmap(this.sIconTextureWidth, this.sIconTextureHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas();
        canvas.setBitmap(bitmap);
        int left2 = (this.sIconTextureWidth - this.sIconBgWidth) / 2;
        int top2 = (this.sIconTextureHeight - this.sIconBgHeight) / 2;
        this.sOldBounds.set(iconBg.getBounds());
        iconBg.setBounds(left2, top2, this.sIconBgWidth + left2, this.sIconBgHeight + top2);
        iconBg.draw(canvas);
        iconBg.setBounds(this.sOldBounds);
        canvas.drawBitmap(maskedBitmap, left2, top2, (Paint) null);
        Drawable iconBorder = context.getResources().getDrawable(50465065);
        iconBorder.setBounds(left2, top2, this.sIconBgWidth + left2, this.sIconBgHeight + top2);
        iconBorder.draw(canvas);
        canvas.setBitmap(null);
        maskCanvas.setBitmap(null);
        maskedBitmap.recycle();
        return bitmap;
    }

    private static boolean isActivePix(int color) {
        if (color >= 0) {
            return false;
        }
        return true;
    }

    private static int[] getFitableRector(int xStart, int yStart, int LRdirection, int TBdirection, boolean rowFirst, int[] pix, int width, int height) {
        int xEnd = 0;
        int yEnd = 0;
        boolean sXIncrementally = false;
        boolean sYIncrementally = false;
        int[] rector = new int[2];
        if (LRdirection != 1001 || TBdirection != 1003) {
            if (LRdirection != 1001 || TBdirection != 1004) {
                if (LRdirection == 1002 && TBdirection == 1003) {
                    xEnd = 0;
                    yEnd = height;
                    sXIncrementally = false;
                    sYIncrementally = true;
                } else if (LRdirection == 1002 && TBdirection == 1004) {
                    xEnd = 0;
                    yEnd = 0;
                    sXIncrementally = false;
                    sYIncrementally = false;
                }
            } else {
                xEnd = width;
                yEnd = 0;
                sXIncrementally = true;
                sYIncrementally = false;
            }
        } else {
            xEnd = width;
            yEnd = height;
            sXIncrementally = true;
            sYIncrementally = true;
        }
        boolean sFetch = false;
        if (rowFirst) {
            if (sXIncrementally) {
                for (int x = xStart; x < xEnd; x++) {
                    if (sYIncrementally) {
                        int y = yStart;
                        while (true) {
                            if (y >= yEnd) {
                                break;
                            }
                            if (!isActivePix(pix[(y * width) + x])) {
                                y++;
                            } else {
                                rector[0] = x;
                                rector[1] = y;
                                sFetch = true;
                                break;
                            }
                        }
                    } else {
                        int y2 = yStart;
                        while (true) {
                            if (y2 < yEnd) {
                                break;
                            }
                            if (isActivePix(pix[(y2 * width) + x])) {
                                rector[0] = x;
                                rector[1] = y2;
                                sFetch = true;
                                break;
                            }
                            y2--;
                        }
                    }
                    if (sFetch) {
                        break;
                    }
                }
            } else {
                for (int x2 = xStart; x2 >= xEnd; x2--) {
                    if (sYIncrementally) {
                        int y3 = yStart;
                        while (true) {
                            if (y3 >= yEnd) {
                                break;
                            }
                            if (!isActivePix(pix[(y3 * width) + x2])) {
                                y3++;
                            } else {
                                rector[0] = x2;
                                rector[1] = y3;
                                sFetch = true;
                                break;
                            }
                        }
                    } else {
                        int y4 = yStart;
                        while (true) {
                            if (y4 < yEnd) {
                                break;
                            }
                            if (isActivePix(pix[(y4 * width) + x2])) {
                                rector[0] = x2;
                                rector[1] = y4;
                                sFetch = true;
                                break;
                            }
                            y4--;
                        }
                    }
                    if (sFetch) {
                        break;
                    }
                }
            }
        } else if (sYIncrementally) {
            for (int y5 = yStart; y5 < yEnd; y5++) {
                if (sXIncrementally) {
                    int x3 = xStart;
                    while (true) {
                        if (x3 >= xEnd) {
                            break;
                        }
                        if (!isActivePix(pix[(y5 * width) + x3])) {
                            x3++;
                        } else {
                            rector[0] = x3;
                            rector[1] = y5;
                            sFetch = true;
                            break;
                        }
                    }
                } else {
                    int x4 = xStart;
                    while (true) {
                        if (x4 < xEnd) {
                            break;
                        }
                        if (isActivePix(pix[(y5 * width) + x4])) {
                            rector[0] = x4;
                            rector[1] = y5;
                            sFetch = true;
                            break;
                        }
                        x4--;
                    }
                }
                if (sFetch) {
                    break;
                }
            }
        } else {
            for (int y6 = yStart; y6 >= yEnd; y6--) {
                if (sXIncrementally) {
                    int x5 = xStart;
                    while (true) {
                        if (x5 >= xEnd) {
                            break;
                        }
                        if (!isActivePix(pix[(y6 * width) + x5])) {
                            x5++;
                        } else {
                            rector[0] = x5;
                            rector[1] = y6;
                            sFetch = true;
                            break;
                        }
                    }
                } else {
                    int x6 = xStart;
                    while (true) {
                        if (x6 < xEnd) {
                            break;
                        }
                        if (isActivePix(pix[(y6 * width) + x6])) {
                            rector[0] = x6;
                            rector[1] = y6;
                            sFetch = true;
                            break;
                        }
                        x6--;
                    }
                }
                if (sFetch) {
                    break;
                }
            }
        }
        return rector;
    }

    private void clearInitFlags(int themeId) {
        if (this.DEBUG) {
            VLog.d(TAG, "clearInitFlags");
        }
        this.sInit = false;
        this.sMaskBitmap = null;
        this.sIconBg = null;
        mOldThemeId = themeId;
        this.sIconWidth = -1;
        this.sIconHeight = -1;
        sVariableIconMinRadius = -1;
        sVariableIconMaxRadius = -1;
    }

    public Bitmap getCloneBitmap(Drawable drawable, Context context) {
        return getCloneBitmap(drawable, context, true);
    }

    public Bitmap getCloneBitmap(Drawable drawable, Context context, boolean themeRelated) throws IOException {
        Bitmap sourceBitmap;
        float finalScaleHeight;
        float left;
        float finalScaleWidth;
        if (drawable == null) {
            context.getResources();
            return drawableToBitmap(Resources.getSystem().getDrawable(17301651));
        }
        Bitmap cloneFlagBitmap = null;
        variableIconInit(context);
        if (isStandardShape) {
            if (themeRelated) {
                cloneFlagBitmap = BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/clone_flag_normal.png");
            }
            if (cloneFlagBitmap == null) {
                cloneFlagBitmap = BitmapFactory.decodeResource(context.getResources(), 50464723);
            }
        } else {
            cloneFlagBitmap = BitmapFactory.decodeResource(context.getResources(), 50464724);
        }
        int width = cloneFlagBitmap.getWidth();
        int height = cloneFlagBitmap.getHeight();
        if (themeRelated) {
            Bitmap sourceBitmap2 = createRedrawIconBitmap(drawable, false);
            sourceBitmap = sourceBitmap2;
        } else {
            Bitmap sourceBitmap3 = drawableToBitmap(drawable);
            sourceBitmap = sourceBitmap3;
        }
        int x = sourceBitmap.getWidth();
        int y = sourceBitmap.getHeight();
        float srcOffset = getVisibleOffset(sourceBitmap);
        float f = x - srcOffset;
        float f2 = y - srcOffset;
        float scaleWidth = x / width;
        float scaleHeight = y / height;
        int visibleCloneWidth = getVisibleOffset(cloneFlagBitmap);
        float cloneOffsetWidth = (width - visibleCloneWidth) * scaleWidth;
        float cloneOffsetHeight = (height - visibleCloneWidth) * scaleHeight;
        float finalScaleWidth2 = ((width * scaleWidth) * (srcOffset / (x - cloneOffsetWidth))) / width;
        float finalScaleHeight2 = ((height * scaleHeight) * (srcOffset / (y - cloneOffsetHeight))) / height;
        float left2 = 0.5f;
        float top = 0.0f;
        if (getAlienIconAndRaduisChange() && themeRelated) {
            if (sVariableIconRadius == sVariableIconMaxRadius) {
                left2 = 0.0f;
            }
            if (!isIqooNewTheme()) {
                finalScaleHeight = finalScaleHeight2;
                left = left2;
                finalScaleWidth = finalScaleWidth2;
            } else if (sVariableIconRadius == sVariableIconMaxRadius) {
                top = 3.0f;
                finalScaleHeight = 1.0f;
                left = -1.5f;
                finalScaleWidth = 1.0f;
            } else if (sVariableIconRadius == sDefaultVariableIconRadius) {
                finalScaleHeight = 1.0f;
                left = left2;
                finalScaleWidth = 1.0f;
            } else {
                top = 0.0f;
                finalScaleHeight = 1.0f;
                left = 1.5f;
                finalScaleWidth = 1.0f;
            }
        } else {
            finalScaleHeight = finalScaleHeight2;
            left = 0.5f;
            finalScaleWidth = finalScaleWidth2;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(finalScaleWidth, finalScaleHeight);
        Bitmap cloneFlagBitmap2 = Bitmap.createBitmap(cloneFlagBitmap, 0, 0, width, height, matrix, true);
        Bitmap newbit = Bitmap.createBitmap(x, y, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(newbit);
        canvas.save();
        Paint paint = new Paint();
        canvas.drawBitmap(sourceBitmap, 0.0f, 0.0f, paint);
        canvas.drawBitmap(cloneFlagBitmap2, left, top, paint);
        cloneFlagBitmap2.recycle();
        canvas.restore();
        if (getSupportIconRaduisChange() && themeRelated && this.sMaskBitmap != null && !isIqooNewTheme()) {
            Bitmap finalIcon = Bitmap.createBitmap(this.sMaskBitmap.getWidth(), this.sMaskBitmap.getHeight(), Bitmap.Config.ARGB_8888);
            canvas.setBitmap(finalIcon);
            canvas.drawBitmap(this.sMaskBitmap, 0.0f, 0.0f, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(newbit, 0.0f, 0.0f, paint);
            return finalIcon;
        }
        return newbit;
    }

    private boolean isIqooNewTheme() {
        return ("PD1824".equals(sProductName) || "PD1916".equals(sProductName) || "PD1922".equals(sProductName) || "PD1936".equals(sProductName)) && getAlienIconAndRaduisChange();
    }

    private int getVisibleOffset(Bitmap toMeasure) {
        int dWidht = toMeasure.getWidth();
        int dHeight = toMeasure.getHeight();
        int[] pix = new int[dWidht * dHeight];
        toMeasure.getPixels(pix, 0, dWidht, 0, 0, dWidht, dHeight);
        int[] offsetX = getFitableRector(dWidht - 1, dHeight - 1, 1002, 1004, false, pix, dWidht, dHeight);
        return Math.max(offsetX[0], offsetX[1]);
    }

    private boolean isExport() {
        return SystemProperties.get("ro.vivo.product.overseas", MediaMetrics.Value.NO).equals(MediaMetrics.Value.YES);
    }

    public static boolean isOpenThemeStyle() throws ParserConfigurationException, SAXException, IOException {
        String xmlPath = VivoTheme.getThemePath() + "description.xml";
        File xmlFile = new File(xmlPath);
        if (!xmlFile.exists()) {
            return false;
        }
        try {
            InputStream mInputStream = new FileInputStream(xmlFile);
            SAXParserFactory mFactory = SAXParserFactory.newInstance();
            SAXParser parser = mFactory.newSAXParser();
            XmlFileReadHandler mXmlFileReadHandler = new XmlFileReadHandler();
            parser.parse(mInputStream, mXmlFileReadHandler);
            HashMap<String, String> themeInfo = mXmlFileReadHandler.getThemeInfo();
            boolean openTheme = Boolean.parseBoolean(themeInfo.get(RcsContactPresenceTuple.TUPLE_BASIC_STATUS_OPEN));
            return openTheme;
        } catch (Exception e) {
            return false;
        }
    }

    private static int getFactIconSize(Bitmap bitmap, int direction) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int[] pix = new int[width * height];
        bitmap.getPixels(pix, 0, width, 0, 0, width, height);
        int size = 0;
        if (direction == 1001) {
            for (int x = 0; x < width; x++) {
                int y = 0;
                while (true) {
                    if (y >= height) {
                        break;
                    }
                    if (!isActivePix(pix[(y * width) + x])) {
                        y++;
                    } else {
                        size = x;
                        break;
                    }
                }
            }
        } else if (direction == 1002) {
            for (int x2 = width - 1; x2 >= 0; x2--) {
                int y2 = 0;
                while (true) {
                    if (y2 >= height) {
                        break;
                    }
                    if (!isActivePix(pix[(y2 * width) + x2])) {
                        y2++;
                    } else {
                        size = x2;
                        break;
                    }
                }
            }
        } else if (direction == 1003) {
            for (int y3 = 0; y3 < height; y3++) {
                int x3 = 0;
                while (true) {
                    if (y3 < width) {
                        try {
                            if (!isActivePix(pix[(y3 * width) + x3])) {
                                x3++;
                            } else {
                                size = y3;
                                break;
                            }
                        } catch (Exception e) {
                        }
                    }
                }
            }
        } else if (direction == 1004) {
            for (int y4 = height - 1; y4 >= 0; y4--) {
                int x4 = 0;
                while (true) {
                    if (x4 < width) {
                        try {
                            if (!isActivePix(pix[(y4 * width) + x4])) {
                                x4++;
                            } else {
                                size = y4;
                                break;
                            }
                        } catch (Exception e2) {
                        }
                    }
                }
            }
        }
        return size;
    }

    private Bitmap createIconMask() {
        Bitmap defaultMask;
        Paint bitmapPaint = new Paint();
        bitmapPaint.setColor(-16777216);
        bitmapPaint.setStyle(Paint.Style.FILL);
        bitmapPaint.setAntiAlias(true);
        bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        if (sVariableIconRadius == sDefaultVariableIconRadius && new File(VivoTheme.getThemePath() + "launcher/icon_bg_default.png").exists() && (defaultMask = BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/icon_mask_two.png")) != null) {
            return defaultMask;
        }
        if (sVariableIconRadius == sVariableIconMaxRadius && getAlienIconAndRaduisChange()) {
            float radius = sRoundIconRadius;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/icon_mask.png", options);
            int w = options.outWidth;
            Bitmap bm = Bitmap.createBitmap(w, w, Bitmap.Config.ARGB_8888);
            Canvas c = new Canvas(bm);
            Path path = new Path();
            path.addCircle(w / 2, w / 2, radius, Path.Direction.CW);
            c.drawPath(path, bitmapPaint);
            return bm;
        }
        Bitmap bitmap = BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/icon_bg_one.png");
        return createClipBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), sVariableIconMaxRadius2, (sVariableIconMaxRadius2 * sVariableIconRadius) / sVariableIconMaxRadius, bitmapPaint);
    }

    private Bitmap createIconBg() {
        Bitmap defaultBg;
        Paint bitmapPaint = new Paint();
        bitmapPaint.setColor(Color.rgb(255, 255, 255));
        bitmapPaint.setStyle(Paint.Style.FILL);
        bitmapPaint.setAntiAlias(true);
        bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        if (sVariableIconRadius == sDefaultVariableIconRadius && (defaultBg = BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/icon_bg_default.png")) != null) {
            return defaultBg;
        }
        if (sVariableIconRadius == sVariableIconMaxRadius && getAlienIconAndRaduisChange()) {
            float radius = sRoundIconRadius;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/icon_mask.png", options);
            int w = options.outWidth;
            Bitmap bm = Bitmap.createBitmap(w, w, Bitmap.Config.ARGB_8888);
            Canvas c = new Canvas(bm);
            Path path = new Path();
            path.addCircle(w / 2, w / 2, radius, Path.Direction.CW);
            c.drawPath(path, bitmapPaint);
            return bm;
        }
        Bitmap bitmap = BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/icon_bg_one.png");
        return createClipBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), sVariableIconMaxRadius2, (sVariableIconMaxRadius2 * sVariableIconRadius) / sVariableIconMaxRadius, bitmapPaint);
    }

    private Bitmap createMonsterBorder() {
        Bitmap monsterBorder;
        Paint bitmapPaint = new Paint();
        bitmapPaint.setAntiAlias(true);
        bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        if (sVariableIconRadius == sDefaultVariableIconRadius && (monsterBorder = BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/monster_icon_border.png")) != null) {
            return monsterBorder;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/icon_mask.png", options);
        int w = options.outWidth;
        Bitmap bm = Bitmap.createBitmap(w, w, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bm);
        Path path = new Path();
        if (sVariableIconRadius == sVariableIconMaxRadius) {
            path.addCircle(w / 2, w / 2, sRoundIconRadius, Path.Direction.CW);
            bitmapPaint.setShader(new LinearGradient(28.0f, 28.0f, 170.0f, 170.0f, -921103, -4868683, Shader.TileMode.CLAMP));
            bitmapPaint.setStyle(Paint.Style.STROKE);
            bitmapPaint.setStrokeWidth(2.0f);
            bitmapPaint.setAntiAlias(true);
            c.drawPath(path, bitmapPaint);
            return bm;
        }
        if (this.mClipPath != null) {
            c.translate(w / 2, w / 2);
            bitmapPaint.setShader(new LinearGradient(35 - (w / 2), 35 - (w / 2), 163 - (w / 2), 163 - (w / 2), -921103, -4868683, Shader.TileMode.CLAMP));
            bitmapPaint.setStyle(Paint.Style.STROKE);
            bitmapPaint.setStrokeWidth(2.0f);
            bitmapPaint.setAntiAlias(true);
            c.drawPath(this.mClipPath, bitmapPaint);
            return bm;
        }
        return null;
    }

    public static void getMinAndMaxRadius(Context context) {
        String icon_mask = VivoTheme.getThemePath() + "launcher/icon_mask.png";
        Bitmap temap = BitmapFactory.decodeFile(icon_mask);
        int iconSize = (int) context.getResources().getDimension(51118400);
        Bitmap temap2 = Bitmap.createScaledBitmap(temap, iconSize, iconSize, true);
        Rect rect = new Rect();
        sVariableIconMinRadius = getRadius(temap2, rect, true);
        sVariableIconMaxRadius = (rect.width() / 2) + 1;
        sVariableIconMaxRadius2 = (sVariableIconMaxRadius * 60) / 45;
        VLog.d(TAG, "sVariableIconMinRadius = " + sVariableIconMinRadius + " sVariableIconMaxRadius = " + sVariableIconMaxRadius + " sVariableIconMaxRadius2 = " + sVariableIconMaxRadius2);
        temap2.recycle();
    }

    public static Rect getMaskRect() {
        Bitmap bitmap = BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/icon_mask.png");
        Rect rect = new Rect();
        if (bitmap != null) {
            getRadius(bitmap, rect);
        }
        return rect;
    }

    private static boolean IconRoundAndBgRound(int iconWidth, int iconHeight, int radius) {
        if (iconWidth == 0 || iconHeight == 0 || !getSupportIconRaduisChange() || radius <= iconWidth * 0.5d * 0.8d || radius <= iconHeight * 0.5d * 0.8d || radius >= iconWidth * 0.5d || sVariableIconRadius <= sDefaultMaskRect.width() * 0.5d) {
            return false;
        }
        return true;
    }

    public int getRaduisNum(Context context) {
        String variableIconsRaduis = "variable_icons_raduis";
        try {
            if (sVariableiconradiusthemenum != null && !"null".equals(sVariableiconradiusthemenum)) {
                variableIconsRaduis = "variable_icons_raduis" + sVariableiconradiusthemenum;
            }
            if (sVariableIconMinRadius == -1 || sVariableIconMaxRadius == -1) {
                getMinAndMaxRadius(context);
            }
            int raduisNum = Settings.System.getInt(context.getContentResolver(), variableIconsRaduis, sDefaultVariableIconRadius);
            if (raduisNum < sVariableIconMinRadius) {
                return sVariableIconMinRadius;
            }
            if (raduisNum > sVariableIconMaxRadius) {
                return sVariableIconMaxRadius;
            }
            return raduisNum;
        } catch (Exception e) {
            VLog.e(TAG, "getRaduisNum() Exception", e);
            return sVariableIconMinRadius;
        }
    }

    public static boolean themePackageIconNeedRedraw() throws IOException {
        if (!isStandardShape) {
            initStandardShape();
        }
        return sIconsNeedRedraw;
    }

    private static void variableIconInit(Context context) throws IOException {
        initStandardShape();
        variableIconInitFlag = true;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:67:0x0094
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private static void initStandardShape() throws java.io.IOException {
        /*
            java.lang.String r0 = "iconsneedredraw"
            java.lang.String r1 = "supporticonraduischange"
            java.lang.String r2 = "1"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = com.vivo.content.VivoTheme.getThemePath()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = "launcher/iconsize.xml"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.io.File r4 = new java.io.File
            r4.<init>(r3)
            boolean r5 = r4.exists()
            if (r5 != 0) goto L2a
            return
        L2a:
            r5 = 0
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            r6.<init>(r4)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            r5 = r6
            javax.xml.parsers.SAXParserFactory r6 = javax.xml.parsers.SAXParserFactory.newInstance()     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            javax.xml.parsers.SAXParser r7 = r6.newSAXParser()     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            com.vivo.content.XmlFileReadHandler r8 = new com.vivo.content.XmlFileReadHandler     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            r8.<init>()     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            r7.parse(r5, r8)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            java.util.HashMap r9 = r8.getThemeInfo()     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            java.lang.String r10 = "shape"
            java.lang.Object r10 = r9.get(r10)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            boolean r10 = r2.equals(r10)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            com.vivo.content.ImageUtil.isStandardShape = r10     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            java.lang.Object r10 = r9.get(r1)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            boolean r10 = r2.equals(r10)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            com.vivo.content.ImageUtil.sThemeSupportIconRaduisChange = r10     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            java.lang.Object r10 = r9.get(r0)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            boolean r2 = r2.equals(r10)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            com.vivo.content.ImageUtil.sIconsNeedRedraw = r2     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            java.lang.String r2 = android.os.FtBuild.getProductName()     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            java.lang.String r10 = "PD1821"
            boolean r10 = r10.equals(r2)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            if (r10 != 0) goto L7a
            java.lang.String r10 = "PD1821F_EX"
            boolean r10 = r10.equals(r2)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            if (r10 == 0) goto L8f
        L7a:
            boolean r10 = com.vivo.content.ImageUtil.isStandardShape     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            r11 = 1
            if (r10 != r11) goto L8f
            boolean r1 = r9.containsKey(r1)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            if (r1 != 0) goto L8f
            boolean r0 = r9.containsKey(r0)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            if (r0 != 0) goto L8f
            com.vivo.content.ImageUtil.sThemeSupportIconRaduisChange = r11     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
            com.vivo.content.ImageUtil.sIconsNeedRedraw = r11     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L98
        L8f:
            r5.close()     // Catch: java.lang.Exception -> L94
        L93:
            goto La6
        L94:
            r0 = move-exception
            goto La6
        L96:
            r0 = move-exception
            goto La7
        L98:
            r0 = move-exception
            java.lang.String r1 = "FrameworksImageUtil"
            java.lang.String r2 = "initStandardShape exception"
            com.vivo.common.utils.VLog.d(r1, r2, r0)     // Catch: java.lang.Throwable -> L96
            if (r5 == 0) goto L93
            r5.close()     // Catch: java.lang.Exception -> L94
            goto L93
        La6:
            return
        La7:
            if (r5 == 0) goto Laf
            r5.close()     // Catch: java.lang.Exception -> Lad
            goto Laf
        Lad:
            r1 = move-exception
            goto Lb0
        Laf:
        Lb0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vivo.content.ImageUtil.initStandardShape():void");
    }

    public static boolean getSupportIconRaduisChange() {
        return sThemeSupportIconRaduisChange;
    }

    public static boolean getAlienIconAndRaduisChange() {
        return getSupportIconRaduisChange() && !sIconsNeedRedraw;
    }

    private void createClipPath(int radius, int halfContentSize, boolean willBeCircle, float progress) {
        int i = radius;
        int i2 = halfContentSize;
        if (this.mClipPath == null) {
            this.mClipPath = new Path();
        }
        this.mClipPath.reset();
        double d = 3.0d;
        if (!willBeCircle) {
            this.mClipPath.moveTo(0.0f, i2);
            int start = i2 - i;
            this.mClipPath.lineTo(start, i2);
            int count = (i + 1) * 2;
            float[] rightTopPoints = new float[count];
            float[] leftTopPoints = new float[count];
            float[] leftBottomPoints = new float[count];
            int index = 0;
            int i3 = start;
            while (i3 <= i2) {
                float value = ((float) Math.pow(Math.pow(i, 3.0d) - Math.pow(i3 - start, 3.0d), 0.33333334f)) + start;
                int nextIndex = index + 1;
                rightTopPoints[index] = value;
                rightTopPoints[nextIndex] = -i3;
                leftTopPoints[index] = -i3;
                leftTopPoints[nextIndex] = -value;
                leftBottomPoints[index] = -value;
                leftBottomPoints[nextIndex] = i3;
                index += 2;
                this.mClipPath.lineTo(i3, value);
                i3++;
                i = radius;
                i2 = halfContentSize;
            }
            int index2 = 0;
            this.mClipPath.lineTo(halfContentSize, -start);
            for (int i4 = start; i4 <= halfContentSize; i4++) {
                float x = rightTopPoints[index2];
                float y = rightTopPoints[index2 + 1];
                index2 += 2;
                this.mClipPath.lineTo(x, y);
            }
            int index3 = 0;
            this.mClipPath.lineTo(-start, -halfContentSize);
            for (int i5 = start; i5 <= halfContentSize; i5++) {
                float x2 = leftTopPoints[index3];
                float y2 = leftTopPoints[index3 + 1];
                index3 += 2;
                this.mClipPath.lineTo(x2, y2);
            }
            int index4 = 0;
            this.mClipPath.lineTo(-halfContentSize, start);
            for (int i6 = start; i6 <= halfContentSize; i6++) {
                float x3 = leftBottomPoints[index4];
                float y3 = leftBottomPoints[index4 + 1];
                index4 += 2;
                this.mClipPath.lineTo(x3, y3);
            }
            this.mClipPath.close();
            return;
        }
        this.mClipPath.moveTo(0.0f, i2);
        int i7 = radius;
        int count2 = (i7 + 1) * 2;
        float[] rightTopPoints2 = new float[count2];
        float[] leftTopPoints2 = new float[count2];
        float[] leftBottomPoints2 = new float[count2];
        int index5 = 0;
        int i8 = 0;
        while (i8 <= i2) {
            float[] leftTopPoints3 = leftTopPoints2;
            float[] leftBottomPoints3 = leftBottomPoints2;
            float value1 = (float) Math.pow(Math.pow(i7, d) - Math.pow(i8, d), 0.33333334f);
            int count3 = count2;
            float value2 = (float) Math.pow(Math.pow(i7, 2.0d) - Math.pow(i8, 2.0d), 0.5f);
            float value3 = ((value2 - value1) * progress) + value1;
            int nextIndex2 = index5 + 1;
            rightTopPoints2[index5] = value3;
            rightTopPoints2[nextIndex2] = -i8;
            leftTopPoints3[index5] = -i8;
            leftTopPoints3[nextIndex2] = -value3;
            leftBottomPoints3[index5] = -value3;
            leftBottomPoints3[nextIndex2] = i8;
            index5 += 2;
            this.mClipPath.lineTo(i8, value3);
            i8++;
            i7 = radius;
            count2 = count3;
            leftTopPoints2 = leftTopPoints3;
            leftBottomPoints2 = leftBottomPoints3;
            d = 3.0d;
        }
        float[] leftTopPoints4 = leftTopPoints2;
        float[] leftBottomPoints4 = leftBottomPoints2;
        int index6 = 0;
        for (int i9 = 0; i9 <= i2; i9++) {
            float x4 = rightTopPoints2[index6];
            float y4 = rightTopPoints2[index6 + 1];
            index6 += 2;
            this.mClipPath.lineTo(x4, y4);
        }
        int index7 = 0;
        for (int i10 = 0; i10 <= i2; i10++) {
            float x5 = leftTopPoints4[index7];
            float y5 = leftTopPoints4[index7 + 1];
            index7 += 2;
            this.mClipPath.lineTo(x5, y5);
        }
        int index8 = 0;
        for (int i11 = 0; i11 <= i2; i11++) {
            float x6 = leftBottomPoints4[index8];
            float y6 = leftBottomPoints4[index8 + 1];
            index8 += 2;
            this.mClipPath.lineTo(x6, y6);
        }
        this.mClipPath.close();
    }

    private void fillContentPadding(Bitmap bitmap, int width, int height) {
        int halfWidth;
        int halfHeight;
        this.mPaddings.set(-1.0f, -1.0f, -1.0f, -1.0f);
        if (bitmap == null || bitmap.isRecycled() || width <= 0 || height <= 0 || (halfWidth = width >> 1) == 0 || (halfHeight = height >> 1) == 0) {
            return;
        }
        int padding = 0;
        int length = width * height;
        int[] pixels = new int[length];
        bitmap.getPixels(pixels, 0, width, 0, 0, width, height);
        int offset = halfHeight * width;
        for (int i = offset; i < length && pixels[i] == 0; i++) {
            padding++;
        }
        if (padding >= halfWidth) {
            this.mPaddings.set(-1.0f, -1.0f, -1.0f, -1.0f);
            VLog.e(TAG, "icon horizontal content size is too small");
            return;
        }
        this.mPaddings.left = padding;
        int padding2 = 0;
        for (int i2 = (width - 1) + offset; i2 >= offset && pixels[i2] == 0; i2--) {
            padding2++;
        }
        if (padding2 >= halfWidth) {
            this.mPaddings.set(-1.0f, -1.0f, -1.0f, -1.0f);
            VLog.e(TAG, "icon horizontal content size is too small");
            return;
        }
        this.mPaddings.right = padding2;
        int padding3 = 0;
        for (int row = 0; row < height; row++) {
            int index = (row * width) + halfWidth;
            if (pixels[index] != 0) {
                break;
            }
            padding3++;
        }
        if (padding3 >= halfHeight) {
            this.mPaddings.set(-1.0f, -1.0f, -1.0f, -1.0f);
            VLog.e(TAG, "icon vertical content size is too small");
            return;
        }
        this.mPaddings.top = padding3;
        int padding4 = 0;
        for (int row2 = height - 1; row2 >= 0; row2--) {
            int index2 = (row2 * width) + halfWidth;
            if (pixels[index2] != 0) {
                break;
            }
            padding4++;
        }
        if (padding4 >= halfHeight) {
            this.mPaddings.set(-1.0f, -1.0f, -1.0f, -1.0f);
            VLog.e(TAG, "icon vertical content size is too small");
        } else {
            this.mPaddings.bottom = padding4;
        }
    }

    public Bitmap createClipBitmap(Bitmap bitmap, int width, int height, int maxRadius, int radius, Paint paint) {
        int currRadius;
        int radius2 = radius;
        if (bitmap == null || bitmap.isRecycled() || width <= 0 || height <= 0) {
            VLog.e(TAG, "createRoundBitmap parameter has problem!");
            return null;
        }
        if (this.DEBUG) {
            VLog.d(TAG, "maxRadius:" + maxRadius + " radius:" + radius2);
        }
        if (radius2 > maxRadius) {
            radius2 = maxRadius;
        }
        fillContentPadding(bitmap, width, height);
        if (this.mPaddings.left >= 0.0f) {
            int contentWidth = width - ((int) (this.mPaddings.left + this.mPaddings.right));
            int contentHeight = height - ((int) (this.mPaddings.top + this.mPaddings.bottom));
            int contentSize = Math.min(contentWidth, contentHeight);
            int halfContentSize = contentSize >> 1;
            if (this.DEBUG) {
                VLog.d(TAG, "contentSize:" + contentSize);
            }
            if (halfContentSize <= 0) {
                VLog.e(TAG, "icon'content size is too small!");
                return null;
            }
            boolean willBeCircle = false;
            float progress = 0.0f;
            if (radius2 > halfContentSize) {
                currRadius = halfContentSize;
                willBeCircle = true;
                progress = (radius2 - halfContentSize) / (maxRadius - halfContentSize);
            } else {
                currRadius = radius2;
            }
            createClipPath(currRadius - 1, halfContentSize - 1, willBeCircle, progress);
            Bitmap clipBitmap = Bitmap.createBitmap(width, height, bitmap.getConfig());
            Canvas clipCanvas = new Canvas();
            clipCanvas.setBitmap(clipBitmap);
            clipCanvas.save();
            clipCanvas.translate((contentWidth * 0.5f) + this.mPaddings.left, (contentHeight * 0.5f) + this.mPaddings.top);
            clipCanvas.drawPath(this.mClipPath, paint);
            clipCanvas.restore();
            return clipBitmap;
        }
        VLog.e(TAG, "fill content padding fail!");
        return null;
    }

    private static Bitmap tintBitmap(Bitmap inBitmap, int tintColor) {
        if (inBitmap == null) {
            VLog.w(TAG, "icon_border is null. exist?");
            return null;
        }
        Bitmap outBitmap = Bitmap.createBitmap(inBitmap.getWidth(), inBitmap.getHeight(), inBitmap.getConfig());
        Canvas canvas = new Canvas(outBitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new PorterDuffColorFilter(tintColor, PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(inBitmap, 0.0f, 0.0f, paint);
        return outBitmap;
    }

    public Bitmap createIconBorder() {
        if (!getSupportIconRaduisChange() || sVariableIconRadius == sDefaultVariableIconRadius) {
            this.sIconBorderBitmap = BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/icon_border.png");
            this.sIconBorderBitmap = tintBitmap(this.sIconBorderBitmap, -4539718);
            return this.sIconBorderBitmap;
        }
        Paint bitmapPaint = new Paint();
        bitmapPaint.setColor(-1184275);
        bitmapPaint.setStyle(Paint.Style.STROKE);
        bitmapPaint.setAntiAlias(true);
        bitmapPaint.setStrokeWidth(sIconBorderWidth);
        bitmapPaint.setMaskFilter(new BlurMaskFilter(1.0f, BlurMaskFilter.Blur.SOLID));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(VivoTheme.getThemePath() + "launcher/icon_mask.png", options);
        int w = options.outWidth;
        Bitmap bm = Bitmap.createBitmap(w, w, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bm);
        if (sVariableIconRadius == sVariableIconMaxRadius && getAlienIconAndRaduisChange()) {
            float radius = sRoundIconRadius;
            Path path = new Path();
            path.addCircle(w / 2, w / 2, radius, Path.Direction.CW);
            canvas.drawPath(path, bitmapPaint);
        } else {
            canvas.translate(this.sMaskBitmap.getWidth() / 2, this.sMaskBitmap.getWidth() / 2);
            canvas.drawPath(this.mClipPath, bitmapPaint);
        }
        return bm;
    }

    private int getUserid() {
        try {
            int userid = ActivityManager.getCurrentUser();
            if (this.DEBUG) {
                VLog.d(TAG, "getUserid userid = " + userid);
                return userid;
            }
            return userid;
        } catch (Exception e) {
            VLog.e(TAG, "getUserid error = " + e);
            return 0;
        }
    }
}
