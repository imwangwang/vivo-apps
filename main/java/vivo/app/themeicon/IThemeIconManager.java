package vivo.app.themeicon;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import vivo.app.themeicon.IIconColorChangeCallback;
import vivo.app.themeicon.ISystemColorChangeCallback;
import vivo.app.themeicon.ISystemColorChangeExtCallback;
import vivo.app.themeicon.ISystemColorWheelChangeCallback;
import vivo.app.themeicon.ISystemFilletChangeCallback;
import vivo.app.themeicon.ISystemFontSizeChangeCallback;
import vivo.app.themeicon.ISystemShadowChangeCallback;

/* loaded from: classes5.dex */
public interface IThemeIconManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.themeicon.IThemeIconManager";

    int getIconBackColor() throws RemoteException;

    int getIconColorMode() throws RemoteException;

    int getIconColorPreMode() throws RemoteException;

    int getIconForeColor() throws RemoteException;

    boolean getIconIsBackColorBright() throws RemoteException;

    boolean getIconIsMonoStyle() throws RemoteException;

    int getIconMainColor() throws RemoteException;

    int getMaskType(String str) throws RemoteException;

    int getSystemColorMode() throws RemoteException;

    int getSystemColorPreMode() throws RemoteException;

    int[] getSystemColorWheelIntArray() throws RemoteException;

    int getSystemFillet() throws RemoteException;

    int getSystemFilletLevel() throws RemoteException;

    int getSystemFontSize() throws RemoteException;

    String getSystemMYColorInfo() throws RemoteException;

    int getSystemPrimaryColor() throws RemoteException;

    int getSystemSecondaryColor() throws RemoteException;

    int[] getSystemShadesByPrimaryColor(int i) throws RemoteException;

    int[] getSystemShadesByPrimaryColors(int[] iArr) throws RemoteException;

    int getSystemShadow() throws RemoteException;

    int getThemeConfigIconRadius() throws RemoteException;

    int getThemeConfigIconSize() throws RemoteException;

    int getThemeConfigIconStyle() throws RemoteException;

    List<String> getThemeCustomFilletList() throws RemoteException;

    Bundle getThemeCustomParasBundle(String str) throws RemoteException;

    List<String> getThemeCustomPrimaryColorList() throws RemoteException;

    List<String> getThemeCustomSecondaryColorList() throws RemoteException;

    String getThemePath(int i, int i2) throws RemoteException;

    boolean isEnableSystemColorMode() throws RemoteException;

    boolean isInThemeCustomFillet(String str) throws RemoteException;

    boolean isInThemeCustomFontSize(String str) throws RemoteException;

    boolean isInThemeCustomPrimaryColor(String str) throws RemoteException;

    boolean isInThemeCustomSecondaryColor(String str) throws RemoteException;

    boolean isInThemeCustomShadow(String str) throws RemoteException;

    boolean isMaskToastString(String str) throws RemoteException;

    boolean pickColorForIcon(Bitmap bitmap) throws RemoteException;

    boolean pickColorForSystem(Bitmap bitmap) throws RemoteException;

    boolean registerIconColorChangeListener(IIconColorChangeCallback iIconColorChangeCallback) throws RemoteException;

    boolean registerSystemColorChangeListener(ISystemColorChangeCallback iSystemColorChangeCallback) throws RemoteException;

    boolean registerSystemColorExtChangeListener(ISystemColorChangeExtCallback iSystemColorChangeExtCallback) throws RemoteException;

    boolean registerSystemColorWheelChangeListener(ISystemColorWheelChangeCallback iSystemColorWheelChangeCallback) throws RemoteException;

    boolean registerSystemFilletChangeListener(ISystemFilletChangeCallback iSystemFilletChangeCallback) throws RemoteException;

    boolean registerSystemFontSizeChangeListener(ISystemFontSizeChangeCallback iSystemFontSizeChangeCallback) throws RemoteException;

    boolean registerSystemShadowChangeListener(ISystemShadowChangeCallback iSystemShadowChangeCallback) throws RemoteException;

    boolean setColorForIcon(int i, int i2, int i3, boolean z, boolean z2) throws RemoteException;

    boolean setColorForSystem(int i, int i2) throws RemoteException;

    boolean setColorInfoForSystemMY(int i, int i2, int i3, int i4, int i5, String str, String str2, int i6) throws RemoteException;

    boolean setColorModeForIcon(int i) throws RemoteException;

    boolean setColorModeForSystem(int i) throws RemoteException;

    boolean setColorPreModeForIcon(int i) throws RemoteException;

    boolean setColorPreModeForSystem(int i) throws RemoteException;

    boolean setColorWheelForSystemMY(int[] iArr, int i, int i2, int i3, int i4, int i5, String str, String str2, int i6) throws RemoteException;

    boolean setFilletForSystem(int i, int i2) throws RemoteException;

    boolean setFontSizeForSystem(int i) throws RemoteException;

    boolean setShadowForSystem(int i) throws RemoteException;

    boolean unregisterIconColorChangeListener(IIconColorChangeCallback iIconColorChangeCallback) throws RemoteException;

    boolean unregisterSystemColorChangeListener(ISystemColorChangeCallback iSystemColorChangeCallback) throws RemoteException;

    boolean unregisterSystemColorExtChangeListener(ISystemColorChangeExtCallback iSystemColorChangeExtCallback) throws RemoteException;

    boolean unregisterSystemColorWheelChangeListener(ISystemColorWheelChangeCallback iSystemColorWheelChangeCallback) throws RemoteException;

    boolean unregisterSystemFilletChangeListener(ISystemFilletChangeCallback iSystemFilletChangeCallback) throws RemoteException;

    boolean unregisterSystemFontSizeChangeListener(ISystemFontSizeChangeCallback iSystemFontSizeChangeCallback) throws RemoteException;

    boolean unregisterSystemShadowChangeListener(ISystemShadowChangeCallback iSystemShadowChangeCallback) throws RemoteException;

    public static class Default implements IThemeIconManager {
        @Override // vivo.app.themeicon.IThemeIconManager
        public int getMaskType(String packageName) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean isMaskToastString(String packageName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public String getThemePath(int mode, int userId) throws RemoteException {
            return null;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean isInThemeCustomPrimaryColor(String color) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public List<String> getThemeCustomPrimaryColorList() throws RemoteException {
            return null;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean isInThemeCustomSecondaryColor(String color) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public List<String> getThemeCustomSecondaryColorList() throws RemoteException {
            return null;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean isInThemeCustomFillet(String fillet) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public List<String> getThemeCustomFilletList() throws RemoteException {
            return null;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean isInThemeCustomShadow(String shadow) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean isInThemeCustomFontSize(String fontSize) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean pickColorForIcon(Bitmap srcBitmap) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean pickColorForSystem(Bitmap srcBitmap) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean setColorForIcon(int backColor, int foreColor, int mainColor, boolean isBackColorBright, boolean isMonoStyle) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean setColorModeForIcon(int mode) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean setColorForSystem(int primaryColor, int secondaryColor) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean setColorModeForSystem(int mode) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean setFilletForSystem(int level, int fillet) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean setShadowForSystem(int shadow) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean setFontSizeForSystem(int fontSize) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getSystemPrimaryColor() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getSystemSecondaryColor() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getSystemFillet() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getSystemFilletLevel() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getSystemShadow() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getSystemFontSize() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getIconBackColor() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getIconForeColor() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getIconMainColor() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean getIconIsBackColorBright() throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean getIconIsMonoStyle() throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getSystemColorMode() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getSystemColorPreMode() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getIconColorMode() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getIconColorPreMode() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean registerSystemColorChangeListener(ISystemColorChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean unregisterSystemColorChangeListener(ISystemColorChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean registerIconColorChangeListener(IIconColorChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean unregisterIconColorChangeListener(IIconColorChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean registerSystemFilletChangeListener(ISystemFilletChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean unregisterSystemFilletChangeListener(ISystemFilletChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean registerSystemShadowChangeListener(ISystemShadowChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean unregisterSystemShadowChangeListener(ISystemShadowChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean registerSystemFontSizeChangeListener(ISystemFontSizeChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean unregisterSystemFontSizeChangeListener(ISystemFontSizeChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public Bundle getThemeCustomParasBundle(String packageName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean setColorPreModeForSystem(int mode) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean setColorPreModeForIcon(int mode) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getThemeConfigIconSize() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getThemeConfigIconStyle() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int getThemeConfigIconRadius() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean setColorInfoForSystemMY(int primaryColor, int secondaryColor, int accent_color, int system_palette, int color_index, String theme_style, String color_source, int color_both) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public String getSystemMYColorInfo() throws RemoteException {
            return null;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean isEnableSystemColorMode() throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean registerSystemColorExtChangeListener(ISystemColorChangeExtCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean unregisterSystemColorExtChangeListener(ISystemColorChangeExtCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int[] getSystemColorWheelIntArray() throws RemoteException {
            return null;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int[] getSystemShadesByPrimaryColor(int primaryColor) throws RemoteException {
            return null;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public int[] getSystemShadesByPrimaryColors(int[] primaryColors) throws RemoteException {
            return null;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean setColorWheelForSystemMY(int[] colorWheel, int primaryColor, int secondaryColor, int accent_color, int system_palette, int color_index, String theme_style, String color_source, int color_both) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean registerSystemColorWheelChangeListener(ISystemColorWheelChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.themeicon.IThemeIconManager
        public boolean unregisterSystemColorWheelChangeListener(ISystemColorWheelChangeCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IThemeIconManager {
        static final int TRANSACTION_getIconBackColor = 27;
        static final int TRANSACTION_getIconColorMode = 34;
        static final int TRANSACTION_getIconColorPreMode = 35;
        static final int TRANSACTION_getIconForeColor = 28;
        static final int TRANSACTION_getIconIsBackColorBright = 30;
        static final int TRANSACTION_getIconIsMonoStyle = 31;
        static final int TRANSACTION_getIconMainColor = 29;
        static final int TRANSACTION_getMaskType = 1;
        static final int TRANSACTION_getSystemColorMode = 32;
        static final int TRANSACTION_getSystemColorPreMode = 33;
        static final int TRANSACTION_getSystemColorWheelIntArray = 57;
        static final int TRANSACTION_getSystemFillet = 23;
        static final int TRANSACTION_getSystemFilletLevel = 24;
        static final int TRANSACTION_getSystemFontSize = 26;
        static final int TRANSACTION_getSystemMYColorInfo = 53;
        static final int TRANSACTION_getSystemPrimaryColor = 21;
        static final int TRANSACTION_getSystemSecondaryColor = 22;
        static final int TRANSACTION_getSystemShadesByPrimaryColor = 58;
        static final int TRANSACTION_getSystemShadesByPrimaryColors = 59;
        static final int TRANSACTION_getSystemShadow = 25;
        static final int TRANSACTION_getThemeConfigIconRadius = 51;
        static final int TRANSACTION_getThemeConfigIconSize = 49;
        static final int TRANSACTION_getThemeConfigIconStyle = 50;
        static final int TRANSACTION_getThemeCustomFilletList = 9;
        static final int TRANSACTION_getThemeCustomParasBundle = 46;
        static final int TRANSACTION_getThemeCustomPrimaryColorList = 5;
        static final int TRANSACTION_getThemeCustomSecondaryColorList = 7;
        static final int TRANSACTION_getThemePath = 3;
        static final int TRANSACTION_isEnableSystemColorMode = 54;
        static final int TRANSACTION_isInThemeCustomFillet = 8;
        static final int TRANSACTION_isInThemeCustomFontSize = 11;
        static final int TRANSACTION_isInThemeCustomPrimaryColor = 4;
        static final int TRANSACTION_isInThemeCustomSecondaryColor = 6;
        static final int TRANSACTION_isInThemeCustomShadow = 10;
        static final int TRANSACTION_isMaskToastString = 2;
        static final int TRANSACTION_pickColorForIcon = 12;
        static final int TRANSACTION_pickColorForSystem = 13;
        static final int TRANSACTION_registerIconColorChangeListener = 38;
        static final int TRANSACTION_registerSystemColorChangeListener = 36;
        static final int TRANSACTION_registerSystemColorExtChangeListener = 55;
        static final int TRANSACTION_registerSystemColorWheelChangeListener = 61;
        static final int TRANSACTION_registerSystemFilletChangeListener = 40;
        static final int TRANSACTION_registerSystemFontSizeChangeListener = 44;
        static final int TRANSACTION_registerSystemShadowChangeListener = 42;
        static final int TRANSACTION_setColorForIcon = 14;
        static final int TRANSACTION_setColorForSystem = 16;
        static final int TRANSACTION_setColorInfoForSystemMY = 52;
        static final int TRANSACTION_setColorModeForIcon = 15;
        static final int TRANSACTION_setColorModeForSystem = 17;
        static final int TRANSACTION_setColorPreModeForIcon = 48;
        static final int TRANSACTION_setColorPreModeForSystem = 47;
        static final int TRANSACTION_setColorWheelForSystemMY = 60;
        static final int TRANSACTION_setFilletForSystem = 18;
        static final int TRANSACTION_setFontSizeForSystem = 20;
        static final int TRANSACTION_setShadowForSystem = 19;
        static final int TRANSACTION_unregisterIconColorChangeListener = 39;
        static final int TRANSACTION_unregisterSystemColorChangeListener = 37;
        static final int TRANSACTION_unregisterSystemColorExtChangeListener = 56;
        static final int TRANSACTION_unregisterSystemColorWheelChangeListener = 62;
        static final int TRANSACTION_unregisterSystemFilletChangeListener = 41;
        static final int TRANSACTION_unregisterSystemFontSizeChangeListener = 45;
        static final int TRANSACTION_unregisterSystemShadowChangeListener = 43;

        public Stub() {
            attachInterface(this, IThemeIconManager.DESCRIPTOR);
        }

        public static IThemeIconManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IThemeIconManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IThemeIconManager)) {
                return (IThemeIconManager) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "getMaskType";
                case 2:
                    return "isMaskToastString";
                case 3:
                    return "getThemePath";
                case 4:
                    return "isInThemeCustomPrimaryColor";
                case 5:
                    return "getThemeCustomPrimaryColorList";
                case 6:
                    return "isInThemeCustomSecondaryColor";
                case 7:
                    return "getThemeCustomSecondaryColorList";
                case 8:
                    return "isInThemeCustomFillet";
                case 9:
                    return "getThemeCustomFilletList";
                case 10:
                    return "isInThemeCustomShadow";
                case 11:
                    return "isInThemeCustomFontSize";
                case 12:
                    return "pickColorForIcon";
                case 13:
                    return "pickColorForSystem";
                case 14:
                    return "setColorForIcon";
                case 15:
                    return "setColorModeForIcon";
                case 16:
                    return "setColorForSystem";
                case 17:
                    return "setColorModeForSystem";
                case 18:
                    return "setFilletForSystem";
                case 19:
                    return "setShadowForSystem";
                case 20:
                    return "setFontSizeForSystem";
                case 21:
                    return "getSystemPrimaryColor";
                case 22:
                    return "getSystemSecondaryColor";
                case 23:
                    return "getSystemFillet";
                case 24:
                    return "getSystemFilletLevel";
                case 25:
                    return "getSystemShadow";
                case 26:
                    return "getSystemFontSize";
                case 27:
                    return "getIconBackColor";
                case 28:
                    return "getIconForeColor";
                case 29:
                    return "getIconMainColor";
                case 30:
                    return "getIconIsBackColorBright";
                case 31:
                    return "getIconIsMonoStyle";
                case 32:
                    return "getSystemColorMode";
                case 33:
                    return "getSystemColorPreMode";
                case 34:
                    return "getIconColorMode";
                case 35:
                    return "getIconColorPreMode";
                case 36:
                    return "registerSystemColorChangeListener";
                case 37:
                    return "unregisterSystemColorChangeListener";
                case 38:
                    return "registerIconColorChangeListener";
                case 39:
                    return "unregisterIconColorChangeListener";
                case 40:
                    return "registerSystemFilletChangeListener";
                case 41:
                    return "unregisterSystemFilletChangeListener";
                case 42:
                    return "registerSystemShadowChangeListener";
                case 43:
                    return "unregisterSystemShadowChangeListener";
                case 44:
                    return "registerSystemFontSizeChangeListener";
                case 45:
                    return "unregisterSystemFontSizeChangeListener";
                case 46:
                    return "getThemeCustomParasBundle";
                case 47:
                    return "setColorPreModeForSystem";
                case 48:
                    return "setColorPreModeForIcon";
                case 49:
                    return "getThemeConfigIconSize";
                case 50:
                    return "getThemeConfigIconStyle";
                case 51:
                    return "getThemeConfigIconRadius";
                case 52:
                    return "setColorInfoForSystemMY";
                case 53:
                    return "getSystemMYColorInfo";
                case 54:
                    return "isEnableSystemColorMode";
                case 55:
                    return "registerSystemColorExtChangeListener";
                case 56:
                    return "unregisterSystemColorExtChangeListener";
                case 57:
                    return "getSystemColorWheelIntArray";
                case 58:
                    return "getSystemShadesByPrimaryColor";
                case 59:
                    return "getSystemShadesByPrimaryColors";
                case 60:
                    return "setColorWheelForSystemMY";
                case 61:
                    return "registerSystemColorWheelChangeListener";
                case 62:
                    return "unregisterSystemColorWheelChangeListener";
                default:
                    return null;
            }
        }

        @Override // android.os.Binder
        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IThemeIconManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IThemeIconManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    int _result = getMaskType(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result2 = isMaskToastString(_arg02);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result3 = getThemePath(_arg03, _arg1);
                    reply.writeNoException();
                    reply.writeString(_result3);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result4 = isInThemeCustomPrimaryColor(_arg04);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 5:
                    List<String> _result5 = getThemeCustomPrimaryColorList();
                    reply.writeNoException();
                    reply.writeStringList(_result5);
                    return true;
                case 6:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result6 = isInThemeCustomSecondaryColor(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 7:
                    List<String> _result7 = getThemeCustomSecondaryColorList();
                    reply.writeNoException();
                    reply.writeStringList(_result7);
                    return true;
                case 8:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result8 = isInThemeCustomFillet(_arg06);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 9:
                    List<String> _result9 = getThemeCustomFilletList();
                    reply.writeNoException();
                    reply.writeStringList(_result9);
                    return true;
                case 10:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result10 = isInThemeCustomShadow(_arg07);
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 11:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result11 = isInThemeCustomFontSize(_arg08);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 12:
                    Bitmap _arg09 = (Bitmap) data.readTypedObject(Bitmap.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result12 = pickColorForIcon(_arg09);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 13:
                    Bitmap _arg010 = (Bitmap) data.readTypedObject(Bitmap.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result13 = pickColorForSystem(_arg010);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 14:
                    int _arg011 = data.readInt();
                    int _arg12 = data.readInt();
                    int _arg2 = data.readInt();
                    boolean _arg3 = data.readBoolean();
                    boolean _arg4 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result14 = setColorForIcon(_arg011, _arg12, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 15:
                    int _arg012 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result15 = setColorModeForIcon(_arg012);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 16:
                    int _arg013 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result16 = setColorForSystem(_arg013, _arg13);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 17:
                    int _arg014 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result17 = setColorModeForSystem(_arg014);
                    reply.writeNoException();
                    reply.writeBoolean(_result17);
                    return true;
                case 18:
                    int _arg015 = data.readInt();
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result18 = setFilletForSystem(_arg015, _arg14);
                    reply.writeNoException();
                    reply.writeBoolean(_result18);
                    return true;
                case 19:
                    int _arg016 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result19 = setShadowForSystem(_arg016);
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case 20:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result20 = setFontSizeForSystem(_arg017);
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 21:
                    int _result21 = getSystemPrimaryColor();
                    reply.writeNoException();
                    reply.writeInt(_result21);
                    return true;
                case 22:
                    int _result22 = getSystemSecondaryColor();
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 23:
                    int _result23 = getSystemFillet();
                    reply.writeNoException();
                    reply.writeInt(_result23);
                    return true;
                case 24:
                    int _result24 = getSystemFilletLevel();
                    reply.writeNoException();
                    reply.writeInt(_result24);
                    return true;
                case 25:
                    int _result25 = getSystemShadow();
                    reply.writeNoException();
                    reply.writeInt(_result25);
                    return true;
                case 26:
                    int _result26 = getSystemFontSize();
                    reply.writeNoException();
                    reply.writeInt(_result26);
                    return true;
                case 27:
                    int _result27 = getIconBackColor();
                    reply.writeNoException();
                    reply.writeInt(_result27);
                    return true;
                case 28:
                    int _result28 = getIconForeColor();
                    reply.writeNoException();
                    reply.writeInt(_result28);
                    return true;
                case 29:
                    int _result29 = getIconMainColor();
                    reply.writeNoException();
                    reply.writeInt(_result29);
                    return true;
                case 30:
                    boolean _result30 = getIconIsBackColorBright();
                    reply.writeNoException();
                    reply.writeBoolean(_result30);
                    return true;
                case 31:
                    boolean _result31 = getIconIsMonoStyle();
                    reply.writeNoException();
                    reply.writeBoolean(_result31);
                    return true;
                case 32:
                    int _result32 = getSystemColorMode();
                    reply.writeNoException();
                    reply.writeInt(_result32);
                    return true;
                case 33:
                    int _result33 = getSystemColorPreMode();
                    reply.writeNoException();
                    reply.writeInt(_result33);
                    return true;
                case 34:
                    int _result34 = getIconColorMode();
                    reply.writeNoException();
                    reply.writeInt(_result34);
                    return true;
                case 35:
                    int _result35 = getIconColorPreMode();
                    reply.writeNoException();
                    reply.writeInt(_result35);
                    return true;
                case 36:
                    ISystemColorChangeCallback _arg018 = ISystemColorChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result36 = registerSystemColorChangeListener(_arg018);
                    reply.writeNoException();
                    reply.writeBoolean(_result36);
                    return true;
                case 37:
                    ISystemColorChangeCallback _arg019 = ISystemColorChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result37 = unregisterSystemColorChangeListener(_arg019);
                    reply.writeNoException();
                    reply.writeBoolean(_result37);
                    return true;
                case 38:
                    IIconColorChangeCallback _arg020 = IIconColorChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result38 = registerIconColorChangeListener(_arg020);
                    reply.writeNoException();
                    reply.writeBoolean(_result38);
                    return true;
                case 39:
                    IIconColorChangeCallback _arg021 = IIconColorChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result39 = unregisterIconColorChangeListener(_arg021);
                    reply.writeNoException();
                    reply.writeBoolean(_result39);
                    return true;
                case 40:
                    ISystemFilletChangeCallback _arg022 = ISystemFilletChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result40 = registerSystemFilletChangeListener(_arg022);
                    reply.writeNoException();
                    reply.writeBoolean(_result40);
                    return true;
                case 41:
                    ISystemFilletChangeCallback _arg023 = ISystemFilletChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result41 = unregisterSystemFilletChangeListener(_arg023);
                    reply.writeNoException();
                    reply.writeBoolean(_result41);
                    return true;
                case 42:
                    ISystemShadowChangeCallback _arg024 = ISystemShadowChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result42 = registerSystemShadowChangeListener(_arg024);
                    reply.writeNoException();
                    reply.writeBoolean(_result42);
                    return true;
                case 43:
                    ISystemShadowChangeCallback _arg025 = ISystemShadowChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result43 = unregisterSystemShadowChangeListener(_arg025);
                    reply.writeNoException();
                    reply.writeBoolean(_result43);
                    return true;
                case 44:
                    ISystemFontSizeChangeCallback _arg026 = ISystemFontSizeChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result44 = registerSystemFontSizeChangeListener(_arg026);
                    reply.writeNoException();
                    reply.writeBoolean(_result44);
                    return true;
                case 45:
                    ISystemFontSizeChangeCallback _arg027 = ISystemFontSizeChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result45 = unregisterSystemFontSizeChangeListener(_arg027);
                    reply.writeNoException();
                    reply.writeBoolean(_result45);
                    return true;
                case 46:
                    String _arg028 = data.readString();
                    data.enforceNoDataAvail();
                    Bundle _result46 = getThemeCustomParasBundle(_arg028);
                    reply.writeNoException();
                    reply.writeTypedObject(_result46, 1);
                    return true;
                case 47:
                    int _arg029 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result47 = setColorPreModeForSystem(_arg029);
                    reply.writeNoException();
                    reply.writeBoolean(_result47);
                    return true;
                case 48:
                    int _arg030 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result48 = setColorPreModeForIcon(_arg030);
                    reply.writeNoException();
                    reply.writeBoolean(_result48);
                    return true;
                case 49:
                    int _result49 = getThemeConfigIconSize();
                    reply.writeNoException();
                    reply.writeInt(_result49);
                    return true;
                case 50:
                    int _result50 = getThemeConfigIconStyle();
                    reply.writeNoException();
                    reply.writeInt(_result50);
                    return true;
                case 51:
                    int _result51 = getThemeConfigIconRadius();
                    reply.writeNoException();
                    reply.writeInt(_result51);
                    return true;
                case 52:
                    int _arg031 = data.readInt();
                    int _arg15 = data.readInt();
                    int _arg22 = data.readInt();
                    int _arg32 = data.readInt();
                    int _arg42 = data.readInt();
                    String _arg5 = data.readString();
                    String _arg6 = data.readString();
                    int _arg7 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result52 = setColorInfoForSystemMY(_arg031, _arg15, _arg22, _arg32, _arg42, _arg5, _arg6, _arg7);
                    reply.writeNoException();
                    reply.writeBoolean(_result52);
                    return true;
                case 53:
                    String _result53 = getSystemMYColorInfo();
                    reply.writeNoException();
                    reply.writeString(_result53);
                    return true;
                case 54:
                    boolean _result54 = isEnableSystemColorMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result54);
                    return true;
                case 55:
                    ISystemColorChangeExtCallback _arg032 = ISystemColorChangeExtCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result55 = registerSystemColorExtChangeListener(_arg032);
                    reply.writeNoException();
                    reply.writeBoolean(_result55);
                    return true;
                case 56:
                    ISystemColorChangeExtCallback _arg033 = ISystemColorChangeExtCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result56 = unregisterSystemColorExtChangeListener(_arg033);
                    reply.writeNoException();
                    reply.writeBoolean(_result56);
                    return true;
                case 57:
                    int[] _result57 = getSystemColorWheelIntArray();
                    reply.writeNoException();
                    reply.writeIntArray(_result57);
                    return true;
                case 58:
                    int _arg034 = data.readInt();
                    data.enforceNoDataAvail();
                    int[] _result58 = getSystemShadesByPrimaryColor(_arg034);
                    reply.writeNoException();
                    reply.writeIntArray(_result58);
                    return true;
                case 59:
                    int[] _arg035 = data.createIntArray();
                    data.enforceNoDataAvail();
                    int[] _result59 = getSystemShadesByPrimaryColors(_arg035);
                    reply.writeNoException();
                    reply.writeIntArray(_result59);
                    return true;
                case 60:
                    int[] _arg036 = data.createIntArray();
                    int _arg16 = data.readInt();
                    int _arg23 = data.readInt();
                    int _arg33 = data.readInt();
                    int _arg43 = data.readInt();
                    int _arg52 = data.readInt();
                    String _arg62 = data.readString();
                    String _arg72 = data.readString();
                    int _arg8 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result60 = setColorWheelForSystemMY(_arg036, _arg16, _arg23, _arg33, _arg43, _arg52, _arg62, _arg72, _arg8);
                    reply.writeNoException();
                    reply.writeBoolean(_result60);
                    return true;
                case 61:
                    ISystemColorWheelChangeCallback _arg037 = ISystemColorWheelChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result61 = registerSystemColorWheelChangeListener(_arg037);
                    reply.writeNoException();
                    reply.writeBoolean(_result61);
                    return true;
                case 62:
                    ISystemColorWheelChangeCallback _arg038 = ISystemColorWheelChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result62 = unregisterSystemColorWheelChangeListener(_arg038);
                    reply.writeNoException();
                    reply.writeBoolean(_result62);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IThemeIconManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IThemeIconManager.DESCRIPTOR;
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getMaskType(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean isMaskToastString(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public String getThemePath(int mode, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeInt(userId);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean isInThemeCustomPrimaryColor(String color) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeString(color);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public List<String> getThemeCustomPrimaryColorList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean isInThemeCustomSecondaryColor(String color) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeString(color);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public List<String> getThemeCustomSecondaryColorList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean isInThemeCustomFillet(String fillet) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeString(fillet);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public List<String> getThemeCustomFilletList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean isInThemeCustomShadow(String shadow) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeString(shadow);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean isInThemeCustomFontSize(String fontSize) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeString(fontSize);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean pickColorForIcon(Bitmap srcBitmap) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeTypedObject(srcBitmap, 0);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean pickColorForSystem(Bitmap srcBitmap) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeTypedObject(srcBitmap, 0);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean setColorForIcon(int backColor, int foreColor, int mainColor, boolean isBackColorBright, boolean isMonoStyle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(backColor);
                    _data.writeInt(foreColor);
                    _data.writeInt(mainColor);
                    _data.writeBoolean(isBackColorBright);
                    _data.writeBoolean(isMonoStyle);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean setColorModeForIcon(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean setColorForSystem(int primaryColor, int secondaryColor) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(primaryColor);
                    _data.writeInt(secondaryColor);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean setColorModeForSystem(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean setFilletForSystem(int level, int fillet) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(level);
                    _data.writeInt(fillet);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean setShadowForSystem(int shadow) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(shadow);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean setFontSizeForSystem(int fontSize) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(fontSize);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getSystemPrimaryColor() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getSystemSecondaryColor() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getSystemFillet() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getSystemFilletLevel() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getSystemShadow() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getSystemFontSize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getIconBackColor() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getIconForeColor() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getIconMainColor() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean getIconIsBackColorBright() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean getIconIsMonoStyle() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getSystemColorMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getSystemColorPreMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getIconColorMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getIconColorPreMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean registerSystemColorChangeListener(ISystemColorChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean unregisterSystemColorChangeListener(ISystemColorChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean registerIconColorChangeListener(IIconColorChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean unregisterIconColorChangeListener(IIconColorChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean registerSystemFilletChangeListener(ISystemFilletChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean unregisterSystemFilletChangeListener(ISystemFilletChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean registerSystemShadowChangeListener(ISystemShadowChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean unregisterSystemShadowChangeListener(ISystemShadowChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean registerSystemFontSizeChangeListener(ISystemFontSizeChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean unregisterSystemFontSizeChangeListener(ISystemFontSizeChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public Bundle getThemeCustomParasBundle(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean setColorPreModeForSystem(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean setColorPreModeForIcon(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getThemeConfigIconSize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getThemeConfigIconStyle() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int getThemeConfigIconRadius() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean setColorInfoForSystemMY(int primaryColor, int secondaryColor, int accent_color, int system_palette, int color_index, String theme_style, String color_source, int color_both) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(primaryColor);
                    _data.writeInt(secondaryColor);
                    _data.writeInt(accent_color);
                    _data.writeInt(system_palette);
                    _data.writeInt(color_index);
                    _data.writeString(theme_style);
                    _data.writeString(color_source);
                    _data.writeInt(color_both);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public String getSystemMYColorInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean isEnableSystemColorMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean registerSystemColorExtChangeListener(ISystemColorChangeExtCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean unregisterSystemColorExtChangeListener(ISystemColorChangeExtCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int[] getSystemColorWheelIntArray() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int[] getSystemShadesByPrimaryColor(int primaryColor) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeInt(primaryColor);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public int[] getSystemShadesByPrimaryColors(int[] primaryColors) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeIntArray(primaryColors);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean setColorWheelForSystemMY(int[] colorWheel, int primaryColor, int secondaryColor, int accent_color, int system_palette, int color_index, String theme_style, String color_source, int color_both) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeIntArray(colorWheel);
                    _data.writeInt(primaryColor);
                    _data.writeInt(secondaryColor);
                    _data.writeInt(accent_color);
                    _data.writeInt(system_palette);
                    _data.writeInt(color_index);
                    _data.writeString(theme_style);
                    _data.writeString(color_source);
                    _data.writeInt(color_both);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean registerSystemColorWheelChangeListener(ISystemColorWheelChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.themeicon.IThemeIconManager
            public boolean unregisterSystemColorWheelChangeListener(ISystemColorWheelChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThemeIconManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 61;
        }
    }
}
