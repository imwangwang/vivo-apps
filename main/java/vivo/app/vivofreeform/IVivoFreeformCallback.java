package vivo.app.vivofreeform;

import android.content.ComponentName;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes5.dex */
public interface IVivoFreeformCallback extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivofreeform.IVivoFreeformCallback";

    void getMaxVivoFreeformNum(int i) throws RemoteException;

    void notifyVivoFreeFormMinimizeStatus(Bundle bundle) throws RemoteException;

    void onMovableIconShowOrHideDescriptions(boolean z) throws RemoteException;

    void onVivoFreeformAdded(boolean z, int i) throws RemoteException;

    void onVivoFreeformFocusChanged(int i) throws RemoteException;

    void onVivoFreeformMinimized(ComponentName componentName, int i, int i2) throws RemoteException;

    void onVivoFreeformPersistenceMapChanged(List<Bundle> list) throws RemoteException;

    void onVivoFreeformRemoved(boolean z, int i) throws RemoteException;

    void onVivoFreeformStateChanged(int i, VivoFreeformTaskInfo vivoFreeformTaskInfo) throws RemoteException;

    void onVivoFreeformToFront(int i, Bundle bundle) throws RemoteException;

    void onVivoFreeformUnMinimized(int i) throws RemoteException;

    public static class Default implements IVivoFreeformCallback {
        @Override // vivo.app.vivofreeform.IVivoFreeformCallback
        public void onVivoFreeformMinimized(ComponentName realActivity, int taskId, int userId) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformCallback
        public void onVivoFreeformUnMinimized(int taskId) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformCallback
        public void getMaxVivoFreeformNum(int max_num) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformCallback
        public void onVivoFreeformAdded(boolean create, int taskId) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformCallback
        public void onVivoFreeformRemoved(boolean finish, int taskId) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformCallback
        public void onMovableIconShowOrHideDescriptions(boolean status) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformCallback
        public void notifyVivoFreeFormMinimizeStatus(Bundle bundle) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformCallback
        public void onVivoFreeformFocusChanged(int newFocusTaskId) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformCallback
        public void onVivoFreeformStateChanged(int action, VivoFreeformTaskInfo info) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformCallback
        public void onVivoFreeformPersistenceMapChanged(List<Bundle> bundleList) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformCallback
        public void onVivoFreeformToFront(int taskId, Bundle params) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoFreeformCallback {
        static final int TRANSACTION_getMaxVivoFreeformNum = 3;
        static final int TRANSACTION_notifyVivoFreeFormMinimizeStatus = 7;
        static final int TRANSACTION_onMovableIconShowOrHideDescriptions = 6;
        static final int TRANSACTION_onVivoFreeformAdded = 4;
        static final int TRANSACTION_onVivoFreeformFocusChanged = 8;
        static final int TRANSACTION_onVivoFreeformMinimized = 1;
        static final int TRANSACTION_onVivoFreeformPersistenceMapChanged = 10;
        static final int TRANSACTION_onVivoFreeformRemoved = 5;
        static final int TRANSACTION_onVivoFreeformStateChanged = 9;
        static final int TRANSACTION_onVivoFreeformToFront = 11;
        static final int TRANSACTION_onVivoFreeformUnMinimized = 2;

        public Stub() {
            attachInterface(this, IVivoFreeformCallback.DESCRIPTOR);
        }

        public static IVivoFreeformCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoFreeformCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoFreeformCallback)) {
                return (IVivoFreeformCallback) iin;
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
                    return "onVivoFreeformMinimized";
                case 2:
                    return "onVivoFreeformUnMinimized";
                case 3:
                    return "getMaxVivoFreeformNum";
                case 4:
                    return "onVivoFreeformAdded";
                case 5:
                    return "onVivoFreeformRemoved";
                case 6:
                    return "onMovableIconShowOrHideDescriptions";
                case 7:
                    return "notifyVivoFreeFormMinimizeStatus";
                case 8:
                    return "onVivoFreeformFocusChanged";
                case 9:
                    return "onVivoFreeformStateChanged";
                case 10:
                    return "onVivoFreeformPersistenceMapChanged";
                case 11:
                    return "onVivoFreeformToFront";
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
                data.enforceInterface(IVivoFreeformCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoFreeformCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    ComponentName _arg0 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    onVivoFreeformMinimized(_arg0, _arg1, _arg2);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    onVivoFreeformUnMinimized(_arg02);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    getMaxVivoFreeformNum(_arg03);
                    return true;
                case 4:
                    boolean _arg04 = data.readBoolean();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    onVivoFreeformAdded(_arg04, _arg12);
                    return true;
                case 5:
                    boolean _arg05 = data.readBoolean();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    onVivoFreeformRemoved(_arg05, _arg13);
                    return true;
                case 6:
                    boolean _arg06 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onMovableIconShowOrHideDescriptions(_arg06);
                    return true;
                case 7:
                    Bundle _arg07 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    notifyVivoFreeFormMinimizeStatus(_arg07);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    data.enforceNoDataAvail();
                    onVivoFreeformFocusChanged(_arg08);
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    VivoFreeformTaskInfo _arg14 = (VivoFreeformTaskInfo) data.readTypedObject(VivoFreeformTaskInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onVivoFreeformStateChanged(_arg09, _arg14);
                    return true;
                case 10:
                    List<Bundle> _arg010 = data.createTypedArrayList(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onVivoFreeformPersistenceMapChanged(_arg010);
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    Bundle _arg15 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onVivoFreeformToFront(_arg011, _arg15);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoFreeformCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoFreeformCallback.DESCRIPTOR;
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformCallback
            public void onVivoFreeformMinimized(ComponentName realActivity, int taskId, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformCallback.DESCRIPTOR);
                    _data.writeTypedObject(realActivity, 0);
                    _data.writeInt(taskId);
                    _data.writeInt(userId);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformCallback
            public void onVivoFreeformUnMinimized(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformCallback.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformCallback
            public void getMaxVivoFreeformNum(int max_num) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformCallback.DESCRIPTOR);
                    _data.writeInt(max_num);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformCallback
            public void onVivoFreeformAdded(boolean create, int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformCallback.DESCRIPTOR);
                    _data.writeBoolean(create);
                    _data.writeInt(taskId);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformCallback
            public void onVivoFreeformRemoved(boolean finish, int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformCallback.DESCRIPTOR);
                    _data.writeBoolean(finish);
                    _data.writeInt(taskId);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformCallback
            public void onMovableIconShowOrHideDescriptions(boolean status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformCallback.DESCRIPTOR);
                    _data.writeBoolean(status);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformCallback
            public void notifyVivoFreeFormMinimizeStatus(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformCallback.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformCallback
            public void onVivoFreeformFocusChanged(int newFocusTaskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformCallback.DESCRIPTOR);
                    _data.writeInt(newFocusTaskId);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformCallback
            public void onVivoFreeformStateChanged(int action, VivoFreeformTaskInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformCallback.DESCRIPTOR);
                    _data.writeInt(action);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformCallback
            public void onVivoFreeformPersistenceMapChanged(List<Bundle> bundleList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformCallback.DESCRIPTOR);
                    _data.writeTypedList(bundleList, 0);
                    this.mRemote.transact(10, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformCallback
            public void onVivoFreeformToFront(int taskId, Bundle params) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoFreeformCallback.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(params, 0);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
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
