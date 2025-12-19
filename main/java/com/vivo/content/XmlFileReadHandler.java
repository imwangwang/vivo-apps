package com.vivo.content;

import java.util.HashMap;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: classes5.dex */
public class XmlFileReadHandler extends DefaultHandler {
    private static final String BBK_THEME = "BBKTHEME";
    private static final String BBK_THEME_ID = "id";
    private static final String BBK_THEME_LOWERCASE = "bbktheme";
    private static final String BBK_THEME_OPEN = "open";
    private static final String BBK_THEME_TITLE = "title";
    static final String BUBLE_SIZE = "bubblesize";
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
    static final String COLOR_WHEEL = "colorwheel";
    static final String COLOR_WHEEL_CAMERA_COLOR = "cameracolor";
    static final String COLOR_WHEEL_PART_NUMBER = "colorpart";
    public static final String DEFAULTVARIABLEICONRADIUS = "defaultvariableiconradius";
    public static final String FAVORITE_APP_REFLECTION = "favoritereflection";
    public static final String FAVORITE_APP_REFLECTION_MARGINTOP = "favoritereflectionmargintop";
    public static final String FAVORITE_APP_TITLE_MARGINTOP = "favoritetitlemargintop";
    private static final String FOLDER_ICON_SIZE = "foldericonsize";
    static final String FOLDER_PREVIEW_COLUMN = "folderpreviewcolumn";
    static final String FOLDER_PREVIEW_HEIGHT = "foldericonheight";
    static final String FOLDER_PREVIEW_PADDING = "folderpreviewpadding";
    static final String FOLDER_PREVIEW_ROW = "folderpreviewrow";
    static final String FOLDER_PREVIEW_WIDTH = "foldericonwidth";
    public static final String FOURTHVARIABLEICONRADIUS = "fourthvariableiconradius";
    public static final String ICONSNEEDREDRAW = "iconsneedredraw";
    private static final String ICON_ROTATE = "iconrotate";
    private static final String ICON_SIZE = "ICONSIZE";
    private static final String ICON_SIZE_HEIGHT = "height";
    private static final String ICON_SIZE_LEFT_OFFSET = "leftoffset";
    private static final String ICON_SIZE_TOP_OFFSET = "topoffset";
    private static final String ICON_SIZE_WIDTH = "width";
    static final String MAIN_COLOR = "maincolor";
    public static final String MONSTERBORDERWIDTH = "monsterborderwidth";
    public static final String MONSTERUIVERSION = "monsteruiversion";
    public static final String ORIGINOSTHEME = "originostheme";
    public static final String ROUNDICONRADIUS = "roundiconradius";
    static final String ROUND_CORNER_X = "filletX";
    static final String ROUND_CORNER_Y = "filletY";
    public static final String SECOUNDTVARIABLEICONRADIUS = "secoundtvariableiconradius";
    public static final String SHAPE = "shape";
    public static final String SUPPORTICONRADUISCHANGE = "supporticonraduischange";
    public static final String THIRDVARIABLEICONRADIUS = "thirdvariableiconradius";
    public static final String VARIABLEICONMAXRADIUS = "variableiconmaxradius";
    public static final String VARIABLEICONMINRADIUS = "variableiconminradius";
    public static final String VARIABLEICONRADIUSTHEMENUM = "variableiconradiusthemenum";
    static final String VERSION = "version";
    private final String TAG = "XmlFileReadHandler";
    private HashMap<String, String> map;
    private String tempString;

