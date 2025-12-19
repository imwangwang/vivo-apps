package com.vivo.xmp.impl;

/* loaded from: classes5.dex */
public class QName {
    public final String vcdo;
    public final String vcif;

    public QName(String str) {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf >= 0) {
            this.vcdo = str.substring(0, iIndexOf);
            this.vcif = str.substring(iIndexOf + 1);
        } else {
            this.vcdo = "";
            this.vcif = str;
        }
    }

    public String getLocalName() {
        return this.vcif;
    }

    public String getPrefix() {
        return this.vcdo;
    }

    public boolean hasPrefix() {
        String str = this.vcdo;
        return str != null && str.length() > 0;
    }

    public QName(String str, String str2) {
        this.vcdo = str;
        this.vcif = str2;
    }
}
