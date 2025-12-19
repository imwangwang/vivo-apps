package vivo.app.vivofreeform;

import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import java.util.Map;
import vivo.app.vivofreeform.IVivoFreeformCallback;

/* loaded from: classes5.dex */
public interface IVivoFreeformManager extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.vivofreeform.IVivoFreeformManager";

    void enableVivoFreeformRuntime(boolean z, int i, float f) throws RemoteException;

    Rect getCurFocusWindowVisibleFrame() throws RemoteException;

    List<Bundle> getVisibleFreeFormDefaultInfo(Bundle bundle) throws RemoteException;

    void getVivoFreeFormPendingInfo(Bundle bundle) throws RemoteException;

    List<String> getVivoFreeformConfigList(int i) throws RemoteException;

    Bundle getVivoFreeformMiniWindowGuideInfo(IBinder iBinder) throws RemoteException;

    Bundle getVivoFreeformStatus(VivoFreeformEventInfo vivoFreeformEventInfo) throws RemoteException;

    boolean isAdjustedForLeftNavBar() throws RemoteException;

    boolean isFreeformWindowVisible() throws RemoteException;

    boolean isInVivoFreeformMode(IBinder iBinder) throws RemoteException;

    boolean isNavigationbarVisible() throws RemoteException;

    boolean isOverlayLandscapeAppWithoutChanel(String str) throws RemoteException;

    boolean isPinnedTaskExists() throws RemoteException;

    boolean isUnMinimizedVivoFreeformFromLauncher(int i) throws RemoteException;

    boolean isVivoFreeFormSupportsApp(String str) throws RemoteException;

    boolean isVivoFreeFormSupportsTask(int i) throws RemoteException;

    boolean isVivoFreeformMiniWindowMode(IBinder iBinder) throws RemoteException;

    boolean isVivoFreeformSupportBlackList() throws RemoteException;

    void onVivoFreeformEvent(VivoFreeformEventInfo vivoFreeformEventInfo) throws RemoteException;

    void registerVivoFreeformCallback(IVivoFreeformCallback iVivoFreeformCallback) throws RemoteException;

    void setFreeformDragResizeGuideState(boolean z) throws RemoteException;

    void setPendingMiniWindowMode(boolean z) throws RemoteException;

    void setUnMinimizedVivoFreeformFromLauncher(int i, boolean z) throws RemoteException;

    void setVivoFreeformMiniWindowGuideInfo(IBinder iBinder, Bundle bundle) throws RemoteException;

    void setVivoFreeformMiniWindowMode(IBinder iBinder, String str, String str2, int i, boolean z) throws RemoteException;

    void unRegisterVivoFreeformCallback(IVivoFreeformCallback iVivoFreeformCallback) throws RemoteException;

    void updateFreeFormScaleFromPending(int i) throws RemoteException;

    void updateGameCubeDataFreeform(List<String> list) throws RemoteException;

    void updateVivoFreeformConfig(Map map) throws RemoteException;

    public static class Default implements IVivoFreeformManager {
        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void onVivoFreeformEvent(VivoFreeformEventInfo eventInfo) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void registerVivoFreeformCallback(IVivoFreeformCallback callback) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void unRegisterVivoFreeformCallback(IVivoFreeformCallback callback) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public List<String> getVivoFreeformConfigList(int type) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public boolean isInVivoFreeformMode(IBinder token) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void updateVivoFreeformConfig(Map configsMap) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void enableVivoFreeformRuntime(boolean enable, int pendingType, float pendingFreeformScale) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public boolean isVivoFreeformSupportBlackList() throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public boolean isOverlayLandscapeAppWithoutChanel(String packageName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public boolean isVivoFreeformMiniWindowMode(IBinder token) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void setVivoFreeformMiniWindowMode(IBinder token, String activityName, String packageName, int taskId, boolean freeformMiniWindowMode) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public Bundle getVivoFreeformMiniWindowGuideInfo(IBinder token) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void setVivoFreeformMiniWindowGuideInfo(IBinder token, Bundle bundle) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void updateFreeFormScaleFromPending(int taskId) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public boolean isPinnedTaskExists() throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public boolean isVivoFreeFormSupportsApp(String packageName) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public boolean isUnMinimizedVivoFreeformFromLauncher(int taskId) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void setUnMinimizedVivoFreeformFromLauncher(int taskId, boolean isFromLauncher) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public Rect getCurFocusWindowVisibleFrame() throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public boolean isAdjustedForLeftNavBar() throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public boolean isNavigationbarVisible() throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void setFreeformDragResizeGuideState(boolean shown) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void setPendingMiniWindowMode(boolean miniWindowMode) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public boolean isFreeformWindowVisible() throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void updateGameCubeDataFreeform(List<String> gameCubeList) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public Bundle getVivoFreeformStatus(VivoFreeformEventInfo eventInfo) throws RemoteException {
            return null;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public boolean isVivoFreeFormSupportsTask(int taskId) throws RemoteException {
            return false;
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public void getVivoFreeFormPendingInfo(Bundle bundle) throws RemoteException {
        }

        @Override // vivo.app.vivofreeform.IVivoFreeformManager
        public List<Bundle> getVisibleFreeFormDefaultInfo(Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoFreeformManager {
        static final int TRANSACTION_enableVivoFreeformRuntime = 7;
        static final int TRANSACTION_getCurFocusWindowVisibleFrame = 19;
        static final int TRANSACTION_getVisibleFreeFormDefaultInfo = 29;
        static final int TRANSACTION_getVivoFreeFormPendingInfo = 28;
        static final int TRANSACTION_getVivoFreeformConfigList = 4;
        static final int TRANSACTION_getVivoFreeformMiniWindowGuideInfo = 12;
        static final int TRANSACTION_getVivoFreeformStatus = 26;
        static final int TRANSACTION_isAdjustedForLeftNavBar = 20;
        static final int TRANSACTION_isFreeformWindowVisible = 24;
        static final int TRANSACTION_isInVivoFreeformMode = 5;
        static final int TRANSACTION_isNavigationbarVisible = 21;
        static final int TRANSACTION_isOverlayLandscapeAppWithoutChanel = 9;
        static final int TRANSACTION_isPinnedTaskExists = 15;
        static final int TRANSACTION_isUnMinimizedVivoFreeformFromLauncher = 17;
        static final int TRANSACTION_isVivoFreeFormSupportsApp = 16;
        static final int TRANSACTION_isVivoFreeFormSupportsTask = 27;
        static final int TRANSACTION_isVivoFreeformMiniWindowMode = 10;
        static final int TRANSACTION_isVivoFreeformSupportBlackList = 8;
        static final int TRANSACTION_onVivoFreeformEvent = 1;
        static final int TRANSACTION_registerVivoFreeformCallback = 2;
        static final int TRANSACTION_setFreeformDragResizeGuideState = 22;
        static final int TRANSACTION_setPendingMiniWindowMode = 23;
        static final int TRANSACTION_setUnMinimizedVivoFreeformFromLauncher = 18;
        static final int TRANSACTION_setVivoFreeformMiniWindowGuideInfo = 13;
        static final int TRANSACTION_setVivoFreeformMiniWindowMode = 11;
        static final int TRANSACTION_unRegisterVivoFreeformCallback = 3;
        static final int TRANSACTION_updateFreeFormScaleFromPending = 14;
        static final int TRANSACTION_updateGameCubeDataFreeform = 25;
        static final int TRANSACTION_updateVivoFreeformConfig = 6;

        public Stub() {
            attachInterface(this, IVivoFreeformManager.DESCRIPTOR);
        }

        public static IVivoFreeformManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoFreeformManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoFreeformManager)) {
                return (IVivoFreeformManager) iin;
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
                    return "onVivoFreeformEvent";
                case 2:
                    return "registerVivoFreeformCallback";
                case 3:
                    return "unRegisterVivoFreeformCallback";
                case 4:
                    return "getVivoFreeformConfigList";
                case 5:
                    return "isInVivoFreeformMode";
                case 6:
                    return "updateVivoFreeformConfig";
                case 7:
                    return "enableVivoFreeformRuntime";
                case 8:
                    return "isVivoFreeformSupportBlackList";
                case 9:
                    return "isOverlayLandscapeAppWithoutChanel";
                case 10:
                    return "isVivoFreeformMiniWindowMode";
                case 11:
                    return "setVivoFreeformMiniWindowMode";
                case 12:
                    return "getVivoFreeformMiniWindowGuideInfo";
                case 13:
                    return "setVivoFreeformMiniWindowGuideInfo";
                case 14:
                    return "updateFreeFormScaleFromPending";
                case 15:
                    return "isPinnedTaskExists";
                case 16:
                    return "isVivoFreeFormSupportsApp";
                case 17:
                    return "isUnMinimizedVivoFreeformFromLauncher";
                case 18:
                    return "setUnMinimizedVivoFreeformFromLauncher";
                case 19:
                    return "getCurFocusWindowVisibleFrame";
                case 20:
                    return "isAdjustedForLeftNavBar";
                case 21:
                    return "isNavigationbarVisible";
                case 22:
                    return "setFreeformDragResizeGuideState";
                case 23:
                    return "setPendingMiniWindowMode";
                case 24:
                    return "isFreeformWindowVisible";
                case 25:
                    return "updateGameCubeDataFreeform";
                case 26:
                    return "getVivoFreeformStatus";
                case 27:
                    return "isVivoFreeFormSupportsTask";
                case 28:
                    return "getVivoFreeFormPendingInfo";
                case 29:
                    return "getVisibleFreeFormDefaultInfo";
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
                data.enforceInterface(IVivoFreeformManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoFreeformManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    VivoFreeformEventInfo _arg0 = (VivoFreeformEventInfo) data.readTypedObject(VivoFreeformEventInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onVivoFreeformEvent(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    IVivoFreeformCallback _arg02 = IVivoFreeformCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerVivoFreeformCallback(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    IVivoFreeformCallback _arg03 = IVivoFreeformCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unRegisterVivoFreeformCallback(_arg03);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result = getVivoFreeformConfigList(_arg04);
                    reply.writeNoException();
                    reply.writeStringList(_result);
                    return true;
                case 5:
                    IBinder _arg05 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result2 = isInVivoFreeformMode(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 6:
                    ClassLoader cl = getClass().getClassLoader();
                    Map _arg06 = data.readHashMap(cl);
                    data.enforceNoDataAvail();
                    updateVivoFreeformConfig(_arg06);
                    reply.writeNoException();
                    return true;
                case 7:
                    boolean _arg07 = data.readBoolean();
                    int _arg1 = data.readInt();
                    float _arg2 = data.readFloat();
                    data.enforceNoDataAvail();
                    enableVivoFreeformRuntime(_arg07, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 8:
                    boolean _result3 = isVivoFreeformSupportBlackList();
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 9:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result4 = isOverlayLandscapeAppWithoutChanel(_arg08);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 10:
                    IBinder _arg09 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result5 = isVivoFreeformMiniWindowMode(_arg09);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 11:
                    IBinder _arg010 = data.readStrongBinder();
                    String _arg12 = data.readString();
                    String _arg22 = data.readString();
                    int _arg3 = data.readInt();
                    boolean _arg4 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setVivoFreeformMiniWindowMode(_arg010, _arg12, _arg22, _arg3, _arg4);
                    reply.writeNoException();
                    return true;
                case 12:
                    IBinder _arg011 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    Bundle _result6 = getVivoFreeformMiniWindowGuideInfo(_arg011);
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 13:
                    IBinder _arg012 = data.readStrongBinder();
                    Bundle _arg13 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    setVivoFreeformMiniWindowGuideInfo(_arg012, _arg13);
                    reply.writeNoException();
                    return true;
                case 14:
                    int _arg013 = data.readInt();
                    data.enforceNoDataAvail();
                    updateFreeFormScaleFromPending(_arg013);
                    reply.writeNoException();
                    return true;
                case 15:
                    boolean _result7 = isPinnedTaskExists();
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 16:
                    String _arg014 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result8 = isVivoFreeFormSupportsApp(_arg014);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 17:
                    int _arg015 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result9 = isUnMinimizedVivoFreeformFromLauncher(_arg015);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 18:
                    int _arg016 = data.readInt();
                    boolean _arg14 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setUnMinimizedVivoFreeformFromLauncher(_arg016, _arg14);
                    reply.writeNoException();
                    return true;
                case 19:
                    Rect _result10 = getCurFocusWindowVisibleFrame();
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 20:
                    boolean _result11 = isAdjustedForLeftNavBar();
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 21:
                    boolean _result12 = isNavigationbarVisible();
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 22:
                    boolean _arg017 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setFreeformDragResizeGuideState(_arg017);
                    reply.writeNoException();
                    return true;
                case 23:
                    boolean _arg018 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setPendingMiniWindowMode(_arg018);
                    reply.writeNoException();
                    return true;
                case 24:
                    boolean _result13 = isFreeformWindowVisible();
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 25:
                    List<String> _arg019 = data.createStringArrayList();
                    data.enforceNoDataAvail();
                    updateGameCubeDataFreeform(_arg019);
                    reply.writeNoException();
                    return true;
                case 26:
                    VivoFreeformEventInfo _arg020 = (VivoFreeformEventInfo) data.readTypedObject(VivoFreeformEventInfo.CREATOR);
                    data.enforceNoDataAvail();
                    Bundle _result14 = getVivoFreeformStatus(_arg020);
                    reply.writeNoException();
                    reply.writeTypedObject(_result14, 1);
                    return true;
                case 27:
                    int _arg021 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result15 = isVivoFreeFormSupportsTask(_arg021);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 28:
                    Bundle _arg022 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    getVivoFreeFormPendingInfo(_arg022);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg022, 1);
                    return true;
                case 29:
                    Bundle _arg023 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    List<Bundle> _result16 = getVisibleFreeFormDefaultInfo(_arg023);
                    reply.writeNoException();
                    reply.writeTypedList(_result16, 1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoFreeformManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoFreeformManager.DESCRIPTOR;
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void onVivoFreeformEvent(VivoFreeformEventInfo eventInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeTypedObject(eventInfo, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void registerVivoFreeformCallback(IVivoFreeformCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void unRegisterVivoFreeformCallback(IVivoFreeformCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public List<String> getVivoFreeformConfigList(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public boolean isInVivoFreeformMode(IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void updateVivoFreeformConfig(Map configsMap) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeMap(configsMap);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void enableVivoFreeformRuntime(boolean enable, int pendingType, float pendingFreeformScale) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    _data.writeInt(pendingType);
                    _data.writeFloat(pendingFreeformScale);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public boolean isVivoFreeformSupportBlackList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public boolean isOverlayLandscapeAppWithoutChanel(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public boolean isVivoFreeformMiniWindowMode(IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void setVivoFreeformMiniWindowMode(IBinder token, String activityName, String packageName, int taskId, boolean freeformMiniWindowMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeString(activityName);
                    _data.writeString(packageName);
                    _data.writeInt(taskId);
                    _data.writeBoolean(freeformMiniWindowMode);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public Bundle getVivoFreeformMiniWindowGuideInfo(IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void setVivoFreeformMiniWindowGuideInfo(IBinder token, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeStrongBinder(token);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void updateFreeFormScaleFromPending(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public boolean isPinnedTaskExists() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public boolean isVivoFreeFormSupportsApp(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public boolean isUnMinimizedVivoFreeformFromLauncher(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void setUnMinimizedVivoFreeformFromLauncher(int taskId, boolean isFromLauncher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeBoolean(isFromLauncher);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public Rect getCurFocusWindowVisibleFrame() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    Rect _result = (Rect) _reply.readTypedObject(Rect.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public boolean isAdjustedForLeftNavBar() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public boolean isNavigationbarVisible() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void setFreeformDragResizeGuideState(boolean shown) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeBoolean(shown);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void setPendingMiniWindowMode(boolean miniWindowMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeBoolean(miniWindowMode);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public boolean isFreeformWindowVisible() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void updateGameCubeDataFreeform(List<String> gameCubeList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeStringList(gameCubeList);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public Bundle getVivoFreeformStatus(VivoFreeformEventInfo eventInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeTypedObject(eventInfo, 0);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public boolean isVivoFreeFormSupportsTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeInt(taskId);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public void getVivoFreeFormPendingInfo(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        bundle.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.vivofreeform.IVivoFreeformManager
            public List<Bundle> getVisibleFreeFormDefaultInfo(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoFreeformManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    List<Bundle> _result = _reply.createTypedArrayList(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 28;
        }
    }
}
