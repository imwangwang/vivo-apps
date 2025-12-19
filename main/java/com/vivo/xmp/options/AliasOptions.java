package com.vivo.xmp.options;

import com.vivo.xmp.XMPException;

/* loaded from: classes5.dex */
public final class AliasOptions extends Options {
    public static final int PROP_ARRAY = 512;
    public static final int PROP_ARRAY_ALTERNATE = 2048;
    public static final int PROP_ARRAY_ALT_TEXT = 4096;
    public static final int PROP_ARRAY_ORDERED = 1024;
    public static final int PROP_DIRECT = 0;

    public AliasOptions() {
    }

    public boolean isArray() {
        return vcif(512);
    }

    public boolean isArrayAltText() {
        return vcif(4096);
    }

    public boolean isArrayAlternate() {
        return vcif(2048);
    }

    public boolean isArrayOrdered() {
        return vcif(1024);
    }

    public boolean isSimple() {
        return getOptions() == 0;
    }

    public AliasOptions setArray(boolean z) {
        setOption(512, z);
        return this;
    }

    public AliasOptions setArrayAltText(boolean z) {
        setOption(7680, z);
        return this;
    }

    public AliasOptions setArrayAlternate(boolean z) {
        setOption(3584, z);
        return this;
    }

    public AliasOptions setArrayOrdered(boolean z) {
        setOption(1536, z);
        return this;
    }

    public PropertyOptions toPropertyOptions() throws XMPException {
        return new PropertyOptions(getOptions());
    }

    @Override // com.vivo.xmp.options.Options
    public final int vcdo() {
        return 7680;
    }

    public AliasOptions(int i) throws XMPException {
        super(i);
    }

    @Override // com.vivo.xmp.options.Options
    public final String vcdo(int i) {
        if (i == 0) {
            return "PROP_DIRECT";
        }
        if (i == 512) {
            return "ARRAY";
        }
        if (i == 1024) {
            return "ARRAY_ORDERED";
        }
        if (i == 2048) {
            return "ARRAY_ALTERNATE";
        }
        if (i != 4096) {
            return null;
        }
        return "ARRAY_ALT_TEXT";
    }
}
