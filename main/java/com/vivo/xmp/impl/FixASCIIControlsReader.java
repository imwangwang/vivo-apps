package com.vivo.xmp.impl;

import java.io.IOException;
import java.io.PushbackReader;
import java.io.Reader;

/* loaded from: classes5.dex */
public class FixASCIIControlsReader extends PushbackReader {
    public int vcdo;
    public int vcfor;
    public int vcif;

    public FixASCIIControlsReader(Reader reader) {
        super(reader, 8);
        this.vcdo = 0;
        this.vcif = 0;
        this.vcfor = 0;
    }

    @Override // java.io.PushbackReader, java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        char[] cArr2 = new char[8];
        int i3 = i;
        int i4 = 0;
        int i5 = 0;
        boolean z = true;
        while (z && i4 < i2) {
            z = super.read(cArr2, i5, 1) == 1;
            if (z) {
                char c = cArr2[i5];
                switch (this.vcdo) {
                    case 0:
                        if (c == '&') {
                            this.vcdo = 1;
                            break;
                        }
                        break;
                    case 1:
                        if (c != '#') {
                            this.vcdo = 5;
                            break;
                        } else {
                            this.vcdo = 2;
                            break;
                        }
                    case 2:
                        if (c != 'x') {
                            if ('0' <= c && c <= '9') {
                                this.vcif = Character.digit(c, 10);
                                this.vcfor = 1;
                                this.vcdo = 4;
                                break;
                            } else {
                                this.vcdo = 5;
                                break;
                            }
                        } else {
                            this.vcif = 0;
                            this.vcfor = 0;
                            this.vcdo = 3;
                            break;
                        }
                    case 3:
                        if (('0' <= c && c <= '9') || (('a' <= c && c <= 'f') || ('A' <= c && c <= 'F'))) {
                            this.vcif = Character.digit(c, 16) + (this.vcif * 16);
                            int i6 = this.vcfor + 1;
                            this.vcfor = i6;
                            if (i6 > 4) {
                                this.vcdo = 5;
                                break;
                            } else {
                                this.vcdo = 3;
                                break;
                            }
                        } else if (c != ';' || !Utils.vcdo((char) this.vcif)) {
                            this.vcdo = 5;
                            break;
                        } else {
                            this.vcdo = 0;
                            c = (char) this.vcif;
                            break;
                        }
                        break;
                    case 4:
                        if ('0' <= c && c <= '9') {
                            this.vcif = Character.digit(c, 10) + (this.vcif * 10);
                            int i7 = this.vcfor + 1;
                            this.vcfor = i7;
                            if (i7 > 5) {
                                this.vcdo = 5;
                                break;
                            } else {
                                this.vcdo = 4;
                                break;
                            }
                        } else if (c != ';' || !Utils.vcdo((char) this.vcif)) {
                            this.vcdo = 5;
                            break;
                        } else {
                            this.vcdo = 0;
                            c = (char) this.vcif;
                            break;
                        }
                        break;
                    case 5:
                        this.vcdo = 0;
                        break;
                }
                int i8 = this.vcdo;
                if (i8 == 0) {
                    if (Utils.vcdo(c)) {
                        c = ' ';
                    }
                    cArr[i3] = c;
                    i4++;
                    i3++;
                    i5 = 0;
                } else if (i8 == 5) {
                    unread(cArr2, 0, i5 + 1);
                    i5 = 0;
                } else {
                    i5++;
                }
            } else if (i5 > 0) {
                unread(cArr2, 0, i5);
                this.vcdo = 5;
                i5 = 0;
                z = true;
            }
        }
        if (i4 > 0 || z) {
            return i4;
        }
        return -1;
    }
}
