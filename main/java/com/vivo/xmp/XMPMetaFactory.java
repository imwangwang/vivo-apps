package com.vivo.xmp;

import com.vivo.xmp.impl.XMPMetaImpl;
import com.vivo.xmp.impl.XMPMetaParser;
import com.vivo.xmp.impl.XMPSchemaRegistryImpl;
import com.vivo.xmp.impl.XMPSerializerHelper;
import com.vivo.xmp.options.ParseOptions;
import com.vivo.xmp.options.SerializeOptions;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes5.dex */
public final class XMPMetaFactory {
    public static XMPSchemaRegistryImpl vcdo = new XMPSchemaRegistryImpl();
    public static XMPVersionInfo vcif = null;

    /* renamed from: com.vivo.xmp.XMPMetaFactory$1 */
    public class AnonymousClass1 implements XMPVersionInfo {
        @Override // com.vivo.xmp.XMPVersionInfo
        public int getBuild() {
            return 3;
        }

        @Override // com.vivo.xmp.XMPVersionInfo
        public int getMajor() {
            return 5;
        }

        @Override // com.vivo.xmp.XMPVersionInfo
        public String getMessage() {
            return "Adobe XMP Core 5.1.0-jc003";
        }

        @Override // com.vivo.xmp.XMPVersionInfo
        public int getMicro() {
            return 0;
        }

        @Override // com.vivo.xmp.XMPVersionInfo
        public int getMinor() {
            return 1;
        }

        @Override // com.vivo.xmp.XMPVersionInfo
        public boolean isDebug() {
            return false;
        }

        public String toString() {
            return "Adobe XMP Core 5.1.0-jc003";
        }
    }

    public static XMPMeta create() {
        return new XMPMetaImpl();
    }

    public static XMPSchemaRegistry getSchemaRegistry() {
        return vcdo;
    }

    public static synchronized XMPVersionInfo getVersionInfo() {
        if (vcif == null) {
            try {
                vcif = new XMPVersionInfo() { // from class: com.vivo.xmp.XMPMetaFactory.1
                    @Override // com.vivo.xmp.XMPVersionInfo
                    public int getBuild() {
                        return 3;
                    }

                    @Override // com.vivo.xmp.XMPVersionInfo
                    public int getMajor() {
                        return 5;
                    }

                    @Override // com.vivo.xmp.XMPVersionInfo
                    public String getMessage() {
                        return "Adobe XMP Core 5.1.0-jc003";
                    }

                    @Override // com.vivo.xmp.XMPVersionInfo
                    public int getMicro() {
                        return 0;
                    }

                    @Override // com.vivo.xmp.XMPVersionInfo
                    public int getMinor() {
                        return 1;
                    }

                    @Override // com.vivo.xmp.XMPVersionInfo
                    public boolean isDebug() {
                        return false;
                    }

                    public String toString() {
                        return "Adobe XMP Core 5.1.0-jc003";
                    }
                };
            } catch (Throwable th) {
                System.out.println(th);
            }
        }
        return vcif;
    }

    public static XMPMeta parse(InputStream inputStream) throws XMPException {
        return parse(inputStream, null);
    }

    public static XMPMeta parseFromBuffer(byte[] bArr) throws XMPException {
        return parseFromBuffer(bArr, null);
    }

    public static XMPMeta parseFromString(String str) throws XMPException {
        return parseFromString(str, null);
    }

    public static void reset() {
        vcdo = new XMPSchemaRegistryImpl();
    }

    public static void serialize(XMPMeta xMPMeta, OutputStream outputStream) throws XMPException {
        serialize(xMPMeta, outputStream, null);
    }

    public static byte[] serializeToBuffer(XMPMeta xMPMeta, SerializeOptions serializeOptions) throws XMPException {
        if (xMPMeta instanceof XMPMetaImpl) {
            return XMPSerializerHelper.serializeToBuffer((XMPMetaImpl) xMPMeta, serializeOptions);
        }
        throw new UnsupportedOperationException("The serializing service works onlywith the XMPMeta implementation of this library");
    }

    public static String serializeToString(XMPMeta xMPMeta, SerializeOptions serializeOptions) throws XMPException {
        if (xMPMeta instanceof XMPMetaImpl) {
            return XMPSerializerHelper.serializeToString((XMPMetaImpl) xMPMeta, serializeOptions);
        }
        throw new UnsupportedOperationException("The serializing service works onlywith the XMPMeta implementation of this library");
    }

    public static XMPMeta parse(InputStream inputStream, ParseOptions parseOptions) throws XMPException {
        return XMPMetaParser.parse(inputStream, parseOptions);
    }

    public static XMPMeta parseFromBuffer(byte[] bArr, ParseOptions parseOptions) throws XMPException {
        return XMPMetaParser.parse(bArr, parseOptions);
    }

    public static XMPMeta parseFromString(String str, ParseOptions parseOptions) throws XMPException {
        return XMPMetaParser.parse(str, parseOptions);
    }

    public static void serialize(XMPMeta xMPMeta, OutputStream outputStream, SerializeOptions serializeOptions) throws XMPException {
        if (!(xMPMeta instanceof XMPMetaImpl)) {
            throw new UnsupportedOperationException("The serializing service works onlywith the XMPMeta implementation of this library");
        }
        XMPSerializerHelper.serialize((XMPMetaImpl) xMPMeta, outputStream, serializeOptions);
    }
}
