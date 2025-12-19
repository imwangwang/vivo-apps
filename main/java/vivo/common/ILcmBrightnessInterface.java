package vivo.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ILcmBrightnessInterface extends IInterface {
    public static final String DESCRIPTOR = "vivo.common.ILcmBrightnessInterface";

    int getBrightnessPolicyPercent(int i, int i2) throws RemoteException;

    int mapSmoothBrightnessToRealBrightness(int i) throws RemoteException;

    int mapToIrisBrightness(int i) throws RemoteException;

    int mapToLcmBrightness(int i) throws RemoteException;

    boolean setBrightnessPolicyLimitPercent(float f) throws RemoteException;

    boolean setBrightnessPolicyLimitPercentV2(float f, String str) throws RemoteException;

    boolean setIrisBrightness(int i, int i2) throws RemoteException;

    boolean setIrisBrightnessV2(int i, int i2) throws RemoteException;

    boolean setIrisStateForUD(boolean z, int i) throws RemoteException;

    void setSmoothBrightnessEnable(boolean z, int i) throws RemoteException;

    public static class Default implements ILcmBrightnessInterface {
        @Override // vivo.common.ILcmBrightnessInterface
        public boolean setIrisStateForUD(boolean bEnable, int brightness) throws RemoteException {
            return false;
        }

        @Override // vivo.common.ILcmBrightnessInterface
        public boolean setIrisBrightness(int brightness, int brightnessMode) throws RemoteException {
            return false;
        }

        @Override // vivo.common.ILcmBrightnessInterface
        public boolean setIrisBrightnessV2(int brightness, int brightnessMode) throws RemoteException {
            return false;
        }

        @Override // vivo.common.ILcmBrightnessInterface
        public int mapToLcmBrightness(int brightness) throws RemoteException {
            return 0;
        }

        @Override // vivo.common.ILcmBrightnessInterface
        public int mapToIrisBrightness(int brightness) throws RemoteException {
            return 0;
        }

        @Override // vivo.common.ILcmBrightnessInterface
        public int mapSmoothBrightnessToRealBrightness(int brightness) throws RemoteException {
            return 0;
        }

        @Override // vivo.common.ILcmBrightnessInterface
        public void setSmoothBrightnessEnable(boolean enable, int brightness) throws RemoteException {
        }

        @Override // vivo.common.ILcmBrightnessInterface
        public boolean setBrightnessPolicyLimitPercent(float limitPercent) throws RemoteException {
            return false;
        }

        @Override // vivo.common.ILcmBrightnessInterface
        public boolean setBrightnessPolicyLimitPercentV2(float limitPercent, String rules) throws RemoteException {
            return false;
        }

        @Override // vivo.common.ILcmBrightnessInterface
        public int getBrightnessPolicyPercent(int brightnessNit, int envLux) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ILcmBrightnessInterface {
        static final int TRANSACTION_getBrightnessPolicyPercent = 10;
        static final int TRANSACTION_mapSmoothBrightnessToRealBrightness = 6;
        static final int TRANSACTION_mapToIrisBrightness = 5;
        static final int TRANSACTION_mapToLcmBrightness = 4;
        static final int TRANSACTION_setBrightnessPolicyLimitPercent = 8;
        static final int TRANSACTION_setBrightnessPolicyLimitPercentV2 = 9;
        static final int TRANSACTION_setIrisBrightness = 2;
        static final int TRANSACTION_setIrisBrightnessV2 = 3;
        static final int TRANSACTION_setIrisStateForUD = 1;
        static final int TRANSACTION_setSmoothBrightnessEnable = 7;

        public Stub() {
            attachInterface(this, ILcmBrightnessInterface.DESCRIPTOR);
        }

        public static ILcmBrightnessInterface asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ILcmBrightnessInterface.DESCRIPTOR);
            if (iin != null && (iin instanceof ILcmBrightnessInterface)) {
                return (ILcmBrightnessInterface) iin;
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
                    return "setIrisStateForUD";
                case 2:
                    return "setIrisBrightness";
                case 3:
                    return "setIrisBrightnessV2";
                case 4:
                    return "mapToLcmBrightness";
                case 5:
                    return "mapToIrisBrightness";
                case 6:
                    return "mapSmoothBrightnessToRealBrightness";
                case 7:
                    return "setSmoothBrightnessEnable";
                case 8:
                    return "setBrightnessPolicyLimitPercent";
                case 9:
                    return "setBrightnessPolicyLimitPercentV2";
                case 10:
                    return "getBrightnessPolicyPercent";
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
                data.enforceInterface(ILcmBrightnessInterface.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ILcmBrightnessInterface.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _arg0 = data.readBoolean();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result = setIrisStateForUD(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result2 = setIrisBrightness(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result3 = setIrisBrightnessV2(_arg03, _arg13);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result4 = mapToLcmBrightness(_arg04);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result5 = mapToIrisBrightness(_arg05);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result6 = mapSmoothBrightnessToRealBrightness(_arg06);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 7:
                    boolean _arg07 = data.readBoolean();
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    setSmoothBrightnessEnable(_arg07, _arg14);
                    reply.writeNoException();
                    return true;
                case 8:
                    float _arg08 = data.readFloat();
                    data.enforceNoDataAvail();
                    boolean _result7 = setBrightnessPolicyLimitPercent(_arg08);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 9:
                    float _arg09 = data.readFloat();
                    String _arg15 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result8 = setBrightnessPolicyLimitPercentV2(_arg09, _arg15);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result9 = getBrightnessPolicyPercent(_arg010, _arg16);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ILcmBrightnessInterface {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ILcmBrightnessInterface.DESCRIPTOR;
            }

            @Override // vivo.common.ILcmBrightnessInterface
            public boolean setIrisStateForUD(boolean bEnable, int brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmBrightnessInterface.DESCRIPTOR);
                    _data.writeBoolean(bEnable);
                    _data.writeInt(brightness);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmBrightnessInterface
            public boolean setIrisBrightness(int brightness, int brightnessMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmBrightnessInterface.DESCRIPTOR);
                    _data.writeInt(brightness);
                    _data.writeInt(brightnessMode);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmBrightnessInterface
            public boolean setIrisBrightnessV2(int brightness, int brightnessMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmBrightnessInterface.DESCRIPTOR);
                    _data.writeInt(brightness);
                    _data.writeInt(brightnessMode);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmBrightnessInterface
            public int mapToLcmBrightness(int brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmBrightnessInterface.DESCRIPTOR);
                    _data.writeInt(brightness);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmBrightnessInterface
            public int mapToIrisBrightness(int brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmBrightnessInterface.DESCRIPTOR);
                    _data.writeInt(brightness);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmBrightnessInterface
            public int mapSmoothBrightnessToRealBrightness(int brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmBrightnessInterface.DESCRIPTOR);
                    _data.writeInt(brightness);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmBrightnessInterface
            public void setSmoothBrightnessEnable(boolean enable, int brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmBrightnessInterface.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    _data.writeInt(brightness);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmBrightnessInterface
            public boolean setBrightnessPolicyLimitPercent(float limitPercent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmBrightnessInterface.DESCRIPTOR);
                    _data.writeFloat(limitPercent);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmBrightnessInterface
            public boolean setBrightnessPolicyLimitPercentV2(float limitPercent, String rules) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmBrightnessInterface.DESCRIPTOR);
                    _data.writeFloat(limitPercent);
                    _data.writeString(rules);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.common.ILcmBrightnessInterface
            public int getBrightnessPolicyPercent(int brightnessNit, int envLux) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILcmBrightnessInterface.DESCRIPTOR);
                    _data.writeInt(brightnessNit);
                    _data.writeInt(envLux);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 9;
        }
    }
}
