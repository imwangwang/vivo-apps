package vivo.app.themeicon;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;

/* loaded from: classes5.dex */
public class SystemColorShadesParam {
    private static final int SYSTEM_COLOR_MODE_CUSTOM = 2;
    private static final int SYSTEM_COLOR_MODE_MY_COLORSCHEME = 3;
    private static final int SYSTEM_COLOR_MODE_OFF = 0;
    private static final int SYSTEM_COLOR_MODE_PICK_FROM_WALLPAPER = 1;
    private int neutral1;
    private int neutral10;
    private int neutral2;
    private int neutral3;
    private int neutral4;
    private int neutral5;
    private int neutral6;
    private int neutral7;
    private int neutral8;
    private int neutral9;
    private int primary1;
    private int primary2;
    private int primary3;
    private int primary4;
    private int primary5;
    private int mode = -1;
    private boolean isSystemColorEnable = false;

    public boolean setColorShadesParam(int[] intArray) {
        if (intArray == null || intArray.length != 15) {
            return false;
        }
        this.primary1 = intArray[0];
        this.primary2 = intArray[1];
        this.primary3 = intArray[2];
        this.primary4 = intArray[3];
        this.primary5 = intArray[4];
        this.neutral1 = intArray[5];
        this.neutral2 = intArray[6];
        this.neutral3 = intArray[7];
        this.neutral4 = intArray[8];
        this.neutral5 = intArray[9];
        this.neutral6 = intArray[10];
        this.neutral7 = intArray[11];
        this.neutral8 = intArray[12];
        this.neutral9 = intArray[13];
        this.neutral10 = intArray[14];
        return true;
    }

    public boolean setSystemColorMode(int mode) {
        if (mode < -1 || mode > 3) {
            return false;
        }
        this.mode = mode;
        this.isSystemColorEnable = mode == 1 || mode == 2 || mode == 3;
        return true;
    }

    public int getPrimary1() {
        return this.primary1;
    }

    public int getPrimary2() {
        return this.primary2;
    }

    public int getPrimary3() {
        return this.primary3;
    }

    public int getPrimary4() {
        return this.primary4;
    }

    public int getPrimary5() {
        return this.primary5;
    }

    public int getNeutral1() {
        return this.neutral1;
    }

    public int getNeutral2() {
        return this.neutral2;
    }

    public int getNeutral3() {
        return this.neutral3;
    }

    public int getNeutral4() {
        return this.neutral4;
    }

    public int getNeutral5() {
        return this.neutral5;
    }

    public int getNeutral6() {
        return this.neutral6;
    }

    public int getNeutral7() {
        return this.neutral7;
    }

    public int getNeutral8() {
        return this.neutral8;
    }

    public int getNeutral9() {
        return this.neutral9;
    }

    public int getNeutral10() {
        return this.neutral10;
    }

    public int getSystemColorMode() {
        return this.mode;
    }

    public boolean isSystemColorEnable() {
        return this.isSystemColorEnable;
    }

    public String toString() {
        return "[primary1 = " + String.valueOf(getPrimary1()) + ", primary2 = " + String.valueOf(getPrimary2()) + ", primary3 = " + String.valueOf(getPrimary3()) + ", primary4 = " + String.valueOf(getPrimary4()) + ", primary5 = " + String.valueOf(getPrimary5()) + ", neutral1 = " + String.valueOf(getNeutral1()) + ", neutral2 = " + String.valueOf(getNeutral2()) + ", neutral3 = " + String.valueOf(getNeutral3()) + ", neutral4 = " + String.valueOf(getNeutral4()) + ", neutral5 = " + String.valueOf(getNeutral5()) + ", neutral6 = " + String.valueOf(getNeutral6()) + ", neutral7 = " + String.valueOf(getNeutral7()) + ", neutral8 = " + String.valueOf(getNeutral8()) + ", neutral9 = " + String.valueOf(getNeutral9()) + ", neutral10 = " + String.valueOf(getNeutral10()) + ", systemColorMode = " + String.valueOf(getSystemColorMode()) + ", isSystemColorEnable = " + String.valueOf(isSystemColorEnable()) + NavigationBarInflaterView.SIZE_MOD_END;
    }

    public String toHexString() {
        return "[primary1 = " + Integer.toHexString(getPrimary1()) + ", primary2 = " + Integer.toHexString(getPrimary2()) + ", primary3 = " + Integer.toHexString(getPrimary3()) + ", primary4 = " + Integer.toHexString(getPrimary4()) + ", primary5 = " + Integer.toHexString(getPrimary5()) + ", neutral1 = " + Integer.toHexString(getNeutral1()) + ", neutral2 = " + Integer.toHexString(getNeutral2()) + ", neutral3 = " + Integer.toHexString(getNeutral3()) + ", neutral4 = " + Integer.toHexString(getNeutral4()) + ", neutral5 = " + Integer.toHexString(getNeutral5()) + ", neutral6 = " + Integer.toHexString(getNeutral6()) + ", neutral7 = " + Integer.toHexString(getNeutral7()) + ", neutral8 = " + Integer.toHexString(getNeutral8()) + ", neutral9 = " + Integer.toHexString(getNeutral9()) + ", neutral10 = " + Integer.toHexString(getNeutral10()) + ", systemColorMode = " + String.valueOf(getSystemColorMode()) + ", isSystemColorEnable = " + String.valueOf(isSystemColorEnable()) + NavigationBarInflaterView.SIZE_MOD_END;
    }
}
