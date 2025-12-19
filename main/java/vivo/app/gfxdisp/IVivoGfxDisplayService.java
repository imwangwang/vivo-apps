package vivo.app.gfxdisp;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface IVivoGfxDisplayService extends IInterface {
    boolean getDDCList(int i, Parcel parcel) throws RemoteException;

    boolean getDDCList(Parcel parcel) throws RemoteException;

    boolean isInDdcList(String str, Parcel parcel) throws RemoteException;

    void killBackgroundApps(Parcel parcel) throws RemoteException;

    void updateDDCList(int i, Parcel parcel) throws RemoteException;

    void updateDDCList(Parcel parcel) throws RemoteException;

    public static abstract class Stub extends Binder implements IVivoGfxDisplayService {
        private static final String DESCRIPTOR = "vivo.app.gfxdisp.IVivoGfxDisplayService";
        static final int TRANSACTION_GET_DDC_LIST = 2;
        static final int TRANSACTION_GET_DDC_LIST_REASON = 4;
        static final int TRANSACTION_IS_IN_DDC_LIST = 5;
        static final int TRANSACTION_KILL_BACKGROUND_APPS = 6;
        static final int TRANSACTION_UPDATE_DDC_LIST = 1;
        static final int TRANSACTION_UPDATE_DDC_LIST_REASON = 3;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IVivoGfxDisplayService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoGfxDisplayService)) {
                return (IVivoGfxDisplayService) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            int callingUid = Binder.getCallingUid();
            if (callingUid > 9999) {
                return false;
            }
            switch (code) {
                case 1:
                    data.enforceInterface(DESCRIPTOR);
                    reply.writeNoException();
                    updateDDCList(data);
                    return true;
                case 2:
                    data.enforceInterface(DESCRIPTOR);
                    reply.writeNoException();
                    getDDCList(reply);
                    return true;
                case 3:
                    data.enforceInterface(DESCRIPTOR);
                    int reason = data.readInt();
                    reply.writeNoException();
                    updateDDCList(reason, data);
                    return true;
                case 4:
                    data.enforceInterface(DESCRIPTOR);
                    int reason2 = data.readInt();
                    reply.writeNoException();
                    getDDCList(reason2, reply);
                    return true;
                case 5:
                    data.enforceInterface(DESCRIPTOR);
                    String pkgName = data.readString();
                    reply.writeNoException();
                    isInDdcList(pkgName, reply);
                    return true;
                case 6:
                    reply.writeNoException();
                    killBackgroundApps(reply);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoGfxDisplayService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // vivo.app.gfxdisp.IVivoGfxDisplayService
            public void updateDDCList(Parcel data) throws RemoteException {
            }

            @Override // vivo.app.gfxdisp.IVivoGfxDisplayService
            public boolean getDDCList(Parcel reply) throws RemoteException {
                return false;
            }

            @Override // vivo.app.gfxdisp.IVivoGfxDisplayService
            public void updateDDCList(int reason, Parcel data) throws RemoteException {
            }

            @Override // vivo.app.gfxdisp.IVivoGfxDisplayService
            public boolean getDDCList(int reason, Parcel reply) throws RemoteException {
                return false;
            }

            @Override // vivo.app.gfxdisp.IVivoGfxDisplayService
            public boolean isInDdcList(String pkgName, Parcel reply) throws RemoteException {
                return false;
            }

            @Override // vivo.app.gfxdisp.IVivoGfxDisplayService
            public void killBackgroundApps(Parcel reply) throws RemoteException {
            }
        }
    }
}
