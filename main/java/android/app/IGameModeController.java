package android.app;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes.dex */
public interface IGameModeController extends IInterface {
    public static final String DESCRIPTOR = "android.app.IGameModeController";

    void activityColdStarting(Intent intent, String str, Bundle bundle) throws RemoteException;

    void activityScreenshot(ComponentName componentName) throws RemoteException;

    public static class Default implements IGameModeController {
        @Override // android.app.IGameModeController
        public void activityColdStarting(Intent intent, String pkg, Bundle options) throws RemoteException {
        }

        @Override // android.app.IGameModeController
        public void activityScreenshot(ComponentName pkg) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IGameModeController {
        static final int TRANSACTION_activityColdStarting = 1;
        static final int TRANSACTION_activityScreenshot = 2;

        public Stub() {
            attachInterface(this, IGameModeController.DESCRIPTOR);
        }

        public static IGameModeController asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IGameModeController.DESCRIPTOR);
            if (iin != null && (iin instanceof IGameModeController)) {
                return (IGameModeController) iin;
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
                    return "activityColdStarting";
                case 2:
                    return "activityScreenshot";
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
                data.enforceInterface(IGameModeController.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGameModeController.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Intent _arg0 = (Intent) data.readTypedObject(Intent.CREATOR);
                    String _arg1 = data.readString();
                    Bundle _arg2 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    activityColdStarting(_arg0, _arg1, _arg2);
                    return true;
                case 2:
                    ComponentName _arg02 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    data.enforceNoDataAvail();
                    activityScreenshot(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IGameModeController {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGameModeController.DESCRIPTOR;
            }

            @Override // android.app.IGameModeController
            public void activityColdStarting(Intent intent, String pkg, Bundle options) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IGameModeController.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeString(pkg);
                    _data.writeTypedObject(options, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.IGameModeController
            public void activityScreenshot(ComponentName pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IGameModeController.DESCRIPTOR);
                    _data.writeTypedObject(pkg, 0);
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
