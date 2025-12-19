package vivo.app.vgc;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vivo.app.vgc.IVgcBootPhaseListener;

/* loaded from: classes5.dex */
public interface IVivoCbsService extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vgc.IVivoCbsService";

    Bundle getParam(String str, Bundle bundle) throws RemoteException;

    String getRemotePostCustVersion() throws RemoteException;

    int getSimCardFlag() throws RemoteException;

    int getTransition() throws RemoteException;

    boolean hasParam(String str, Bundle bundle) throws RemoteException;

    boolean isModuleNeedChange(String str) throws RemoteException;

    void moduleChangeComplete(String str) throws RemoteException;

    void setCurrentState(int i) throws RemoteException;

    int setOnBootPhaseListener(IVgcBootPhaseListener iVgcBootPhaseListener) throws RemoteException;

    void setParam(String str, Bundle bundle) throws RemoteException;

    void updateResourceByMainCard(boolean z) throws RemoteException;

    public static class Default implements IVivoCbsService {
        @Override // vivo.app.vgc.IVivoCbsService
        public String getRemotePostCustVersion() throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoCbsService
        public boolean isModuleNeedChange(String moduleId) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vgc.IVivoCbsService
        public void moduleChangeComplete(String moduleId) throws RemoteException {
        }

        @Override // vivo.app.vgc.IVivoCbsService
        public int getSimCardFlag() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vgc.IVivoCbsService
        public int setOnBootPhaseListener(IVgcBootPhaseListener listener) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vgc.IVivoCbsService
        public int getTransition() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.vgc.IVivoCbsService
        public void updateResourceByMainCard(boolean isUpdate) throws RemoteException {
        }

        @Override // vivo.app.vgc.IVivoCbsService
        public void setCurrentState(int state) throws RemoteException {
        }

        @Override // vivo.app.vgc.IVivoCbsService
        public void setParam(String name, Bundle param) throws RemoteException {
        }

        @Override // vivo.app.vgc.IVivoCbsService
        public Bundle getParam(String name, Bundle extParam) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vgc.IVivoCbsService
        public boolean hasParam(String name, Bundle extParam) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoCbsService {
        static final int TRANSACTION_getParam = 10;
        static final int TRANSACTION_getRemotePostCustVersion = 1;
        static final int TRANSACTION_getSimCardFlag = 4;
        static final int TRANSACTION_getTransition = 6;
        static final int TRANSACTION_hasParam = 11;
        static final int TRANSACTION_isModuleNeedChange = 2;
        static final int TRANSACTION_moduleChangeComplete = 3;
        static final int TRANSACTION_setCurrentState = 8;
        static final int TRANSACTION_setOnBootPhaseListener = 5;
        static final int TRANSACTION_setParam = 9;
        static final int TRANSACTION_updateResourceByMainCard = 7;

        public Stub() {
            attachInterface(this, IVivoCbsService.DESCRIPTOR);
        }

        public static IVivoCbsService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoCbsService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoCbsService)) {
                return (IVivoCbsService) iin;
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
                    return "getRemotePostCustVersion";
                case 2:
                    return "isModuleNeedChange";
                case 3:
                    return "moduleChangeComplete";
                case 4:
                    return "getSimCardFlag";
                case 5:
                    return "setOnBootPhaseListener";
                case 6:
                    return "getTransition";
                case 7:
                    return "updateResourceByMainCard";
                case 8:
                    return "setCurrentState";
                case 9:
                    return "setParam";
                case 10:
                    return "getParam";
                case 11:
                    return "hasParam";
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
                data.enforceInterface(IVivoCbsService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoCbsService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _result = getRemotePostCustVersion();
                    reply.writeNoException();
                    reply.writeString(_result);
                    return true;
                case 2:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result2 = isModuleNeedChange(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    moduleChangeComplete(_arg02);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _result3 = getSimCardFlag();
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 5:
                    IVgcBootPhaseListener _arg03 = IVgcBootPhaseListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result4 = setOnBootPhaseListener(_arg03);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 6:
                    int _result5 = getTransition();
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 7:
                    boolean _arg04 = data.readBoolean();
                    data.enforceNoDataAvail();
                    updateResourceByMainCard(_arg04);
                    reply.writeNoException();
                    return true;
                case 8:
                    int _arg05 = data.readInt();
                    data.enforceNoDataAvail();
                    setCurrentState(_arg05);
                    reply.writeNoException();
                    return true;
                case 9:
                    String _arg06 = data.readString();
                    Bundle _arg1 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    setParam(_arg06, _arg1);
                    reply.writeNoException();
                    return true;
                case 10:
                    String _arg07 = data.readString();
                    Bundle _arg12 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    Bundle _result6 = getParam(_arg07, _arg12);
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 11:
                    String _arg08 = data.readString();
                    Bundle _arg13 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result7 = hasParam(_arg08, _arg13);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoCbsService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoCbsService.DESCRIPTOR;
            }

            @Override // vivo.app.vgc.IVivoCbsService
            public String getRemotePostCustVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCbsService.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoCbsService
            public boolean isModuleNeedChange(String moduleId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCbsService.DESCRIPTOR);
                    _data.writeString(moduleId);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoCbsService
            public void moduleChangeComplete(String moduleId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCbsService.DESCRIPTOR);
                    _data.writeString(moduleId);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoCbsService
            public int getSimCardFlag() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCbsService.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoCbsService
            public int setOnBootPhaseListener(IVgcBootPhaseListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCbsService.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoCbsService
            public int getTransition() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCbsService.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoCbsService
            public void updateResourceByMainCard(boolean isUpdate) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCbsService.DESCRIPTOR);
                    _data.writeBoolean(isUpdate);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoCbsService
            public void setCurrentState(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCbsService.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoCbsService
            public void setParam(String name, Bundle param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCbsService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeTypedObject(param, 0);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoCbsService
            public Bundle getParam(String name, Bundle extParam) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCbsService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeTypedObject(extParam, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vgc.IVivoCbsService
            public boolean hasParam(String name, Bundle extParam) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoCbsService.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeTypedObject(extParam, 0);
                    this.mRemote.transact(11, _data, _reply, 0);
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
            return 10;
        }
    }
}
