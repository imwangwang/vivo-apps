package android.app;

import android.app.IDumpsysEventListener;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes.dex */
public interface IDynamicDebugController extends IInterface {
    public static final String DESCRIPTOR = "android.app.IDynamicDebugController";

    void addDumpsysEventListener(IDumpsysEventListener iDumpsysEventListener) throws RemoteException;

    void dumpSystemStates(List<String> list, boolean z) throws RemoteException;

    boolean getDynamicDebugState(int i) throws RemoteException;

    void removeDumpsysEventListener(IDumpsysEventListener iDumpsysEventListener) throws RemoteException;

    boolean setDynamicDebugState(int i, boolean z) throws RemoteException;

    public static class Default implements IDynamicDebugController {
        @Override // android.app.IDynamicDebugController
        public boolean getDynamicDebugState(int debugType) throws RemoteException {
            return false;
        }

        @Override // android.app.IDynamicDebugController
        public boolean setDynamicDebugState(int debugType, boolean debugState) throws RemoteException {
            return false;
        }

        @Override // android.app.IDynamicDebugController
        public void addDumpsysEventListener(IDumpsysEventListener listener) throws RemoteException {
        }

        @Override // android.app.IDynamicDebugController
        public void removeDumpsysEventListener(IDumpsysEventListener listener) throws RemoteException {
        }

        @Override // android.app.IDynamicDebugController
        public void dumpSystemStates(List<String> dumpList, boolean ignoreEngineerModeState) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IDynamicDebugController {
        static final int TRANSACTION_addDumpsysEventListener = 3;
        static final int TRANSACTION_dumpSystemStates = 5;
        static final int TRANSACTION_getDynamicDebugState = 1;
        static final int TRANSACTION_removeDumpsysEventListener = 4;
        static final int TRANSACTION_setDynamicDebugState = 2;

        public Stub() {
            attachInterface(this, IDynamicDebugController.DESCRIPTOR);
        }

        public static IDynamicDebugController asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IDynamicDebugController.DESCRIPTOR);
            if (iin != null && (iin instanceof IDynamicDebugController)) {
                return (IDynamicDebugController) iin;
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
                    return "getDynamicDebugState";
                case 2:
                    return "setDynamicDebugState";
                case 3:
                    return "addDumpsysEventListener";
                case 4:
                    return "removeDumpsysEventListener";
                case 5:
                    return "dumpSystemStates";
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
                data.enforceInterface(IDynamicDebugController.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IDynamicDebugController.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result = getDynamicDebugState(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result2 = setDynamicDebugState(_arg02, _arg1);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    IDumpsysEventListener _arg03 = IDumpsysEventListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    addDumpsysEventListener(_arg03);
                    reply.writeNoException();
                    return true;
                case 4:
                    IDumpsysEventListener _arg04 = IDumpsysEventListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    removeDumpsysEventListener(_arg04);
                    reply.writeNoException();
                    return true;
                case 5:
                    List<String> _arg05 = data.createStringArrayList();
                    boolean _arg12 = data.readBoolean();
                    data.enforceNoDataAvail();
                    dumpSystemStates(_arg05, _arg12);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IDynamicDebugController {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IDynamicDebugController.DESCRIPTOR;
            }

            @Override // android.app.IDynamicDebugController
            public boolean getDynamicDebugState(int debugType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicDebugController.DESCRIPTOR);
                    _data.writeInt(debugType);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IDynamicDebugController
            public boolean setDynamicDebugState(int debugType, boolean debugState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicDebugController.DESCRIPTOR);
                    _data.writeInt(debugType);
                    _data.writeBoolean(debugState);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IDynamicDebugController
            public void addDumpsysEventListener(IDumpsysEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicDebugController.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IDynamicDebugController
            public void removeDumpsysEventListener(IDumpsysEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicDebugController.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IDynamicDebugController
            public void dumpSystemStates(List<String> dumpList, boolean ignoreEngineerModeState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IDynamicDebugController.DESCRIPTOR);
                    _data.writeStringList(dumpList);
                    _data.writeBoolean(ignoreEngineerModeState);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 4;
        }
    }
}
