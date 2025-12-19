package android.view;

import android.app.ActivityManager;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.IRecentsAnimationController;
import android.window.TaskSnapshot;

/* loaded from: classes4.dex */
public interface IRecentsAnimationRunner extends IInterface {
    void activityStarting(Intent intent) throws RemoteException;

    void moveTaskLeash(boolean z, ActivityManager.RunningTaskInfo runningTaskInfo, Intent intent, int i) throws RemoteException;

    void notifyInterceptKeyEvent(KeyEvent keyEvent) throws RemoteException;

    void notifyTaskLeashNotComing(Intent intent, boolean z) throws RemoteException;

    void onAnimationCanceled(int[] iArr, TaskSnapshot[] taskSnapshotArr) throws RemoteException;

    void onAnimationFinished() throws RemoteException;

    void onAnimationStart(IRecentsAnimationController iRecentsAnimationController, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, Rect rect, Rect rect2, Bundle bundle) throws RemoteException;

    void onTasksAppeared(RemoteAnimationTarget[] remoteAnimationTargetArr) throws RemoteException;

    public static class Default implements IRecentsAnimationRunner {
        @Override // android.view.IRecentsAnimationRunner
        public void onAnimationCanceled(int[] taskIds, TaskSnapshot[] taskSnapshots) throws RemoteException {
        }

        @Override // android.view.IRecentsAnimationRunner
        public void onAnimationStart(IRecentsAnimationController controller, RemoteAnimationTarget[] apps, RemoteAnimationTarget[] wallpapers, Rect homeContentInsets, Rect minimizedHomeBounds, Bundle extras) throws RemoteException {
        }

        @Override // android.view.IRecentsAnimationRunner
        public void onTasksAppeared(RemoteAnimationTarget[] app) throws RemoteException {
        }

        @Override // android.view.IRecentsAnimationRunner
        public void notifyInterceptKeyEvent(KeyEvent keyEvent) throws RemoteException {
        }

        @Override // android.view.IRecentsAnimationRunner
        public void onAnimationFinished() throws RemoteException {
        }

        @Override // android.view.IRecentsAnimationRunner
        public void moveTaskLeash(boolean toTop, ActivityManager.RunningTaskInfo taskInfo, Intent intent, int action) throws RemoteException {
        }

        @Override // android.view.IRecentsAnimationRunner
        public void activityStarting(Intent intent) throws RemoteException {
        }

