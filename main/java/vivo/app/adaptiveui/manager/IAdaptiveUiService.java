package vivo.app.adaptiveui.manager;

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
import vivo.app.adaptiveui.manager.IAdaptiveCallback;
import vivo.app.adaptiveui.manager.IAdaptiveUiService;

/* loaded from: classes5.dex */
public interface IAdaptiveUiService extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.adaptiveui.manager.IAdaptiveUiService";

    void addExceptionList(String str) throws RemoteException;

    Map<String, ActivityConfig> getAppActivityConfig(String str) throws RemoteException;

    AppConfig getAppConfig(String str) throws RemoteException;

    AdaptiveDeviceInfo getDeviceInfo(String str) throws RemoteException;

    Map getDisplayedAdaptiveMap() throws RemoteException;

    String getPluginPath() throws RemoteException;

    String getWebViewEvaluateString() throws RemoteException;

    boolean isAppEnabledAdaptive(String str) throws RemoteException;

    void processCrashEvent(String str, String str2, String str3) throws RemoteException;

    boolean registerAdaptiveChangedListener(IAdaptiveCallback iAdaptiveCallback) throws RemoteException;

    boolean unregisterAdaptiveChangedListener(IAdaptiveCallback iAdaptiveCallback) throws RemoteException;

    boolean updateDisplayedAdaptiveMap(String str, boolean z) throws RemoteException;

    void updateExecuteState(List<String> list, String str, String str2) throws RemoteException;

    public static class Default implements IAdaptiveUiService {
        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public boolean isAppEnabledAdaptive(String name) throws RemoteException {
            return false;
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public Map getDisplayedAdaptiveMap() throws RemoteException {
            return null;
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public boolean updateDisplayedAdaptiveMap(String name, boolean isEnabled) throws RemoteException {
            return false;
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public boolean registerAdaptiveChangedListener(IAdaptiveCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public boolean unregisterAdaptiveChangedListener(IAdaptiveCallback callback) throws RemoteException {
            return false;
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public String getWebViewEvaluateString() throws RemoteException {
            return null;
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public Map<String, ActivityConfig> getAppActivityConfig(String packageName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public AppConfig getAppConfig(String pkgName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public void processCrashEvent(String pkgName, String exceptionMessage, String stackTrace) throws RemoteException {
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public String getPluginPath() throws RemoteException {
            return null;
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public AdaptiveDeviceInfo getDeviceInfo(String pkgName) throws RemoteException {
            return null;
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public void addExceptionList(String message) throws RemoteException {
        }

        @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
        public void updateExecuteState(List<String> configs, String pkgName, String activityName) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAdaptiveUiService {
        static final int TRANSACTION_addExceptionList = 12;
        static final int TRANSACTION_getAppActivityConfig = 7;
        static final int TRANSACTION_getAppConfig = 8;
        static final int TRANSACTION_getDeviceInfo = 11;
        static final int TRANSACTION_getDisplayedAdaptiveMap = 2;
        static final int TRANSACTION_getPluginPath = 10;
        static final int TRANSACTION_getWebViewEvaluateString = 6;
        static final int TRANSACTION_isAppEnabledAdaptive = 1;
        static final int TRANSACTION_processCrashEvent = 9;
        static final int TRANSACTION_registerAdaptiveChangedListener = 4;
        static final int TRANSACTION_unregisterAdaptiveChangedListener = 5;
        static final int TRANSACTION_updateDisplayedAdaptiveMap = 3;
        static final int TRANSACTION_updateExecuteState = 13;

        public Stub() {
            attachInterface(this, IAdaptiveUiService.DESCRIPTOR);
        }

        public static IAdaptiveUiService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAdaptiveUiService.DESCRIPTOR);
            if (iin != null && (iin instanceof IAdaptiveUiService)) {
                return (IAdaptiveUiService) iin;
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
                    return "isAppEnabledAdaptive";
                case 2:
                    return "getDisplayedAdaptiveMap";
                case 3:
                    return "updateDisplayedAdaptiveMap";
                case 4:
                    return "registerAdaptiveChangedListener";
                case 5:
                    return "unregisterAdaptiveChangedListener";
                case 6:
                    return "getWebViewEvaluateString";
                case 7:
                    return "getAppActivityConfig";
                case 8:
                    return "getAppConfig";
                case 9:
                    return "processCrashEvent";
                case 10:
                    return "getPluginPath";
                case 11:
                    return "getDeviceInfo";
                case 12:
                    return "addExceptionList";
                case 13:
                    return "updateExecuteState";
                default:
                    return null;
            }
        }

        @Override // android.os.Binder
        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, final Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IAdaptiveUiService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAdaptiveUiService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result = isAppEnabledAdaptive(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    Map _result2 = getDisplayedAdaptiveMap();
                    reply.writeNoException();
                    reply.writeMap(_result2);
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result3 = updateDisplayedAdaptiveMap(_arg02, _arg1);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    IAdaptiveCallback _arg03 = IAdaptiveCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result4 = registerAdaptiveChangedListener(_arg03);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 5:
                    IAdaptiveCallback _arg04 = IAdaptiveCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result5 = unregisterAdaptiveChangedListener(_arg04);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 6:
                    String _result6 = getWebViewEvaluateString();
                    reply.writeNoException();
                    reply.writeString(_result6);
                    return true;
                case 7:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    Map<String, ActivityConfig> _result7 = getAppActivityConfig(_arg05);
                    reply.writeNoException();
                    if (_result7 == null) {
                        reply.writeInt(-1);
                    } else {
                        reply.writeInt(_result7.size());
                        _result7.forEach(new BiConsumer() { // from class: vivo.app.adaptiveui.manager.IAdaptiveUiService$Stub$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IAdaptiveUiService.Stub.lambda$onTransact$0(reply, (String) obj, (ActivityConfig) obj2);
                            }
                        });
                    }
                    return true;
                case 8:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    AppConfig _result8 = getAppConfig(_arg06);
                    reply.writeNoException();
                    reply.writeTypedObject(_result8, 1);
                    return true;
                case 9:
                    String _arg07 = data.readString();
                    String _arg12 = data.readString();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    processCrashEvent(_arg07, _arg12, _arg2);
                    reply.writeNoException();
                    return true;
                case 10:
                    String _result9 = getPluginPath();
                    reply.writeNoException();
                    reply.writeString(_result9);
                    return true;
                case 11:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    AdaptiveDeviceInfo _result10 = getDeviceInfo(_arg08);
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 12:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    addExceptionList(_arg09);
                    return true;
                case 13:
                    List<String> _arg010 = data.createStringArrayList();
                    String _arg13 = data.readString();
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    updateExecuteState(_arg010, _arg13, _arg22);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        static /* synthetic */ void lambda$onTransact$0(Parcel reply, String k, ActivityConfig v) {
            reply.writeString(k);
            reply.writeTypedObject(v, 1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static class Proxy implements IAdaptiveUiService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAdaptiveUiService.DESCRIPTOR;
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public boolean isAppEnabledAdaptive(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public Map getDisplayedAdaptiveMap() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public boolean updateDisplayedAdaptiveMap(String name, boolean isEnabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeBoolean(isEnabled);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public boolean registerAdaptiveChangedListener(IAdaptiveCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public boolean unregisterAdaptiveChangedListener(IAdaptiveCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public String getWebViewEvaluateString() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public Map<String, ActivityConfig> getAppActivityConfig(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                final Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    int N = _reply.readInt();
                    final Map<String, ActivityConfig> _result = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: vivo.app.adaptiveui.manager.IAdaptiveUiService$Stub$Proxy$$ExternalSyntheticLambda0
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IAdaptiveUiService.Stub.Proxy.lambda$getAppActivityConfig$0(_reply, _result, i);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            static /* synthetic */ void lambda$getAppActivityConfig$0(Parcel _reply, Map _result, int i) {
                String k = _reply.readString();
                ActivityConfig v = (ActivityConfig) _reply.readTypedObject(ActivityConfig.CREATOR);
                _result.put(k, v);
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public AppConfig getAppConfig(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    AppConfig _result = (AppConfig) _reply.readTypedObject(AppConfig.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public void processCrashEvent(String pkgName, String exceptionMessage, String stackTrace) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeString(exceptionMessage);
                    _data.writeString(stackTrace);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public String getPluginPath() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public AdaptiveDeviceInfo getDeviceInfo(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    AdaptiveDeviceInfo _result = (AdaptiveDeviceInfo) _reply.readTypedObject(AdaptiveDeviceInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public void addExceptionList(String message) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    _data.writeString(message);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.adaptiveui.manager.IAdaptiveUiService
            public void updateExecuteState(List<String> configs, String pkgName, String activityName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IAdaptiveUiService.DESCRIPTOR);
                    _data.writeStringList(configs);
                    _data.writeString(pkgName);
                    _data.writeString(activityName);
                    this.mRemote.transact(13, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 12;
        }
    }
}
