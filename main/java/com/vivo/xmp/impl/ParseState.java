package com.vivo.xmp.impl;

import com.vivo.xmp.XMPException;

/* loaded from: classes5.dex */
class ParseState {
    public final String vcdo;
    public int vcif = 0;

    public ParseState(String str) {
        this.vcdo = str;
    }

    public char ch(int i) {
        if (i < this.vcdo.length()) {
            return this.vcdo.charAt(i);
        }
        return (char) 0;
    }

    public int gatherInt(String str, int i) throws XMPException {
        char cCh = ch(this.vcif);
        int i2 = 0;
        boolean z = false;
        while ('0' <= cCh && cCh <= '9') {
            i2 = (i2 * 10) + (cCh - '0');
            z = true;
            int i3 = this.vcif + 1;
            this.vcif = i3;
            cCh = ch(i3);
        }
        if (!z) {
            throw new XMPException(str, 5);
        }
        if (i2 > i) {
            return i;
        }
        if (i2 < 0) {
            return 0;
        }
        return i2;
    }

    public boolean hasNext() {
        return this.vcif < this.vcdo.length();
    }

    public int length() {
        return this.vcdo.length();
    }

    public int pos() {
        return this.vcif;
    }

    public void skip() {
        this.vcif++;
    }

    public char ch() {
        if (this.vcif < this.vcdo.length()) {
            return this.vcdo.charAt(this.vcif);
        }
        return (char) 0;
    }
}
