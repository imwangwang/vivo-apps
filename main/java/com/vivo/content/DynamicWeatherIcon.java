package com.vivo.content;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.hardware.gnss.GnssSignalType;
import android.media.MediaMetrics;
import android.net.Uri;
import android.telephony.ModemStatusTracker;
import android.text.TextUtils;
import android.widget.IVigourTierConfig;
import com.vivo.common.provider.Weather;
import com.vivo.common.utils.VLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: classes5.dex */
public class DynamicWeatherIcon extends DynamicIcon {
    public static final String ACTION_LBSCHANGE = "com.vivo.weather.ACTION_LBSCHANGE";
    public static final String ACTION_WEATHER_CHANGE = "com.vivo.weather.data.change";
    private static final int DEFAULT_DEGREE_TEXT_COLOR = -1;
    private static final String STR_CENTIGRADE = "℃";
    private static final String STR_FAHRENHEIT = "℉";
    private static final String STR_MINUS = "-";
    private static final String TAG = "FrameworkDynamicWeatherIcon";
    private static final String TAG_BACKGROUND = "background";
    private static final String TAG_DEGREELEFOFFSET = "degreeleftoffset";
    private static final String TAG_DEGREETEXTCOLOR = "degreetextcolor";
    private static final String TAG_DEGREETEXTCOLORCLOUDY = "degreetextcolorcloudy";
    private static final String TAG_DEGREETEXTCOLORFOG = "degreetextcolorfog";
    private static final String TAG_DEGREETEXTCOLORHAZE = "degreetextcolorhaze";
    private static final String TAG_DEGREETEXTCOLOROVERCAST = "degreetextcolorovercast";
    private static final String TAG_DEGREETEXTCOLORRAIN = "degreetextcolorrain";
    private static final String TAG_DEGREETEXTCOLORSNOW = "degreetextcolorsnow";
    private static final String TAG_DEGREETEXTCOLORSUN = "degreetextcolorsun";
    private static final String TAG_DEGREETEXTCOLORTHUNDER = "degreetextcolorthunder";
    private static final String TAG_DEGREETEXTSIZE = "degreetextsize";
    private static final String TAG_DEGREETOPOFFSET = "degreetopoffset";
    private static final String TAG_ENABLED = "weatherEnabled";
    private static final String TAG_LONGDEGREETEXTSIZE = "longdegreetextsize";
    private static final String TAG_TEMPCTOPOFFSET = "tempctopoffset";
    private static final String TAG_TEMPLEFTOFFSET = "temperatureleftoffset";
    private static final String TAG_TEMPNUMANDCOFFSET = "tempnumandcoffset";
    private static final String TAG_TEMPNUMFONTWEIGHT = "tempnumfontweight";
    private static final String TAG_TEMPNUMTEXTSIZE = "tempnumtextsize";
    private static final String TAG_TEMPOCFONTWEIGHT = "tempocfontweight";
    private static final String TAG_TEMPOCTEXTSIZE = "tempoctextsize";
    private static final String TAG_TEMPOCTOPDELTA = "tempoctopdelta";
    private static final String TAG_TEMPTOPOFFSET = "temperaturetopoffset";
    private static final String TAG_THEMERESVERSION = "version";
    private static final String TAG_WEATHERLEFTOFFSET = "weatherleftoffset";
    private static final String TAG_WEATHERTOPOFFSET = "weathertopoffset";
    private static final String WEATHER_AUTHORITY = "com.vivo.weather.provider";
    private static DynamicWeatherIcon mInstance;
    private String mBackground;
    private Bitmap mBackgroundBitmap;
    private Weather mWeather;
    private int mDegreeTextColor = -1;
    private int mDegreeTextSize = 110;
    private int mWeatherLeftOffset = 0;
    private int mWeatherTopOffset = 0;
    private int mDegreeLeftOffset = 0;
    private int mDegreeTopOffset = 0;
    private int mTempLeftOffset = 0;
    private int mTempTopOffset = 0;
    private int mLongDegreeTextSize = 110;
    private int mThemeResVersion = 0;
    private int mTempNumTextSize = 48;
    private int mTempoCTextSize = 44;
    private int mTempNumFontWeight = 50;
    private int mTempoCFontWeight = 40;
    private int mTempnumandcoffset = 0;
    private int mTempctopoffset = 0;
    private int mTempoctopdelta = 0;
    private String mCurrentTemp = "-1";
    private int mCurrentIcon = -1;
    private boolean mIsDynamicWeatherEnabled = true;
    private int mDegreeTextColorCloudy = -1;
    private int mDegreeTextColorFog = -1;
    private int mDegreeTextColorHazy = -1;
    private int mDegreeTextColorOvercast = -1;
    private int mDegreeTextColorRain = -1;
    private int mDegreeTextColorSnow = -1;
    private int mDegreeTextColorSun = -1;
    private int mDegreeTextColorThunder = -1;
    private boolean isNotShowTemp = IVigourTierConfig.VIGOUR_OVER_OS11;

