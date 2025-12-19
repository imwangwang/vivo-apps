package android.os.vibrator.persistence;

import android.os.VibrationEffect;
import android.util.Slog;
import android.util.Xml;
import com.android.internal.vibrator.persistence.VibrationEffectXmlParser;
import com.android.internal.vibrator.persistence.XmlConstants;
import com.android.internal.vibrator.persistence.XmlParserException;
import com.android.internal.vibrator.persistence.XmlReader;
import com.android.internal.vibrator.persistence.XmlValidator;
import com.android.modules.utils.TypedXmlPullParser;
import java.io.IOException;
import java.io.Reader;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
public final class VibrationXmlParser {
    public static final String APPLICATION_VIBRATION_XML_MIME_TYPE = "application/vnd.android.haptics.vibration+xml";
    public static final int FLAG_ALLOW_HIDDEN_APIS = 1;
    private static final String TAG = "VibrationXmlParser";

    /* JADX INFO: Access modifiers changed from: private */
    interface ElementParser<T> {
        T parse(TypedXmlPullParser typedXmlPullParser, int i) throws IOException, XmlParserException;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public static boolean isSupportedMimeType(String mimeType) {
        return APPLICATION_VIBRATION_XML_MIME_TYPE.equals(mimeType);
    }

    public static VibrationEffect parseVibrationEffect(Reader reader) throws IOException {
        return parseVibrationEffect(reader, 0);
    }

    public static VibrationEffect parseVibrationEffect(Reader reader, int flags) throws IOException {
        try {
            return (VibrationEffect) parseDocumentInternal(reader, flags, new ElementParser() { // from class: android.os.vibrator.persistence.VibrationXmlParser$$ExternalSyntheticLambda1
                @Override // android.os.vibrator.persistence.VibrationXmlParser.ElementParser
                public final Object parse(TypedXmlPullParser typedXmlPullParser, int i) {
                    return VibrationXmlParser.parseVibrationEffectInternal(typedXmlPullParser, i);
                }
            });
        } catch (XmlParserException | XmlPullParserException e) {
            Slog.w(TAG, "Error parsing vibration XML", e);
            return null;
        }
    }

    public static ParsedVibration parseDocument(Reader reader) throws IOException {
        return parseDocument(reader, 0);
    }

    public static ParsedVibration parseDocument(Reader reader, int flags) throws IOException {
        try {
            return (ParsedVibration) parseDocumentInternal(reader, flags, new ElementParser() { // from class: android.os.vibrator.persistence.VibrationXmlParser$$ExternalSyntheticLambda0
                @Override // android.os.vibrator.persistence.VibrationXmlParser.ElementParser
                public final Object parse(TypedXmlPullParser typedXmlPullParser, int i) {
                    return VibrationXmlParser.parseElementInternal(typedXmlPullParser, i);
                }
            });
        } catch (XmlParserException | XmlPullParserException e) {
            Slog.w(TAG, "Error parsing vibration/vibration-select XML", e);
            return null;
        }
    }

    public static ParsedVibration parseElement(TypedXmlPullParser parser, int flags) throws VibrationXmlParserException, IOException {
        try {
            return parseElementInternal(parser, flags);
        } catch (XmlParserException e) {
            throw new VibrationXmlParserException("Error parsing vibration-select.", e);
        }
    }

    public static final class VibrationXmlParserException extends Exception {
        private VibrationXmlParserException(String message, Throwable cause) {
            super(message, cause);
        }

        private VibrationXmlParserException(String message) {
            super(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.os.vibrator.persistence.ParsedVibration parseElementInternal(com.android.modules.utils.TypedXmlPullParser r4, int r5) throws java.io.IOException, com.android.internal.vibrator.persistence.XmlParserException {
        /*
            com.android.internal.vibrator.persistence.XmlValidator.checkStartTag(r4)
            java.lang.String r0 = r4.getName()
            int r1 = r0.hashCode()
            switch(r1) {
                case 9931052: goto L1a;
                case 409994391: goto Lf;
                default: goto Le;
            }
        Le:
            goto L25
        Lf:
            java.lang.String r1 = "vibration-select"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto Le
            r1 = 1
            goto L26
        L1a:
            java.lang.String r1 = "vibration-effect"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto Le
            r1 = 0
            goto L26
        L25:
            r1 = -1
        L26:
            switch(r1) {
                case 0: goto L47;
                case 1: goto L42;
                default: goto L29;
            }
        L29:
            com.android.internal.vibrator.persistence.XmlParserException r1 = new com.android.internal.vibrator.persistence.XmlParserException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unexpected tag name when parsing element: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L42:
            android.os.vibrator.persistence.ParsedVibration r1 = parseVibrationSelectInternal(r4, r5)
            return r1
        L47:
            android.os.vibrator.persistence.ParsedVibration r1 = new android.os.vibrator.persistence.ParsedVibration
            android.os.VibrationEffect r2 = parseVibrationEffectInternal(r4, r5)
            r1.<init>(r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.vibrator.persistence.VibrationXmlParser.parseElementInternal(com.android.modules.utils.TypedXmlPullParser, int):android.os.vibrator.persistence.ParsedVibration");
    }

    private static ParsedVibration parseVibrationSelectInternal(TypedXmlPullParser parser, int flags) throws IOException, XmlParserException {
        XmlValidator.checkStartTag(parser, XmlConstants.TAG_VIBRATION_SELECT);
        XmlValidator.checkTagHasNoUnexpectedAttributes(parser, new String[0]);
        int rootDepth = parser.getDepth();
        List<VibrationEffect> effects = new ArrayList<>();
        while (XmlReader.readNextTagWithin(parser, rootDepth)) {
            effects.add(parseVibrationEffectInternal(parser, flags));
        }
        return new ParsedVibration(effects);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static VibrationEffect parseVibrationEffectInternal(TypedXmlPullParser parser, int flags) throws IOException, XmlParserException {
        int parserFlags = 0;
        if ((flags & 1) != 0) {
            parserFlags = 0 | 1;
        }
        return VibrationEffectXmlParser.parseTag(parser, parserFlags).deserialize();
    }

    private static <T> T parseDocumentInternal(Reader reader, int flags, ElementParser<T> parseLogic) throws XmlPullParserException, IOException, XmlParserException {
        TypedXmlPullParser parser = Xml.newFastPullParser();
        parser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        parser.setInput(reader);
        XmlReader.readDocumentStart(parser);
        T result = parseLogic.parse(parser, flags);
        XmlReader.readDocumentEndTag(parser);
        return result;
    }

    private VibrationXmlParser() {
    }
}
