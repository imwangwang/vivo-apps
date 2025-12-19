package com.vivo.xmp.options;

import android.media.tv.SignalingDataInfo;
import com.google.android.mms.pdu.CharacterSets;
import com.vivo.xmp.XMPException;

/* loaded from: classes5.dex */
public final class SerializeOptions extends Options {
    public static final int ENCODE_UTF16BE = 2;
    public static final int ENCODE_UTF16LE = 3;
    public static final int ENCODE_UTF8 = 0;
    public static final int EXACT_PACKET_LENGTH = 512;
    public static final int INCLUDE_THUMBNAIL_PAD = 256;
    public static final int OMIT_PACKET_WRAPPER = 16;
    public static final int READONLY_PACKET = 32;
    public static final int SORT = 4096;
    public static final int USE_COMPACT_FORMAT = 64;
    public int vcfor;
    public String vcint;
    public String vcnew;
    public int vctry;

    public SerializeOptions() {
        this.vcfor = 2048;
        this.vcint = "\n";
        this.vcnew = "  ";
        this.vctry = 0;
    }

    public Object clone() throws CloneNotSupportedException {
        try {
            SerializeOptions serializeOptions = new SerializeOptions(getOptions());
            serializeOptions.setBaseIndent(this.vctry);
            serializeOptions.setIndent(this.vcnew);
            serializeOptions.setNewline(this.vcint);
            serializeOptions.setPadding(this.vcfor);
            return serializeOptions;
        } catch (XMPException e) {
            return null;
        }
    }

    public int getBaseIndent() {
        return this.vctry;
    }

    public boolean getEncodeUTF16BE() {
        return (getOptions() & 3) == 2;
    }

    public boolean getEncodeUTF16LE() {
        return (getOptions() & 3) == 3;
    }

    public String getEncoding() {
        return getEncodeUTF16BE() ? CharacterSets.MIMENAME_UTF_16BE : getEncodeUTF16LE() ? CharacterSets.MIMENAME_UTF_16LE : SignalingDataInfo.CONTENT_ENCODING_UTF_8;
    }

    public boolean getExactPacketLength() {
        return vcif(512);
    }

    public boolean getIncludeThumbnailPad() {
        return vcif(256);
    }

    public String getIndent() {
        return this.vcnew;
    }

    public String getNewline() {
        return this.vcint;
    }

    public boolean getOmitPacketWrapper() {
        return vcif(16);
    }

    public boolean getOmitVersionAttribute() {
        return false;
    }

    public int getPadding() {
        return this.vcfor;
    }

    public boolean getReadOnlyPacket() {
        return vcif(32);
    }

    public boolean getSort() {
        return vcif(4096);
    }

    public boolean getUseCompactFormat() {
        return vcif(64);
    }

    public SerializeOptions setBaseIndent(int i) {
        this.vctry = i;
        return this;
    }

    public SerializeOptions setEncodeUTF16BE(boolean z) {
        setOption(3, false);
        setOption(2, z);
        return this;
    }

    public SerializeOptions setEncodeUTF16LE(boolean z) {
        setOption(3, false);
        setOption(3, z);
        return this;
    }

    public SerializeOptions setExactPacketLength(boolean z) {
        setOption(512, z);
        return this;
    }

    public SerializeOptions setIncludeThumbnailPad(boolean z) {
        setOption(256, z);
        return this;
    }

    public SerializeOptions setIndent(String str) {
        this.vcnew = str;
        return this;
    }

    public SerializeOptions setNewline(String str) {
        this.vcint = str;
        return this;
    }

    public SerializeOptions setOmitPacketWrapper(boolean z) {
        setOption(16, z);
        return this;
    }

    public SerializeOptions setPadding(int i) {
        this.vcfor = i;
        return this;
    }

    public SerializeOptions setReadOnlyPacket(boolean z) {
        setOption(32, z);
        return this;
    }

    public SerializeOptions setSort(boolean z) {
        setOption(4096, z);
        return this;
    }

    public SerializeOptions setUseCompactFormat(boolean z) {
        setOption(64, z);
        return this;
    }

    @Override // com.vivo.xmp.options.Options
    public final int vcdo() {
        return 4976;
    }

    @Override // com.vivo.xmp.options.Options
    public final String vcdo(int i) {
        switch (i) {
            case 16:
                return "OMIT_PACKET_WRAPPER";
            case 32:
                return "READONLY_PACKET";
            case 64:
                return "USE_COMPACT_FORMAT";
            case 256:
                return "INCLUDE_THUMBNAIL_PAD";
            case 512:
                return "EXACT_PACKET_LENGTH";
            case 4096:
                return "NORMALIZED";
            default:
                return null;
        }
    }

    public SerializeOptions(int i) throws XMPException {
        super(i);
        this.vcfor = 2048;
        this.vcint = "\n";
        this.vcnew = "  ";
        this.vctry = 0;
    }
}