    private DynamicWeatherIcon(ComponentName comp, Context context) {
        this.mComponentName = comp;
        this.mWeather = new Weather(context);
    }

    public static DynamicWeatherIcon getInstance(ComponentName comp, Context context) {
        if (mInstance == null) {
            synchronized (DynamicWeatherIcon.class) {
                if (mInstance == null) {
                    mInstance = new DynamicWeatherIcon(comp, context);
                }
            }
        }
        return mInstance;
    }

    @Override // com.vivo.content.DynamicIcon
    protected void parserConfig(File config, boolean isOs2NewTheme, int morphState, boolean isOldConfigForMorph) throws IOException {
        InputStream instream = null;
        try {
            try {
                try {
                    instream = new FileInputStream(config);
                    SAXParserFactory factory = SAXParserFactory.newInstance();
                    SAXParser parser = factory.newSAXParser();
                    DefaultHandler handler = new SAXEventHandler();
                    parser.parse(instream, handler);
                    instream.close();
                } catch (Exception e) {
                    VLog.d(TAG, "parser dynamic icon manifest failed!", e);
                    instream.close();
                }
            } catch (Throwable th) {
                try {
                    instream.close();
                } catch (IOException e2) {
                    VLog.d(TAG, "Error closing", e2);
                }
                throw th;
            }
        } catch (IOException e3) {
            VLog.d(TAG, "Error closing", e3);
        }
    }

    @Override // com.vivo.content.DynamicIcon
    public Bitmap createExploreDynamicIcon(Context context, int morphState, int iconStyle, int backColor, int foreColor, int mainColor) {
        return createDynamicIcon(context);
    }

    private class SAXEventHandler extends DefaultHandler {
        private String tempString;

