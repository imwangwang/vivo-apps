package vivo.app.vivolight;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import vivo.app.vivolight.ILightChangeCallback;

/* loaded from: classes5.dex */
public interface IVivoLightManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivolight.IVivoLightManager";

    String getAnimationInfo(int i) throws RemoteException;

    int getBreathingLightOpenMode() throws RemoteException;

    long[] getContactGroups() throws RemoteException;

    int getCurrentMediaLightStyle() throws RemoteException;

    String getDefaultLightConfigForAnimation(int i, int i2, int i3) throws RemoteException;

    int[] getEffectiveEndTime() throws RemoteException;

    int[] getEffectiveStartTime() throws RemoteException;

    int getLightCase() throws RemoteException;

    int getLightType() throws RemoteException;

    List<String> getMediaAllSupportAppList() throws RemoteException;

    List<String> getMediaAppList() throws RemoteException;

    int getMediaAppListFlag() throws RemoteException;

    List<String> getNotificationAppList() throws RemoteException;

    int getNotificationAppListFlag() throws RemoteException;

    int getSceneEffectSubType(int i, int i2) throws RemoteException;

    int getSceneEffectType(int i) throws RemoteException;

    int getSceneSelectColor(int i, int i2, int i3) throws RemoteException;

    int[] getSceneSupportColors(int i, int i2, int i3) throws RemoteException;

    String getSpecialAnimationInfo(int i, int i2, int i3, int i4) throws RemoteException;

    boolean hasLight() throws RemoteException;

    void registerLightChangeCallback(ILightChangeCallback iLightChangeCallback) throws RemoteException;

    void setBreathingLightOpenMode(int i) throws RemoteException;

    void setContactGroups(long[] jArr) throws RemoteException;

    void setEffectSubType(int i, int i2, int i3) throws RemoteException;

    void setEffectType(int i, int i2) throws RemoteException;

    void setEffectiveEndTime(int i, int i2) throws RemoteException;

    void setEffectiveStartTime(int i, int i2) throws RemoteException;

    void setMediaAppList(int i, List<String> list) throws RemoteException;

    void setMediaLightStyle(int i) throws RemoteException;

    void setNotificationAppList(int i, List<String> list) throws RemoteException;

    void setSceneCollectColor(int i, int i2, int i3, int i4) throws RemoteException;

    int startLight(IBinder iBinder, VivoLightRecord vivoLightRecord) throws RemoteException;

    int startLightJson(IBinder iBinder, String str, String str2) throws RemoteException;

    void stopLightAll() throws RemoteException;

    void stopLightById(int i) throws RemoteException;

    void stopLightByLightType(int i, String str) throws RemoteException;

    void unregisterLightChangeCallback(ILightChangeCallback iLightChangeCallback) throws RemoteException;

    boolean updateBrightnessById(int i, int i2) throws RemoteException;

    public static class Default implements IVivoLightManager {
        @Override // vivo.app.vivolight.IVivoLightManager
        public boolean hasLight() throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int getLightCase() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int getLightType() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int startLight(IBinder token, VivoLightRecord record) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int startLightJson(IBinder token, String pkg, String jsonStr) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void stopLightById(int lightId) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void stopLightByLightType(int lightType, String pkg) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void stopLightAll() throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public boolean updateBrightnessById(int lightId, int brightness) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int getBreathingLightOpenMode() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void setBreathingLightOpenMode(int mode) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void setEffectiveStartTime(int hour, int min) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int[] getEffectiveStartTime() throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void setEffectiveEndTime(int hour, int min) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int[] getEffectiveEndTime() throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void setContactGroups(long[] groups) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public long[] getContactGroups() throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void setNotificationAppList(int flag, List<String> appList) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int getNotificationAppListFlag() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public List<String> getNotificationAppList() throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void setMediaAppList(int flag, List<String> appList) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int getMediaAppListFlag() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public List<String> getMediaAppList() throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void setMediaLightStyle(int level) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int getCurrentMediaLightStyle() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public List<String> getMediaAllSupportAppList() throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int[] getSceneSupportColors(int lightType, int type, int subType) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int getSceneEffectType(int lightType) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int getSceneEffectSubType(int lightType, int type) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public int getSceneSelectColor(int lightType, int type, int subType) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void setEffectType(int lightType, int type) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void setEffectSubType(int lightType, int type, int subtype) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void setSceneCollectColor(int lightType, int type, int subType, int colorIndex) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public String getAnimationInfo(int type) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public String getDefaultLightConfigForAnimation(int lightType, int type, int subType) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public String getSpecialAnimationInfo(int sceneId, int type, int subtype, int colorIndex) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void registerLightChangeCallback(ILightChangeCallback callback) throws RemoteException {
        }

        @Override // vivo.app.vivolight.IVivoLightManager
        public void unregisterLightChangeCallback(ILightChangeCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoLightManager {
        static final int TRANSACTION_getAnimationInfo = 34;
        static final int TRANSACTION_getBreathingLightOpenMode = 10;
        static final int TRANSACTION_getContactGroups = 17;
        static final int TRANSACTION_getCurrentMediaLightStyle = 25;
        static final int TRANSACTION_getDefaultLightConfigForAnimation = 35;
        static final int TRANSACTION_getEffectiveEndTime = 15;
        static final int TRANSACTION_getEffectiveStartTime = 13;
        static final int TRANSACTION_getLightCase = 2;
        static final int TRANSACTION_getLightType = 3;
        static final int TRANSACTION_getMediaAllSupportAppList = 26;
        static final int TRANSACTION_getMediaAppList = 23;
        static final int TRANSACTION_getMediaAppListFlag = 22;
        static final int TRANSACTION_getNotificationAppList = 20;
        static final int TRANSACTION_getNotificationAppListFlag = 19;
        static final int TRANSACTION_getSceneEffectSubType = 29;
        static final int TRANSACTION_getSceneEffectType = 28;
        static final int TRANSACTION_getSceneSelectColor = 30;
        static final int TRANSACTION_getSceneSupportColors = 27;
        static final int TRANSACTION_getSpecialAnimationInfo = 36;
        static final int TRANSACTION_hasLight = 1;
        static final int TRANSACTION_registerLightChangeCallback = 37;
        static final int TRANSACTION_setBreathingLightOpenMode = 11;
        static final int TRANSACTION_setContactGroups = 16;
        static final int TRANSACTION_setEffectSubType = 32;
        static final int TRANSACTION_setEffectType = 31;
        static final int TRANSACTION_setEffectiveEndTime = 14;
        static final int TRANSACTION_setEffectiveStartTime = 12;
        static final int TRANSACTION_setMediaAppList = 21;
        static final int TRANSACTION_setMediaLightStyle = 24;
        static final int TRANSACTION_setNotificationAppList = 18;
        static final int TRANSACTION_setSceneCollectColor = 33;
        static final int TRANSACTION_startLight = 4;
        static final int TRANSACTION_startLightJson = 5;
        static final int TRANSACTION_stopLightAll = 8;
        static final int TRANSACTION_stopLightById = 6;
        static final int TRANSACTION_stopLightByLightType = 7;
        static final int TRANSACTION_unregisterLightChangeCallback = 38;
        static final int TRANSACTION_updateBrightnessById = 9;

        public Stub() {
            attachInterface(this, IVivoLightManager.DESCRIPTOR);
        }

        public static IVivoLightManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoLightManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoLightManager)) {
                return (IVivoLightManager) iin;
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
                    return "hasLight";
                case 2:
                    return "getLightCase";
                case 3:
                    return "getLightType";
                case 4:
                    return "startLight";
                case 5:
                    return "startLightJson";
                case 6:
                    return "stopLightById";
                case 7:
                    return "stopLightByLightType";
                case 8:
                    return "stopLightAll";
                case 9:
                    return "updateBrightnessById";
                case 10:
                    return "getBreathingLightOpenMode";
                case 11:
                    return "setBreathingLightOpenMode";
                case 12:
                    return "setEffectiveStartTime";
                case 13:
                    return "getEffectiveStartTime";
                case 14:
                    return "setEffectiveEndTime";
                case 15:
                    return "getEffectiveEndTime";
                case 16:
                    return "setContactGroups";
                case 17:
                    return "getContactGroups";
                case 18:
                    return "setNotificationAppList";
                case 19:
                    return "getNotificationAppListFlag";
                case 20:
                    return "getNotificationAppList";
                case 21:
                    return "setMediaAppList";
                case 22:
                    return "getMediaAppListFlag";
                case 23:
                    return "getMediaAppList";
                case 24:
                    return "setMediaLightStyle";
                case 25:
                    return "getCurrentMediaLightStyle";
                case 26:
                    return "getMediaAllSupportAppList";
                case 27:
                    return "getSceneSupportColors";
                case 28:
                    return "getSceneEffectType";
                case 29:
                    return "getSceneEffectSubType";
                case 30:
                    return "getSceneSelectColor";
                case 31:
                    return "setEffectType";
                case 32:
                    return "setEffectSubType";
                case 33:
                    return "setSceneCollectColor";
                case 34:
                    return "getAnimationInfo";
                case 35:
                    return "getDefaultLightConfigForAnimation";
                case 36:
                    return "getSpecialAnimationInfo";
                case 37:
                    return "registerLightChangeCallback";
                case 38:
                    return "unregisterLightChangeCallback";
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
                data.enforceInterface(IVivoLightManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoLightManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _result = hasLight();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    int _result2 = getLightCase();
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    int _result3 = getLightType();
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 4:
                    IBinder _arg0 = data.readStrongBinder();
                    VivoLightRecord _arg1 = (VivoLightRecord) data.readTypedObject(VivoLightRecord.CREATOR);
                    data.enforceNoDataAvail();
                    int _result4 = startLight(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    IBinder _arg02 = data.readStrongBinder();
                    String _arg12 = data.readString();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    int _result5 = startLightJson(_arg02, _arg12, _arg2);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 6:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    stopLightById(_arg03);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg04 = data.readInt();
                    String _arg13 = data.readString();
                    data.enforceNoDataAvail();
                    stopLightByLightType(_arg04, _arg13);
                    reply.writeNoException();
                    return true;
                case 8:
                    stopLightAll();
                    reply.writeNoException();
                    return true;
                case 9:
                    int _arg05 = data.readInt();
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result6 = updateBrightnessById(_arg05, _arg14);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 10:
                    int _result7 = getBreathingLightOpenMode();
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 11:
                    int _arg06 = data.readInt();
                    data.enforceNoDataAvail();
                    setBreathingLightOpenMode(_arg06);
                    reply.writeNoException();
                    return true;
                case 12:
                    int _arg07 = data.readInt();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    setEffectiveStartTime(_arg07, _arg15);
                    reply.writeNoException();
                    return true;
                case 13:
                    int[] _result8 = getEffectiveStartTime();
                    reply.writeNoException();
                    reply.writeIntArray(_result8);
                    return true;
                case 14:
                    int _arg08 = data.readInt();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    setEffectiveEndTime(_arg08, _arg16);
                    reply.writeNoException();
                    return true;
                case 15:
                    int[] _result9 = getEffectiveEndTime();
                    reply.writeNoException();
                    reply.writeIntArray(_result9);
                    return true;
                case 16:
                    long[] _arg09 = data.createLongArray();
                    data.enforceNoDataAvail();
                    setContactGroups(_arg09);
                    reply.writeNoException();
                    return true;
                case 17:
                    long[] _result10 = getContactGroups();
                    reply.writeNoException();
                    reply.writeLongArray(_result10);
                    return true;
                case 18:
                    int _arg010 = data.readInt();
                    List<String> _arg17 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    setNotificationAppList(_arg010, _arg17);
                    reply.writeNoException();
                    return true;
                case 19:
                    int _result11 = getNotificationAppListFlag();
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 20:
                    List<String> _result12 = getNotificationAppList();
                    reply.writeNoException();
                    reply.writeStringList(_result12);
                    return true;
                case 21:
                    int _arg011 = data.readInt();
                    List<String> _arg18 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    setMediaAppList(_arg011, _arg18);
                    reply.writeNoException();
                    return true;
                case 22:
                    int _result13 = getMediaAppListFlag();
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 23:
                    List<String> _result14 = getMediaAppList();
                    reply.writeNoException();
                    reply.writeStringList(_result14);
                    return true;
                case 24:
                    int _arg012 = data.readInt();
                    data.enforceNoDataAvail();
                    setMediaLightStyle(_arg012);
                    reply.writeNoException();
                    return true;
                case 25:
                    int _result15 = getCurrentMediaLightStyle();
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 26:
                    List<String> _result16 = getMediaAllSupportAppList();
                    reply.writeNoException();
                    reply.writeStringList(_result16);
                    return true;
                case 27:
                    int _arg013 = data.readInt();
                    int _arg19 = data.readInt();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    int[] _result17 = getSceneSupportColors(_arg013, _arg19, _arg22);
                    reply.writeNoException();
                    reply.writeIntArray(_result17);
                    return true;
                case 28:
                    int _arg014 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result18 = getSceneEffectType(_arg014);
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 29:
                    int _arg015 = data.readInt();
                    int _arg110 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result19 = getSceneEffectSubType(_arg015, _arg110);
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 30:
                    int _arg016 = data.readInt();
                    int _arg111 = data.readInt();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result20 = getSceneSelectColor(_arg016, _arg111, _arg23);
                    reply.writeNoException();
                    reply.writeInt(_result20);
                    return true;
                case 31:
                    int _arg017 = data.readInt();
                    int _arg112 = data.readInt();
                    data.enforceNoDataAvail();
                    setEffectType(_arg017, _arg112);
                    reply.writeNoException();
                    return true;
                case 32:
                    int _arg018 = data.readInt();
                    int _arg113 = data.readInt();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    setEffectSubType(_arg018, _arg113, _arg24);
                    reply.writeNoException();
                    return true;
                case 33:
                    int _arg019 = data.readInt();
                    int _arg114 = data.readInt();
                    int _arg25 = data.readInt();
                    int _arg3 = data.readInt();
                    data.enforceNoDataAvail();
                    setSceneCollectColor(_arg019, _arg114, _arg25, _arg3);
                    reply.writeNoException();
                    return true;
                case 34:
                    int _arg020 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result21 = getAnimationInfo(_arg020);
                    reply.writeNoException();
                    reply.writeString(_result21);
                    return true;
                case 35:
                    int _arg021 = data.readInt();
                    int _arg115 = data.readInt();
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result22 = getDefaultLightConfigForAnimation(_arg021, _arg115, _arg26);
                    reply.writeNoException();
                    reply.writeString(_result22);
                    return true;
                case 36:
                    int _arg022 = data.readInt();
                    int _arg116 = data.readInt();
                    int _arg27 = data.readInt();
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result23 = getSpecialAnimationInfo(_arg022, _arg116, _arg27, _arg32);
                    reply.writeNoException();
                    reply.writeString(_result23);
                    return true;
                case 37:
                    ILightChangeCallback _arg023 = ILightChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerLightChangeCallback(_arg023);
                    reply.writeNoException();
                    return true;
                case 38:
                    ILightChangeCallback _arg024 = ILightChangeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterLightChangeCallback(_arg024);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoLightManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoLightManager.DESCRIPTOR;
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public boolean hasLight() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int getLightCase() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int getLightType() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int startLight(IBinder token, VivoLightRecord record) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeTypedObject(record, 0);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int startLightJson(IBinder token, String pkg, String jsonStr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeString(pkg);
                    _data.writeString(jsonStr);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void stopLightById(int lightId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(lightId);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void stopLightByLightType(int lightType, String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(lightType);
                    _data.writeString(pkg);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void stopLightAll() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public boolean updateBrightnessById(int lightId, int brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(lightId);
                    _data.writeInt(brightness);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int getBreathingLightOpenMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void setBreathingLightOpenMode(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void setEffectiveStartTime(int hour, int min) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(hour);
                    _data.writeInt(min);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int[] getEffectiveStartTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void setEffectiveEndTime(int hour, int min) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(hour);
                    _data.writeInt(min);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int[] getEffectiveEndTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void setContactGroups(long[] groups) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeLongArray(groups);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public long[] getContactGroups() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    long[] _result = _reply.createLongArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void setNotificationAppList(int flag, List<String> appList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(flag);
                    _data.writeStringList(appList);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int getNotificationAppListFlag() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public List<String> getNotificationAppList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void setMediaAppList(int flag, List<String> appList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(flag);
                    _data.writeStringList(appList);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int getMediaAppListFlag() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public List<String> getMediaAppList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void setMediaLightStyle(int level) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(level);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int getCurrentMediaLightStyle() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public List<String> getMediaAllSupportAppList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int[] getSceneSupportColors(int lightType, int type, int subType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(lightType);
                    _data.writeInt(type);
                    _data.writeInt(subType);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int getSceneEffectType(int lightType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(lightType);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int getSceneEffectSubType(int lightType, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(lightType);
                    _data.writeInt(type);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public int getSceneSelectColor(int lightType, int type, int subType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(lightType);
                    _data.writeInt(type);
                    _data.writeInt(subType);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void setEffectType(int lightType, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(lightType);
                    _data.writeInt(type);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void setEffectSubType(int lightType, int type, int subtype) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(lightType);
                    _data.writeInt(type);
                    _data.writeInt(subtype);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void setSceneCollectColor(int lightType, int type, int subType, int colorIndex) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(lightType);
                    _data.writeInt(type);
                    _data.writeInt(subType);
                    _data.writeInt(colorIndex);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public String getAnimationInfo(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public String getDefaultLightConfigForAnimation(int lightType, int type, int subType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(lightType);
                    _data.writeInt(type);
                    _data.writeInt(subType);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public String getSpecialAnimationInfo(int sceneId, int type, int subtype, int colorIndex) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeInt(sceneId);
                    _data.writeInt(type);
                    _data.writeInt(subtype);
                    _data.writeInt(colorIndex);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void registerLightChangeCallback(ILightChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivolight.IVivoLightManager
            public void unregisterLightChangeCallback(ILightChangeCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoLightManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 37;
        }
    }
}
