package vivo.app.timezone;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: classes5.dex */
public interface ITZManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.timezone.ITZManager";

    List<String> getOnlineConfigurationData() throws RemoteException;

    String locationToTimeZone(double d, double d2) throws RemoteException;

    void plmnUpdateTimeZone(String str) throws RemoteException;

    public static class Default implements ITZManager {
        @Override // vivo.app.timezone.ITZManager
        public void plmnUpdateTimeZone(String timeZone) throws RemoteException {
        }

        @Override // vivo.app.timezone.ITZManager
        public String locationToTimeZone(double lat, double lon) throws RemoteException {
            return null;
        }

        @Override // vivo.app.timezone.ITZManager
        public List<String> getOnlineConfigurationData() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ITZManager {
        static final int TRANSACTION_getOnlineConfigurationData = 3;
        static final int TRANSACTION_locationToTimeZone = 2;
        static final int TRANSACTION_plmnUpdateTimeZone = 1;

        public Stub() {
            attachInterface(this, ITZManager.DESCRIPTOR);
        }

        public static ITZManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ITZManager.DESCRIPTOR);
            if (iin != null && (iin instanceof ITZManager)) {
                return (ITZManager) iin;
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
                    return "plmnUpdateTimeZone";
                case 2:
                    return "locationToTimeZone";
                case 3:
                    return "getOnlineConfigurationData";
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
                data.enforceInterface(ITZManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ITZManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    plmnUpdateTimeZone(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    double _arg02 = data.readDouble();
                    double _arg1 = data.readDouble();
                    data.enforceNoDataAvail();
                    String _result = locationToTimeZone(_arg02, _arg1);
                    reply.writeNoException();
                    reply.writeString(_result);
                    return true;
                case 3:
                    List<String> _result2 = getOnlineConfigurationData();
                    reply.writeNoException();
                    reply.writeStringList(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ITZManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITZManager.DESCRIPTOR;
            }

            @Override // vivo.app.timezone.ITZManager
            public void plmnUpdateTimeZone(String timeZone) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITZManager.DESCRIPTOR);
                    _data.writeString(timeZone);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.timezone.ITZManager
            public String locationToTimeZone(double lat, double lon) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITZManager.DESCRIPTOR);
                    _data.writeDouble(lat);
                    _data.writeDouble(lon);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.timezone.ITZManager
            public List<String> getOnlineConfigurationData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITZManager.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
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
