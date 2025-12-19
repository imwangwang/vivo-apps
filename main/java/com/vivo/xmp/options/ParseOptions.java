package com.vivo.xmp.options;

/* loaded from: classes5.dex */
public final class ParseOptions extends Options {
    public static final int ACCEPT_LATIN_1 = 16;
    public static final int FIX_CONTROL_CHARS = 8;
    public static final int OMIT_NORMALIZATION = 32;
    public static final int REQUIRE_XMP_META = 1;
    public static final int STRICT_ALIASING = 4;

    public ParseOptions() {
        setOption(24, true);
    }

    public boolean getAcceptLatin1() {
        return vcif(16);
    }

    public boolean getFixControlChars() {
        return vcif(8);
    }

    public boolean getOmitNormalization() {
        return vcif(32);
    }

    public boolean getRequireXMPMeta() {
        return vcif(1);
    }

    public boolean getStrictAliasing() {
        return vcif(4);
    }

    public ParseOptions setAcceptLatin1(boolean z) {
        setOption(16, z);
        return this;
    }

    public ParseOptions setFixControlChars(boolean z) {
        setOption(8, z);
        return this;
    }

    public ParseOptions setOmitNormalization(boolean z) {
        setOption(32, z);
        return this;
    }

    public ParseOptions setRequireXMPMeta(boolean z) {
        setOption(1, z);
        return this;
    }

    public ParseOptions setStrictAliasing(boolean z) {
        setOption(4, z);
        return this;
    }

    @Override // com.vivo.xmp.options.Options
    public final int vcdo() {
        return 61;
    }

    @Override // com.vivo.xmp.options.Options
    public final String vcdo(int i) {
        if (i == 1) {
            return "REQUIRE_XMP_META";
        }
        if (i == 4) {
            return "STRICT_ALIASING";
        }
        if (i == 8) {
            return "FIX_CONTROL_CHARS";
        }
        if (i == 16) {
            return "ACCEPT_LATIN_1";
        }
        if (i != 32) {
            return null;
        }
        return "OMIT_NORMALIZATION";
    }
}