        private SAXEventHandler() {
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
            try {
                if (DynamicWeatherIcon.TAG_DEGREETEXTSIZE.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeTextSize = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_DEGREETEXTCOLOR.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeTextColor = Integer.parseInt(valueString);
                    if (DynamicWeatherIcon.this.mDegreeTextColor == 0) {
                        DynamicWeatherIcon.this.mDegreeTextColor = -1;
                    } else {
                        DynamicWeatherIcon.this.mDegreeTextColor |= -16777216;
                    }
                } else if (DynamicWeatherIcon.TAG_DEGREETEXTCOLORCLOUDY.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeTextColorCloudy = Integer.parseInt(valueString);
                    if (DynamicWeatherIcon.this.mDegreeTextColorCloudy == 0) {
                        DynamicWeatherIcon.this.mDegreeTextColorCloudy = -1;
                    } else {
                        DynamicWeatherIcon.this.mDegreeTextColorCloudy |= -16777216;
                    }
                } else if (DynamicWeatherIcon.TAG_DEGREETEXTCOLORFOG.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeTextColorFog = Integer.parseInt(valueString);
                    if (DynamicWeatherIcon.this.mDegreeTextColorFog == 0) {
                        DynamicWeatherIcon.this.mDegreeTextColorFog = -1;
                    } else {
                        DynamicWeatherIcon.this.mDegreeTextColorFog |= -16777216;
                    }
                } else if (DynamicWeatherIcon.TAG_DEGREETEXTCOLORHAZE.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeTextColorHazy = Integer.parseInt(valueString);
                    if (DynamicWeatherIcon.this.mDegreeTextColorHazy == 0) {
                        DynamicWeatherIcon.this.mDegreeTextColorHazy = -1;
                    } else {
                        DynamicWeatherIcon.this.mDegreeTextColorHazy |= -16777216;
                    }
                } else if (DynamicWeatherIcon.TAG_DEGREETEXTCOLOROVERCAST.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeTextColorOvercast = Integer.parseInt(valueString);
                    if (DynamicWeatherIcon.this.mDegreeTextColorOvercast == 0) {
                        DynamicWeatherIcon.this.mDegreeTextColorOvercast = -1;
                    } else {
                        DynamicWeatherIcon.this.mDegreeTextColorOvercast |= -16777216;
                    }
                } else if (DynamicWeatherIcon.TAG_DEGREETEXTCOLORRAIN.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeTextColorRain = Integer.parseInt(valueString);
                    if (DynamicWeatherIcon.this.mDegreeTextColorRain == 0) {
                        DynamicWeatherIcon.this.mDegreeTextColorRain = -1;
                    } else {
                        DynamicWeatherIcon.this.mDegreeTextColorRain |= -16777216;
                    }
                } else if (DynamicWeatherIcon.TAG_DEGREETEXTCOLORSNOW.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeTextColorSnow = Integer.parseInt(valueString);
                    if (DynamicWeatherIcon.this.mDegreeTextColorSnow == 0) {
                        DynamicWeatherIcon.this.mDegreeTextColorSnow = -1;
                    } else {
                        DynamicWeatherIcon.this.mDegreeTextColorSnow |= -16777216;
                    }
                } else if (DynamicWeatherIcon.TAG_DEGREETEXTCOLORSUN.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeTextColorSun = Integer.parseInt(valueString);
                    if (DynamicWeatherIcon.this.mDegreeTextColorSun == 0) {
                        DynamicWeatherIcon.this.mDegreeTextColorSun = -1;
                    } else {
                        DynamicWeatherIcon.this.mDegreeTextColorSun |= -16777216;
                    }
                } else if (DynamicWeatherIcon.TAG_DEGREETEXTCOLORTHUNDER.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeTextColorThunder = Integer.parseInt(valueString);
                    if (DynamicWeatherIcon.this.mDegreeTextColorThunder == 0) {
                        DynamicWeatherIcon.this.mDegreeTextColorThunder = -1;
                    } else {
                        DynamicWeatherIcon.this.mDegreeTextColorThunder |= -16777216;
                    }
                } else if (DynamicWeatherIcon.TAG_WEATHERLEFTOFFSET.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mWeatherLeftOffset = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_WEATHERTOPOFFSET.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mWeatherTopOffset = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_ENABLED.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mIsDynamicWeatherEnabled = Boolean.parseBoolean(valueString);
                } else if (DynamicWeatherIcon.TAG_DEGREELEFOFFSET.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeLeftOffset = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_DEGREETOPOFFSET.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mDegreeTopOffset = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_TEMPLEFTOFFSET.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mTempLeftOffset = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_TEMPTOPOFFSET.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mTempTopOffset = Integer.parseInt(valueString);
                } else if ("background".equals(this.tempString)) {
                    if (!valueString.isEmpty()) {
                        DynamicWeatherIcon.this.mBackground = DynamicIcon.DYNAMIC_ICON_DIR + DynamicWeatherIcon.this.mComponentName.getPackageName() + "/" + valueString;
                    }
                } else if (DynamicWeatherIcon.TAG_LONGDEGREETEXTSIZE.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mLongDegreeTextSize = Integer.parseInt(valueString);
                } else if ("version".equals(this.tempString)) {
                    DynamicWeatherIcon.this.mThemeResVersion = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_TEMPNUMTEXTSIZE.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mTempNumTextSize = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_TEMPOCTEXTSIZE.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mTempoCTextSize = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_TEMPNUMFONTWEIGHT.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mTempNumFontWeight = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_TEMPNUMANDCOFFSET.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mTempnumandcoffset = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_TEMPCTOPOFFSET.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mTempctopoffset = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_TEMPOCFONTWEIGHT.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mTempoCFontWeight = Integer.parseInt(valueString);
                } else if (DynamicWeatherIcon.TAG_TEMPOCTOPDELTA.equals(this.tempString)) {
                    DynamicWeatherIcon.this.mTempoctopdelta = Integer.parseInt(valueString);
                }
            } catch (NumberFormatException e) {
                VLog.e(DynamicWeatherIcon.TAG, "parse weather manifest.xml error = " + e);
                DynamicWeatherIcon.this.mIsDynamicWeatherEnabled = false;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    private Bitmap updateWeatherOld(Context context) {
        Uri contentUri = Uri.parse("content://com.vivo.weather.provider/cityorder");
        ContentResolver cr = context.getContentResolver();
        String[] cityorderNewProjection = {"_id", "city", "temp", "background", "orderid"};
        Cursor cursor = null;
        boolean isLbs = this.mWeather.isLBS();
        try {
            try {
                cursor = cr.query(contentUri, cityorderNewProjection, isLbs ? null : "added=1", null, null);
                if (cursor != null && cursor.getCount() != 0) {
                    int tempIndex = cursor.getColumnIndexOrThrow("temp");
                    int backgroundIndex = cursor.getColumnIndexOrThrow("background");
                    int orderIdIndex = cursor.getColumnIndexOrThrow("orderid");
                    cursor.moveToFirst();
                    int smallestOrderId = cursor.getInt(orderIdIndex);
                    do {
                        if (cursor.getInt(orderIdIndex) <= smallestOrderId) {
                            smallestOrderId = cursor.getInt(orderIdIndex);
                            this.mCurrentTemp = cursor.getString(tempIndex);
                            this.mCurrentIcon = cursor.getInt(backgroundIndex);
                        }
                    } while (cursor.moveToNext());
                    VLog.d(TAG, "mCurrentTemp: " + this.mCurrentTemp + ", mCurrentIcon: " + this.mCurrentIcon);
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Exception e) {
            VLog.e(TAG, "can not query data from weather database");
            this.mCurrentTemp = null;
            this.mCurrentIcon = -1;
            e.printStackTrace();
            if (cursor != null) {
            }
        }
        if (cursor != null) {
            cursor.close();
        }
        return updateIcon(context);
    }

    private Bitmap updateWeather(Context context) throws Throwable {
        try {
            Weather.CityWeatherEntry entry = this.mWeather.getWidgetWeatherInfo(this.mWeather.isLBS(), false);
            this.mCurrentTemp = entry.getCurrentTemp();
            this.mCurrentIcon = entry.getBackground();
            return updateIcon(context);
        } catch (NoSuchMethodError e) {
            return updateWeatherOld(context);
        }
    }

    private Bitmap updateIcon(Context context) throws Resources.NotFoundException {
        Bitmap originWeatherIcon;
        boolean isTempMinus;
        boolean isTempMinus2;
        Canvas c;
        if (this.mCurrentIcon != -1 && this.mCurrentTemp != null && !"".equals(this.mCurrentTemp)) {
            VLog.d(TAG, "updateIcon, mCurrentTemp: " + this.mCurrentTemp + ", mCurrentIcon: " + this.mCurrentIcon);
            boolean fahrenheitFlag = OVERSEA && isFahrenheit(context);
            if (fahrenheitFlag) {
                this.mCurrentTemp = celsiusToFahrenheit(this.mCurrentTemp);
            }
            String dynamicIconPath = DYNAMIC_ICON_DIR;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            Resources res = context.getResources();
            float density = res.getDisplayMetrics().density;
            String[] weatherArray = res.getStringArray(50725006);
            StringBuilder weatherBgPath = new StringBuilder();
            weatherBgPath.append(dynamicIconPath).append(this.mComponentName.getPackageName()).append("/");
            String resDir = getDensityResPath(res);
            String fileName = weatherBgPath.toString() + resDir + weatherArray[this.mCurrentIcon] + ".png";
            Bitmap originWeatherIcon2 = BitmapFactory.decodeFile(fileName);
            if (originWeatherIcon2 == null) {
                fileName = weatherBgPath.toString() + weatherArray[this.mCurrentIcon] + ".png";
                originWeatherIcon = BitmapFactory.decodeFile(fileName);
            } else {
                originWeatherIcon = originWeatherIcon2;
            }
            if (originWeatherIcon == null) {
                VLog.w(TAG, "originWeatherIcon is null, return: " + fileName);
                return null;
            }
            Bitmap weatherIcon = Bitmap.createScaledBitmap(originWeatherIcon, mIconSize, mIconSize, false);
            String degreePath = dynamicIconPath + this.mComponentName.getPackageName() + "/" + resDir + "dynamic_weather_degree.png";
            String minusPath = dynamicIconPath + this.mComponentName.getPackageName() + "/" + resDir + "dynamic_weather_minus.png";
            Bitmap degreeBmp = BitmapFactory.decodeFile(degreePath);
            if (degreeBmp == null) {
                degreePath = dynamicIconPath + this.mComponentName.getPackageName() + "/dynamic_weather_degree.png";
                degreeBmp = BitmapFactory.decodeFile(degreePath);
            }
            Bitmap minusBmp = BitmapFactory.decodeFile(minusPath);
            if (minusBmp == null) {
                minusPath = dynamicIconPath + this.mComponentName.getPackageName() + "/dynamic_weather_minus.png";
                minusBmp = BitmapFactory.decodeFile(minusPath);
            }
            if (weatherIcon == null || degreeBmp == null) {
                return null;
            }
            if (minusBmp == null) {
                return null;
            }
            int weatherIconWidth = weatherIcon.getWidth();
            int weatherIconHeight = weatherIcon.getHeight();
            Canvas c2 = new Canvas();
            c2.setNightMode(0);
            Bitmap finalBitmap = Bitmap.createBitmap(weatherIconWidth, weatherIconHeight, Bitmap.Config.ARGB_8888);
            Paint paint = new Paint(1);
            c2.setBitmap(finalBitmap);
            c2.drawBitmap(weatherIcon, 0.0f, 0.0f, paint);
            if (!this.isNotShowTemp) {
                if (this.mCurrentTemp.startsWith("-")) {
                    this.mCurrentTemp = this.mCurrentTemp.substring(1, this.mCurrentTemp.getBytes().length);
                    isTempMinus = true;
                } else {
                    isTempMinus = false;
                }
                Typeface type = getTypefaceCatch(0);
                if (type != null) {
                    paint.setTypeface(type);
                }
                VLog.d(TAG, "mThemeResVersion:" + this.mThemeResVersion);
                if (this.mThemeResVersion > 2) {
                    switch (this.mCurrentIcon) {
                        case 0:
                            this.mDegreeTextColor = this.mDegreeTextColorSun;
                            break;
                        case 1:
                            this.mDegreeTextColor = this.mDegreeTextColorCloudy;
                            break;
                        case 2:
                            this.mDegreeTextColor = this.mDegreeTextColorOvercast;
                            break;
                        case 3:
                            this.mDegreeTextColor = this.mDegreeTextColorFog;
                            break;
                        case 4:
                            this.mDegreeTextColor = this.mDegreeTextColorHazy;
                            break;
                        case 5:
                            this.mDegreeTextColor = this.mDegreeTextColorRain;
                            break;
                        case 6:
                            this.mDegreeTextColor = this.mDegreeTextColorThunder;
                            break;
                        case 7:
                            this.mDegreeTextColor = this.mDegreeTextColorSnow;
                            break;
                    }
                }
                Bitmap degreeBmp2 = degreeBmp;
                Bitmap minusBmp2 = minusBmp;
                if (this.mThemeResVersion <= 1) {
                    if (this.mThemeResVersion != 1) {
                        if (this.mThemeResVersion == 0) {
                            paint.setTextSize(this.mDegreeTextSize);
                            paint.setTextAlign(Paint.Align.CENTER);
                            paint.setColor(this.mDegreeTextColor);
                            Rect textRect = new Rect();
                            paint.getTextBounds(this.mCurrentTemp, 0, this.mCurrentTemp.getBytes().length, textRect);
                            float degreeOffsetLeft = weatherIconWidth / 2;
                            float degreeOffsetTop = (textRect.height() + weatherIconHeight) / 2;
                            float minusLeft = 0.0f;
                            if (isTempMinus) {
                                isTempMinus2 = isTempMinus;
                                c = c2;
                                minusLeft = (float) (minusBmp2.getWidth() + (density * 1.5d));
                            } else {
                                isTempMinus2 = isTempMinus;
                                c = c2;
                            }
                            int degreeCircleLeft = (int) (((textRect.width() + weatherIconWidth) / 2) + (density * 1.5d) + this.mDegreeLeftOffset);
                            int degreeCircleTop = ((weatherIconHeight - textRect.height()) / 2) + this.mDegreeTopOffset;
                            float degreeOffsetTop2 = degreeOffsetTop + this.mTempTopOffset;
                            Canvas c3 = c;
                            c3.drawText(this.mCurrentTemp, degreeOffsetLeft + this.mTempLeftOffset, degreeOffsetTop2, paint);
                            c3.drawBitmap(degreeBmp2, degreeCircleLeft, degreeCircleTop, paint);
                            if (isTempMinus2) {
                                c3.drawBitmap(minusBmp2, (int) ((r4 - minusLeft) - (textRect.width() / 2)), degreeOffsetTop2 - (textRect.height() / 2), paint);
                            }
                        }
                    } else {
                        paint.setTextAlign(Paint.Align.CENTER);
                        paint.setColor(this.mDegreeTextColor);
                        Rect textRect2 = new Rect();
                        paint.getTextBounds(this.mCurrentTemp, 0, this.mCurrentTemp.getBytes().length, textRect2);
                        if (OVERSEA && isFahrenheit(context)) {
                            if (this.mCurrentTemp.length() == 3) {
                                this.mDegreeTextSize = this.mLongDegreeTextSize;
                            }
                            if (isTempMinus) {
                                this.mCurrentTemp = "-" + this.mCurrentTemp + STR_FAHRENHEIT;
                            } else {
                                this.mCurrentTemp += STR_FAHRENHEIT;
                            }
                        } else if (isTempMinus) {
                            this.mCurrentTemp = "-" + this.mCurrentTemp + STR_CENTIGRADE;
                        } else {
                            this.mCurrentTemp += STR_CENTIGRADE;
                        }
                        paint.setTextSize(this.mDegreeTextSize);
                        float degreeOffsetLeft2 = weatherIconWidth / 2;
                        float degreeOffsetTop3 = (textRect2.height() + weatherIconHeight) / 2;
                        float degreeOffsetLeft3 = degreeOffsetLeft2 + this.mTempLeftOffset;
                        float degreeOffsetTop4 = degreeOffsetTop3 + this.mTempTopOffset;
                        VLog.d(TAG, "density:" + density + ",mDegreeTextSize" + this.mDegreeTextSize + ",isTempMinus:" + isTempMinus + ",mCurrentTemp:" + this.mCurrentTemp + ",mTempLeftOffset" + this.mTempLeftOffset + "degreeOffsetLeft:" + degreeOffsetLeft3 + ",mTempTopOffset:" + this.mTempTopOffset + ",degreeOffsetTop:" + degreeOffsetTop4);
                        c2.drawText(this.mCurrentTemp, degreeOffsetLeft3, degreeOffsetTop4, paint);
                    }
                } else {
                    paint.setColor(this.mDegreeTextColor);
                    paint.getTextBounds(this.mCurrentTemp, 0, this.mCurrentTemp.getBytes().length, new Rect());
                    if (isTempMinus) {
                        this.mCurrentTemp = "-" + this.mCurrentTemp;
                    }
                    Bitmap bitmap = getTempBitmap(context, this.mCurrentTemp, Boolean.valueOf(!fahrenheitFlag));
                    float degreeOffsetLeft4 = ((weatherIconWidth - bitmap.getWidth()) * 1.0f) / 2.0f;
                    float degreeOffsetTop5 = ((weatherIconHeight - bitmap.getHeight()) * 1.0f) / 2.0f;
                    float degreeOffsetLeft5 = degreeOffsetLeft4 + this.mTempLeftOffset;
                    float degreeOffsetTop6 = degreeOffsetTop5 + this.mTempTopOffset;
                    VLog.d(TAG, "density:" + density + ",mDegreeTextSize" + this.mDegreeTextSize + ",isTempMinus:" + isTempMinus + ",mCurrentTemp:" + this.mCurrentTemp + ",mTempLeftOffset" + this.mTempLeftOffset + "degreeOffsetLeft:" + degreeOffsetLeft5 + ",mTempTopOffset:" + this.mTempTopOffset + ",degreeOffsetTop:" + degreeOffsetTop6);
                    c2.drawBitmap(bitmap, degreeOffsetLeft5, degreeOffsetTop6, paint);
                }
                return finalBitmap;
            }
            return finalBitmap;
        }
        Bitmap bitmap2 = null;
        String str = TAG;
        VLog.e(str, "can not get weather data, so just display defalut icon");
        return bitmap2;
    }

    public Bitmap getTempBitmap(Context context, String temp, Boolean unittype) {
        float symbolWidth;
        Canvas sCanvas = new Canvas();
        sCanvas.setNightMode(0);
        Paint tempPaint = new Paint();
        tempPaint.setColor(this.mDegreeTextColor);
        tempPaint.setAntiAlias(true);
        Typeface tempType = getTypefaceCatch(this.mTempNumFontWeight);
        if (tempType != null) {
            tempPaint.setTypeface(tempType);
        }
        tempPaint.setTextSize(this.mTempNumTextSize);
        Rect tempRect = new Rect();
        tempPaint.getTextBounds(temp, 0, temp.length(), tempRect);
        float tempWidth = tempPaint.measureText(temp);
        Typeface oCType = getTypefaceCatch(this.mTempoCFontWeight);
        Paint symbolPaint = new Paint();
        Rect symbolRect = new Rect();
        symbolPaint.setColor(this.mDegreeTextColor);
        symbolPaint.setAntiAlias(true);
        if (oCType != null) {
            symbolPaint.setTypeface(oCType);
        }
        symbolPaint.setTextSize(this.mTempoCTextSize);
        if (unittype.booleanValue()) {
            symbolPaint.getTextBounds(STR_CENTIGRADE, 0, STR_CENTIGRADE.length(), symbolRect);
            symbolWidth = symbolPaint.measureText(STR_CENTIGRADE);
        } else {
            symbolPaint.getTextBounds(STR_FAHRENHEIT, 0, STR_FAHRENHEIT.length(), symbolRect);
            symbolWidth = symbolPaint.measureText(STR_FAHRENHEIT);
        }
        float xWidth = tempWidth + symbolWidth + this.mTempnumandcoffset;
        Bitmap bitmap = Bitmap.createBitmap((int) xWidth, Math.max(tempRect.height(), symbolRect.height()) + this.mTempoctopdelta, Bitmap.Config.ARGB_8888);
        sCanvas.setBitmap(bitmap);
        sCanvas.drawText(temp, 0.0f, Math.abs(tempRect.top) + this.mTempoctopdelta, tempPaint);
        if (unittype.booleanValue()) {
            sCanvas.drawText(STR_CENTIGRADE, this.mTempnumandcoffset + tempPaint.measureText(temp), Math.abs(symbolRect.top) + this.mTempctopoffset, symbolPaint);
        } else {
            sCanvas.drawText(STR_FAHRENHEIT, this.mTempnumandcoffset + tempPaint.measureText(temp), Math.abs(symbolRect.top) + this.mTempctopoffset, symbolPaint);
        }
        symbolPaint.reset();
        tempPaint.reset();
        sCanvas.save();
        sCanvas.restore();
        return bitmap;
    }

    private boolean isFahrenheit(Context context) {
        boolean isFahrenheit = false;
        Uri localweatherUri = Uri.parse("content://com.vivo.weather.provider/localweather");
        ContentResolver cr = context.getContentResolver();
        Cursor cursor = null;
        try {
            try {
                cursor = cr.query(localweatherUri, new String[]{"temperatureunit"}, null, null, null);
                if (cursor != null && cursor.moveToFirst()) {
                    String temperatureunit = cursor.getString(cursor.getColumnIndex("temperatureunit"));
                    VLog.d(TAG, "temperatureunit = " + temperatureunit);
                    isFahrenheit = ModemStatusTracker.MODEM_RESET_ENABLE.equals(temperatureunit);
                }
            } catch (Exception e) {
                VLog.e(TAG, "query error: ", e);
                if (cursor != null) {
                }
            }
            VLog.d(TAG, "isFahrenheit = " + isFahrenheit);
            return isFahrenheit;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
    }

    public String celsiusToFahrenheit(String value) throws NumberFormatException {
        String ftemp;
        String ftemp2;
        if (!TextUtils.isEmpty(value) && !value.contains(GnssSignalType.CODE_TYPE_N)) {
            try {
                int ctempInt = Integer.parseInt(value);
                double ftempDouble = (ctempInt * 1.8d) + 32.0d;
                if (ftempDouble < 0.0d) {
                    ftemp2 = String.valueOf(ftempDouble - 0.5d);
                } else {
                    ftemp2 = String.valueOf(0.5d + ftempDouble);
                }
                ftemp = ftemp2.contains(MediaMetrics.SEPARATOR) ? ftemp2.substring(0, ftemp2.indexOf(MediaMetrics.SEPARATOR)) : ftemp2;
            } catch (NumberFormatException e) {
                VLog.d(TAG, "CelsiusToFahrenheit error = " + e.getMessage());
                ftemp = GnssSignalType.CODE_TYPE_N;
            }
        } else {
            ftemp = GnssSignalType.CODE_TYPE_N;
        }
        VLog.d(TAG, "ftemp = " + ftemp);
        return ftemp;
    }

    @Override // com.vivo.content.DynamicIcon
    protected Bitmap createDynamicIcon(Context context) {
        if (!this.mIsDynamicWeatherEnabled) {
            VLog.i(TAG, "DynamicWeather is disabled ");
            return null;
        }
        return updateWeather(context);
    }
}