        @Override // android.view.IRecentsAnimationRunner
        public void notifyTaskLeashNotComing(Intent intent, boolean forceEndWaiting) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IRecentsAnimationRunner {
        public static final String DESCRIPTOR = "android.view.IRecentsAnimationRunner";
        static final int TRANSACTION_activityStarting = 8;
        static final int TRANSACTION_moveTaskLeash = 7;
        static final int TRANSACTION_notifyInterceptKeyEvent = 5;
        static final int TRANSACTION_notifyTaskLeashNotComing = 9;
        static final int TRANSACTION_onAnimationCanceled = 2;
        static final int TRANSACTION_onAnimationFinished = 6;
        static final int TRANSACTION_onAnimationStart = 3;
        static final int TRANSACTION_onTasksAppeared = 4;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IRecentsAnimationRunner asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IRecentsAnimationRunner)) {
                return (IRecentsAnimationRunner) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 2:
                    return "onAnimationCanceled";
                case 3:
                    return "onAnimationStart";
                case 4:
                    return "onTasksAppeared";
                case 5:
                    return "notifyInterceptKeyEvent";
                case 6:
                    return "onAnimationFinished";
                case 7:
                    return "moveTaskLeash";
                case 8:
                    return "activityStarting";
                case 9:
                    return "notifyTaskLeashNotComing";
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
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 2:
                    int[] _arg0 = data.createIntArray();
                    TaskSnapshot[] _arg1 = (TaskSnapshot[]) data.createTypedArray(TaskSnapshot.CREATOR);
                    data.enforceNoDataAvail();
                    onAnimationCanceled(_arg0, _arg1);
                    return true;
                case 3:
                    IRecentsAnimationController _arg02 = IRecentsAnimationController.Stub.asInterface(data.readStrongBinder());
                    RemoteAnimationTarget[] _arg12 = (RemoteAnimationTarget[]) data.createTypedArray(RemoteAnimationTarget.CREATOR);
                    RemoteAnimationTarget[] _arg2 = (RemoteAnimationTarget[]) data.createTypedArray(RemoteAnimationTarget.CREATOR);
                    Rect _arg3 = (Rect) data.readTypedObject(Rect.CREATOR);
                    Rect _arg4 = (Rect) data.readTypedObject(Rect.CREATOR);
                    Bundle _arg5 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onAnimationStart(_arg02, _arg12, _arg2, _arg3, _arg4, _arg5);
                    return true;
                case 4:
                    RemoteAnimationTarget[] _arg03 = (RemoteAnimationTarget[]) data.createTypedArray(RemoteAnimationTarget.CREATOR);
                    data.enforceNoDataAvail();
                    onTasksAppeared(_arg03);
                    return true;
                case 5:
                    KeyEvent _arg04 = (KeyEvent) data.readTypedObject(KeyEvent.CREATOR);
                    data.enforceNoDataAvail();
                    notifyInterceptKeyEvent(_arg04);
                    return true;
                case 6:
                    onAnimationFinished();
                    return true;
                case 7:
                    boolean _arg05 = data.readBoolean();
                    ActivityManager.RunningTaskInfo _arg13 = (ActivityManager.RunningTaskInfo) data.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    Intent _arg22 = (Intent) data.readTypedObject(Intent.CREATOR);
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    moveTaskLeash(_arg05, _arg13, _arg22, _arg32);
                    return true;
                case 8:
                    Intent _arg06 = (Intent) data.readTypedObject(Intent.CREATOR);
                    data.enforceNoDataAvail();
                    activityStarting(_arg06);
                    return true;
                case 9:
                    Intent _arg07 = (Intent) data.readTypedObject(Intent.CREATOR);
                    boolean _arg14 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyTaskLeashNotComing(_arg07, _arg14);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IRecentsAnimationRunner {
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

            @Override // android.view.IRecentsAnimationRunner
            public void onAnimationCanceled(int[] taskIds, TaskSnapshot[] taskSnapshots) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(taskIds);
                    _data.writeTypedArray(taskSnapshots, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IRecentsAnimationRunner
            public void onAnimationStart(IRecentsAnimationController controller, RemoteAnimationTarget[] apps, RemoteAnimationTarget[] wallpapers, Rect homeContentInsets, Rect minimizedHomeBounds, Bundle extras) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(controller);
                    _data.writeTypedArray(apps, 0);
                    _data.writeTypedArray(wallpapers, 0);
                    _data.writeTypedObject(homeContentInsets, 0);
                    _data.writeTypedObject(minimizedHomeBounds, 0);
                    _data.writeTypedObject(extras, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IRecentsAnimationRunner
            public void onTasksAppeared(RemoteAnimationTarget[] app) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedArray(app, 0);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IRecentsAnimationRunner
            public void notifyInterceptKeyEvent(KeyEvent keyEvent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(keyEvent, 0);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IRecentsAnimationRunner
            public void onAnimationFinished() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IRecentsAnimationRunner
            public void moveTaskLeash(boolean toTop, ActivityManager.RunningTaskInfo taskInfo, Intent intent, int action) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(toTop);
                    _data.writeTypedObject(taskInfo, 0);
                    _data.writeTypedObject(intent, 0);
                    _data.writeInt(action);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IRecentsAnimationRunner
            public void activityStarting(Intent intent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.IRecentsAnimationRunner
            public void notifyTaskLeashNotComing(Intent intent, boolean forceEndWaiting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeBoolean(forceEndWaiting);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 8;
        }
    }
}
