package android.hardware.display;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes2.dex */
public interface IVivoDisplayStateServiceCallback extends IInterface {
    public static final String DESCRIPTOR = "android.hardware.display.IVivoDisplayStateServiceCallback";

    void onDisplayContentEvent(int i, boolean z, String str, boolean z2) throws RemoteException;

    void onListenerRegistered(List<VivoDisplayModule> list, List<VivoDisplayModule> list2) throws RemoteException;

    public static class Default implements IVivoDisplayStateServiceCallback {
        @Override // android.hardware.display.IVivoDisplayStateServiceCallback
        public void onDisplayContentEvent(int displayId, boolean globalVisible, String module, boolean moduleVisible) throws RemoteException {
        }

        @Override // android.hardware.display.IVivoDisplayStateServiceCallback
        public void onListenerRegistered(List<VivoDisplayModule> primaryDisplayContent, List<VivoDisplayModule> secondaryDisplayContent) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoDisplayStateServiceCallback {
        static final int TRANSACTION_onDisplayContentEvent = 1;
        static final int TRANSACTION_onListenerRegistered = 2;

        public Stub() {
            attachInterface(this, IVivoDisplayStateServiceCallback.DESCRIPTOR);
        }

        public static IVivoDisplayStateServiceCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoDisplayStateServiceCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoDisplayStateServiceCallback)) {
                return (IVivoDisplayStateServiceCallback) iin;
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
                    return "onDisplayContentEvent";
                case 2:
                    return "onListenerRegistered";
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
                data.enforceInterface(IVivoDisplayStateServiceCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoDisplayStateServiceCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    boolean _arg1 = data.readBoolean();
                    String _arg2 = data.readString();
                    boolean _arg3 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onDisplayContentEvent(_arg0, _arg1, _arg2, _arg3);
                    return true;
                case 2:
                    List<VivoDisplayModule> _arg02 = data.createTypedArrayList(VivoDisplayModule.CREATOR);
                    List<VivoDisplayModule> _arg12 = data.createTypedArrayList(VivoDisplayModule.CREATOR);
                    data.enforceNoDataAvail();
                    onListenerRegistered(_arg02, _arg12);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoDisplayStateServiceCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoDisplayStateServiceCallback.DESCRIPTOR;
            }

            @Override // android.hardware.display.IVivoDisplayStateServiceCallback
            public void onDisplayContentEvent(int displayId, boolean globalVisible, String module, boolean moduleVisible) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDisplayStateServiceCallback.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(globalVisible);
                    _data.writeString(module);
                    _data.writeBoolean(moduleVisible);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IVivoDisplayStateServiceCallback
            public void onListenerRegistered(List<VivoDisplayModule> primaryDisplayContent, List<VivoDisplayModule> secondaryDisplayContent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDisplayStateServiceCallback.DESCRIPTOR);
                    _data.writeTypedList(primaryDisplayContent, 0);
                    _data.writeTypedList(secondaryDisplayContent, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 1;
        }
    }
}
