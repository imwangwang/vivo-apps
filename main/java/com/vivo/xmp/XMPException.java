package com.vivo.xmp;

/* loaded from: classes5.dex */
public class XMPException extends Exception {
    public final int vcdo;

    public XMPException(String str, int i) {
        super(str);
        this.vcdo = i;
    }

    public int getErrorCode() {
        return this.vcdo;
    }

    public XMPException(String str, int i, Throwable th) {
        super(str, th);
        this.vcdo = i;
    }
}
