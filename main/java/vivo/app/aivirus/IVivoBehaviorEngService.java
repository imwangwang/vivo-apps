package vivo.app.aivirus;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vivo.app.aivirus.IAppBehaviorCallback;
import vivo.app.aivirus.IBehaviorExtraCallback;
import vivo.app.aivirus.IBehaviorPolicyCallback;

/* loaded from: classes5.dex */
public interface IVivoBehaviorEngService extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.aivirus.IVivoBehaviorEngService";

    void addFilterPkg(String str) throws RemoteException;

    void addMonitoredUid(int i) throws RemoteException;

    void delFilterPkg(String str) throws RemoteException;

    void destroyCollector() throws RemoteException;

    boolean disableVBE() throws RemoteException;

    Bundle getBehaviorExtra() throws RemoteException;

    BehaviorPolicy getBehaviorPolicy(boolean z) throws RemoteException;

    String getFilterPkg() throws RemoteException;

    boolean initBVE(Bundle bundle) throws RemoteException;

    void initCollector(Bundle bundle) throws RemoteException;

    void notifyAction(String str, int i, int i2) throws RemoteException;

    void registerAppBehaviorCallback(IAppBehaviorCallback iAppBehaviorCallback) throws RemoteException;

    void registerBehaviorExtraChangedCallBack(IBehaviorExtraCallback iBehaviorExtraCallback) throws RemoteException;

    void registerBehaviorPolicyChangedCallBack(IBehaviorPolicyCallback iBehaviorPolicyCallback) throws RemoteException;

    void removeMonitoredUid(int i) throws RemoteException;

    void sendBehavior(int i, int i2) throws RemoteException;

    void sendBehaviorRealtime(int i, int i2, Bundle bundle) throws RemoteException;

    void sendBehaviorRealtimeForPkg(String str, int i, Bundle bundle) throws RemoteException;

    void unregisterAppBehaviorCallback(IAppBehaviorCallback iAppBehaviorCallback) throws RemoteException;

    void unregisterBehaviorExtraChangedCallBack(IBehaviorExtraCallback iBehaviorExtraCallback) throws RemoteException;

    void unregisterBehaviorPolicyChangedCallBack(IBehaviorPolicyCallback iBehaviorPolicyCallback) throws RemoteException;

    public static class Default implements IVivoBehaviorEngService {
        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public boolean initBVE(Bundle inBundle) throws RemoteException {
            return false;
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public boolean disableVBE() throws RemoteException {
            return false;
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void addFilterPkg(String pkgname) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void delFilterPkg(String pkgname) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public String getFilterPkg() throws RemoteException {
            return null;
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void notifyAction(String CallingApp, int uid, int actionId) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void initCollector(Bundle bundle) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void destroyCollector() throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void addMonitoredUid(int uid) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void removeMonitoredUid(int uid) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void sendBehavior(int uid, int action) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void sendBehaviorRealtime(int uid, int action, Bundle bundle) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void sendBehaviorRealtimeForPkg(String pkg, int action, Bundle bundle) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public BehaviorPolicy getBehaviorPolicy(boolean isApp) throws RemoteException {
            return null;
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void registerAppBehaviorCallback(IAppBehaviorCallback appBehaviorCallback) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void unregisterAppBehaviorCallback(IAppBehaviorCallback appBehaviorCallback) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void registerBehaviorPolicyChangedCallBack(IBehaviorPolicyCallback behaviorPolicyCallback) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void unregisterBehaviorPolicyChangedCallBack(IBehaviorPolicyCallback behaviorPolicyCallback) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public Bundle getBehaviorExtra() throws RemoteException {
            return null;
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void registerBehaviorExtraChangedCallBack(IBehaviorExtraCallback behaviorExtraCallback) throws RemoteException {
        }

        @Override // vivo.app.aivirus.IVivoBehaviorEngService
        public void unregisterBehaviorExtraChangedCallBack(IBehaviorExtraCallback behaviorExtraCallback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoBehaviorEngService {
        static final int TRANSACTION_addFilterPkg = 3;
        static final int TRANSACTION_addMonitoredUid = 9;
        static final int TRANSACTION_delFilterPkg = 4;
        static final int TRANSACTION_destroyCollector = 8;
        static final int TRANSACTION_disableVBE = 2;
        static final int TRANSACTION_getBehaviorExtra = 19;
        static final int TRANSACTION_getBehaviorPolicy = 14;
        static final int TRANSACTION_getFilterPkg = 5;
        static final int TRANSACTION_initBVE = 1;
        static final int TRANSACTION_initCollector = 7;
        static final int TRANSACTION_notifyAction = 6;
        static final int TRANSACTION_registerAppBehaviorCallback = 15;
        static final int TRANSACTION_registerBehaviorExtraChangedCallBack = 20;
        static final int TRANSACTION_registerBehaviorPolicyChangedCallBack = 17;
        static final int TRANSACTION_removeMonitoredUid = 10;
        static final int TRANSACTION_sendBehavior = 11;
        static final int TRANSACTION_sendBehaviorRealtime = 12;
        static final int TRANSACTION_sendBehaviorRealtimeForPkg = 13;
        static final int TRANSACTION_unregisterAppBehaviorCallback = 16;
        static final int TRANSACTION_unregisterBehaviorExtraChangedCallBack = 21;
        static final int TRANSACTION_unregisterBehaviorPolicyChangedCallBack = 18;

        public Stub() {
            attachInterface(this, IVivoBehaviorEngService.DESCRIPTOR);
        }

        public static IVivoBehaviorEngService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoBehaviorEngService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoBehaviorEngService)) {
                return (IVivoBehaviorEngService) iin;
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
                    return "initBVE";
                case 2:
                    return "disableVBE";
                case 3:
                    return "addFilterPkg";
                case 4:
                    return "delFilterPkg";
                case 5:
                    return "getFilterPkg";
                case 6:
                    return "notifyAction";
                case 7:
                    return "initCollector";
                case 8:
                    return "destroyCollector";
                case 9:
                    return "addMonitoredUid";
                case 10:
                    return "removeMonitoredUid";
                case 11:
                    return "sendBehavior";
                case 12:
                    return "sendBehaviorRealtime";
                case 13:
                    return "sendBehaviorRealtimeForPkg";
                case 14:
                    return "getBehaviorPolicy";
                case 15:
                    return "registerAppBehaviorCallback";
                case 16:
                    return "unregisterAppBehaviorCallback";
                case 17:
                    return "registerBehaviorPolicyChangedCallBack";
                case 18:
                    return "unregisterBehaviorPolicyChangedCallBack";
                case 19:
                    return "getBehaviorExtra";
                case 20:
                    return "registerBehaviorExtraChangedCallBack";
                case 21:
                    return "unregisterBehaviorExtraChangedCallBack";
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
                data.enforceInterface(IVivoBehaviorEngService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoBehaviorEngService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Bundle _arg0 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result = initBVE(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    boolean _result2 = disableVBE();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    addFilterPkg(_arg02);
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    delFilterPkg(_arg03);
                    reply.writeNoException();
                    return true;
                case 5:
                    String _result3 = getFilterPkg();
                    reply.writeNoException();
                    reply.writeString(_result3);
                    return true;
                case 6:
                    String _arg04 = data.readString();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyAction(_arg04, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 7:
                    Bundle _arg05 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    initCollector(_arg05);
                    reply.writeNoException();
                    return true;
                case 8:
                    destroyCollector();
                    reply.writeNoException();
                    return true;
                case 9:
                    int _arg06 = data.readInt();
                    data.enforceNoDataAvail();
                    addMonitoredUid(_arg06);
                    reply.writeNoException();
                    return true;
                case 10:
                    int _arg07 = data.readInt();
                    data.enforceNoDataAvail();
                    removeMonitoredUid(_arg07);
                    reply.writeNoException();
                    return true;
                case 11:
                    int _arg08 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    sendBehavior(_arg08, _arg12);
                    reply.writeNoException();
                    return true;
                case 12:
                    int _arg09 = data.readInt();
                    int _arg13 = data.readInt();
                    Bundle _arg22 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    sendBehaviorRealtime(_arg09, _arg13, _arg22);
                    reply.writeNoException();
                    return true;
                case 13:
                    String _arg010 = data.readString();
                    int _arg14 = data.readInt();
                    Bundle _arg23 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    sendBehaviorRealtimeForPkg(_arg010, _arg14, _arg23);
                    reply.writeNoException();
                    return true;
                case 14:
                    boolean _arg011 = data.readBoolean();
                    data.enforceNoDataAvail();
                    BehaviorPolicy _result4 = getBehaviorPolicy(_arg011);
                    reply.writeNoException();
                    reply.writeTypedObject(_result4, 1);
                    return true;
                case 15:
                    IAppBehaviorCallback _arg012 = IAppBehaviorCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerAppBehaviorCallback(_arg012);
                    reply.writeNoException();
                    return true;
                case 16:
                    IAppBehaviorCallback _arg013 = IAppBehaviorCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterAppBehaviorCallback(_arg013);
                    reply.writeNoException();
                    return true;
                case 17:
                    IBehaviorPolicyCallback _arg014 = IBehaviorPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerBehaviorPolicyChangedCallBack(_arg014);
                    reply.writeNoException();
                    return true;
                case 18:
                    IBehaviorPolicyCallback _arg015 = IBehaviorPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterBehaviorPolicyChangedCallBack(_arg015);
                    reply.writeNoException();
                    return true;
                case 19:
                    Bundle _result5 = getBehaviorExtra();
                    reply.writeNoException();
                    reply.writeTypedObject(_result5, 1);
                    return true;
                case 20:
                    IBehaviorExtraCallback _arg016 = IBehaviorExtraCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerBehaviorExtraChangedCallBack(_arg016);
                    reply.writeNoException();
                    return true;
                case 21:
                    IBehaviorExtraCallback _arg017 = IBehaviorExtraCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterBehaviorExtraChangedCallBack(_arg017);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoBehaviorEngService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoBehaviorEngService.DESCRIPTOR;
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public boolean initBVE(Bundle inBundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeTypedObject(inBundle, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public boolean disableVBE() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void addFilterPkg(String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeString(pkgname);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void delFilterPkg(String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeString(pkgname);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public String getFilterPkg() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void notifyAction(String CallingApp, int uid, int actionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeString(CallingApp);
                    _data.writeInt(uid);
                    _data.writeInt(actionId);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void initCollector(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void destroyCollector() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void addMonitoredUid(int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeInt(uid);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void removeMonitoredUid(int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeInt(uid);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void sendBehavior(int uid, int action) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(action);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void sendBehaviorRealtime(int uid, int action, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(action);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void sendBehaviorRealtimeForPkg(String pkg, int action, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(action);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public BehaviorPolicy getBehaviorPolicy(boolean isApp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeBoolean(isApp);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    BehaviorPolicy _result = (BehaviorPolicy) _reply.readTypedObject(BehaviorPolicy.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void registerAppBehaviorCallback(IAppBehaviorCallback appBehaviorCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeStrongInterface(appBehaviorCallback);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void unregisterAppBehaviorCallback(IAppBehaviorCallback appBehaviorCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeStrongInterface(appBehaviorCallback);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void registerBehaviorPolicyChangedCallBack(IBehaviorPolicyCallback behaviorPolicyCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeStrongInterface(behaviorPolicyCallback);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void unregisterBehaviorPolicyChangedCallBack(IBehaviorPolicyCallback behaviorPolicyCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeStrongInterface(behaviorPolicyCallback);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public Bundle getBehaviorExtra() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void registerBehaviorExtraChangedCallBack(IBehaviorExtraCallback behaviorExtraCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeStrongInterface(behaviorExtraCallback);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.aivirus.IVivoBehaviorEngService
            public void unregisterBehaviorExtraChangedCallBack(IBehaviorExtraCallback behaviorExtraCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoBehaviorEngService.DESCRIPTOR);
                    _data.writeStrongInterface(behaviorExtraCallback);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 20;
        }
    }
}