    public HashMap<String, String> getThemeInfo() {
        return this.map;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        this.map = new HashMap<>();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] ch, int start, int length) throws SAXException {
        if (this.map != null) {
            String valueString = new String(ch, start, length);
            if ("width".equals(this.tempString)) {
                this.map.put("width", valueString);
                return;
            }
            if ("height".equals(this.tempString)) {
                this.map.put("height", valueString);
                return;
            }
            if (CALENDAR_ICON_REPLACE.equals(this.tempString)) {
                this.map.put(CALENDAR_ICON_REPLACE, valueString);
                return;
            }
            if (ICON_SIZE_LEFT_OFFSET.equals(this.tempString)) {
                this.map.put(ICON_SIZE_LEFT_OFFSET, valueString);
                return;
            }
            if (ICON_SIZE_TOP_OFFSET.equals(this.tempString)) {
                this.map.put(ICON_SIZE_TOP_OFFSET, valueString);
                return;
            }
            if (FOLDER_ICON_SIZE.equals(this.tempString)) {
                this.map.put(FOLDER_ICON_SIZE, valueString);
                return;
            }
            if (CALENDAR_WEEK_SHOW.equals(this.tempString)) {
                this.map.put(CALENDAR_WEEK_SHOW, valueString);
                return;
            }
            if (CALENDAR_WEEK_TEXTSIZE.equals(this.tempString)) {
                this.map.put(CALENDAR_WEEK_TEXTSIZE, valueString);
                return;
            }
            if (CALENDAR_WEEK_TEXTCOLOR.equals(this.tempString)) {
                this.map.put(CALENDAR_WEEK_TEXTCOLOR, valueString);
                return;
            }
            if (CALENDAR_WEEK_LEFT_OFFSET.equals(this.tempString)) {
                this.map.put(CALENDAR_WEEK_LEFT_OFFSET, valueString);
                return;
            }
            if (CALENDAR_WEEK_TOP_OFFSET.equals(this.tempString)) {
                this.map.put(CALENDAR_WEEK_TOP_OFFSET, valueString);
                return;
            }
            if (CALENDAR_MONTH_SHOW.equals(this.tempString)) {
                this.map.put(CALENDAR_MONTH_SHOW, valueString);
                return;
            }
            if (CALENDAR_MONTH_TEXTSIZE.equals(this.tempString)) {
                this.map.put(CALENDAR_MONTH_TEXTSIZE, valueString);
                return;
            }
            if (CALENDAR_MONTH_TEXTCOLOR.equals(this.tempString)) {
                this.map.put(CALENDAR_MONTH_TEXTCOLOR, valueString);
                return;
            }
            if (CALENDAR_MONTH_LEFT_OFFSET.equals(this.tempString)) {
                this.map.put(CALENDAR_MONTH_LEFT_OFFSET, valueString);
                return;
            }
            if (CALENDAR_MONTH_TOP_OFFSET.equals(this.tempString)) {
                this.map.put(CALENDAR_MONTH_TOP_OFFSET, valueString);
                return;
            }
            if (CALENDAR_MONTH_SHADOW_COLOR.equals(this.tempString)) {
                this.map.put(CALENDAR_MONTH_SHADOW_COLOR, valueString);
                return;
            }
            if (CALENDAR_MONTH_TOP_SHADOW_Y.equals(this.tempString)) {
                this.map.put(CALENDAR_MONTH_TOP_SHADOW_Y, valueString);
                return;
            }
            if (FAVORITE_APP_REFLECTION.equals(this.tempString)) {
                this.map.put(FAVORITE_APP_REFLECTION, valueString);
                return;
            }
            if (FAVORITE_APP_TITLE_MARGINTOP.equals(this.tempString)) {
                this.map.put(FAVORITE_APP_TITLE_MARGINTOP, valueString);
                return;
            }
            if (FAVORITE_APP_REFLECTION_MARGINTOP.equals(this.tempString)) {
                this.map.put(FAVORITE_APP_REFLECTION_MARGINTOP, valueString);
                return;
            }
            if ("version".equals(this.tempString)) {
                this.map.put("version", valueString);
                return;
            }
            if (FOLDER_PREVIEW_WIDTH.equals(this.tempString)) {
                this.map.put(FOLDER_PREVIEW_WIDTH, valueString);
                return;
            }
            if (FOLDER_PREVIEW_HEIGHT.equals(this.tempString)) {
                this.map.put(FOLDER_PREVIEW_HEIGHT, valueString);
                return;
            }
            if (FOLDER_PREVIEW_COLUMN.equals(this.tempString)) {
                this.map.put(FOLDER_PREVIEW_COLUMN, valueString);
                return;
            }
            if (FOLDER_PREVIEW_ROW.equals(this.tempString)) {
                this.map.put(FOLDER_PREVIEW_ROW, valueString);
                return;
            }
            if (FOLDER_PREVIEW_PADDING.equals(this.tempString)) {
                this.map.put(FOLDER_PREVIEW_PADDING, valueString);
                return;
            }
            if (COLOR_WHEEL.equals(this.tempString)) {
                this.map.put(COLOR_WHEEL, valueString);
                return;
            }
            if (ROUND_CORNER_X.equals(this.tempString)) {
                this.map.put(ROUND_CORNER_X, valueString);
                return;
            }
            if (ROUND_CORNER_Y.equals(this.tempString)) {
                this.map.put(ROUND_CORNER_Y, valueString);
                return;
            }
            if (BUBLE_SIZE.equals(this.tempString)) {
                this.map.put(BUBLE_SIZE, valueString);
                return;
            }
            if (MAIN_COLOR.equals(this.tempString)) {
                this.map.put(MAIN_COLOR, valueString);
                return;
            }
            if (COLOR_WHEEL_PART_NUMBER.equals(this.tempString)) {
                this.map.put(COLOR_WHEEL_PART_NUMBER, valueString);
                return;
            }
            if (COLOR_WHEEL_CAMERA_COLOR.equals(this.tempString)) {
                this.map.put(COLOR_WHEEL_CAMERA_COLOR, valueString);
                return;
            }
            if (ICON_ROTATE.equals(this.tempString)) {
                this.map.put(ICON_ROTATE, valueString);
                return;
            }
            if ("title".equals(this.tempString)) {
                this.map.put("title", valueString);
                return;
            }
            if ("open".equals(this.tempString)) {
                this.map.put("open", valueString);
                return;
            }
            if ("id".equals(this.tempString)) {
                this.map.put("id", valueString);
                return;
            }
            if (SHAPE.equals(this.tempString)) {
                this.map.put(SHAPE, valueString);
                return;
            }
            if (SUPPORTICONRADUISCHANGE.equals(this.tempString)) {
                this.map.put(SUPPORTICONRADUISCHANGE, valueString);
                return;
            }
            if (ICONSNEEDREDRAW.equals(this.tempString)) {
                this.map.put(ICONSNEEDREDRAW, valueString);
                return;
            }
            if (DEFAULTVARIABLEICONRADIUS.equals(this.tempString)) {
                this.map.put(DEFAULTVARIABLEICONRADIUS, valueString);
                return;
            }
            if (VARIABLEICONMINRADIUS.equals(this.tempString)) {
                this.map.put(VARIABLEICONMINRADIUS, valueString);
                return;
            }
            if (VARIABLEICONMAXRADIUS.equals(this.tempString)) {
                this.map.put(VARIABLEICONMAXRADIUS, valueString);
                return;
            }
            if (VARIABLEICONRADIUSTHEMENUM.equals(this.tempString)) {
                this.map.put(VARIABLEICONRADIUSTHEMENUM, valueString);
                return;
            }
            if (ROUNDICONRADIUS.equals(this.tempString)) {
                this.map.put(ROUNDICONRADIUS, valueString);
                return;
            }
            if (MONSTERUIVERSION.equals(this.tempString)) {
                this.map.put(MONSTERUIVERSION, valueString);
                return;
            }
            if (SECOUNDTVARIABLEICONRADIUS.equals(this.tempString)) {
                this.map.put(SECOUNDTVARIABLEICONRADIUS, valueString);
                return;
            }
            if (THIRDVARIABLEICONRADIUS.equals(this.tempString)) {
                this.map.put(THIRDVARIABLEICONRADIUS, valueString);
                return;
            }
            if (FOURTHVARIABLEICONRADIUS.equals(this.tempString)) {
                this.map.put(FOURTHVARIABLEICONRADIUS, valueString);
            } else if (MONSTERBORDERWIDTH.equals(this.tempString)) {
                this.map.put(MONSTERBORDERWIDTH, valueString);
            } else if (ORIGINOSTHEME.equals(this.tempString)) {
                this.map.put(ORIGINOSTHEME, valueString);
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String name, Attributes attributes) throws SAXException {
        if (ICON_SIZE.equals(localName) || BBK_THEME_LOWERCASE.equals(localName) || BBK_THEME.equals(localName)) {
            this.map = new HashMap<>();
        }
        this.tempString = localName;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String uri, String localName, String name) throws SAXException {
        this.tempString = null;
    }
}
