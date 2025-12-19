package vivo.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import vivo.common.IWindowBrightnessCallback;

/* loaded from: classes5.dex */
public interface IVivoColorManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.common.IVivoColorManager";

    void cancelWindowBrightnessAnimation(String str) throws RemoteException;

    void endWindowBrightnessAnimation(String str) throws RemoteException;

    List<String> getColorManagerWhiteList() throws RemoteException;

    int getColorMode() throws RemoteException;

    int getColorTemperature() throws RemoteException;

    float[] getColorTemperatureCoordinate() throws RemoteException;

    int getColorTemperatureType() throws RemoteException;

    int getEyeProtection() throws RemoteException;

    int[] getPersonalBrightnessTestPic(int i) throws RemoteException;

    int getVicoTempMode() throws RemoteException;

    float getWindowBrightness(String str) throws RemoteException;

    boolean isVdsColorManagementSupport() throws RemoteException;

    boolean isVicoSleepTempEffect() throws RemoteException;

    boolean isVicoSleepTempEnabled() throws RemoteException;

    boolean isWideColorGamutSupport() throws RemoteException;

    boolean setColorMode(int i, int i2) throws RemoteException;

    boolean setColorTemperature(int i) throws RemoteException;

    boolean setColorTemperatureCoordinate(float f, float f2) throws RemoteException;

    boolean setColorTemperatureType(int i) throws RemoteException;

    boolean setDisplayColor(int i, int i2) throws RemoteException;

    boolean setEyeProtection(int i) throws RemoteException;

    boolean setEyeProtectionEnabled(boolean z) throws RemoteException;

    boolean setEyeProtectionPreview(int i, boolean z) throws RemoteException;

    boolean setPanelStateFromSDA(int i) throws RemoteException;

    boolean setVicoSleepTempEnabled(boolean z) throws RemoteException;

    boolean setVicoTempMode(int i) throws RemoteException;

    void setWindowBrightness(String str, float f, int i, int i2, IWindowBrightnessCallback iWindowBrightnessCallback) throws RemoteException;

    public static class Default implements IVivoColorManager {
        @Override // vivo.common.IVivoColorManager
        public boolean setEyeProtection(int temperature) throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public int getEyeProtection() throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean setColorTemperature(int temperature) throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public int getColorTemperature() throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean setEyeProtectionPreview(int temperature, boolean previewing) throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean setEyeProtectionEnabled(boolean enable) throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean setColorMode(int colorMode, int from) throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public int getColorMode() throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean setDisplayColor(int color, int compositionColorMode) throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public float getWindowBrightness(String name) throws RemoteException {
            return 0.0f;
        }

        @Override // vivo.common.IVivoColorManager
        public void setWindowBrightness(String name, float brightness, int duration, int animationId, IWindowBrightnessCallback callback) throws RemoteException {
        }

        @Override // vivo.common.IVivoColorManager
        public void cancelWindowBrightnessAnimation(String name) throws RemoteException {
        }

        @Override // vivo.common.IVivoColorManager
        public void endWindowBrightnessAnimation(String name) throws RemoteException {
        }

        @Override // vivo.common.IVivoColorManager
        public boolean setVicoSleepTempEnabled(boolean enable) throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean setVicoTempMode(int vicomode) throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean isVicoSleepTempEnabled() throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean isVicoSleepTempEffect() throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public int getVicoTempMode() throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean setColorTemperatureCoordinate(float x, float y) throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public float[] getColorTemperatureCoordinate() throws RemoteException {
            return null;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean setColorTemperatureType(int type) throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public int getColorTemperatureType() throws RemoteException {
            return 0;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean isWideColorGamutSupport() throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean setPanelStateFromSDA(int state) throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public boolean isVdsColorManagementSupport() throws RemoteException {
            return false;
        }

        @Override // vivo.common.IVivoColorManager
        public List<String> getColorManagerWhiteList() throws RemoteException {
            return null;
        }

        @Override // vivo.common.IVivoColorManager
        public int[] getPersonalBrightnessTestPic(int testResult) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoColorManager {
        static final int TRANSACTION_cancelWindowBrightnessAnimation = 12;
        static final int TRANSACTION_endWindowBrightnessAnimation = 13;
        static final int TRANSACTION_getColorManagerWhiteList = 26;
        static final int TRANSACTION_getColorMode = 8;
        static final int TRANSACTION_getColorTemperature = 4;
        static final int TRANSACTION_getColorTemperatureCoordinate = 20;
        static final int TRANSACTION_getColorTemperatureType = 22;
        static final int TRANSACTION_getEyeProtection = 2;
        static final int TRANSACTION_getPersonalBrightnessTestPic = 27;
        static final int TRANSACTION_getVicoTempMode = 18;
        static final int TRANSACTION_getWindowBrightness = 10;
        static final int TRANSACTION_isVdsColorManagementSupport = 25;
        static final int TRANSACTION_isVicoSleepTempEffect = 17;
        static final int TRANSACTION_isVicoSleepTempEnabled = 16;
        static final int TRANSACTION_isWideColorGamutSupport = 23;
        static final int TRANSACTION_setColorMode = 7;
        static final int TRANSACTION_setColorTemperature = 3;
        static final int TRANSACTION_setColorTemperatureCoordinate = 19;
        static final int TRANSACTION_setColorTemperatureType = 21;
        static final int TRANSACTION_setDisplayColor = 9;
        static final int TRANSACTION_setEyeProtection = 1;
        static final int TRANSACTION_setEyeProtectionEnabled = 6;
        static final int TRANSACTION_setEyeProtectionPreview = 5;
        static final int TRANSACTION_setPanelStateFromSDA = 24;
        static final int TRANSACTION_setVicoSleepTempEnabled = 14;
        static final int TRANSACTION_setVicoTempMode = 15;
        static final int TRANSACTION_setWindowBrightness = 11;

        public Stub() {
            attachInterface(this, IVivoColorManager.DESCRIPTOR);
        }

        public static IVivoColorManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoColorManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoColorManager)) {
                return (IVivoColorManager) iin;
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
                    return "setEyeProtection";
                case 2:
                    return "getEyeProtection";
                case 3:
                    return "setColorTemperature";
                case 4:
                    return "getColorTemperature";
                case 5:
                    return "setEyeProtectionPreview";
                case 6:
                    return "setEyeProtectionEnabled";
                case 7:
                    return "setColorMode";
                case 8:
                    return "getColorMode";
                case 9:
                    return "setDisplayColor";
                case 10:
                    return "getWindowBrightness";
                case 11:
                    return "setWindowBrightness";
                case 12:
                    return "cancelWindowBrightnessAnimation";
                case 13:
                    return "endWindowBrightnessAnimation";
                case 14:
                    return "setVicoSleepTempEnabled";
                case 15:
                    return "setVicoTempMode";
                case 16:
                    return "isVicoSleepTempEnabled";
                case 17:
                    return "isVicoSleepTempEffect";
                case 18:
                    return "getVicoTempMode";
                case 19:
                    return "setColorTemperatureCoordinate";
                case 20:
                    return "getColorTemperatureCoordinate";
                case 21:
                    return "setColorTemperatureType";
                case 22:
                    return "getColorTemperatureType";
                case 23:
                    return "isWideColorGamutSupport";
                case 24:
                    return "setPanelStateFromSDA";
                case 25:
                    return "isVdsColorManagementSupport";
                case 26:
                    return "getColorManagerWhiteList";
                case 27:
                    return "getPersonalBrightnessTestPic";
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
                data.enforceInterface(IVivoColorManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoColorManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result = setEyeProtection(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    int _result2 = getEyeProtection();
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result3 = setColorTemperature(_arg02);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    int _result4 = getColorTemperature();
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    int _arg03 = data.readInt();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result5 = setEyeProtectionPreview(_arg03, _arg1);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 6:
                    boolean _arg04 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result6 = setEyeProtectionEnabled(_arg04);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 7:
                    int _arg05 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result7 = setColorMode(_arg05, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 8:
                    int _result8 = getColorMode();
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 9:
                    int _arg06 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result9 = setDisplayColor(_arg06, _arg13);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 10:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    float _result10 = getWindowBrightness(_arg07);
                    reply.writeNoException();
                    reply.writeFloat(_result10);
                    return true;
                case 11:
                    String _arg08 = data.readString();
                    float _arg14 = data.readFloat();
                    int _arg2 = data.readInt();
                    int _arg3 = data.readInt();
                    IWindowBrightnessCallback _arg4 = IWindowBrightnessCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setWindowBrightness(_arg08, _arg14, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    return true;
                case 12:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    cancelWindowBrightnessAnimation(_arg09);
                    reply.writeNoException();
                    return true;
                case 13:
                    String _arg010 = data.readString();
                    data.enforceNoDataAvail();
                    endWindowBrightnessAnimation(_arg010);
                    reply.writeNoException();
                    return true;
                case 14:
                    boolean _arg011 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result11 = setVicoSleepTempEnabled(_arg011);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 15:
                    int _arg012 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result12 = setVicoTempMode(_arg012);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 16:
                    boolean _result13 = isVicoSleepTempEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 17:
                    boolean _result14 = isVicoSleepTempEffect();
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 18:
                    int _result15 = getVicoTempMode();
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 19:
                    float _arg013 = data.readFloat();
                    float _arg15 = data.readFloat();
                    data.enforceNoDataAvail();
                    boolean _result16 = setColorTemperatureCoordinate(_arg013, _arg15);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 20:
                    float[] _result17 = getColorTemperatureCoordinate();
                    reply.writeNoException();
                    reply.writeFloatArray(_result17);
                    return true;
                case 21:
                    int _arg014 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result18 = setColorTemperatureType(_arg014);
                    reply.writeNoException();
                    reply.writeBoolean(_result18);
                    return true;
                case 22:
                    int _result19 = getColorTemperatureType();
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 23:
                    boolean _result20 = isWideColorGamutSupport();
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 24:
                    int _arg015 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result21 = setPanelStateFromSDA(_arg015);
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 25:
                    boolean _result22 = isVdsColorManagementSupport();
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case 26:
                    List<String> _result23 = getColorManagerWhiteList();
                    reply.writeNoException();
                    reply.writeStringList(_result23);
                    return true;
                case 27:
                    int _arg016 = data.readInt();
                    data.enforceNoDataAvail();
                    int[] _result24 = getPersonalBrightnessTestPic(_arg016);
                    reply.writeNoException();
                    reply.writeIntArray(_result24);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoColorManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoColorManager.DESCRIPTOR;
            }

            @Override // vivo.common.IVivoColorManager
            public boolean setEyeProtection(int temperature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeInt(temperature);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public int getEyeProtection() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean setColorTemperature(int temperature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeInt(temperature);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public int getColorTemperature() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean setEyeProtectionPreview(int temperature, boolean previewing) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeInt(temperature);
                    _data.writeBoolean(previewing);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean setEyeProtectionEnabled(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean setColorMode(int colorMode, int from) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeInt(colorMode);
                    _data.writeInt(from);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public int getColorMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean setDisplayColor(int color, int compositionColorMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeInt(color);
                    _data.writeInt(compositionColorMode);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public float getWindowBrightness(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public void setWindowBrightness(String name, float brightness, int duration, int animationId, IWindowBrightnessCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeFloat(brightness);
                    _data.writeInt(duration);
                    _data.writeInt(animationId);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public void cancelWindowBrightnessAnimation(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public void endWindowBrightnessAnimation(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean setVicoSleepTempEnabled(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean setVicoTempMode(int vicomode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeInt(vicomode);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean isVicoSleepTempEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean isVicoSleepTempEffect() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public int getVicoTempMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean setColorTemperatureCoordinate(float x, float y) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeFloat(x);
                    _data.writeFloat(y);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public float[] getColorTemperatureCoordinate() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    float[] _result = _reply.createFloatArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean setColorTemperatureType(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public int getColorTemperatureType() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean isWideColorGamutSupport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean setPanelStateFromSDA(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public boolean isVdsColorManagementSupport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public List<String> getColorManagerWhiteList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.IVivoColorManager
            public int[] getPersonalBrightnessTestPic(int testResult) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoColorManager.DESCRIPTOR);
                    _data.writeInt(testResult);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 26;
        }
    }
}
