package vivo.app.vivoscreenshot;

import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import vivo.app.vivoscreenshot.IVivoScreenshotClient;

/* loaded from: classes5.dex */
public interface IVivoScreenshotManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivoscreenshot.IVivoScreenshotManager";

    boolean bindConnection(IVivoScreenshotClient iVivoScreenshotClient, int i) throws RemoteException;

    void deliverWindows(Rect[] rectArr) throws RemoteException;

    String getWindowName() throws RemoteException;

    boolean longScreenShot(int i, boolean z) throws RemoteException;

    void setForceMoveDis(int i, float f) throws RemoteException;

    void setForceStartPos(int i, int i2) throws RemoteException;

    void setIsEndEnable(boolean z) throws RemoteException;

    void setKeepTouchStartY(boolean z) throws RemoteException;

    void setListenToBottomSettings() throws RemoteException;

    void setStopDrawEnable(boolean z) throws RemoteException;

    void setWaitTimeForCallBack(long j) throws RemoteException;

    void setXOffsetEnable(boolean z) throws RemoteException;

    void stopDispatchTouchEvent(boolean z) throws RemoteException;

    public static class Default implements IVivoScreenshotManager {
        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public boolean bindConnection(IVivoScreenshotClient binder, int displayId) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public String getWindowName() throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public void setXOffsetEnable(boolean enable) throws RemoteException {
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public void setIsEndEnable(boolean enable) throws RemoteException {
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public void setStopDrawEnable(boolean enable) throws RemoteException {
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public void setForceMoveDis(int dis, float percent) throws RemoteException {
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public void setForceStartPos(int x, int y) throws RemoteException {
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public void setKeepTouchStartY(boolean keepTouchStartY) throws RemoteException {
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public void setWaitTimeForCallBack(long time) throws RemoteException {
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public void setListenToBottomSettings() throws RemoteException {
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public void deliverWindows(Rect[] window) throws RemoteException {
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public boolean longScreenShot(int command, boolean bool) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
        public void stopDispatchTouchEvent(boolean stop) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoScreenshotManager {
        static final int TRANSACTION_bindConnection = 1;
        static final int TRANSACTION_deliverWindows = 11;
        static final int TRANSACTION_getWindowName = 2;
        static final int TRANSACTION_longScreenShot = 12;
        static final int TRANSACTION_setForceMoveDis = 6;
        static final int TRANSACTION_setForceStartPos = 7;
        static final int TRANSACTION_setIsEndEnable = 4;
        static final int TRANSACTION_setKeepTouchStartY = 8;
        static final int TRANSACTION_setListenToBottomSettings = 10;
        static final int TRANSACTION_setStopDrawEnable = 5;
        static final int TRANSACTION_setWaitTimeForCallBack = 9;
        static final int TRANSACTION_setXOffsetEnable = 3;
        static final int TRANSACTION_stopDispatchTouchEvent = 13;

        public Stub() {
            attachInterface(this, IVivoScreenshotManager.DESCRIPTOR);
        }

        public static IVivoScreenshotManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoScreenshotManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoScreenshotManager)) {
                return (IVivoScreenshotManager) iin;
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
                    return "bindConnection";
                case 2:
                    return "getWindowName";
                case 3:
                    return "setXOffsetEnable";
                case 4:
                    return "setIsEndEnable";
                case 5:
                    return "setStopDrawEnable";
                case 6:
                    return "setForceMoveDis";
                case 7:
                    return "setForceStartPos";
                case 8:
                    return "setKeepTouchStartY";
                case 9:
                    return "setWaitTimeForCallBack";
                case 10:
                    return "setListenToBottomSettings";
                case 11:
                    return "deliverWindows";
                case 12:
                    return "longScreenShot";
                case 13:
                    return "stopDispatchTouchEvent";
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
                data.enforceInterface(IVivoScreenshotManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoScreenshotManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IVivoScreenshotClient _arg0 = IVivoScreenshotClient.Stub.asInterface(data.readStrongBinder());
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result = bindConnection(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    String _result2 = getWindowName();
                    reply.writeNoException();
                    reply.writeString(_result2);
                    return true;
                case 3:
                    boolean _arg02 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setXOffsetEnable(_arg02);
                    reply.writeNoException();
                    return true;
                case 4:
                    boolean _arg03 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setIsEndEnable(_arg03);
                    reply.writeNoException();
                    return true;
                case 5:
                    boolean _arg04 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setStopDrawEnable(_arg04);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg05 = data.readInt();
                    float _arg12 = data.readFloat();
                    data.enforceNoDataAvail();
                    setForceMoveDis(_arg05, _arg12);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg06 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    setForceStartPos(_arg06, _arg13);
                    reply.writeNoException();
                    return true;
                case 8:
                    boolean _arg07 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setKeepTouchStartY(_arg07);
                    reply.writeNoException();
                    return true;
                case 9:
                    long _arg08 = data.readLong();
                    data.enforceNoDataAvail();
                    setWaitTimeForCallBack(_arg08);
                    reply.writeNoException();
                    return true;
                case 10:
                    setListenToBottomSettings();
                    reply.writeNoException();
                    return true;
                case 11:
                    Rect[] _arg09 = (Rect[]) data.createTypedArray(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    deliverWindows(_arg09);
                    return true;
                case 12:
                    int _arg010 = data.readInt();
                    boolean _arg14 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result3 = longScreenShot(_arg010, _arg14);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 13:
                    boolean _arg011 = data.readBoolean();
                    data.enforceNoDataAvail();
                    stopDispatchTouchEvent(_arg011);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoScreenshotManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoScreenshotManager.DESCRIPTOR;
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public boolean bindConnection(IVivoScreenshotClient binder, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    _data.writeStrongInterface(binder);
                    _data.writeInt(displayId);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public String getWindowName() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public void setXOffsetEnable(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public void setIsEndEnable(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public void setStopDrawEnable(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public void setForceMoveDis(int dis, float percent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    _data.writeInt(dis);
                    _data.writeFloat(percent);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public void setForceStartPos(int x, int y) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    _data.writeInt(x);
                    _data.writeInt(y);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public void setKeepTouchStartY(boolean keepTouchStartY) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    _data.writeBoolean(keepTouchStartY);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public void setWaitTimeForCallBack(long time) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    _data.writeLong(time);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public void setListenToBottomSettings() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public void deliverWindows(Rect[] window) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    _data.writeTypedArray(window, 0);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public boolean longScreenShot(int command, boolean bool) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    _data.writeInt(command);
                    _data.writeBoolean(bool);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivoscreenshot.IVivoScreenshotManager
            public void stopDispatchTouchEvent(boolean stop) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoScreenshotManager.DESCRIPTOR);
                    _data.writeBoolean(stop);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 12;
        }
    }
}
