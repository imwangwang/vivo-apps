package android.graphics;

/* loaded from: classes.dex */
public interface IVivoBitmap {
    public static final int TYPE_ALPHA = 8;
    public static final int TYPE_FROM_THEME = 256;
    public static final int TYPE_HOLLOW = 1024;
    public static final int TYPE_IGNORE = 16;
    public static final int TYPE_INITED = 1;
    public static final int TYPE_INTERNAL_RES = 2048;
    public static final int TYPE_INVISIBLE = 128;
    public static final int TYPE_LIGHT = 2;
    public static final int TYPE_PURE = 32;
    public static final int TYPE_SATURATION = 4;
    public static final int TYPE_SHADE = 512;
    public static final int TYPE_WHITE = 64;
    public static final int TYPE_WHOLE_ALPHA = 4096;

    void addNightModeFlag(int i);

    void dummy();

    int getNightModeFlag();

    void removeNightModeFlag(int i);
}
