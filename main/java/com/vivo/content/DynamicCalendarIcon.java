package com.vivo.content;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.text.format.DateUtils;
import android.text.format.Time;
import com.android.internal.logging.nano.MetricsProto;
import com.vivo.common.utils.VLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: classes5.dex */
public class DynamicCalendarIcon extends DynamicIcon {
    public static final int DEFAULT_DATE_TEXT_COLOR = -12698050;
    public static final int DEFAULT_WEEK_TEXT_COLOR = -1;
    public static final int PURE_BLACK_COLOR = -16777216;
    public static final String TAG = "FrameworkDynamicCalendarIcon";
    private static Map<Integer, CalendarExploreXmlAttr> mExploreXmlAttrMap = new HashMap();
    private String mBackground;
    private boolean mDateimage;
    private final String TAG_CALENDAR = "calendar";
    private final String TAG_DATEIMAGE = "dateimage";
    private final String TAG_CALENDARTWEEK = "calendartweek";
    private final String TAG_WEEKTEXTSIZE = "weektextsize";
    private final String TAG_WEEKTEXTCOLOR = "weektextcolor";
    private final String TAG_WEEKLEFTOFFSET = "weekleftoffset";
    private final String TAG_WEEKTOPOFFSET = "weektopoffset";
    private final String TAG_CALENDARDATE = "calendardate";
    private final String TAG_DATETEXTSIZE = "datetextsize";
    private final String TAG_DATETEXTCOLOR = "datetextcolor";
    private final String TAG_DATELEFTOFFSET = "dateleftoffset";
    private final String TAG_DATETOPOFFSET = "datetopoffset";
    private final String TAG_BACKGROUND = "background";
    private final String TAG_DEFAULT_CALENDAR = "vivodefault";
    private final String TAG_FONTSWEIGHT = "fontsweight";
    private boolean mCalendar = true;
    private boolean mCalendartweek = true;
    private int mWeektextsize = 18;
    private int mWeektextcolor = -1;
    private int mWeekleftoffset = 0;
    private int mWeektopoffset = 0;
    private boolean mCalendardate = true;
    private int mDatetextsize = 45;
    private int mDatetextcolor = DEFAULT_DATE_TEXT_COLOR;
    private int mDateleftoffset = 0;
    private int mDatetopoffset = 0;
    private boolean mDefaultCalendar = false;
    private int mFontsweight = 40;
    private final String CALENDAR_ICON_STATUS = "com.bbk.calendar.icon.status";

    public static class CalendarExploreXmlAttr {
        private int mWeekleftoffset = (int) (DynamicIcon.DYNAMIC_ICON_INFO_SCALE * 36.0f);
        private int mWeektopoffset = (int) (DynamicIcon.DYNAMIC_ICON_INFO_SCALE * 53.0f);
        private int mWeekFontSize = (int) (DynamicIcon.DYNAMIC_ICON_INFO_SCALE * 35.0f);
        private int mWeekColor = Color.parseColor("#FFF55353");
        private int mDateleftoffset = (int) (DynamicIcon.DYNAMIC_ICON_INFO_SCALE * 93.0f);
        private int mDatetopoffset = (int) (DynamicIcon.DYNAMIC_ICON_INFO_SCALE * 53.0f);
        private int mDateFontSize = (int) (DynamicIcon.DYNAMIC_ICON_INFO_SCALE * 100.0f);
        private int mDateColor = Color.parseColor("#333231");
        private int mFontsWeight = 45;
    }

    public DynamicCalendarIcon(ComponentName componetName) {
        this.mComponentName = componetName;
        initParams();
    }

    @Override // com.vivo.content.DynamicIcon
    public Bitmap getIcon(Context context) throws ParserConfigurationException, SAXException, IOException {
        Bitmap icon = super.getIcon(context);
        if (icon == null) {
            String themePath = VivoTheme.getThemePath() + "launcher/iconsize.xml";
            File config = new File(themePath);
            if (config.exists()) {
                parserConfig(config, false, 1, false);
                return createDynamicIcon(context);
            }
            return icon;
        }
        return icon;
    }

