package vivo.app.proxcali;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;
import vivo.app.proxcali.IVivoProxCali;

/* loaded from: classes5.dex */
public interface IVivoProxCali extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.proxcali.IVivoProxCali";

    void changeProximityParam(boolean z, int i) throws RemoteException;

    double get255ToNit(int i) throws RemoteException;

    int getAccFilterDuration() throws RemoteException;

    float getFilterCoef(String str) throws RemoteException;

    boolean getIsGravityNeedRotation() throws RemoteException;

    boolean getIsNeedFilter(String str) throws RemoteException;

    double getMaxNit() throws RemoteException;

    float getNitToAlgo(double d) throws RemoteException;

    int getNitToRealLcm(double d) throws RemoteException;

    float lcm2Algo(int i) throws RemoteException;

    int nit2Lcm(double d) throws RemoteException;

    void notifyEMState(boolean z) throws RemoteException;

    void onDirectCall(long j) throws RemoteException;

    void setAccBlackMap(Map<String, String> map) throws RemoteException;

    void setAccFilterDuration(int i) throws RemoteException;

    void setAccWhiteList(List<String> list) throws RemoteException;

    void setCrystalAnimStatus(boolean z) throws RemoteException;

    void setDeviceStateCallback(IDeviceStateCallback iDeviceStateCallback) throws RemoteException;

    void setNormalFilterValue(float f) throws RemoteException;

    void setPhoneVideoCallState(String str, int i, int i2, int i3) throws RemoteException;

    void setVersion(int i) throws RemoteException;

    void startCalibration(int i) throws RemoteException;

    public static class Default implements IVivoProxCali {
        @Override // vivo.app.proxcali.IVivoProxCali
        public void startCalibration(int type) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public void setCrystalAnimStatus(boolean isCrystalAnim) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public void onDirectCall(long timestamp) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public void changeProximityParam(boolean change, int state) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public void setPhoneVideoCallState(String callId, int videoState, int callOldState, int callNewState) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public void notifyEMState(boolean state) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public boolean getIsGravityNeedRotation() throws RemoteException {
            return false;
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public void setDeviceStateCallback(IDeviceStateCallback callback) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public void setVersion(int version) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public void setNormalFilterValue(float filterValue) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public void setAccFilterDuration(int filterDuration) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public void setAccWhiteList(List<String> list) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public void setAccBlackMap(Map<String, String> map) throws RemoteException {
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public int getAccFilterDuration() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public float getFilterCoef(String pkg) throws RemoteException {
            return 0.0f;
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public boolean getIsNeedFilter(String pkg) throws RemoteException {
            return false;
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public double get255ToNit(int br) throws RemoteException {
            return 0.0d;
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public int nit2Lcm(double br) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public float lcm2Algo(int brightInt) throws RemoteException {
            return 0.0f;
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public double getMaxNit() throws RemoteException {
            return 0.0d;
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public float getNitToAlgo(double nit) throws RemoteException {
            return 0.0f;
        }

        @Override // vivo.app.proxcali.IVivoProxCali
        public int getNitToRealLcm(double nit) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoProxCali {
        static final int TRANSACTION_changeProximityParam = 4;
        static final int TRANSACTION_get255ToNit = 17;
        static final int TRANSACTION_getAccFilterDuration = 14;
        static final int TRANSACTION_getFilterCoef = 15;
        static final int TRANSACTION_getIsGravityNeedRotation = 7;
        static final int TRANSACTION_getIsNeedFilter = 16;
        static final int TRANSACTION_getMaxNit = 20;
        static final int TRANSACTION_getNitToAlgo = 21;
        static final int TRANSACTION_getNitToRealLcm = 22;
        static final int TRANSACTION_lcm2Algo = 19;
        static final int TRANSACTION_nit2Lcm = 18;
        static final int TRANSACTION_notifyEMState = 6;
        static final int TRANSACTION_onDirectCall = 3;
        static final int TRANSACTION_setAccBlackMap = 13;
        static final int TRANSACTION_setAccFilterDuration = 11;
        static final int TRANSACTION_setAccWhiteList = 12;
        static final int TRANSACTION_setCrystalAnimStatus = 2;
        static final int TRANSACTION_setDeviceStateCallback = 8;
        static final int TRANSACTION_setNormalFilterValue = 10;
        static final int TRANSACTION_setPhoneVideoCallState = 5;
        static final int TRANSACTION_setVersion = 9;
        static final int TRANSACTION_startCalibration = 1;

        public Stub() {
            attachInterface(this, IVivoProxCali.DESCRIPTOR);
        }

        public static IVivoProxCali asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoProxCali.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoProxCali)) {
                return (IVivoProxCali) iin;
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
                    return "startCalibration";
                case 2:
                    return "setCrystalAnimStatus";
                case 3:
                    return "onDirectCall";
                case 4:
                    return "changeProximityParam";
                case 5:
                    return "setPhoneVideoCallState";
                case 6:
                    return "notifyEMState";
                case 7:
                    return "getIsGravityNeedRotation";
                case 8:
                    return "setDeviceStateCallback";
                case 9:
                    return "setVersion";
                case 10:
                    return "setNormalFilterValue";
                case 11:
                    return "setAccFilterDuration";
                case 12:
                    return "setAccWhiteList";
                case 13:
                    return "setAccBlackMap";
                case 14:
                    return "getAccFilterDuration";
                case 15:
                    return "getFilterCoef";
                case 16:
                    return "getIsNeedFilter";
                case 17:
                    return "get255ToNit";
                case 18:
                    return "nit2Lcm";
                case 19:
                    return "lcm2Algo";
                case 20:
                    return "getMaxNit";
                case 21:
                    return "getNitToAlgo";
                case 22:
                    return "getNitToRealLcm";
                default:
                    return null;
            }
        }

        @Override // android.os.Binder
        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, final Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IVivoProxCali.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoProxCali.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    startCalibration(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    boolean _arg02 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setCrystalAnimStatus(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    long _arg03 = data.readLong();
                    data.enforceNoDataAvail();
                    onDirectCall(_arg03);
                    reply.writeNoException();
                    return true;
                case 4:
                    boolean _arg04 = data.readBoolean();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    changeProximityParam(_arg04, _arg1);
                    reply.writeNoException();
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    int _arg12 = data.readInt();
                    int _arg2 = data.readInt();
                    int _arg3 = data.readInt();
                    data.enforceNoDataAvail();
                    setPhoneVideoCallState(_arg05, _arg12, _arg2, _arg3);
                    reply.writeNoException();
                    return true;
                case 6:
                    boolean _arg06 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyEMState(_arg06);
                    reply.writeNoException();
                    return true;
                case 7:
                    boolean _result = getIsGravityNeedRotation();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 8:
                    IDeviceStateCallback _arg07 = IDeviceStateCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setDeviceStateCallback(_arg07);
                    reply.writeNoException();
                    return true;
                case 9:
                    int _arg08 = data.readInt();
                    data.enforceNoDataAvail();
                    setVersion(_arg08);
                    reply.writeNoException();
                    return true;
                case 10:
                    float _arg09 = data.readFloat();
                    data.enforceNoDataAvail();
                    setNormalFilterValue(_arg09);
                    reply.writeNoException();
                    return true;
                case 11:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    setAccFilterDuration(_arg010);
                    reply.writeNoException();
                    return true;
                case 12:
                    List<String> _arg011 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    setAccWhiteList(_arg011);
                    reply.writeNoException();
                    return true;
                case 13:
                    int N = data.readInt();
                    final Map<String, String> _arg012 = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: vivo.app.proxcali.IVivoProxCali$Stub$$ExternalSyntheticLambda0
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IVivoProxCali.Stub.lambda$onTransact$0(data, _arg012, i);
                        }
                    });
                    data.enforceNoDataAvail();
                    setAccBlackMap(_arg012);
                    reply.writeNoException();
                    return true;
                case 14:
                    int _result2 = getAccFilterDuration();
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 15:
                    String _arg013 = data.readString();
                    data.enforceNoDataAvail();
                    float _result3 = getFilterCoef(_arg013);
                    reply.writeNoException();
                    reply.writeFloat(_result3);
                    return true;
                case 16:
                    String _arg014 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result4 = getIsNeedFilter(_arg014);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 17:
                    int _arg015 = data.readInt();
                    data.enforceNoDataAvail();
                    double _result5 = get255ToNit(_arg015);
                    reply.writeNoException();
                    reply.writeDouble(_result5);
                    return true;
                case 18:
                    double _arg016 = data.readDouble();
                    data.enforceNoDataAvail();
                    int _result6 = nit2Lcm(_arg016);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 19:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    float _result7 = lcm2Algo(_arg017);
                    reply.writeNoException();
                    reply.writeFloat(_result7);
                    return true;
                case 20:
                    double _result8 = getMaxNit();
                    reply.writeNoException();
                    reply.writeDouble(_result8);
                    return true;
                case 21:
                    double _arg018 = data.readDouble();
                    data.enforceNoDataAvail();
                    float _result9 = getNitToAlgo(_arg018);
                    reply.writeNoException();
                    reply.writeFloat(_result9);
                    return true;
                case 22:
                    double _arg019 = data.readDouble();
                    data.enforceNoDataAvail();
                    int _result10 = getNitToRealLcm(_arg019);
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        static /* synthetic */ void lambda$onTransact$0(Parcel data, Map _arg0, int i) {
            String k = data.readString();
            String v = data.readString();
            _arg0.put(k, v);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static class Proxy implements IVivoProxCali {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoProxCali.DESCRIPTOR;
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void startCalibration(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void setCrystalAnimStatus(boolean isCrystalAnim) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeBoolean(isCrystalAnim);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void onDirectCall(long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void changeProximityParam(boolean change, int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeBoolean(change);
                    _data.writeInt(state);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void setPhoneVideoCallState(String callId, int videoState, int callOldState, int callNewState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeString(callId);
                    _data.writeInt(videoState);
                    _data.writeInt(callOldState);
                    _data.writeInt(callNewState);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void notifyEMState(boolean state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeBoolean(state);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public boolean getIsGravityNeedRotation() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void setDeviceStateCallback(IDeviceStateCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void setVersion(int version) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeInt(version);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void setNormalFilterValue(float filterValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeFloat(filterValue);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void setAccFilterDuration(int filterDuration) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeInt(filterDuration);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void setAccWhiteList(List<String> list) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeStringList(list);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public void setAccBlackMap(Map<String, String> map) throws RemoteException {
                final Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    if (map == null) {
                        _data.writeInt(-1);
                    } else {
                        _data.writeInt(map.size());
                        map.forEach(new BiConsumer() { // from class: vivo.app.proxcali.IVivoProxCali$Stub$Proxy$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IVivoProxCali.Stub.Proxy.lambda$setAccBlackMap$0(_data, (String) obj, (String) obj2);
                            }
                        });
                    }
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            static /* synthetic */ void lambda$setAccBlackMap$0(Parcel _data, String k, String v) {
                _data.writeString(k);
                _data.writeString(v);
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public int getAccFilterDuration() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public float getFilterCoef(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public boolean getIsNeedFilter(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public double get255ToNit(int br) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeInt(br);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    double _result = _reply.readDouble();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public int nit2Lcm(double br) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeDouble(br);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public float lcm2Algo(int brightInt) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeInt(brightInt);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public double getMaxNit() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    double _result = _reply.readDouble();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public float getNitToAlgo(double nit) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeDouble(nit);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.proxcali.IVivoProxCali
            public int getNitToRealLcm(double nit) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoProxCali.DESCRIPTOR);
                    _data.writeDouble(nit);
                    this.mRemote.transact(22, _data, _reply, 0);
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
            return 21;
        }
    }

    public interface IDeviceStateCallback extends IInterface {
        public static final String DESCRIPTOR = "vivo.app.proxcali.IVivoProxCali.IDeviceStateCallback";

        void onDeviceStateChanged(int i) throws RemoteException;

        public static class Default implements IDeviceStateCallback {
            @Override // vivo.app.proxcali.IVivoProxCali.IDeviceStateCallback
            public void onDeviceStateChanged(int state) throws RemoteException {
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return null;
            }
        }

        public static abstract class Stub extends Binder implements IDeviceStateCallback {
            static final int TRANSACTION_onDeviceStateChanged = 1;

            public Stub() {
                attachInterface(this, IDeviceStateCallback.DESCRIPTOR);
            }

            public static IDeviceStateCallback asInterface(IBinder obj) {
                if (obj == null) {
                    return null;
                }
                IInterface iin = obj.queryLocalInterface(IDeviceStateCallback.DESCRIPTOR);
                if (iin != null && (iin instanceof IDeviceStateCallback)) {
                    return (IDeviceStateCallback) iin;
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
                        return "onDeviceStateChanged";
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
                    data.enforceInterface(IDeviceStateCallback.DESCRIPTOR);
                }
                if (code == 1598968902) {
                    reply.writeString(IDeviceStateCallback.DESCRIPTOR);
                    return true;
                }
                switch (code) {
                    case 1:
                        int _arg0 = data.readInt();
                        data.enforceNoDataAvail();
                        onDeviceStateChanged(_arg0);
                        return true;
                    default:
                        return super.onTransact(code, data, reply, flags);
                }
            }

            private static class Proxy implements IDeviceStateCallback {
                private IBinder mRemote;

                Proxy(IBinder remote) {
                    this.mRemote = remote;
                }

                @Override // android.os.IInterface
                public IBinder asBinder() {
                    return this.mRemote;
                }

                public String getInterfaceDescriptor() {
                    return IDeviceStateCallback.DESCRIPTOR;
                }

                @Override // vivo.app.proxcali.IVivoProxCali.IDeviceStateCallback
                public void onDeviceStateChanged(int state) throws RemoteException {
                    Parcel _data = Parcel.obtain(asBinder());
                    try {
                        _data.writeInterfaceToken(IDeviceStateCallback.DESCRIPTOR);
                        _data.writeInt(state);
                        this.mRemote.transact(1, _data, null, 1);
                    } finally {
                        _data.recycle();
                    }
                }
            }

            @Override // android.os.Binder
            public int getMaxTransactionId() {
                return 0;
            }
        }
    }
}
