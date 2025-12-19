package android.view;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.IInputFilter;
import android.view.IInputFilterHost;

/* loaded from: classes4.dex */
public interface IVivoHoverInputFilter extends IInterface {
    public static final String DESCRIPTOR = "android.view.IVivoHoverInputFilter";

    void filterInputEvent(IInputFilter iInputFilter, InputEvent inputEvent, int i) throws RemoteException;

    void install(IInputFilterHost iInputFilterHost) throws RemoteException;

    void uninstall() throws RemoteException;

    public static class Default implements IVivoHoverInputFilter {
        @Override // android.view.IVivoHoverInputFilter
        public void install(IInputFilterHost host) throws RemoteException {
        }

        @Override // android.view.IVivoHoverInputFilter
        public void uninstall() throws RemoteException {
        }

        @Override // android.view.IVivoHoverInputFilter
        public void filterInputEvent(IInputFilter inputFilter, InputEvent event, int policyFlags) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoHoverInputFilter {
        static final int TRANSACTION_filterInputEvent = 3;
        static final int TRANSACTION_install = 1;
        static final int TRANSACTION_uninstall = 2;

        public Stub() {
            attachInterface(this, IVivoHoverInputFilter.DESCRIPTOR);
        }

        public static IVivoHoverInputFilter asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoHoverInputFilter.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoHoverInputFilter)) {
                return (IVivoHoverInputFilter) iin;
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
                    return "install";
                case 2:
                    return "uninstall";
                case 3:
                    return "filterInputEvent";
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
                data.enforceInterface(IVivoHoverInputFilter.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoHoverInputFilter.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IInputFilterHost _arg0 = IInputFilterHost.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    install(_arg0);
                    return true;
                case 2:
                    uninstall();
                    return true;
                case 3:
                    IInputFilter _arg02 = IInputFilter.Stub.asInterface(data.readStrongBinder());
                    InputEvent _arg1 = (InputEvent) data.readTypedObject(InputEvent.CREATOR);
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    filterInputEvent(_arg02, _arg1, _arg2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoHoverInputFilter {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoHoverInputFilter.DESCRIPTOR;
            }

            @Override // android.view.IVivoHoverInputFilter
            public void install(IInputFilterHost host) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoHoverInputFilter.DESCRIPTOR);
                    _data.writeStrongInterface(host);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IVivoHoverInputFilter
            public void uninstall() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoHoverInputFilter.DESCRIPTOR);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IVivoHoverInputFilter
            public void filterInputEvent(IInputFilter inputFilter, InputEvent event, int policyFlags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoHoverInputFilter.DESCRIPTOR);
                    _data.writeStrongInterface(inputFilter);
                    _data.writeTypedObject(event, 0);
                    _data.writeInt(policyFlags);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 2;
        }
    }
}