    @Override // com.vivo.content.DynamicIcon
    protected void parserConfig(File config, boolean isOs2NewTheme, int morphState, boolean isOldConfigForMorph) throws ParserConfigurationException, SAXException, IOException {
        DefaultHandler handler;
        try {
            InputStream instream = new FileInputStream(config);
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser parser = factory.newSAXParser();
            String themePath = VivoTheme.getThemePath();
            if (config.getAbsolutePath().equals(themePath + "launcher/iconsize.xml")) {
                handler = new OldEditionSAXEventHandler();
                this.mBackground = themePath + "launcher/calendar_bg.png";
            } else {
                handler = new SAXEventHandler(isOs2NewTheme, morphState, isOldConfigForMorph);
            }
            parser.parse(instream, handler);
        } catch (Exception e) {
            VLog.d(TAG, "parser dynamic icon manifest failed!", e);
        }
    }

    @Override // com.vivo.content.DynamicIcon
    protected Bitmap createDynamicIcon(Context context) {
        Bitmap bitmap;
        float offsetY;
        Bitmap scaledDateIcon;
        if (this.mCalendar || this.mDefaultCalendar || context == null) {
            return null;
        }
        Time time = new Time();
        time.set(System.currentTimeMillis());
        String date = String.valueOf(time.monthDay);
        int width = mIconSize;
        int height = mIconSize;
        Resources res = context.getResources();
        float density = res.getDisplayMetrics().density;
        int datetextsize = this.mDatetextsize;
        if (!IS_TABLET_DEVICE) {
            int widthPixels = res.getDisplayMetrics().widthPixels;
            int heightPixels = res.getDisplayMetrics().heightPixels;
            int displayPixels = widthPixels < heightPixels ? widthPixels : heightPixels;
            float datetextsizeScale = density / (displayPixels / 360);
            datetextsize = (int) (this.mDatetextsize * datetextsizeScale);
        }
        if (this.mDateimage) {
            String datePath = DYNAMIC_ICON_DIR + this.mComponentName.getPackageName() + "/" + date + ".png";
            Bitmap dateIcon = BitmapFactory.decodeFile(datePath);
            if (dateIcon != null && (scaledDateIcon = Bitmap.createScaledBitmap(dateIcon, width, height, false)) != null) {
                return scaledDateIcon;
            }
        }
        int textureSize = mIconSize;
        Bitmap bitmap2 = Bitmap.createBitmap(textureSize, textureSize, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas();
        canvas.setBitmap(bitmap2);
        canvas.setNightMode(0);
        StringBuilder calendarBgPathDensity = new StringBuilder();
        calendarBgPathDensity.append(DYNAMIC_ICON_DIR).append(this.mComponentName.getPackageName()).append("/");
        String path = getDensityResPath(res);
        if (path != null) {
            calendarBgPathDensity.append(path);
        }
        String png = getCalendarName(Settings.System.getIntForUser(context.getContentResolver(), "com.bbk.calendar.icon.status", 0, mUserId));
        VLog.d(TAG, "createDynamicIcon calendar_png = " + png);
        Bitmap b = BitmapFactory.decodeFile(calendarBgPathDensity.toString() + png);
        if (b == null) {
            StringBuilder calendarBgPath = new StringBuilder();
            calendarBgPath.append(DYNAMIC_ICON_DIR).append(this.mComponentName.getPackageName()).append("/");
            b = BitmapFactory.decodeFile(calendarBgPath.toString() + png);
            if (b == null) {
                b = BitmapFactory.decodeFile(calendarBgPathDensity.toString() + "calendar_bg.png");
            }
            if (b == null) {
                b = BitmapFactory.decodeFile(calendarBgPath.toString() + "calendar_bg.png");
            }
        }
        if (b == null) {
            return null;
        }
        Bitmap iconBmp = Bitmap.createScaledBitmap(b, width, height, true);
        BitmapDrawable calIcon = new BitmapDrawable(res, iconBmp);
        int left = (textureSize - width) / 2;
        int top = (textureSize - height) / 2;
        Rect sOldBounds = new Rect();
        sOldBounds.set(calIcon.getBounds());
        calIcon.setBounds(left, top, left + width, top + height);
        calIcon.draw(canvas);
        calIcon.setBounds(sOldBounds);
        Paint textPaint = new Paint();
        textPaint.setAntiAlias(true);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setAntiAlias(true);
        time.set(System.currentTimeMillis());
        int weekHeight = (int) res.getDimension(51118129);
        int dateHeight = (int) res.getDimension(51118128);
        String weekDay = DateUtils.getDayOfWeekString(time.weekDay + 1, 10);
        String weekDayShort = DateUtils.getDayOfWeekString(time.weekDay + 1, 30);
        textPaint.setTextSize(this.mWeektextsize);
        textPaint.setColor(this.mWeektextcolor);
        Typeface typeface = getTypefaceCatch(this.mFontsweight);
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
        float textX = (textureSize * 0.5f) + this.mWeekleftoffset;
        float textY = this.mWeektopoffset + weekHeight;
        if (this.mCalendartweek) {
            Calendar.getInstance();
            String countryCode = res.getConfiguration().locale.getCountry();
            if (countryCode.equals("US")) {
                bitmap = bitmap2;
                weekDay = weekDay.substring(0, 3).toUpperCase();
            } else {
                bitmap = bitmap2;
                if (countryCode.equals("RU")) {
                    if ((time.weekDay == 1) | (time.weekDay == 0)) {
                        weekDay = weekDayShort;
                    }
                }
            }
            canvas.drawText(weekDay, textX, textY, textPaint);
        } else {
            bitmap = bitmap2;
        }
        textPaint.setTextSize(datetextsize);
        textPaint.setColor(this.mDatetextcolor);
        Rect dateTextRect = new Rect();
        Rect bgRect = new Rect();
        textPaint.getTextBounds(date, 0, date.getBytes().length, dateTextRect);
        Bitmap dateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas();
        c.setBitmap(dateBitmap);
        c.setNightMode(0);
        textPaint.reset();
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
        textPaint.setTextSize(datetextsize);
        textPaint.setColor(this.mDatetextcolor);
        textPaint.setAntiAlias(true);
        textPaint.setTextAlign(Paint.Align.LEFT);
        c.drawText(date, 0.0f, dateTextRect.height() + 30, textPaint);
        ImageUtil.computeOutlineRect(dateBitmap, dateTextRect);
        Bitmap bitmap3 = bitmap;
        ImageUtil.computeOutlineRect(bitmap3, bgRect);
        float textY2 = dateHeight + this.mDatetopoffset;
        float offsetX = (bgRect.left + (bgRect.width() / 2)) - (dateTextRect.left + (dateTextRect.width() / 2));
        int iHeight = bgRect.top + (bgRect.height() / 2);
        int datetextsize2 = dateTextRect.top;
        float offsetY2 = iHeight - (datetextsize2 + (dateTextRect.height() / 2));
        if (!this.mCalendartweek) {
            offsetY = this.mDatetopoffset + (height * 0.4f) + offsetY2;
        } else {
            offsetY = (bgRect.top - dateTextRect.top) + textY2;
        }
        float offsetY3 = offsetY - dateTextRect.height();
        textPaint.reset();
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setFlags(1);
        if (this.mCalendardate) {
            canvas.drawBitmap(dateBitmap, offsetX, offsetY3, textPaint);
        }
        dateBitmap.recycle();
        canvas.setBitmap(null);
        return bitmap3;
    }

    private class SAXEventHandler extends DefaultHandler {
        private String backgroundElement;
        private boolean dateimageElement;
        private boolean isOldConfigForMorph;
        private boolean isOs2NewTheme;
        private int morphState;
        private String tempString;
        private boolean calendarElement = true;
        private boolean calendarweekElement = true;
        private int weektextsizeElement = (int) (DynamicIcon.DYNAMIC_ICON_INFO_SCALE * 18.0f);
        private int weektextcolorElement = -1;
        private int weekleftoffsetElement = 0;
        private int weektopoffsetElement = 0;
        private boolean calendardateElement = true;
        private int datetextsizeElement = (int) (DynamicIcon.DYNAMIC_ICON_INFO_SCALE * 45.0f);
        private int fontsWeightElement = (int) (DynamicIcon.DYNAMIC_ICON_INFO_SCALE * 45.0f);
        private int themeResVersionElement = 0;
        private int datetextcolorElement = DynamicCalendarIcon.DEFAULT_DATE_TEXT_COLOR;
        private int dateleftoffsetElement = 0;
        private int datetopoffsetElement = 0;

        public SAXEventHandler(boolean isOs2NewTheme, int morphState, boolean isOldConfigForMorph) {
            this.isOs2NewTheme = false;
            this.morphState = -1;
            this.isOldConfigForMorph = false;
            this.isOs2NewTheme = isOs2NewTheme;
            this.morphState = morphState;
            this.isOldConfigForMorph = isOldConfigForMorph;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String uri, String localName, String name, Attributes attributes) throws SAXException {
            this.tempString = localName;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String uri, String localName, String name) throws SAXException {
            this.tempString = null;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] ch, int start, int length) throws SAXException {
            String valueString = new String(ch, start, length);
            float densityScale = DynamicIcon.DYNAMIC_ICON_INFO_SCALE;
            if (this.isOs2NewTheme && !DynamicIcon.IS_TABLET_DEVICE) {
                float displaySizeScale = DynamicCalendarIcon.this.getDisplaySizeDensityScale();
                if (displaySizeScale != 1.0d) {
                    densityScale *= displaySizeScale;
                }
            } else {
                densityScale = DynamicCalendarIcon.this.getDensityScale();
            }
            try {
                if ("calendar".equals(this.tempString)) {
                    this.calendarElement = Boolean.parseBoolean(valueString);
                    return;
                }
                if ("dateimage".equals(this.tempString)) {
                    this.dateimageElement = Boolean.parseBoolean(valueString);
                    return;
                }
                if ("calendartweek".equals(this.tempString)) {
                    this.calendarweekElement = Boolean.parseBoolean(valueString);
                    return;
                }
                if ("weektextsize".equals(this.tempString)) {
                    this.weektextsizeElement = (int) (Float.parseFloat(valueString) * densityScale);
                    return;
                }
                if ("weektextcolor".equals(this.tempString)) {
                    this.weektextcolorElement = Integer.parseInt(valueString);
                    if (this.weektextcolorElement == 0) {
                        this.weektextcolorElement = -1;
                        return;
                    } else {
                        this.weektextcolorElement |= -16777216;
                        return;
                    }
                }
                if ("weekleftoffset".equals(this.tempString)) {
                    this.weekleftoffsetElement = (int) (Float.parseFloat(valueString) * densityScale);
                    return;
                }
                if ("weektopoffset".equals(this.tempString)) {
                    this.weektopoffsetElement = (int) (Float.parseFloat(valueString) * densityScale);
                    return;
                }
                if ("calendardate".equals(this.tempString)) {
                    this.calendardateElement = Boolean.parseBoolean(valueString);
                    return;
                }
                if ("datetextsize".equals(this.tempString)) {
                    this.datetextsizeElement = (int) (Float.parseFloat(valueString) * densityScale);
                    return;
                }
                if ("datetextcolor".equals(this.tempString)) {
                    this.datetextcolorElement = Integer.parseInt(valueString);
                    if (this.datetextcolorElement == 0) {
                        this.datetextcolorElement = DynamicCalendarIcon.DEFAULT_DATE_TEXT_COLOR;
                        return;
                    } else {
                        this.datetextcolorElement |= -16777216;
                        return;
                    }
                }
                if ("dateleftoffset".equals(this.tempString)) {
                    this.dateleftoffsetElement = (int) (Float.parseFloat(valueString) * densityScale);
                    return;
                }
                if ("datetopoffset".equals(this.tempString)) {
                    this.datetopoffsetElement = (int) (Float.parseFloat(valueString) * densityScale);
                    return;
                }
                if ("background".equals(this.tempString)) {
                    if (!valueString.isEmpty()) {
                        this.backgroundElement = DynamicIcon.DYNAMIC_ICON_DIR + DynamicCalendarIcon.this.mComponentName.getPackageName() + "/" + valueString;
                        return;
                    }
                    return;
                }
                if ("vivodefault".equals(this.tempString)) {
                    DynamicCalendarIcon.this.mDefaultCalendar = Boolean.parseBoolean(valueString);
                } else if ("fontsweight".equals(this.tempString)) {
                    if (this.isOs2NewTheme && !DynamicIcon.IS_TABLET_DEVICE) {
                        this.fontsWeightElement = (int) Float.parseFloat(valueString);
                    } else {
                        this.fontsWeightElement = (int) (Float.parseFloat(valueString) * densityScale);
                    }
                }
            } catch (NumberFormatException e) {
                VLog.e(DynamicCalendarIcon.TAG, "parse calendar manifest.xml error = " + e);
                this.calendarElement = true;
            }
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() throws SAXException {
            DynamicCalendarIcon.this.mCalendar = this.calendarElement;
            DynamicCalendarIcon.this.mDateimage = this.dateimageElement;
            DynamicCalendarIcon.this.mCalendartweek = this.calendarweekElement;
            DynamicCalendarIcon.this.mCalendardate = this.calendardateElement;
            VLog.d(DynamicCalendarIcon.TAG, "SAXEventHandler isOs2NewTheme = " + this.isOs2NewTheme + ", calendarElement = " + this.calendarElement + ", dateimageElement = " + this.dateimageElement + ", calendarweekElement = " + this.calendarweekElement + ", calendardateElement = " + this.calendardateElement + ", weektextsizeElement = " + this.weektextsizeElement + ", weektextcolorElement = " + this.weektextcolorElement + ", weekleftoffsetElement = " + this.weekleftoffsetElement + ", weektopoffsetElement = " + this.weektopoffsetElement + ", datetextsizeElement = " + this.datetextsizeElement + ", datetextcolorElement = " + this.datetextcolorElement + ", dateleftoffsetElement = " + this.dateleftoffsetElement + ", datetopoffsetElement = " + this.datetopoffsetElement + ", backgroundElement = " + this.backgroundElement + ", fontsWeightElement = " + this.fontsWeightElement);
            if (this.isOs2NewTheme) {
                if (this.morphState != -1 && !this.isOldConfigForMorph) {
                    CalendarExploreXmlAttr calendarExploreXmlAttr = (CalendarExploreXmlAttr) DynamicCalendarIcon.mExploreXmlAttrMap.get(Integer.valueOf(this.morphState));
                    calendarExploreXmlAttr.mWeekFontSize = this.weektextsizeElement;
                    calendarExploreXmlAttr.mWeekColor = this.weektextcolorElement;
                    calendarExploreXmlAttr.mWeekleftoffset = this.weekleftoffsetElement;
                    calendarExploreXmlAttr.mWeektopoffset = this.weektopoffsetElement;
                    calendarExploreXmlAttr.mDateFontSize = this.datetextsizeElement;
                    calendarExploreXmlAttr.mDateColor = this.datetextcolorElement;
                    calendarExploreXmlAttr.mDateleftoffset = this.dateleftoffsetElement;
                    calendarExploreXmlAttr.mDatetopoffset = this.datetopoffsetElement;
                    calendarExploreXmlAttr.mFontsWeight = this.fontsWeightElement;
                    return;
                }
                return;
            }
            DynamicCalendarIcon.this.mWeektextsize = this.weektextsizeElement;
            DynamicCalendarIcon.this.mWeektextcolor = this.weektextcolorElement;
            DynamicCalendarIcon.this.mWeekleftoffset = this.weekleftoffsetElement;
            DynamicCalendarIcon.this.mWeektopoffset = this.weektopoffsetElement;
            DynamicCalendarIcon.this.mDatetextsize = this.datetextsizeElement;
            DynamicCalendarIcon.this.mDatetextcolor = this.datetextcolorElement;
            DynamicCalendarIcon.this.mDateleftoffset = this.dateleftoffsetElement;
            DynamicCalendarIcon.this.mDatetopoffset = this.datetopoffsetElement;
            DynamicCalendarIcon.this.mBackground = this.backgroundElement;
            DynamicCalendarIcon.this.mFontsweight = this.fontsWeightElement;
        }
    }

    private class OldEditionSAXEventHandler extends DefaultHandler {
        private static final String CALENDAR_ICON_REPLACE = "calendar";
        private static final String CALENDAR_MONTH_LEFT_OFFSET = "monthleftoffset";
        private static final String CALENDAR_MONTH_SHADOW_COLOR = "monthtextshadowcolor";
        private static final String CALENDAR_MONTH_SHOW = "calendarmonth";
        private static final String CALENDAR_MONTH_TEXTCOLOR = "monthtextcolor";
        private static final String CALENDAR_MONTH_TEXTSIZE = "monthtextsize";
        private static final String CALENDAR_MONTH_TOP_OFFSET = "monthtopoffset";
        private static final String CALENDAR_MONTH_TOP_SHADOW_Y = "monthtextshadowy";
        private static final String CALENDAR_WEEK_LEFT_OFFSET = "weekleftoffset";
        private static final String CALENDAR_WEEK_SHOW = "calendartweek";
        private static final String CALENDAR_WEEK_TEXTCOLOR = "weektextcolor";
        private static final String CALENDAR_WEEK_TEXTSIZE = "weektextsize";
        private static final String CALENDAR_WEEK_TOP_OFFSET = "weektopoffset";
        private String tempString;

        private OldEditionSAXEventHandler() {
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String uri, String localName, String name, Attributes attributes) throws SAXException {
            this.tempString = localName;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String uri, String localName, String name) throws SAXException {
            this.tempString = null;
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] ch, int start, int length) throws SAXException {
            String valueString = new String(ch, start, length);
            if (CALENDAR_ICON_REPLACE.equals(this.tempString)) {
                DynamicCalendarIcon.this.mCalendar = Boolean.parseBoolean(valueString);
                return;
            }
            if (CALENDAR_WEEK_SHOW.equals(this.tempString)) {
                DynamicCalendarIcon.this.mCalendartweek = Boolean.parseBoolean(valueString);
                return;
            }
            if (CALENDAR_WEEK_TEXTSIZE.equals(this.tempString)) {
                DynamicCalendarIcon.this.mWeektextsize = Integer.parseInt(valueString);
                return;
            }
            if (CALENDAR_WEEK_TEXTCOLOR.equals(this.tempString)) {
                DynamicCalendarIcon.this.mWeektextcolor = Integer.parseInt(valueString);
                return;
            }
            if (CALENDAR_WEEK_LEFT_OFFSET.equals(this.tempString)) {
                DynamicCalendarIcon.this.mWeekleftoffset = Integer.parseInt(valueString);
                return;
            }
            if (CALENDAR_WEEK_TOP_OFFSET.equals(this.tempString)) {
                DynamicCalendarIcon.this.mWeektopoffset = Integer.parseInt(valueString);
                return;
            }
            if (CALENDAR_MONTH_SHOW.equals(this.tempString)) {
                DynamicCalendarIcon.this.mCalendardate = Boolean.parseBoolean(valueString);
                return;
            }
            if (CALENDAR_MONTH_TEXTSIZE.equals(this.tempString)) {
                DynamicCalendarIcon.this.mDatetextsize = Integer.parseInt(valueString);
                return;
            }
            if (CALENDAR_MONTH_TEXTCOLOR.equals(this.tempString)) {
                DynamicCalendarIcon.this.mDatetextcolor = Integer.parseInt(valueString);
                if (DynamicCalendarIcon.this.mDatetextcolor == 0) {
                    DynamicCalendarIcon.this.mDatetextcolor = DynamicCalendarIcon.DEFAULT_DATE_TEXT_COLOR;
                    return;
                } else {
                    DynamicCalendarIcon.this.mDatetextcolor |= -16777216;
                    return;
                }
            }
            if (CALENDAR_MONTH_LEFT_OFFSET.equals(this.tempString)) {
                DynamicCalendarIcon.this.mDateleftoffset = Integer.parseInt(valueString);
            } else if (CALENDAR_MONTH_TOP_OFFSET.equals(this.tempString)) {
                DynamicCalendarIcon.this.mDatetopoffset = Integer.parseInt(valueString);
            } else {
                VLog.w(DynamicCalendarIcon.TAG, "unknow tag " + this.tempString + " is found when read theme");
            }
        }
    }

