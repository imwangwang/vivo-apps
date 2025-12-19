package com.vivo.xmp.options;

import com.vivo.xmp.XMPException;
import java.util.HashMap;

/* loaded from: classes5.dex */
public abstract class Options {
    public int vcdo = 0;
    public HashMap vcif = null;

    public Options() {
    }

    public void assertConsistency(int i) {
    }

    public void clear() {
        this.vcdo = 0;
    }

    public boolean containsAllOptions(int i) {
        return (getOptions() & i) == i;
    }

    public boolean containsOneOf(int i) {
        return (i & getOptions()) != 0;
    }

    public boolean equals(Object obj) {
        return getOptions() == ((Options) obj).getOptions();
    }

    public int getOptions() {
        return this.vcdo;
    }

    public String getOptionsString() {
        if (this.vcdo == 0) {
            return "<none>";
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i = this.vcdo;
        while (i != 0) {
            int i2 = (i - 1) & i;
            int i3 = i ^ i2;
            if (this.vcif == null) {
                this.vcif = new HashMap();
            }
            HashMap map = this.vcif;
            Integer num = new Integer(i3);
            String strVcdo = (String) map.get(num);
            if (strVcdo == null) {
                strVcdo = vcdo(i3);
                if (strVcdo != null) {
                    map.put(num, strVcdo);
                } else {
                    strVcdo = "<option name not defined>";
                }
            }
            stringBuffer.append(strVcdo);
            if (i2 != 0) {
                stringBuffer.append(" | ");
            }
            i = i2;
        }
        return stringBuffer.toString();
    }

    public int hashCode() {
        return getOptions();
    }

    public boolean isExactly(int i) {
        return getOptions() == i;
    }

    public void setOption(int i, boolean z) {
        int i2;
        if (z) {
            i2 = i | this.vcdo;
        } else {
            i2 = (~i) & this.vcdo;
        }
        this.vcdo = i2;
    }

    public void setOptions(int i) throws XMPException {
        int i2 = (~vcdo()) & i;
        if (i2 != 0) {
            throw new XMPException("The option bit(s) 0x" + Integer.toHexString(i2) + " are invalid!", 103);
        }
        assertConsistency(i);
        this.vcdo = i;
    }

    public String toString() {
        return "0x" + Integer.toHexString(this.vcdo);
    }

    public abstract int vcdo();

    public abstract String vcdo(int i);

    public final boolean vcif(int i) {
        return (i & this.vcdo) != 0;
    }

    public Options(int i) throws XMPException {
        int i2 = (~vcdo()) & i;
        if (i2 == 0) {
            assertConsistency(i);
            setOptions(i);
            return;
        }
        throw new XMPException("The option bit(s) 0x" + Integer.toHexString(i2) + " are invalid!", 103);
    }
}
