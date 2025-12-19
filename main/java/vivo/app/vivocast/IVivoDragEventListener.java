package vivo.app.vivocast;

import android.content.ClipData;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.inputmethod.CursorAnchorInfo;

/* loaded from: classes5.dex */
public interface IVivoDragEventListener extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivocast.IVivoDragEventListener";

    void customAction(Bundle bundle) throws RemoteException;

    void notifyClientReady(boolean z) throws RemoteException;

    void notifyCursorAnchorInfo(CursorAnchorInfo cursorAnchorInfo) throws RemoteException;

    void notifyDragResult(int i, boolean z, String str) throws RemoteException;

    void notifyDragStartedFromRemote(float f, float f2, ClipData clipData) throws RemoteException;

    void notifyDragState(int i, int i2, int i3, ClipData clipData) throws RemoteException;

    void notifyDropStartedFromRemote(int i, int i2, ClipData clipData) throws RemoteException;

    void notifyPrimaryClip(ClipData clipData) throws RemoteException;

    void notifyShouldHandleDrop(int i, int i2, ClipData clipData, boolean z) throws RemoteException;

    public static class Default implements IVivoDragEventListener {
        @Override // vivo.app.vivocast.IVivoDragEventListener
        public void notifyDragState(int what, int x, int y, ClipData data) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoDragEventListener
        public void notifyDragResult(int what, boolean result, String packageName) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoDragEventListener
        public void notifyDropStartedFromRemote(int x, int y, ClipData data) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoDragEventListener
        public void notifyShouldHandleDrop(int x, int y, ClipData data, boolean dropped) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoDragEventListener
        public void notifyPrimaryClip(ClipData data) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoDragEventListener
        public void notifyCursorAnchorInfo(CursorAnchorInfo info) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoDragEventListener
        public void notifyClientReady(boolean ready) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoDragEventListener
        public void customAction(Bundle data) throws RemoteException {
        }

        @Override // vivo.app.vivocast.IVivoDragEventListener
        public void notifyDragStartedFromRemote(float x, float y, ClipData data) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoDragEventListener {
        static final int TRANSACTION_customAction = 8;
        static final int TRANSACTION_notifyClientReady = 7;
        static final int TRANSACTION_notifyCursorAnchorInfo = 6;
        static final int TRANSACTION_notifyDragResult = 2;
        static final int TRANSACTION_notifyDragStartedFromRemote = 9;
        static final int TRANSACTION_notifyDragState = 1;
        static final int TRANSACTION_notifyDropStartedFromRemote = 3;
        static final int TRANSACTION_notifyPrimaryClip = 5;
        static final int TRANSACTION_notifyShouldHandleDrop = 4;

        public Stub() {
            attachInterface(this, IVivoDragEventListener.DESCRIPTOR);
        }

        public static IVivoDragEventListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoDragEventListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoDragEventListener)) {
                return (IVivoDragEventListener) iin;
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
                    return "notifyDragState";
                case 2:
                    return "notifyDragResult";
                case 3:
                    return "notifyDropStartedFromRemote";
                case 4:
                    return "notifyShouldHandleDrop";
                case 5:
                    return "notifyPrimaryClip";
                case 6:
                    return "notifyCursorAnchorInfo";
                case 7:
                    return "notifyClientReady";
                case 8:
                    return "customAction";
                case 9:
                    return "notifyDragStartedFromRemote";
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
                data.enforceInterface(IVivoDragEventListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoDragEventListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    ClipData _arg3 = (ClipData) data.readTypedObject(ClipData.CREATOR);
                    data.enforceNoDataAvail();
                    notifyDragState(_arg0, _arg1, _arg2, _arg3);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    boolean _arg12 = data.readBoolean();
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    notifyDragResult(_arg02, _arg12, _arg22);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    ClipData _arg23 = (ClipData) data.readTypedObject(ClipData.CREATOR);
                    data.enforceNoDataAvail();
                    notifyDropStartedFromRemote(_arg03, _arg13, _arg23);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg14 = data.readInt();
                    ClipData _arg24 = (ClipData) data.readTypedObject(ClipData.CREATOR);
                    boolean _arg32 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyShouldHandleDrop(_arg04, _arg14, _arg24, _arg32);
                    return true;
                case 5:
                    ClipData _arg05 = (ClipData) data.readTypedObject(ClipData.CREATOR);
                    data.enforceNoDataAvail();
                    notifyPrimaryClip(_arg05);
                    return true;
                case 6:
                    CursorAnchorInfo _arg06 = (CursorAnchorInfo) data.readTypedObject(CursorAnchorInfo.CREATOR);
                    data.enforceNoDataAvail();
                    notifyCursorAnchorInfo(_arg06);
                    return true;
                case 7:
                    boolean _arg07 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyClientReady(_arg07);
                    return true;
                case 8:
                    Bundle _arg08 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    customAction(_arg08);
                    return true;
                case 9:
                    float _arg09 = data.readFloat();
                    float _arg15 = data.readFloat();
                    ClipData _arg25 = (ClipData) data.readTypedObject(ClipData.CREATOR);
                    data.enforceNoDataAvail();
                    notifyDragStartedFromRemote(_arg09, _arg15, _arg25);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoDragEventListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoDragEventListener.DESCRIPTOR;
            }

            @Override // vivo.app.vivocast.IVivoDragEventListener
            public void notifyDragState(int what, int x, int y, ClipData data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDragEventListener.DESCRIPTOR);
                    _data.writeInt(what);
                    _data.writeInt(x);
                    _data.writeInt(y);
                    _data.writeTypedObject(data, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoDragEventListener
            public void notifyDragResult(int what, boolean result, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDragEventListener.DESCRIPTOR);
                    _data.writeInt(what);
                    _data.writeBoolean(result);
                    _data.writeString(packageName);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoDragEventListener
            public void notifyDropStartedFromRemote(int x, int y, ClipData data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDragEventListener.DESCRIPTOR);
                    _data.writeInt(x);
                    _data.writeInt(y);
                    _data.writeTypedObject(data, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoDragEventListener
            public void notifyShouldHandleDrop(int x, int y, ClipData data, boolean dropped) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDragEventListener.DESCRIPTOR);
                    _data.writeInt(x);
                    _data.writeInt(y);
                    _data.writeTypedObject(data, 0);
                    _data.writeBoolean(dropped);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoDragEventListener
            public void notifyPrimaryClip(ClipData data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDragEventListener.DESCRIPTOR);
                    _data.writeTypedObject(data, 0);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoDragEventListener
            public void notifyCursorAnchorInfo(CursorAnchorInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDragEventListener.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoDragEventListener
            public void notifyClientReady(boolean ready) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDragEventListener.DESCRIPTOR);
                    _data.writeBoolean(ready);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoDragEventListener
            public void customAction(Bundle data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDragEventListener.DESCRIPTOR);
                    _data.writeTypedObject(data, 0);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivocast.IVivoDragEventListener
            public void notifyDragStartedFromRemote(float x, float y, ClipData data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoDragEventListener.DESCRIPTOR);
                    _data.writeFloat(x);
                    _data.writeFloat(y);
                    _data.writeTypedObject(data, 0);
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