    private String getCalendarName(int status) {
        return !OVERSEA ? 1 == status ? "calendar_bg_1.png" : "calendar_bg_0.png" : 1 == status ? "calendar_bg_update.png" : "calendar_bg.png";
    }

    private void initParams() {
        CalendarExploreXmlAttr dSMorphState = new CalendarExploreXmlAttr();
        dSMorphState.mWeekleftoffset = (int) (DYNAMIC_ICON_INFO_SCALE * 120.0f);
        dSMorphState.mWeektopoffset = (int) (DYNAMIC_ICON_INFO_SCALE * 83.0f);
        dSMorphState.mWeekFontSize = (int) (DYNAMIC_ICON_INFO_SCALE * 36.0f);
        dSMorphState.mWeekColor = Color.parseColor("#FFF55353");
        dSMorphState.mDateleftoffset = (int) (DYNAMIC_ICON_INFO_SCALE * 119.0f);
        dSMorphState.mDatetopoffset = (int) (DYNAMIC_ICON_INFO_SCALE * 176.0f);
        dSMorphState.mDateFontSize = (int) (DYNAMIC_ICON_INFO_SCALE * 96.0f);
        dSMorphState.mDateColor = Color.parseColor("#333231");
        dSMorphState.mFontsWeight = 45;
        mExploreXmlAttrMap.put(1, dSMorphState);
    }

