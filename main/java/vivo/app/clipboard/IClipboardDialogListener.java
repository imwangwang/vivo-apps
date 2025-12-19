package vivo.app.clipboard;

import android.content.ClipData;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;

/* loaded from: classes5.dex */
public interface IClipboardDialogListener extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.clipboard.IClipboardDialogListener";

    int getCursorIndex() throws RemoteException;

    CharSequence getTextContent() throws RemoteException;

    void setClipData(ClipData clipData) throws RemoteException;

    void setClipboardText(CharSequence charSequence) throws RemoteException;

    void setTextContent(CharSequence charSequence) throws RemoteException;

    void showInputMethod() throws RemoteException;

    public static class Default implements IClipboardDialogListener {
        @Override // vivo.app.clipboard.IClipboardDialogListener
        public void setClipboardText(CharSequence mText) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IClipboardDialogListener
        public CharSequence getTextContent() throws RemoteException {
            return null;
        }

        @Override // vivo.app.clipboard.IClipboardDialogListener
        public void setTextContent(CharSequence text) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IClipboardDialogListener
        public void showInputMethod() throws RemoteException {
        }

        @Override // vivo.app.clipboard.IClipboardDialogListener
        public int getCursorIndex() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.clipboard.IClipboardDialogListener
        public void setClipData(ClipData clipdata) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IClipboardDialogListener {
        static final int TRANSACTION_getCursorIndex = 5;
        static final int TRANSACTION_getTextContent = 2;
        static final int TRANSACTION_setClipData = 6;
        static final int TRANSACTION_setClipboardText = 1;
        static final int TRANSACTION_setTextContent = 3;
        static final int TRANSACTION_showInputMethod = 4;

        public Stub() {
            attachInterface(this, IClipboardDialogListener.DESCRIPTOR);
        }

        public static IClipboardDialogListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IClipboardDialogListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IClipboardDialogListener)) {
                return (IClipboardDialogListener) iin;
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
                    return "setClipboardText";
                case 2:
                    return "getTextContent";
                case 3:
                    return "setTextContent";
                case 4:
                    return "showInputMethod";
                case 5:
                    return "getCursorIndex";
                case 6:
                    return "setClipData";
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
                data.enforceInterface(IClipboardDialogListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IClipboardDialogListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    CharSequence _arg0 = (CharSequence) data.readTypedObject(TextUtils.CHAR_SEQUENCE_CREATOR);
                    data.enforceNoDataAvail();
                    setClipboardText(_arg0);
                    return true;
                case 2:
                    CharSequence _result = getTextContent();
                    reply.writeNoException();
                    if (_result != null) {
                        reply.writeInt(1);
                        TextUtils.writeToParcel(_result, reply, 1);
                    } else {
                        reply.writeInt(0);
                    }
                    return true;
                case 3:
                    CharSequence _arg02 = (CharSequence) data.readTypedObject(TextUtils.CHAR_SEQUENCE_CREATOR);
                    data.enforceNoDataAvail();
                    setTextContent(_arg02);
                    return true;
                case 4:
                    showInputMethod();
                    return true;
                case 5:
                    int _result2 = getCursorIndex();
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 6:
                    ClipData _arg03 = (ClipData) data.readTypedObject(ClipData.CREATOR);
                    data.enforceNoDataAvail();
                    setClipData(_arg03);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IClipboardDialogListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IClipboardDialogListener.DESCRIPTOR;
            }

            @Override // vivo.app.clipboard.IClipboardDialogListener
            public void setClipboardText(CharSequence mText) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IClipboardDialogListener.DESCRIPTOR);
                    if (mText != null) {
                        _data.writeInt(1);
                        TextUtils.writeToParcel(mText, _data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IClipboardDialogListener
            public CharSequence getTextContent() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IClipboardDialogListener.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    CharSequence _result = (CharSequence) _reply.readTypedObject(TextUtils.CHAR_SEQUENCE_CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IClipboardDialogListener
            public void setTextContent(CharSequence text) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IClipboardDialogListener.DESCRIPTOR);
                    if (text != null) {
                        _data.writeInt(1);
                        TextUtils.writeToParcel(text, _data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IClipboardDialogListener
            public void showInputMethod() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IClipboardDialogListener.DESCRIPTOR);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IClipboardDialogListener
            public int getCursorIndex() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IClipboardDialogListener.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IClipboardDialogListener
            public void setClipData(ClipData clipdata) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IClipboardDialogListener.DESCRIPTOR);
                    _data.writeTypedObject(clipdata, 0);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 5;
        }
    }
}
