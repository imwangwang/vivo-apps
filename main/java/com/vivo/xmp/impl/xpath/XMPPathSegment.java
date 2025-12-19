package com.vivo.xmp.impl.xpath;

/* loaded from: classes5.dex */
public class XMPPathSegment {
    public String vcdo;
    public boolean vcfor;
    public int vcif;
    public int vcint;

    public XMPPathSegment(String str) {
        this.vcdo = str;
    }

    public int getAliasForm() {
        return this.vcint;
    }

    public int getKind() {
        return this.vcif;
    }

    public String getName() {
        return this.vcdo;
    }

    public boolean isAlias() {
        return this.vcfor;
    }

    public void setAlias(boolean z) {
        this.vcfor = z;
    }

    public void setAliasForm(int i) {
        this.vcint = i;
    }

    public void setKind(int i) {
        this.vcif = i;
    }

    public void setName(String str) {
        this.vcdo = str;
    }

    public String toString() {
        switch (this.vcif) {
        }
        return this.vcdo;
    }

    public XMPPathSegment(String str, int i) {
        this.vcdo = str;
        this.vcif = i;
    }
}
