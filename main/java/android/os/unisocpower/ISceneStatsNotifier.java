package android.os.unisocpower;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public interface ISceneStatsNotifier extends IInterface {
    public static final String DESCRIPTOR = "android.os.unisocpower.ISceneStatsNotifier";

    void onNotifySceneStats(Scene scene) throws RemoteException;

    public static class Default implements ISceneStatsNotifier {
        @Override // android.os.unisocpower.ISceneStatsNotifier
        public void onNotifySceneStats(Scene scene) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ISceneStatsNotifier {
        static final int TRANSACTION_onNotifySceneStats = 1;

        public Stub() {
            attachInterface(this, ISceneStatsNotifier.DESCRIPTOR);
        }

        public static ISceneStatsNotifier asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISceneStatsNotifier.DESCRIPTOR);
            if (iin != null && (iin instanceof ISceneStatsNotifier)) {
                return (ISceneStatsNotifier) iin;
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
                    return "onNotifySceneStats";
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
                data.enforceInterface(ISceneStatsNotifier.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISceneStatsNotifier.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Scene _arg0 = (Scene) data.readTypedObject(Scene.CREATOR);
                    data.enforceNoDataAvail();
                    onNotifySceneStats(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ISceneStatsNotifier {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISceneStatsNotifier.DESCRIPTOR;
            }

            @Override // android.os.unisocpower.ISceneStatsNotifier
            public void onNotifySceneStats(Scene scene) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ISceneStatsNotifier.DESCRIPTOR);
                    _data.writeTypedObject(scene, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 0;
        }
    }
}
