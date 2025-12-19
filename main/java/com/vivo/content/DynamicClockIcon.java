package com.vivo.content;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.vivo.common.utils.VLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.HashMap;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: classes5.dex */
public class DynamicClockIcon extends DynamicIcon {
    private static final String TAG = "FrameworkDynamicClockIcon";
    private static final String TAG_CENTERLEFTOFFSET = "centerleftoffset";
    private static final String TAG_CENTERTOPOFFSET = "centertopoffset";
    private static final String TAG_CLOCK = "enableClock";
    private static final String TAG_ENABLE_SECOND = "enableSecond";
    private static final String TAG_HOURLEFTOFFSET = "hourleftoffset";
    private static final String TAG_HOURTOPOFFSET = "hourtopoffset";
    private static final String TAG_MINUTELEFTOFFSET = "minleftoffset";
    private static final String TAG_MINUTETOPOFFSET = "mintopoffset";
    private static final String THEME_PATH = "/data/bbkcore/theme/launcher/iconsize.xml";
    private static final String TIME_ZONE_CHINA = "GMT+8：00";
    private String ALARM_CLOCK_STATUS;
    private Context mContext;
    private Bitmap mCurrentIconStyleDialBitmap;
    private Bitmap mDialBitmap;
    private DrawFilter mDrawFilter;
    private Bitmap mHourBitmap;
    private Drawable mHourDrawable;
    private boolean mIsDynamicClockSecondEnabledByTheme;
    private Bitmap mMinuteBitmap;
    private Drawable mMinuteDrawable;
    private Paint mPaint;
    private Rect mRect;
    private Resources mResources;
    private Bitmap mSecondBitmap;
    private Drawable mSecondDrawable;
    private boolean mSupportDynamicSecond;
    private boolean mIsDynamicClockEnabled = true;
    private int mHourLeftOffset = 0;
    private int mHourTopOffset = 0;
    private int mMinuteLeftOffset = 0;
    private int mMinuteTopOffset = 0;
    private int mSecondLeftOffset = 0;
    private int mSecondTopOffset = 0;
    private final int TYPE_CACHE_BITMAP = 1;
    private final int TYPE_CACHE_DRAWABLE = 2;
    private int cacheType = 2;
    private HashMap<Integer, ExploreClockIconStruct> exploreIcons = new HashMap<>();
    private HashMap<Integer, ClockExploreXmlAttr> mExploreXmlAttrMap = new HashMap<>();

    public DynamicClockIcon(ComponentName comp, Context context) {
        this.ALARM_CLOCK_STATUS = "com.android.BBKClock.icon.status";
        this.mIsDynamicClockSecondEnabledByTheme = true;
        this.mSupportDynamicSecond = false;
        this.mComponentName = comp;
        if (context != null) {
            this.mContext = context;
            this.mResources = this.mContext.getResources();
        }
        this.mSupportDynamicSecond = false;
        this.mIsDynamicClockSecondEnabledByTheme = true ^ OVERSEA;
        if ("vos".equals(SystemProperties.get("ro.vivo.os.name", "unknown"))) {
            this.ALARM_CLOCK_STATUS = "com.android.deskclock.icon.status";
        }
        initParams();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x0022 -> B:22:0x0033). Please report as a decompilation issue!!! */
    @Override // com.vivo.content.DynamicIcon
    protected void parserConfig(File config, boolean isOs2NewTheme, int morphState, boolean isOldConfigForMorph) throws IOException {
        InputStream instream = null;
        try {
        } catch (IOException e) {
            VLog.d(TAG, "Error closing", e);
        }
        try {
            try {
                instream = new FileInputStream(config);
                SAXParserFactory factory = SAXParserFactory.newInstance();
                SAXParser parser = factory.newSAXParser();
                DefaultHandler handler = new SAXEventHandler(isOs2NewTheme, morphState, isOldConfigForMorph);
                parser.parse(instream, handler);
                instream.close();
            } catch (Exception e2) {
                VLog.d(TAG, "parser dynamic icon manifest failed!", e2);
                instream.close();
            }
        } catch (Throwable th) {
            try {
                instream.close();
            } catch (IOException e3) {
                VLog.d(TAG, "Error closing", e3);
            }
            throw th;
        }
    }

    private class SAXEventHandler extends DefaultHandler {
        private boolean isOldConfigForMorph;
        private boolean isOs2NewTheme;
        private int morphState;
        private String tempString;
        private boolean isDynamicClockEnabled = false;
        private boolean isDynamicClockSecondEnabledByTheme = false;
        private int hourLeftOffset = 0;
        private int hourTopOffset = 0;
        private int minuteLeftOffset = 0;
        private int minuteTopOffset = 0;
        private int secondLeftOffset = 0;
        private int secondTopOffset = 0;

