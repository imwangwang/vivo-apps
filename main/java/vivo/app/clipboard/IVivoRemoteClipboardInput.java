package vivo.app.clipboard;

import android.content.ClipData;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputContentInfo;
import com.android.internal.infra.AndroidFuture;

/* loaded from: classes5.dex */
public interface IVivoRemoteClipboardInput extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.clipboard.IVivoRemoteClipboardInput";

    void closeClipboardInput() throws RemoteException;

    void commitClipData(ClipData clipData, int i) throws RemoteException;

    void commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) throws RemoteException;

    void commitText(CharSequence charSequence, int i) throws RemoteException;

    void getExtractedText(ExtractedTextRequest extractedTextRequest, int i, AndroidFuture androidFuture) throws RemoteException;

    void performContextMenuAction(int i) throws RemoteException;

    void setSelection(int i, int i2) throws RemoteException;

    void showClipboardInputAfterVerify() throws RemoteException;

    public static class Default implements IVivoRemoteClipboardInput {
        @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
        public void commitText(CharSequence text, int newCursorPosition) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
        public void commitContent(InputContentInfo inputContentInfo, int flags, Bundle opts) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
        public void commitClipData(ClipData clipData, int flags) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
        public void closeClipboardInput() throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
        public void getExtractedText(ExtractedTextRequest req, int flags, AndroidFuture future) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
        public void setSelection(int start, int end) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
        public void performContextMenuAction(int id) throws RemoteException {
        }

        @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
        public void showClipboardInputAfterVerify() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoRemoteClipboardInput {
        static final int TRANSACTION_closeClipboardInput = 4;
        static final int TRANSACTION_commitClipData = 3;
        static final int TRANSACTION_commitContent = 2;
        static final int TRANSACTION_commitText = 1;
        static final int TRANSACTION_getExtractedText = 5;
        static final int TRANSACTION_performContextMenuAction = 7;
        static final int TRANSACTION_setSelection = 6;
        static final int TRANSACTION_showClipboardInputAfterVerify = 8;

        public Stub() {
            attachInterface(this, IVivoRemoteClipboardInput.DESCRIPTOR);
        }

        public static IVivoRemoteClipboardInput asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoRemoteClipboardInput.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoRemoteClipboardInput)) {
                return (IVivoRemoteClipboardInput) iin;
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
                    return "commitText";
                case 2:
                    return "commitContent";
                case 3:
                    return "commitClipData";
                case 4:
                    return "closeClipboardInput";
                case 5:
                    return "getExtractedText";
                case 6:
                    return "setSelection";
                case 7:
                    return "performContextMenuAction";
                case 8:
                    return "showClipboardInputAfterVerify";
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
                data.enforceInterface(IVivoRemoteClipboardInput.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoRemoteClipboardInput.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    CharSequence _arg0 = (CharSequence) data.readTypedObject(TextUtils.CHAR_SEQUENCE_CREATOR);
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    commitText(_arg0, _arg1);
                    return true;
                case 2:
                    InputContentInfo _arg02 = (InputContentInfo) data.readTypedObject(InputContentInfo.CREATOR);
                    int _arg12 = data.readInt();
                    Bundle _arg2 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    commitContent(_arg02, _arg12, _arg2);
                    return true;
                case 3:
                    ClipData _arg03 = (ClipData) data.readTypedObject(ClipData.CREATOR);
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    commitClipData(_arg03, _arg13);
                    return true;
                case 4:
                    closeClipboardInput();
                    return true;
                case 5:
                    ExtractedTextRequest _arg04 = (ExtractedTextRequest) data.readTypedObject(ExtractedTextRequest.CREATOR);
                    int _arg14 = data.readInt();
                    AndroidFuture _arg22 = (AndroidFuture) data.readTypedObject(AndroidFuture.CREATOR);
                    data.enforceNoDataAvail();
                    getExtractedText(_arg04, _arg14, _arg22);
                    return true;
                case 6:
                    int _arg05 = data.readInt();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    setSelection(_arg05, _arg15);
                    return true;
                case 7:
                    int _arg06 = data.readInt();
                    data.enforceNoDataAvail();
                    performContextMenuAction(_arg06);
                    return true;
                case 8:
                    showClipboardInputAfterVerify();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoRemoteClipboardInput {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoRemoteClipboardInput.DESCRIPTOR;
            }

            @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
            public void commitText(CharSequence text, int newCursorPosition) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoRemoteClipboardInput.DESCRIPTOR);
                    if (text != null) {
                        _data.writeInt(1);
                        TextUtils.writeToParcel(text, _data, 0);
                    } else {
                        _data.writeInt(0);
                    }
                    _data.writeInt(newCursorPosition);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
            public void commitContent(InputContentInfo inputContentInfo, int flags, Bundle opts) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoRemoteClipboardInput.DESCRIPTOR);
                    _data.writeTypedObject(inputContentInfo, 0);
                    _data.writeInt(flags);
                    _data.writeTypedObject(opts, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
            public void commitClipData(ClipData clipData, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoRemoteClipboardInput.DESCRIPTOR);
                    _data.writeTypedObject(clipData, 0);
                    _data.writeInt(flags);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
            public void closeClipboardInput() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoRemoteClipboardInput.DESCRIPTOR);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
            public void getExtractedText(ExtractedTextRequest req, int flags, AndroidFuture future) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoRemoteClipboardInput.DESCRIPTOR);
                    _data.writeTypedObject(req, 0);
                    _data.writeInt(flags);
                    _data.writeTypedObject(future, 0);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
            public void setSelection(int start, int end) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoRemoteClipboardInput.DESCRIPTOR);
                    _data.writeInt(start);
                    _data.writeInt(end);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
            public void performContextMenuAction(int id) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoRemoteClipboardInput.DESCRIPTOR);
                    _data.writeInt(id);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // vivo.app.clipboard.IVivoRemoteClipboardInput
            public void showClipboardInputAfterVerify() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IVivoRemoteClipboardInput.DESCRIPTOR);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 7;
        }
    }
}