    @Override // com.vivo.content.DynamicIcon
    public Bitmap createExploreDynamicIcon(Context context, int morphState, int iconStyle, int backColor, int foreColor, int mainColor) {
        Resources res;
        if (this.mCalendar || context == null) {
            return null;
        }
        if (morphState == -1 || (res = context.getResources()) == null) {
            return null;
        }
        Drawable bgDrawable = null;
        int status = Settings.System.getIntForUser(context.getContentResolver(), "com.bbk.calendar.icon.status", 0, mUserId);
        VLog.d(TAG, "createExploreDynamicIcon morphState = " + morphState + ", iconStyle = " + iconStyle + ", backColor = " + backColor + ", foreColor = " + foreColor + ", mainColor = " + mainColor + ", status = " + status);
        if (iconStyle == 5 || iconStyle == 6) {
            String[] strings = {"com_bbk_calendar_b_s" + iconStyle + "_1x1_" + status + "_bg", "com_bbk_calendar_b_s" + iconStyle + "_1x1_" + status + "_sc"};
            int[] colors = {backColor, mainColor};
            IconRedrawManger iconRedrawManger = IconRedrawManger.getInstance(context);
            if (iconRedrawManger != null) {
                bgDrawable = iconRedrawManger.getSimpleResFromNameList(strings, colors);
            }
        } else {
            StringBuilder calendarBgPathDensity = new StringBuilder();
            calendarBgPathDensity.append(DYNAMIC_ICON_DIR).append(this.mComponentName.getPackageName()).append("/");
            String path = getDensityResPath(res);
            if (path != null) {
                calendarBgPathDensity.append(path);
            }
            String png = getCalendarName(status);
            Bitmap bg = BitmapFactory.decodeFile(calendarBgPathDensity.toString() + png);
            if (bg == null) {
                StringBuilder calendarBgPath = new StringBuilder();
                calendarBgPath.append(DYNAMIC_ICON_DIR).append(this.mComponentName.getPackageName()).append("/");
                Bitmap bg2 = BitmapFactory.decodeFile(calendarBgPath.toString() + png);
                bg = bg2 == null ? BitmapFactory.decodeFile(calendarBgPathDensity.toString() + "calendar_bg.png") : bg2;
                if (bg == null) {
                    bg = BitmapFactory.decodeFile(calendarBgPath.toString() + "calendar_bg.png");
                }
            }
            if (bg != null) {
                bgDrawable = new BitmapDrawable(res, bg);
            }
        }
        Canvas canvas = new Canvas();
        if (bgDrawable != null) {
            canvas.setNightMode(0);
            Bitmap icon = Bitmap.createBitmap(mIconSize, mIconSize, Bitmap.Config.ARGB_8888);
            canvas.setBitmap(icon);
            bgDrawable.setBounds(0, 0, icon.getWidth(), icon.getHeight());
            bgDrawable.draw(canvas);
            Paint textPaint = new Paint();
            textPaint.setAntiAlias(true);
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setAntiAlias(true);
            CalendarExploreXmlAttr calendarExploreXmlAttr = mExploreXmlAttrMap.get(Integer.valueOf(morphState));
            Typeface type = getTypefaceCatch((!IS_OS_4_0 || calendarExploreXmlAttr == null) ? MetricsProto.MetricsEvent.ACTION_SKIP_DISCLAIMER_SELECTED : calendarExploreXmlAttr.mFontsWeight);
            if (this.mCalendartweek) {
                canvas.save();
                if (type != null) {
                    textPaint.setTypeface(type);
                }
                textPaint.setTextSize(calendarExploreXmlAttr.mWeekFontSize);
                if (iconStyle == 5 || iconStyle == 6) {
                    textPaint.setColor(foreColor);
                } else {
                    textPaint.setColor(context.getColor(50856041));
                }
                Rect str = new Rect();
                String weekDay = getWeekday(res) + "";
                if (weekDay != null) {
                    textPaint.getTextBounds(weekDay, 0, weekDay.length(), str);
                    float textX = calendarExploreXmlAttr.mWeekleftoffset;
                    float textY = calendarExploreXmlAttr.mWeektopoffset;
                    canvas.drawText(weekDay, textX, textY, textPaint);
                }
                canvas.restore();
            }
            if (this.mCalendardate) {
                canvas.save();
                if (IS_OS_4_0) {
                    type = getTypefaceCatch(60);
                }
                if (type != null) {
                    textPaint.setTypeface(type);
                }
                textPaint.setTextSize(calendarExploreXmlAttr.mDateFontSize);
                if (iconStyle == 5 || iconStyle == 6) {
                    textPaint.setColor(foreColor);
                } else {
                    textPaint.setColor(IS_OS_4_0 ? context.getColor(50856041) : calendarExploreXmlAttr.mDateColor);
                }
                Calendar cal = Calendar.getInstance();
                String date = cal.get(5) + "";
                float textX2 = calendarExploreXmlAttr.mDateleftoffset;
                float textY2 = calendarExploreXmlAttr.mDatetopoffset;
                canvas.drawText(date, textX2, textY2, textPaint);
                canvas.restore();
            }
            canvas.setBitmap(null);
            return icon;
        }
        return null;
    }

    private String getWeekday(Resources resources) {
        Time time = new Time();
        time.set(System.currentTimeMillis());
        String weekDay = DateUtils.getDayOfWeekString(time.weekDay + 1, 10);
        String weekDayShort = DateUtils.getDayOfWeekString(time.weekDay + 1, 30);
        String countryCode = resources.getConfiguration().locale.getCountry();
        if ("US".equals(countryCode) && weekDay != null) {
            return weekDay.substring(0, 3);
        }
        if ("RU".equals(countryCode)) {
            if ((time.weekDay == 1) | (time.weekDay == 0)) {
                return weekDayShort;
            }
            return weekDay;
        }
        return weekDay;
    }
}