        public SAXEventHandler(boolean isOs2NewTheme, int morphState, boolean isOldConfigForMorph) {
            this.isOs2NewTheme = false;
            this.morphState = -1;
            this.isOldConfigForMorph = false;
            this.isOs2NewTheme = isOs2NewTheme;
            this.morphState = morphState;
            this.isOldConfigForMorph = isOldConfigForMorph;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String uri, String localName, String name, Attributes attributes) {
            this.tempString = localName;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String uri, String localName, String name) {
            this.tempString = null;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] ch, int start, int length) {
            String valueString = new String(ch, start, length);
            float densityScale = DynamicIcon.DYNAMIC_ICON_INFO_SCALE;
            if (this.isOs2NewTheme && !DynamicIcon.IS_TABLET_DEVICE) {
                float displaySizeScale = DynamicClockIcon.this.getDisplaySizeDensityScale();
                if (displaySizeScale != 1.0d) {
                    densityScale *= displaySizeScale;
                }
            } else {
                densityScale = DynamicIcon.is2kDensitySwitch() ? 4.0f : 1.0f;
            }
            try {
                if (DynamicClockIcon.TAG_CLOCK.equals(this.tempString)) {
                    this.isDynamicClockEnabled = Boolean.parseBoolean(valueString);
                    return;
                }
                if (DynamicClockIcon.TAG_ENABLE_SECOND.equals(this.tempString)) {
                    this.isDynamicClockSecondEnabledByTheme = Boolean.parseBoolean(valueString);
                    return;
                }
                if (DynamicClockIcon.TAG_HOURTOPOFFSET.equals(this.tempString)) {
                    this.hourTopOffset = (int) (Float.parseFloat(valueString) * densityScale);
                    return;
                }
                if (DynamicClockIcon.TAG_HOURLEFTOFFSET.equals(this.tempString)) {
                    this.hourLeftOffset = (int) (Float.parseFloat(valueString) * densityScale);
                    return;
                }
                if (DynamicClockIcon.TAG_MINUTELEFTOFFSET.equals(this.tempString)) {
                    this.minuteLeftOffset = (int) (Float.parseFloat(valueString) * densityScale);
                    return;
                }
                if (DynamicClockIcon.TAG_MINUTETOPOFFSET.equals(this.tempString)) {
                    this.minuteTopOffset = (int) (Float.parseFloat(valueString) * densityScale);
                } else if (DynamicClockIcon.TAG_CENTERLEFTOFFSET.equals(this.tempString)) {
                    this.secondLeftOffset = (int) (Float.parseFloat(valueString) * densityScale);
                } else if (DynamicClockIcon.TAG_CENTERTOPOFFSET.equals(this.tempString)) {
                    this.secondTopOffset = (int) (Float.parseFloat(valueString) * densityScale);
                }
            } catch (NumberFormatException e) {
                VLog.e(DynamicClockIcon.TAG, "parse clock manifest.xml error = " + e);
                this.isDynamicClockEnabled = false;
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() throws SAXException {
            DynamicClockIcon.this.mIsDynamicClockEnabled = this.isDynamicClockEnabled;
            DynamicClockIcon.this.mIsDynamicClockSecondEnabledByTheme = this.isDynamicClockSecondEnabledByTheme;
            VLog.d(DynamicClockIcon.TAG, "SAXEventHandler isOs2NewTheme = " + this.isOs2NewTheme + ", isDynamicClockEnabled = " + this.isDynamicClockEnabled + ", isDynamicClockSecondEnabledByTheme = " + this.isDynamicClockSecondEnabledByTheme + ", hourLeftOffset = " + this.hourLeftOffset + ", hourTopOffset = " + this.hourTopOffset + ", minuteLeftOffset = " + this.minuteLeftOffset + ", minuteTopOffset = " + this.minuteTopOffset);
            if (this.isOs2NewTheme) {
                if (this.morphState != -1 && !this.isOldConfigForMorph) {
                    ClockExploreXmlAttr clockExploreXmlAttr = (ClockExploreXmlAttr) DynamicClockIcon.this.mExploreXmlAttrMap.get(Integer.valueOf(this.morphState));
                    clockExploreXmlAttr.mHourLeftOffset = this.hourLeftOffset;
                    clockExploreXmlAttr.mHourTopOffset = this.hourTopOffset;
                    clockExploreXmlAttr.mMinuteLeftOffset = this.minuteLeftOffset;
                    clockExploreXmlAttr.mMinuteTopOffset = this.minuteTopOffset;
                    clockExploreXmlAttr.mSecondLeftOffset = this.secondLeftOffset;
                    clockExploreXmlAttr.mSecondTopOffset = this.secondTopOffset;
                    return;
                }
                return;
            }
            DynamicClockIcon.this.mHourLeftOffset = this.hourLeftOffset;
            DynamicClockIcon.this.mHourTopOffset = this.hourTopOffset;
            DynamicClockIcon.this.mMinuteLeftOffset = this.minuteLeftOffset;
            DynamicClockIcon.this.mMinuteTopOffset = this.minuteTopOffset;
            DynamicClockIcon.this.mSecondLeftOffset = this.secondLeftOffset;
            DynamicClockIcon.this.mSecondTopOffset = this.secondTopOffset;
        }
    }

    @Override // com.vivo.content.DynamicIcon
    protected Bitmap createDynamicIcon(Context context) {
        if (!this.mIsDynamicClockEnabled || context == null) {
            return null;
        }
        this.mContext = context;
        this.mResources = this.mContext.getResources();
        if (this.mResources == null) {
            return null;
        }
        String dynamicIconPath = DYNAMIC_ICON_DIR;
        String resDir = getDensityResPath(this.mResources);
        String png = getDialName(Settings.System.getIntForUser(this.mContext.getContentResolver(), this.ALARM_CLOCK_STATUS, 0, mUserId));
        VLog.d(TAG, "createDynamicIcon dial_png = " + png);
        String dialPath = dynamicIconPath + this.mComponentName.getPackageName() + "/" + resDir + png;
        String minutePath = dynamicIconPath + this.mComponentName.getPackageName() + "/" + resDir + "clock_minute.png";
        String hourPath = dynamicIconPath + this.mComponentName.getPackageName() + "/" + resDir + "clock_hour.png";
        String secondPath = dynamicIconPath + this.mComponentName.getPackageName() + "/" + resDir + "clock_dial_center.png";
        this.mDialBitmap = BitmapFactory.decodeFile(dialPath);
        if (this.mDialBitmap == null) {
            String dialPath2 = dynamicIconPath + this.mComponentName.getPackageName() + "/" + png;
            this.mDialBitmap = BitmapFactory.decodeFile(dialPath2);
            this.mDialBitmap = zoomBitmap(this.mDialBitmap, densityScale());
            if (this.mDialBitmap == null) {
                this.mDialBitmap = BitmapFactory.decodeFile(dynamicIconPath + this.mComponentName.getPackageName() + "/" + resDir + "clock_dial.png");
            }
            if (this.mDialBitmap == null) {
                this.mDialBitmap = BitmapFactory.decodeFile(dynamicIconPath + this.mComponentName.getPackageName() + "/clock_dial.png");
                this.mDialBitmap = zoomBitmap(this.mDialBitmap, densityScale());
            }
        }
        this.mHourBitmap = BitmapFactory.decodeFile(hourPath);
        if (this.mHourBitmap == null) {
            String hourPath2 = dynamicIconPath + this.mComponentName.getPackageName() + "/clock_hour.png";
            this.mHourBitmap = BitmapFactory.decodeFile(hourPath2);
            this.mHourBitmap = zoomBitmap(this.mHourBitmap, densityScale());
        }
        this.mMinuteBitmap = BitmapFactory.decodeFile(minutePath);
        if (this.mMinuteBitmap == null) {
            String minutePath2 = dynamicIconPath + this.mComponentName.getPackageName() + "/clock_minute.png";
            this.mMinuteBitmap = BitmapFactory.decodeFile(minutePath2);
            this.mMinuteBitmap = zoomBitmap(this.mMinuteBitmap, densityScale());
        }
        this.mSecondBitmap = BitmapFactory.decodeFile(secondPath);
        if (this.mSecondBitmap == null) {
            String secondPath2 = dynamicIconPath + this.mComponentName.getPackageName() + "/clock_dial_center.png";
            this.mSecondBitmap = BitmapFactory.decodeFile(secondPath2);
        }
        if (this.mHourBitmap == null || this.mMinuteBitmap == null || this.mDialBitmap == null) {
            VLog.d(TAG, "can not create dynamic icon, so display default icon");
            return null;
        }
        if (this.mDrawFilter == null) {
            this.mDrawFilter = new PaintFlagsDrawFilter(0, 3);
        }
        if (this.mRect == null) {
            this.mRect = new Rect();
        }
        if (this.mPaint == null) {
            this.mPaint = new Paint();
            this.mPaint.setAntiAlias(true);
        }
        if (this.cacheType == 2) {
            this.mHourDrawable = new BitmapDrawable(this.mResources, this.mHourBitmap);
            this.mMinuteDrawable = new BitmapDrawable(this.mResources, this.mMinuteBitmap);
            if (this.mSecondBitmap != null && this.mSupportDynamicSecond && this.mIsDynamicClockSecondEnabledByTheme) {
                this.mSecondDrawable = new BitmapDrawable(this.mResources, this.mSecondBitmap);
            }
            this.mHourBitmap = null;
            this.mMinuteBitmap = null;
            this.mSecondBitmap = null;
        } else {
            this.mHourDrawable = null;
            this.mMinuteDrawable = null;
            this.mSecondDrawable = null;
        }
        if (IconRedrawManger.getInstance(context).isMonsterTheme() && this.mDialBitmap != null) {
            this.mCurrentIconStyleDialBitmap = IconRedrawManger.getInstance(context).drawableToBitmap(new BitmapDrawable(this.mResources, this.mDialBitmap), true);
        }
        if (this.mCurrentIconStyleDialBitmap == null) {
            this.mCurrentIconStyleDialBitmap = this.mDialBitmap;
        }
        return createClockWithHourAndMinute(true, null);
    }

    public Bitmap createClockWithHourAndMinute(boolean init, Rect boundRect) {
        Bitmap dialBitmap;
        Bitmap dynamicClockBitmap;
        Bitmap newDialBitmap;
        boolean result;
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        canvas.setDrawFilter(this.mDrawFilter);
        if (!this.mIsDynamicClockEnabled) {
            return null;
        }
        if (init) {
            if (this.mDialBitmap == null) {
                dialBitmap = null;
            } else {
                Bitmap dialBitmap2 = this.mDialBitmap;
                dialBitmap = dialBitmap2;
            }
        } else {
            Bitmap dialBitmap3 = this.mCurrentIconStyleDialBitmap;
            dialBitmap = dialBitmap3;
        }
        if (dialBitmap != null) {
            if (!init) {
                Bitmap dynamicClockBitmap2 = Bitmap.createScaledBitmap(dialBitmap, boundRect.width(), boundRect.height(), true);
                dynamicClockBitmap = dynamicClockBitmap2;
            } else {
                Bitmap dynamicClockBitmap3 = Bitmap.createBitmap(dialBitmap);
                dynamicClockBitmap = dynamicClockBitmap3;
            }
            if (!dynamicClockBitmap.isMutable()) {
                Bitmap newDialBitmap2 = dynamicClockBitmap.copy(Bitmap.Config.ARGB_8888, true);
                canvas.setBitmap(newDialBitmap2);
                newDialBitmap = newDialBitmap2;
            } else {
                canvas.setBitmap(dynamicClockBitmap);
                newDialBitmap = null;
            }
            this.mPaint.setAlpha(255);
            float dialCenterX = dynamicClockBitmap.getWidth() / 2;
            float dialCenterY = dynamicClockBitmap.getHeight() / 2;
            Calendar mCalendar = Calendar.getInstance();
            int hour = mCalendar.get(10);
            int minute = mCalendar.get(12);
            float hourRotation = (hour * 30.0f) + ((minute / 60.0f) * 30.0f) + 180.0f;
            float minuteRotation = (minute * 6.0f) + 180.0f;
            if (this.cacheType != 1) {
                result = updateClockWithDrawable(canvas, dialCenterX, dialCenterY, 1.0f, 1.0f, hourRotation, minuteRotation);
            } else {
                result = updateClockWithBitmap(canvas, dialCenterX, dialCenterY, 1.0f, 1.0f, hourRotation, minuteRotation);
            }
            if (result) {
                if (newDialBitmap != null) {
                    return newDialBitmap;
                }
                return dynamicClockBitmap;
            }
        }
        return null;
    }

    public void updateClock(BitmapDrawable clockWithHourAndMinute, Canvas canvas, float dialCenterX, float dialCenterY, int currentPaintAlpha, int[] hm) {
        Calendar mCalendar = Calendar.getInstance();
        int hour = mCalendar.get(10);
        int minute = mCalendar.get(12);
        boolean isNeedUpdateMinute = false;
        if (hm[0] != hour || hm[1] != minute) {
            isNeedUpdateMinute = true;
            hm[0] = hour;
            hm[1] = minute;
        }
        if (isNeedUpdateMinute) {
            Rect rect = clockWithHourAndMinute.getBounds();
            Bitmap clock = createClockWithHourAndMinute(false, rect);
            if (clock != null) {
                clockWithHourAndMinute.setBounds(rect);
                clockWithHourAndMinute.setBitmap(clock);
            } else {
                return;
            }
        }
        updateClockWithSecond(canvas, dialCenterX, dialCenterY, currentPaintAlpha);
    }

    public void updateClockWithSecond(Canvas canvas, float dialCenterX, float dialCenterY, int currentPaintAlpha) {
        if (!this.mIsDynamicClockEnabled || !this.mSupportDynamicSecond || !this.mIsDynamicClockSecondEnabledByTheme) {
            return;
        }
        Calendar mCalendar = Calendar.getInstance();
        int second = mCalendar.get(13);
        float secondRotation = (second * 6.0f) + 180.0f;
        if (this.cacheType != 1) {
            if (this.mSecondDrawable != null) {
                float scaleHeight = 1.0f * 1.0f;
                if (scaleHeight <= 0.0f) {
                    scaleHeight = 1.0f;
                }
                this.mSecondDrawable.setAlpha(currentPaintAlpha);
                float scale = densityScale();
                int bitmapWidth = this.mSecondDrawable.getIntrinsicWidth();
                int bitmapHeight = this.mSecondDrawable.getIntrinsicHeight();
                if (bitmapHeight < 20 && scale >= 0.9f) {
                    scale = 1.0f;
                }
                int height = (int) (bitmapHeight * scaleHeight * scale);
                canvas.save();
                canvas.setDrawFilter(this.mDrawFilter);
                canvas.rotate(secondRotation, dialCenterX, dialCenterY);
                this.mRect.left = (int) ((this.mSecondLeftOffset * 1.0f) + dialCenterX);
                this.mRect.top = (int) ((this.mSecondTopOffset * scaleHeight * scale) + dialCenterY);
                this.mRect.right = this.mRect.left + ((int) (bitmapWidth * 1.0f));
                this.mRect.bottom = this.mRect.top + height;
                this.mSecondDrawable.setBounds(this.mRect);
                this.mSecondDrawable.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        if (this.mSecondBitmap != null) {
            float scaleHeight2 = 1.0f * 1.0f;
            if (scaleHeight2 <= 0.0f) {
                scaleHeight2 = 1.0f;
            }
            int width = (int) (this.mSecondBitmap.getWidth() * 1.0f);
            int height2 = (int) (this.mSecondBitmap.getHeight() * scaleHeight2);
            canvas.save();
            canvas.setDrawFilter(this.mDrawFilter);
            float secondLeft = (this.mSecondLeftOffset * 1.0f) + dialCenterX;
            canvas.rotate(secondRotation, (width * 0.5f) + secondLeft, dialCenterY);
            this.mRect.left = (int) secondLeft;
            this.mRect.top = (int) ((this.mSecondTopOffset * scaleHeight2) + dialCenterY);
            this.mRect.right = this.mRect.left + width;
            this.mRect.bottom = this.mRect.top + height2;
            if (this.mPaint != null) {
                this.mPaint.setAlpha(currentPaintAlpha);
            }
            canvas.drawBitmap(this.mSecondBitmap, (Rect) null, this.mRect, this.mPaint);
            canvas.restore();
        }
    }

    private boolean updateClockWithBitmap(Canvas canvas, float dialCenterX, float dialCenterY, float scaleWidth, float scaleHeight, float hourRotation, float minuteRotation) {
        if (this.mHourBitmap == null || this.mMinuteBitmap == null) {
            VLog.d(TAG, "can not create dynamic icon, so display default icon");
            return false;
        }
        if (this.mPaint == null) {
            this.mPaint = new Paint();
            this.mPaint.setAntiAlias(true);
        }
        this.mPaint.setAlpha(255);
        int width = (int) (this.mHourBitmap.getWidth() * scaleWidth);
        int height = (int) (this.mHourBitmap.getHeight() * scaleHeight);
        canvas.save();
        canvas.setDrawFilter(this.mDrawFilter);
        float hourLeft = dialCenterX + (this.mHourLeftOffset * scaleWidth);
        canvas.rotate(hourRotation, (width * 0.5f) + hourLeft, dialCenterY);
        this.mRect.left = (int) hourLeft;
        this.mRect.top = (int) ((this.mHourTopOffset * scaleHeight) + dialCenterY);
        this.mRect.right = this.mRect.left + width;
        this.mRect.bottom = this.mRect.top + height;
        canvas.drawBitmap(this.mHourBitmap, (Rect) null, this.mRect, this.mPaint);
        canvas.restore();
        int width2 = (int) (this.mMinuteBitmap.getWidth() * scaleWidth);
        int height2 = (int) (this.mMinuteBitmap.getHeight() * scaleHeight);
        canvas.save();
        canvas.setDrawFilter(this.mDrawFilter);
        float minLeft = dialCenterX + (this.mMinuteLeftOffset * scaleWidth);
        canvas.rotate(minuteRotation, (width2 * 0.5f) + minLeft, dialCenterY);
        this.mRect.left = (int) hourLeft;
        this.mRect.top = (int) ((this.mMinuteTopOffset * scaleHeight) + dialCenterY);
        this.mRect.right = this.mRect.left + width2;
        this.mRect.bottom = this.mRect.top + height2;
        canvas.drawBitmap(this.mMinuteBitmap, (Rect) null, this.mRect, this.mPaint);
        canvas.restore();
        return true;
    }

    private boolean updateClockWithDrawable(Canvas canvas, float dialCenterX, float dialCenterY, float scaleWidth, float scaleHeight, float hourRotation, float minuteRotation) {
        if (this.mHourDrawable == null || this.mMinuteDrawable == null) {
            VLog.d(TAG, "can not create dynamic icon, so display default icon");
            return false;
        }
        float densityScale = densityScale();
        int bitmapWidth = this.mMinuteDrawable.getIntrinsicWidth();
        int bitmapHeight = this.mMinuteDrawable.getIntrinsicHeight();
        int width = (int) ((bitmapWidth * scaleWidth) / densityScale);
        int height = (int) ((bitmapHeight * scaleHeight) / densityScale);
        float minLeft = (this.mMinuteLeftOffset * scaleWidth) + dialCenterX;
        canvas.save();
        canvas.setDrawFilter(this.mDrawFilter);
        canvas.rotate(minuteRotation, dialCenterX, dialCenterY);
        this.mRect.left = (int) minLeft;
        this.mRect.top = (int) ((this.mMinuteTopOffset * scaleHeight) + dialCenterY);
        this.mRect.right = this.mRect.left + width;
        this.mRect.bottom = this.mRect.top + height;
        this.mMinuteDrawable.setBounds(this.mRect);
        this.mMinuteDrawable.draw(canvas);
        canvas.restore();
        int bitmapWidth2 = this.mHourDrawable.getIntrinsicWidth();
        int bitmapHeight2 = this.mHourDrawable.getIntrinsicHeight();
        int width2 = (int) ((bitmapWidth2 * scaleWidth) / densityScale);
        int height2 = (int) ((bitmapHeight2 * scaleHeight) / densityScale);
        float hourLeft = (this.mHourLeftOffset * scaleWidth) + dialCenterX;
        canvas.save();
        canvas.setDrawFilter(this.mDrawFilter);
        canvas.rotate(hourRotation, dialCenterX, dialCenterY);
        this.mRect.left = (int) hourLeft;
        this.mRect.top = (int) ((this.mHourTopOffset * scaleHeight) + dialCenterY);
        this.mRect.right = this.mRect.left + width2;
        this.mRect.bottom = this.mRect.top + height2;
        this.mHourDrawable.setBounds(this.mRect);
        this.mHourDrawable.draw(canvas);
        canvas.restore();
        return true;
    }

    public Bitmap updateClock(Context context) {
        Bitmap clockBitmap = createDynamicIcon(context);
        if (clockBitmap == null) {
            return null;
        }
        Bitmap dynamicClockBitmap = IconRedrawManger.getInstance(context).getCurrentRadiusBitmap(Bitmap.createBitmap(clockBitmap));
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        canvas.setDrawFilter(this.mDrawFilter);
        canvas.setBitmap(dynamicClockBitmap);
        float dialCenterX = dynamicClockBitmap.getWidth() / 2;
        float dialCenterY = dynamicClockBitmap.getHeight() / 2;
        updateClockWithSecond(canvas, dialCenterX, dialCenterY, 255);
        return dynamicClockBitmap;
    }

    public Bitmap updateClock(int width, int height) {
        Bitmap bitmap = IconRedrawManger.getInstance(this.mContext).getCurrentRadiusBitmap(Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888));
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        canvas.setDrawFilter(this.mDrawFilter);
        canvas.setBitmap(bitmap);
        if (this.mPaint == null) {
            this.mPaint = new Paint();
            this.mPaint.setAntiAlias(true);
        }
        this.mPaint.setAlpha(255);
        Bitmap minuteAndHour = createClockWithHourAndMinute(false, new Rect(0, 0, width, height));
        if (minuteAndHour == null || minuteAndHour.isRecycled()) {
            return null;
        }
        canvas.drawBitmap(minuteAndHour, (Rect) null, new Rect(0, 0, width, height), this.mPaint);
        updateClockWithSecond(canvas, bitmap.getWidth() / 2, bitmap.getHeight() / 2, 255);
        return bitmap;
    }

    public boolean isNeedRefreshSecond() {
        if (this.mIsDynamicClockEnabled && this.mSupportDynamicSecond && this.mIsDynamicClockSecondEnabledByTheme) {
            return this.cacheType == 1 ? this.mSecondBitmap != null : this.cacheType == 2 && this.mSecondDrawable != null;
        }
        return false;
    }

    private Bitmap zoomBitmap(Bitmap bitmap, float scale) {
        float widthScale;
        float heightScale;
        if (scale == 1.0f || scale <= 0.0f || scale > 20.0f || bitmap == null) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (bitmap.getWidth() < 20 && scale >= 0.9f) {
            widthScale = 1.0f;
        } else {
            widthScale = scale;
        }
        if (bitmap.getHeight() < 20 && scale >= 0.9f) {
            heightScale = 1.0f;
        } else {
            heightScale = scale;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(widthScale, heightScale);
        Bitmap newbmp = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        return newbmp;
    }

    private boolean isSmallestWidth392Dp() {
        if (BBK_PRODUCT_MODEL != null) {
            if (BBK_PRODUCT_MODEL.contains("PD1924") || BBK_PRODUCT_MODEL.contains("PD1950")) {
                return true;
            }
            return false;
        }
        return false;
    }

    private float densityScale() {
        if (this.mResources == null) {
            return 1.0f;
        }
        float originalDensity = this.mResources.getInteger(50987021) / 10.0f;
        if (isSmallestWidth392Dp()) {
            originalDensity = 2.75f;
        }
        return this.mResources.getDisplayMetrics().density / originalDensity;
    }

    private String getDialName(int status) {
        return !OVERSEA ? 1 == status ? "clock_dial_1.png" : "clock_dial_0.png" : 1 == status ? "clock_dial_update.png" : "clock_dial.png";
    }

    public static class ClockExploreXmlAttr {
        private int mHourLeftOffset = -3;
        private int mHourTopOffset = -9;
        private int mMinuteLeftOffset = -2;
        private int mMinuteTopOffset = -9;
        private int mSecondLeftOffset = -2;
        private int mSecondTopOffset = -2;

        public String toString() {
            return "ClockExploreXmlAttr { mHourLeftOffset = " + this.mHourLeftOffset + ", mHourTopOffset = " + this.mHourTopOffset + ", mMinuteLeftOffset = " + this.mMinuteLeftOffset + ", mMinuteTopOffset = " + this.mMinuteTopOffset + ", mSecondTopOffset = " + this.mSecondLeftOffset + ", mSecondTopOffset = " + this.mSecondTopOffset + " }";
        }
    }

    public static class ExploreClockIconStruct {
        private Bitmap dialBitmap;
        private Drawable hourDrawable;
        private Drawable minuteDrawable;
        private BitmapDrawable secondDrawable;

        public void release() {
            if (this.dialBitmap != null && !this.dialBitmap.isRecycled()) {
                this.dialBitmap.recycle();
                this.dialBitmap = null;
            }
            this.hourDrawable = null;
            this.minuteDrawable = null;
            this.secondDrawable = null;
        }
    }

    private void initParams() {
        this.exploreIcons.put(1, new ExploreClockIconStruct());
        ClockExploreXmlAttr dSMorphState = new ClockExploreXmlAttr();
        dSMorphState.mHourLeftOffset = -3;
        dSMorphState.mHourTopOffset = -24;
        dSMorphState.mMinuteLeftOffset = -48;
        dSMorphState.mMinuteTopOffset = -71;
        dSMorphState.mSecondLeftOffset = -3;
        dSMorphState.mSecondTopOffset = -80;
        this.mExploreXmlAttrMap.put(1, dSMorphState);
    }

    @Override // com.vivo.content.DynamicIcon
    public Bitmap createExploreDynamicIcon(Context context, int morphState, int iconStyle, int backColor, int foreColor, int mainColor) {
        Drawable minuteDrawable;
        Drawable hourDrawable;
        Bitmap exploreDialBitmap;
        String dialPath;
        if (!this.mIsDynamicClockEnabled || context == null || morphState == -1) {
            return null;
        }
        this.mContext = context;
        this.mResources = this.mContext.getResources();
        if (this.mResources == null) {
            return null;
        }
        int status = Settings.System.getIntForUser(this.mContext.getContentResolver(), this.ALARM_CLOCK_STATUS, 0, mUserId);
        String sourcePackageName = context == null ? null : context.getPackageName();
        VLog.d(TAG, "createExploreDynamicIcon morphState = " + morphState + ", iconStyle = " + iconStyle + ", backColor = " + backColor + ", foreColor = " + foreColor + ", mainColor = " + mainColor + ", status = " + status + ", sourcePackageName = " + sourcePackageName);
        boolean isSetBitmapDensity = !TextUtils.isEmpty(sourcePackageName) && "com.bbk.launcher2".equalsIgnoreCase(sourcePackageName);
        if (iconStyle == 5 || iconStyle == 6) {
            Bitmap exploreDialBitmap2 = null;
            Drawable hourDrawable2 = null;
            Drawable minuteDrawable2 = null;
            IconRedrawManger iconRedrawManger = IconRedrawManger.getInstance(context);
            if (iconRedrawManger != null) {
                Drawable dialDrawable = iconRedrawManger.getSimpleResFromName("com_android_bbkclock_b_s" + iconStyle + "_clock_dial_1x1_" + status, backColor);
                Drawable hourDrawable3 = iconRedrawManger.getSimpleResFromName("com_android_bbkclock_b_s" + iconStyle + "_clock_hour_1x1_" + status, foreColor);
                Drawable minuteDrawable3 = iconRedrawManger.getSimpleResFromName("com_android_bbkclock_b_s" + iconStyle + "_clock_minute_1x1_" + status, mainColor);
                if (dialDrawable == null || hourDrawable3 == null) {
                    return null;
                }
                if (minuteDrawable3 == null) {
                    return null;
                }
                Bitmap exploreDialBitmap3 = iconRedrawManger.drawableToBitmap(dialDrawable, false);
                Bitmap hourBitmap = iconRedrawManger.drawableToBitmap(hourDrawable3, true);
                Bitmap minuteBitmap = iconRedrawManger.drawableToBitmap(minuteDrawable3, true);
                if (hourBitmap != null && minuteBitmap != null) {
                    if (isSetBitmapDensity) {
                        setBitmapDensityFromContext(hourBitmap);
                        setBitmapDensityFromContext(minuteBitmap);
                    }
                    hourDrawable = new BitmapDrawable(this.mResources, hourBitmap);
                    exploreDialBitmap = exploreDialBitmap3;
                    minuteDrawable = new BitmapDrawable(this.mResources, minuteBitmap);
                } else {
                    hourDrawable = null;
                    exploreDialBitmap = exploreDialBitmap3;
                    minuteDrawable = null;
                }
            } else {
                exploreDialBitmap = exploreDialBitmap2;
                hourDrawable = hourDrawable2;
                minuteDrawable = minuteDrawable2;
            }
            if (hourDrawable != null || minuteDrawable == null || exploreDialBitmap == null) {
                return null;
            }
            Bitmap exploreDialBitmap4 = Bitmap.createScaledBitmap(exploreDialBitmap, mIconSize, mIconSize, true);
            if (isSetBitmapDensity) {
                setBitmapDensityFromContext(exploreDialBitmap4);
            }
            if (this.mDrawFilter == null) {
                this.mDrawFilter = new PaintFlagsDrawFilter(0, 3);
            }
            if (this.mRect == null) {
                this.mRect = new Rect();
            }
            if (this.mPaint == null) {
                this.mPaint = new Paint();
                this.mPaint.setAntiAlias(true);
            }
            ExploreClockIconStruct exploreClockStruct = this.exploreIcons.get(Integer.valueOf(morphState));
            ClockExploreXmlAttr clockExploreXmlAttr = this.mExploreXmlAttrMap.get(Integer.valueOf(morphState));
            if (exploreClockStruct == null || clockExploreXmlAttr == null) {
                return null;
            }
            exploreClockStruct.dialBitmap = exploreDialBitmap4;
            exploreClockStruct.hourDrawable = hourDrawable;
            exploreClockStruct.minuteDrawable = minuteDrawable;
            return createExploreClockWithHourAndMinute(true, exploreClockStruct, clockExploreXmlAttr, null);
        }
        String dynamicIconPath = DYNAMIC_ICON_DIR;
        String resDir = getDensityResPath(this.mResources);
        String png = getDialName(status);
        String dialPath2 = dynamicIconPath + this.mComponentName.getPackageName() + "/" + resDir + png;
        String minutePath = dynamicIconPath + this.mComponentName.getPackageName() + "/" + resDir + "clock_minute.png";
        String hourPath = dynamicIconPath + this.mComponentName.getPackageName() + "/" + resDir + "clock_hour.png";
        Bitmap exploreDialBitmap5 = BitmapFactory.decodeFile(dialPath2);
        if (exploreDialBitmap5 == null) {
            String dialPath3 = dynamicIconPath + this.mComponentName.getPackageName() + "/" + png;
            exploreDialBitmap5 = BitmapFactory.decodeFile(dialPath3);
            if (exploreDialBitmap5 == null) {
                dialPath = dialPath3;
                exploreDialBitmap5 = BitmapFactory.decodeFile(dynamicIconPath + this.mComponentName.getPackageName() + "/" + resDir + "clock_dial.png");
            } else {
                dialPath = dialPath3;
            }
            if (exploreDialBitmap5 == null) {
                exploreDialBitmap5 = BitmapFactory.decodeFile(dynamicIconPath + this.mComponentName.getPackageName() + "/clock_dial.png");
                dialPath2 = dialPath;
            } else {
                dialPath2 = dialPath;
            }
        }
        Bitmap hourBitmap2 = BitmapFactory.decodeFile(hourPath);
        if (hourBitmap2 == null) {
            hourPath = dynamicIconPath + this.mComponentName.getPackageName() + "/clock_hour.png";
            hourBitmap2 = BitmapFactory.decodeFile(hourPath);
        }
        Bitmap minuteBitmap2 = BitmapFactory.decodeFile(minutePath);
        if (minuteBitmap2 == null) {
            minutePath = dynamicIconPath + this.mComponentName.getPackageName() + "/clock_minute.png";
            minuteBitmap2 = BitmapFactory.decodeFile(minutePath);
        }
        if (hourBitmap2 != null && minuteBitmap2 != null) {
            Bitmap hourBitmap3 = Bitmap.createScaledBitmap(hourBitmap2, mIconSize, mIconSize, true);
            if (isSetBitmapDensity) {
                setBitmapDensityFromContext(hourBitmap3);
            }
            Bitmap minuteBitmap3 = Bitmap.createScaledBitmap(minuteBitmap2, mIconSize, mIconSize, true);
            if (isSetBitmapDensity) {
                setBitmapDensityFromContext(minuteBitmap3);
            }
            hourDrawable = new BitmapDrawable(this.mResources, hourBitmap3);
            Bitmap bitmap = exploreDialBitmap5;
            minuteDrawable = new BitmapDrawable(this.mResources, minuteBitmap3);
            exploreDialBitmap = bitmap;
        } else {
            exploreDialBitmap = exploreDialBitmap5;
            hourDrawable = null;
            minuteDrawable = null;
        }
        if (hourDrawable != null) {
        }
        return null;
    }

    public Bitmap createExploreClockWithHourAndMinute(boolean init, ExploreClockIconStruct exploreClockIconStruct, ClockExploreXmlAttr clockExploreXmlAttr, Rect boundRect) {
        Bitmap dynamicClockBitmap;
        Bitmap newDialBitmap;
        if (!this.mIsDynamicClockEnabled || exploreClockIconStruct == null) {
            return null;
        }
        if (clockExploreXmlAttr == null) {
            return null;
        }
        Canvas canvas = new Canvas();
        canvas.setNightMode(0);
        canvas.setDrawFilter(this.mDrawFilter);
        Bitmap dialBitmap = exploreClockIconStruct.dialBitmap;
        if (dialBitmap == null || (dynamicClockBitmap = Bitmap.createBitmap(dialBitmap)) == null) {
            return null;
        }
        if (dynamicClockBitmap.isMutable()) {
            canvas.setBitmap(dynamicClockBitmap);
            newDialBitmap = null;
        } else {
            Bitmap newDialBitmap2 = dynamicClockBitmap.copy(Bitmap.Config.ARGB_8888, true);
            canvas.setBitmap(newDialBitmap2);
            newDialBitmap = newDialBitmap2;
        }
        if (this.mPaint != null) {
            this.mPaint.setAlpha(255);
        }
        float dialCenterX = dynamicClockBitmap.getWidth() / 2;
        float dialCenterY = dynamicClockBitmap.getHeight() / 2;
        Calendar mCalendar = Calendar.getInstance();
        int hour = mCalendar.get(10);
        int minute = mCalendar.get(12);
        float hourRotation = (hour * 30.0f) + ((minute / 60.0f) * 30.0f) + 180.0f;
        float minuteRotation = (minute * 6.0f) + 0.0f;
        Bitmap newDialBitmap3 = newDialBitmap;
        boolean result = updateExploreClockWithDrawable(exploreClockIconStruct.hourDrawable, exploreClockIconStruct.minuteDrawable, clockExploreXmlAttr, canvas, dialCenterX, dialCenterY, 1.0f, 1.0f, hourRotation, minuteRotation);
        if (result) {
            if (newDialBitmap3 != null) {
                if (newDialBitmap3.getDensity() != DisplayMetrics.DENSITY_DEVICE) {
                    newDialBitmap3.setDensity(DisplayMetrics.DENSITY_DEVICE);
                }
                return newDialBitmap3;
            }
            if (dynamicClockBitmap.getDensity() != DisplayMetrics.DENSITY_DEVICE) {
                dynamicClockBitmap.setDensity(DisplayMetrics.DENSITY_DEVICE);
            }
            return dynamicClockBitmap;
        }
        return null;
    }

    private boolean updateExploreClockWithDrawable(Drawable hourDrawable, Drawable minuteDrawable, ClockExploreXmlAttr clockExploreXmlAttr, Canvas canvas, float dialCenterX, float dialCenterY, float scaleWidth, float scaleHeight, float hourRotation, float minuteRotation) {
        if (hourDrawable == null || minuteDrawable == null || clockExploreXmlAttr == null) {
            return false;
        }
        if (canvas == null) {
            return false;
        }
        int width = minuteDrawable.getIntrinsicWidth();
        int height = minuteDrawable.getIntrinsicHeight();
        float minLeft = (clockExploreXmlAttr.mMinuteLeftOffset * scaleWidth) + dialCenterX;
        canvas.save();
        canvas.setDrawFilter(this.mDrawFilter);
        canvas.rotate(minuteRotation, dialCenterX, dialCenterY);
        this.mRect.left = (int) minLeft;
        this.mRect.top = (int) ((clockExploreXmlAttr.mMinuteTopOffset * scaleHeight) + dialCenterY);
        this.mRect.right = this.mRect.left + width;
        this.mRect.bottom = this.mRect.top + height;
        minuteDrawable.setBounds(this.mRect);
        minuteDrawable.draw(canvas);
        canvas.restore();
        int width2 = hourDrawable.getIntrinsicWidth();
        int height2 = hourDrawable.getIntrinsicHeight();
        float hourLeft = (clockExploreXmlAttr.mHourLeftOffset * scaleWidth) + dialCenterX;
        canvas.save();
        canvas.setDrawFilter(this.mDrawFilter);
        canvas.rotate(hourRotation, dialCenterX, dialCenterY);
        this.mRect.left = (int) hourLeft;
        this.mRect.top = (int) ((clockExploreXmlAttr.mHourTopOffset * scaleHeight) + dialCenterY);
        this.mRect.right = this.mRect.left + width2;
        this.mRect.bottom = this.mRect.top + height2;
        hourDrawable.setBounds(this.mRect);
        hourDrawable.draw(canvas);
        canvas.restore();
        return true;
    }
}
