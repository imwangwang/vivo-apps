package android.graphics;

import android.graphics.fonts.FontCustomizationParser;
import android.graphics.fonts.FontStyle;
import android.graphics.fonts.FontVariationAxis;
import android.graphics.fonts.SystemFonts;
import android.os.LocaleList;
import android.telephony.ModemStatusTracker;
import android.text.FontConfig;
import android.util.Log;
import android.util.Xml;
import com.vivo.common.utils.VLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class FontListParser {
    public static final String ATTR_FALLBACK_FOR = "fallbackFor";
    public static final String ATTR_INDEX = "index";
    private static final String ATTR_LANG = "lang";
    private static final String ATTR_NAME = "name";
    public static final String ATTR_POSTSCRIPT_NAME = "postScriptName";
    public static final String ATTR_STYLE = "style";
    public static final String ATTR_STYLEVALUE = "stylevalue";
    public static final String ATTR_SUPPORTED_AXES = "supportedAxes";
    public static final String ATTR_TAG = "tag";
    private static final String ATTR_VARIANT = "variant";
    public static final String ATTR_WEIGHT = "weight";
    private static final Pattern FILENAME_WHITESPACE_PATTERN = Pattern.compile("^[ \\n\\r\\t]+|[ \\n\\r\\t]+$");
    public static final String STYLE_ITALIC = "italic";
    public static final String STYLE_NORMAL = "normal";
    private static final String TAG = "FontListParser";
    public static final String TAG_AXIS = "axis";
    private static final String TAG_FONT = "font";
    private static final String TAG_ITAL = "ital";
    private static final String TAG_WGHT = "wght";
    private static final String VARIANT_COMPACT = "compact";
    private static final String VARIANT_ELEGANT = "elegant";

    public static FontConfig parse(InputStream in) throws XmlPullParserException, IOException {
        XmlPullParser parser = Xml.newPullParser();
        parser.setInput(in, null);
        parser.nextTag();
        return readFamilies(parser, SystemFonts.SYSTEM_FONT_DIR, new FontCustomizationParser.Result(), null, 0L, 0, true);
    }

    public static FontConfig parse(String fontsXmlPath, String systemFontDir, String oemCustomizationXmlPath, String productFontDir, Map<String, File> updatableFontMap, long lastModifiedDate, int configVersion) throws XmlPullParserException, IOException {
        FontCustomizationParser.Result oemCustomization;
        InputStream is;
        if (oemCustomizationXmlPath != null) {
            try {
                is = new FileInputStream(oemCustomizationXmlPath);
            } catch (IOException e) {
            }
            try {
                try {
                    FontCustomizationParser.Result oemCustomization2 = FontCustomizationParser.parse(is, productFontDir, updatableFontMap);
                    is.close();
                    oemCustomization = oemCustomization2;
                } finally {
                }
            } catch (IOException e2) {
                oemCustomization = new FontCustomizationParser.Result();
                InputStream is2 = new FileInputStream(fontsXmlPath);
                XmlPullParser parser = Xml.newPullParser();
                parser.setInput(is2, null);
                parser.nextTag();
                FontConfig families = readFamilies(parser, systemFontDir, oemCustomization, updatableFontMap, lastModifiedDate, configVersion, false);
                is2.close();
                return families;
            }
        } else {
            oemCustomization = new FontCustomizationParser.Result();
        }
        InputStream is22 = new FileInputStream(fontsXmlPath);
        try {
            XmlPullParser parser2 = Xml.newPullParser();
            parser2.setInput(is22, null);
            parser2.nextTag();
            FontConfig families2 = readFamilies(parser2, systemFontDir, oemCustomization, updatableFontMap, lastModifiedDate, configVersion, false);
            is22.close();
            return families2;
        } finally {
        }
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x0030 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.text.FontConfig readFamilies(org.xmlpull.v1.XmlPullParser r20, java.lang.String r21, android.graphics.fonts.FontCustomizationParser.Result r22, java.util.Map<java.lang.String, java.io.File> r23, long r24, int r26, boolean r27) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.graphics.FontListParser.readFamilies(org.xmlpull.v1.XmlPullParser, java.lang.String, android.graphics.fonts.FontCustomizationParser$Result, java.util.Map, long, int, boolean):android.text.FontConfig");
    }

    private static boolean keepReading(XmlPullParser parser) throws XmlPullParserException, IOException {
        int next = parser.next();
        return (next == 3 || next == 1) ? false : true;
    }

    public static FontConfig.FontFamily readFamily(XmlPullParser parser, String fontDir, Map<String, File> updatableFontMap, boolean allowNonExistingFile) throws XmlPullParserException, IOException {
        String lang = parser.getAttributeValue("", ATTR_LANG);
        String variant = parser.getAttributeValue(null, "variant");
        String ignore = parser.getAttributeValue(null, "ignore");
        boolean hansFamily = "zh-Hans".equals(lang);
        List<FontConfig.Font> fonts = new ArrayList<>();
        while (keepReading(parser)) {
            if (parser.getEventType() == 2) {
                String tag = parser.getName();
                if (tag.equals("font")) {
                    FontConfig.Font font = readFont(parser, fontDir, updatableFontMap, allowNonExistingFile, hansFamily);
                    if (font != null) {
                        fonts.add(font);
                    }
                } else {
                    skip(parser);
                }
            }
        }
        int intVariant = 0;
        if (variant != null) {
            if (variant.equals(VARIANT_COMPACT)) {
                intVariant = 1;
            } else if (variant.equals(VARIANT_ELEGANT)) {
                intVariant = 2;
            }
        }
        boolean skip = ignore != null && (ignore.equals("true") || ignore.equals(ModemStatusTracker.MODEM_RESET_ENABLE));
        if (skip || fonts.isEmpty()) {
            return null;
        }
        return new FontConfig.FontFamily(fonts, LocaleList.forLanguageTags(lang), intVariant);
    }

    private static void throwIfAttributeExists(String attrName, XmlPullParser parser) {
        if (parser.getAttributeValue(null, attrName) != null) {
            throw new IllegalArgumentException(attrName + " cannot be used in FontFamily inside  family or family-list with name attribute.");
        }
    }

    public static FontConfig.NamedFamilyList readNamedFamily(XmlPullParser parser, String fontDir, Map<String, File> updatableFontMap, boolean allowNonExistingFile) throws XmlPullParserException, IOException {
        String name = parser.getAttributeValue(null, "name");
        throwIfAttributeExists(ATTR_LANG, parser);
        throwIfAttributeExists("variant", parser);
        throwIfAttributeExists("ignore", parser);
        FontConfig.FontFamily family = readFamily(parser, fontDir, updatableFontMap, allowNonExistingFile);
        if (family == null) {
            return null;
        }
        return new FontConfig.NamedFamilyList(Collections.singletonList(family), name);
    }

    public static FontConfig.NamedFamilyList readNamedFamilyList(XmlPullParser parser, String fontDir, Map<String, File> updatableFontMap, boolean allowNonExistingFile) throws XmlPullParserException, IOException {
        String name = parser.getAttributeValue(null, "name");
        List<FontConfig.FontFamily> familyList = new ArrayList<>();
        while (keepReading(parser)) {
            if (parser.getEventType() == 2) {
                String tag = parser.getName();
                if (tag.equals("family")) {
                    throwIfAttributeExists("name", parser);
                    throwIfAttributeExists(ATTR_LANG, parser);
                    throwIfAttributeExists("variant", parser);
                    throwIfAttributeExists("ignore", parser);
                    FontConfig.FontFamily family = readFamily(parser, fontDir, updatableFontMap, allowNonExistingFile);
                    if (family != null) {
                        familyList.add(family);
                    }
                } else {
                    skip(parser);
                }
            }
        }
        if (familyList.isEmpty()) {
            return null;
        }
        return new FontConfig.NamedFamilyList(familyList, name);
    }

    private static FontConfig.Font readFont(XmlPullParser xmlPullParser, String str, Map<String, File> map, boolean z, boolean z2) throws XmlPullParserException, IOException {
        String str2;
        String strSubstring;
        String str3;
        String str4;
        String fontVariationSettings;
        File file;
        String attributeValue = xmlPullParser.getAttributeValue(null, ATTR_INDEX);
        int i = attributeValue == null ? 0 : Integer.parseInt(attributeValue);
        ArrayList arrayList = new ArrayList();
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "weight");
        int i2 = attributeValue2 == null ? 400 : Integer.parseInt(attributeValue2);
        boolean zEquals = STYLE_ITALIC.equals(xmlPullParser.getAttributeValue(null, "style"));
        String attributeValue3 = xmlPullParser.getAttributeValue(null, ATTR_FALLBACK_FOR);
        String attributeValue4 = xmlPullParser.getAttributeValue(null, ATTR_POSTSCRIPT_NAME);
        String attributeValue5 = xmlPullParser.getAttributeValue(null, ATTR_SUPPORTED_AXES);
        StringBuilder sb = new StringBuilder();
        while (keepReading(xmlPullParser)) {
            if (xmlPullParser.getEventType() == 4) {
                sb.append(xmlPullParser.getText());
            }
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals(TAG_AXIS)) {
                    arrayList.add(readAxis(xmlPullParser));
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        String strReplaceAll = FILENAME_WHITESPACE_PATTERN.matcher(sb).replaceAll("");
        String str5 = TAG;
        if (z2 && attributeValue3 != null && Typeface.sLowRamDevice && !"serif".equals(attributeValue3)) {
            Log.d(TAG, "Low ram device, skip optical-sizing-font: " + attributeValue3);
            return null;
        }
        int i3 = 0;
        if (attributeValue5 == null) {
            str2 = TAG;
        } else {
            String[] strArrSplit = attributeValue5.split(",");
            int length = strArrSplit.length;
            int i4 = 0;
            while (i4 < length) {
                int i5 = length;
                String strStrip = strArrSplit[i4].strip();
                String str6 = str5;
                if (strStrip.equals(TAG_WGHT)) {
                    i3 |= 1;
                } else if (strStrip.equals(TAG_ITAL)) {
                    i3 |= 2;
                }
                i4++;
                length = i5;
                str5 = str6;
            }
            str2 = str5;
        }
        if (attributeValue4 != null) {
            strSubstring = attributeValue4;
        } else {
            strSubstring = strReplaceAll.substring(0, strReplaceAll.length() - 4);
        }
        String strFindUpdatedFontFile = findUpdatedFontFile(strSubstring, map);
        if (strFindUpdatedFontFile != null) {
            str3 = strFindUpdatedFontFile;
            str4 = str + strReplaceAll;
        } else {
            str3 = str + strReplaceAll;
            str4 = null;
        }
        if (arrayList.isEmpty()) {
            fontVariationSettings = "";
        } else {
            fontVariationSettings = FontVariationAxis.toFontVariationSettings((FontVariationAxis[]) arrayList.toArray(new FontVariationAxis[0]));
        }
        File file2 = new File(str3);
        String str7 = str2;
        if (z || file2.isFile()) {
            file = null;
        } else if (strReplaceAll != null && strReplaceAll.equals("VivoFont.ttf")) {
            VLog.d(str7, "Custom font, not-skip!");
            file = null;
        } else {
            return null;
        }
        if (str4 != null) {
            file = new File(str4);
        }
        return new FontConfig.Font(file2, file, strSubstring, new FontStyle(i2, zEquals ? 1 : 0), i, fontVariationSettings, attributeValue3, i3);
    }

    private static String findUpdatedFontFile(String psName, Map<String, File> updatableFontMap) {
        File updatedFile;
        if (updatableFontMap != null && (updatedFile = updatableFontMap.get(psName)) != null) {
            return updatedFile.getAbsolutePath();
        }
        return null;
    }

    private static FontVariationAxis readAxis(XmlPullParser parser) throws XmlPullParserException, IOException {
        String tagStr = parser.getAttributeValue(null, "tag");
        String styleValueStr = parser.getAttributeValue(null, ATTR_STYLEVALUE);
        skip(parser);
        return new FontVariationAxis(tagStr, Float.parseFloat(styleValueStr));
    }

    public static FontConfig.Alias readAlias(XmlPullParser parser) throws XmlPullParserException, IOException, NumberFormatException {
        int weight;
        String name = parser.getAttributeValue(null, "name");
        String toName = parser.getAttributeValue(null, "to");
        String weightStr = parser.getAttributeValue(null, "weight");
        if (weightStr == null) {
            weight = 400;
        } else {
            weight = Integer.parseInt(weightStr);
        }
        skip(parser);
        return new FontConfig.Alias(name, toName, weight);
    }

    public static void skip(XmlPullParser parser) throws XmlPullParserException, IOException {
        int depth = 1;
        while (depth > 0) {
            switch (parser.next()) {
                case 1:
                    return;
                case 2:
                    depth++;
                    break;
                case 3:
                    depth--;
                    break;
            }
        }
    }
}
