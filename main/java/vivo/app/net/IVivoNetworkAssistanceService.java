package vivo.app.net;

import android.net.IGameNetworkLatencyInfoCallback;
import android.net.IVivoNetworkEventListener;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public interface IVivoNetworkAssistanceService extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.net.IVivoNetworkAssistanceService";

    void cancelNetLimit(int i, List list) throws RemoteException;

    void clearAllNetLimit(int i) throws RemoteException;

    void closeSockets(List list, List list2) throws RemoteException;

    void closeSocketsByAddr(String str, boolean z, int i, int i2) throws RemoteException;

    void closeSocketsByUids(int[] iArr, int[] iArr2) throws RemoteException;

    int getGameCurrentOptimization(String str) throws RemoteException;

    Bundle getGameLatencyInfo(String str) throws RemoteException;

    String[] getNetQosStatus() throws RemoteException;

    List<String> getSupportGameList(int i) throws RemoteException;

    long getUidStats(int i, int i2) throws RemoteException;

    boolean isClosingExtraSubSupported() throws RemoteException;

    boolean isDnsServerBroken() throws RemoteException;

    boolean isGameCubeNetworkDisplaySupported() throws RemoteException;

    boolean isMultiNetworkMobileLimitation() throws RemoteException;

    void notifyGameLatency(String str, int i, int i2, String str2) throws RemoteException;

    void notifyGameNetworkOptimize(String str, int i, boolean z, int i2) throws RemoteException;

    void registerGameNetworkInfoCallback(IGameNetworkLatencyInfoCallback iGameNetworkLatencyInfoCallback) throws RemoteException;

    void registerNetworkEventListener(IVivoNetworkEventListener iVivoNetworkEventListener) throws RemoteException;

    void requestNetLimit(int i, Map map) throws RemoteException;

    void requestVpnProtect() throws RemoteException;

    void setIMSProtect(String[] strArr) throws RemoteException;

    void setIpForwardingEnabled(boolean z, String str) throws RemoteException;

    boolean setMobileUidFirewall(List list) throws RemoteException;

    boolean setMobileUidsFirewall(int[] iArr) throws RemoteException;

    void setMultiNetworkMobileLimitation(boolean z) throws RemoteException;

    boolean setUidFirewallForUserChain(int i, String str, List list) throws RemoteException;

    boolean setUidsFirewallForUserChain(int i, String str, int[] iArr) throws RemoteException;

    boolean setWifiUidFirewall(List list) throws RemoteException;

    boolean setWifiUidsFirewall(int[] iArr) throws RemoteException;

    void triggerGameNetworkLatencyUpdate(String str, boolean z) throws RemoteException;

    void unregisterGameNetworkInfoCallback(IGameNetworkLatencyInfoCallback iGameNetworkLatencyInfoCallback) throws RemoteException;

    void unregisterNetworkEventListener(IVivoNetworkEventListener iVivoNetworkEventListener) throws RemoteException;

    public static class Default implements IVivoNetworkAssistanceService {
        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public boolean setMobileUidFirewall(List uids) throws RemoteException {
            return false;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public boolean setWifiUidFirewall(List uids) throws RemoteException {
            return false;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public boolean setUidFirewallForUserChain(int networkType, String chain, List uids) throws RemoteException {
            return false;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public boolean setMobileUidsFirewall(int[] uids) throws RemoteException {
            return false;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public boolean setWifiUidsFirewall(int[] uids) throws RemoteException {
            return false;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public boolean setUidsFirewallForUserChain(int networkType, String chain, int[] uids) throws RemoteException {
            return false;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void closeSockets(List uids, List exemptUids) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void closeSocketsByUids(int[] uids, int[] exemptUids) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void requestNetLimit(int callerPriority, Map requestedUids) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void cancelNetLimit(int callerPriority, List canceledUids) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void clearAllNetLimit(int callerPriority) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void requestVpnProtect() throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void registerNetworkEventListener(IVivoNetworkEventListener listener) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void unregisterNetworkEventListener(IVivoNetworkEventListener listener) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public long getUidStats(int uid, int type) throws RemoteException {
            return 0L;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void closeSocketsByAddr(String addrstr, boolean exceptBind, int netId, int permission) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void setIpForwardingEnabled(boolean enable, String requester) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void setIMSProtect(String[] addrs) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public String[] getNetQosStatus() throws RemoteException {
            return null;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void setMultiNetworkMobileLimitation(boolean limitation) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public boolean isMultiNetworkMobileLimitation() throws RemoteException {
            return false;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public boolean isDnsServerBroken() throws RemoteException {
            return false;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void triggerGameNetworkLatencyUpdate(String pkg, boolean isPeriodLatencyEnable) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void registerGameNetworkInfoCallback(IGameNetworkLatencyInfoCallback callback) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void unregisterGameNetworkInfoCallback(IGameNetworkLatencyInfoCallback callback) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public Bundle getGameLatencyInfo(String pkg) throws RemoteException {
            return null;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public int getGameCurrentOptimization(String pkg) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void notifyGameNetworkOptimize(String pkg, int optimizeType, boolean enabled, int reverseLatency) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public void notifyGameLatency(String pkg, int latency, int networkType, String serverIp) throws RemoteException {
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public boolean isGameCubeNetworkDisplaySupported() throws RemoteException {
            return false;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public List<String> getSupportGameList(int type) throws RemoteException {
            return null;
        }

        @Override // vivo.app.net.IVivoNetworkAssistanceService
        public boolean isClosingExtraSubSupported() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IVivoNetworkAssistanceService {
        static final int TRANSACTION_cancelNetLimit = 10;
        static final int TRANSACTION_clearAllNetLimit = 11;
        static final int TRANSACTION_closeSockets = 7;
        static final int TRANSACTION_closeSocketsByAddr = 16;
        static final int TRANSACTION_closeSocketsByUids = 8;
        static final int TRANSACTION_getGameCurrentOptimization = 27;
        static final int TRANSACTION_getGameLatencyInfo = 26;
        static final int TRANSACTION_getNetQosStatus = 19;
        static final int TRANSACTION_getSupportGameList = 31;
        static final int TRANSACTION_getUidStats = 15;
        static final int TRANSACTION_isClosingExtraSubSupported = 32;
        static final int TRANSACTION_isDnsServerBroken = 22;
        static final int TRANSACTION_isGameCubeNetworkDisplaySupported = 30;
        static final int TRANSACTION_isMultiNetworkMobileLimitation = 21;
        static final int TRANSACTION_notifyGameLatency = 29;
        static final int TRANSACTION_notifyGameNetworkOptimize = 28;
        static final int TRANSACTION_registerGameNetworkInfoCallback = 24;
        static final int TRANSACTION_registerNetworkEventListener = 13;
        static final int TRANSACTION_requestNetLimit = 9;
        static final int TRANSACTION_requestVpnProtect = 12;
        static final int TRANSACTION_setIMSProtect = 18;
        static final int TRANSACTION_setIpForwardingEnabled = 17;
        static final int TRANSACTION_setMobileUidFirewall = 1;
        static final int TRANSACTION_setMobileUidsFirewall = 4;
        static final int TRANSACTION_setMultiNetworkMobileLimitation = 20;
        static final int TRANSACTION_setUidFirewallForUserChain = 3;
        static final int TRANSACTION_setUidsFirewallForUserChain = 6;
        static final int TRANSACTION_setWifiUidFirewall = 2;
        static final int TRANSACTION_setWifiUidsFirewall = 5;
        static final int TRANSACTION_triggerGameNetworkLatencyUpdate = 23;
        static final int TRANSACTION_unregisterGameNetworkInfoCallback = 25;
        static final int TRANSACTION_unregisterNetworkEventListener = 14;

        public Stub() {
            attachInterface(this, IVivoNetworkAssistanceService.DESCRIPTOR);
        }

        public static IVivoNetworkAssistanceService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVivoNetworkAssistanceService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVivoNetworkAssistanceService)) {
                return (IVivoNetworkAssistanceService) iin;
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
                    return "setMobileUidFirewall";
                case 2:
                    return "setWifiUidFirewall";
                case 3:
                    return "setUidFirewallForUserChain";
                case 4:
                    return "setMobileUidsFirewall";
                case 5:
                    return "setWifiUidsFirewall";
                case 6:
                    return "setUidsFirewallForUserChain";
                case 7:
                    return "closeSockets";
                case 8:
                    return "closeSocketsByUids";
                case 9:
                    return "requestNetLimit";
                case 10:
                    return "cancelNetLimit";
                case 11:
                    return "clearAllNetLimit";
                case 12:
                    return "requestVpnProtect";
                case 13:
                    return "registerNetworkEventListener";
                case 14:
                    return "unregisterNetworkEventListener";
                case 15:
                    return "getUidStats";
                case 16:
                    return "closeSocketsByAddr";
                case 17:
                    return "setIpForwardingEnabled";
                case 18:
                    return "setIMSProtect";
                case 19:
                    return "getNetQosStatus";
                case 20:
                    return "setMultiNetworkMobileLimitation";
                case 21:
                    return "isMultiNetworkMobileLimitation";
                case 22:
                    return "isDnsServerBroken";
                case 23:
                    return "triggerGameNetworkLatencyUpdate";
                case 24:
                    return "registerGameNetworkInfoCallback";
                case 25:
                    return "unregisterGameNetworkInfoCallback";
                case 26:
                    return "getGameLatencyInfo";
                case 27:
                    return "getGameCurrentOptimization";
                case 28:
                    return "notifyGameNetworkOptimize";
                case 29:
                    return "notifyGameLatency";
                case 30:
                    return "isGameCubeNetworkDisplaySupported";
                case 31:
                    return "getSupportGameList";
                case 32:
                    return "isClosingExtraSubSupported";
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
                data.enforceInterface(IVivoNetworkAssistanceService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVivoNetworkAssistanceService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    ClassLoader cl = getClass().getClassLoader();
                    List _arg0 = data.readArrayList(cl);
                    data.enforceNoDataAvail();
                    boolean _result = setMobileUidFirewall(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    ClassLoader cl2 = getClass().getClassLoader();
                    List _arg02 = data.readArrayList(cl2);
                    data.enforceNoDataAvail();
                    boolean _result2 = setWifiUidFirewall(_arg02);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    String _arg1 = data.readString();
                    ClassLoader cl3 = getClass().getClassLoader();
                    List _arg2 = data.readArrayList(cl3);
                    data.enforceNoDataAvail();
                    boolean _result3 = setUidFirewallForUserChain(_arg03, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    int[] _arg04 = data.createIntArray();
                    data.enforceNoDataAvail();
                    boolean _result4 = setMobileUidsFirewall(_arg04);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 5:
                    int[] _arg05 = data.createIntArray();
                    data.enforceNoDataAvail();
                    boolean _result5 = setWifiUidsFirewall(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    String _arg12 = data.readString();
                    int[] _arg22 = data.createIntArray();
                    data.enforceNoDataAvail();
                    boolean _result6 = setUidsFirewallForUserChain(_arg06, _arg12, _arg22);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 7:
                    ClassLoader cl4 = getClass().getClassLoader();
                    List _arg07 = data.readArrayList(cl4);
                    List _arg13 = data.readArrayList(cl4);
                    data.enforceNoDataAvail();
                    closeSockets(_arg07, _arg13);
                    reply.writeNoException();
                    return true;
                case 8:
                    int[] _arg08 = data.createIntArray();
                    int[] _arg14 = data.createIntArray();
                    data.enforceNoDataAvail();
                    closeSocketsByUids(_arg08, _arg14);
                    reply.writeNoException();
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    ClassLoader cl5 = getClass().getClassLoader();
                    Map _arg15 = data.readHashMap(cl5);
                    data.enforceNoDataAvail();
                    requestNetLimit(_arg09, _arg15);
                    reply.writeNoException();
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    ClassLoader cl6 = getClass().getClassLoader();
                    List _arg16 = data.readArrayList(cl6);
                    data.enforceNoDataAvail();
                    cancelNetLimit(_arg010, _arg16);
                    reply.writeNoException();
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    data.enforceNoDataAvail();
                    clearAllNetLimit(_arg011);
                    reply.writeNoException();
                    return true;
                case 12:
                    requestVpnProtect();
                    reply.writeNoException();
                    return true;
                case 13:
                    IVivoNetworkEventListener _arg012 = IVivoNetworkEventListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerNetworkEventListener(_arg012);
                    reply.writeNoException();
                    return true;
                case 14:
                    IVivoNetworkEventListener _arg013 = IVivoNetworkEventListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterNetworkEventListener(_arg013);
                    reply.writeNoException();
                    return true;
                case 15:
                    int _arg014 = data.readInt();
                    int _arg17 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result7 = getUidStats(_arg014, _arg17);
                    reply.writeNoException();
                    reply.writeLong(_result7);
                    return true;
                case 16:
                    String _arg015 = data.readString();
                    boolean _arg18 = data.readBoolean();
                    int _arg23 = data.readInt();
                    int _arg3 = data.readInt();
                    data.enforceNoDataAvail();
                    closeSocketsByAddr(_arg015, _arg18, _arg23, _arg3);
                    reply.writeNoException();
                    return true;
                case 17:
                    boolean _arg016 = data.readBoolean();
                    String _arg19 = data.readString();
                    data.enforceNoDataAvail();
                    setIpForwardingEnabled(_arg016, _arg19);
                    reply.writeNoException();
                    return true;
                case 18:
                    String[] _arg017 = data.createStringArray();
                    data.enforceNoDataAvail();
                    setIMSProtect(_arg017);
                    reply.writeNoException();
                    return true;
                case 19:
                    String[] _result8 = getNetQosStatus();
                    reply.writeNoException();
                    reply.writeStringArray(_result8);
                    return true;
                case 20:
                    boolean _arg018 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setMultiNetworkMobileLimitation(_arg018);
                    reply.writeNoException();
                    return true;
                case 21:
                    boolean _result9 = isMultiNetworkMobileLimitation();
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 22:
                    boolean _result10 = isDnsServerBroken();
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 23:
                    String _arg019 = data.readString();
                    boolean _arg110 = data.readBoolean();
                    data.enforceNoDataAvail();
                    triggerGameNetworkLatencyUpdate(_arg019, _arg110);
                    reply.writeNoException();
                    return true;
                case 24:
                    IGameNetworkLatencyInfoCallback _arg020 = IGameNetworkLatencyInfoCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerGameNetworkInfoCallback(_arg020);
                    reply.writeNoException();
                    return true;
                case 25:
                    IGameNetworkLatencyInfoCallback _arg021 = IGameNetworkLatencyInfoCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterGameNetworkInfoCallback(_arg021);
                    reply.writeNoException();
                    return true;
                case 26:
                    String _arg022 = data.readString();
                    data.enforceNoDataAvail();
                    Bundle _result11 = getGameLatencyInfo(_arg022);
                    reply.writeNoException();
                    reply.writeTypedObject(_result11, 1);
                    return true;
                case 27:
                    String _arg023 = data.readString();
                    data.enforceNoDataAvail();
                    int _result12 = getGameCurrentOptimization(_arg023);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 28:
                    String _arg024 = data.readString();
                    int _arg111 = data.readInt();
                    boolean _arg24 = data.readBoolean();
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyGameNetworkOptimize(_arg024, _arg111, _arg24, _arg32);
                    reply.writeNoException();
                    return true;
                case 29:
                    String _arg025 = data.readString();
                    int _arg112 = data.readInt();
                    int _arg25 = data.readInt();
                    String _arg33 = data.readString();
                    data.enforceNoDataAvail();
                    notifyGameLatency(_arg025, _arg112, _arg25, _arg33);
                    reply.writeNoException();
                    return true;
                case 30:
                    boolean _result13 = isGameCubeNetworkDisplaySupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 31:
                    int _arg026 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result14 = getSupportGameList(_arg026);
                    reply.writeNoException();
                    reply.writeStringList(_result14);
                    return true;
                case 32:
                    boolean _result15 = isClosingExtraSubSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IVivoNetworkAssistanceService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVivoNetworkAssistanceService.DESCRIPTOR;
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public boolean setMobileUidFirewall(List uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeList(uids);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public boolean setWifiUidFirewall(List uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeList(uids);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public boolean setUidFirewallForUserChain(int networkType, String chain, List uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeInt(networkType);
                    _data.writeString(chain);
                    _data.writeList(uids);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public boolean setMobileUidsFirewall(int[] uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeIntArray(uids);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public boolean setWifiUidsFirewall(int[] uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeIntArray(uids);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public boolean setUidsFirewallForUserChain(int networkType, String chain, int[] uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeInt(networkType);
                    _data.writeString(chain);
                    _data.writeIntArray(uids);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void closeSockets(List uids, List exemptUids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeList(uids);
                    _data.writeList(exemptUids);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void closeSocketsByUids(int[] uids, int[] exemptUids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeIntArray(uids);
                    _data.writeIntArray(exemptUids);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void requestNetLimit(int callerPriority, Map requestedUids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeInt(callerPriority);
                    _data.writeMap(requestedUids);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void cancelNetLimit(int callerPriority, List canceledUids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeInt(callerPriority);
                    _data.writeList(canceledUids);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void clearAllNetLimit(int callerPriority) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeInt(callerPriority);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void requestVpnProtect() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void registerNetworkEventListener(IVivoNetworkEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void unregisterNetworkEventListener(IVivoNetworkEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public long getUidStats(int uid, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(type);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void closeSocketsByAddr(String addrstr, boolean exceptBind, int netId, int permission) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeString(addrstr);
                    _data.writeBoolean(exceptBind);
                    _data.writeInt(netId);
                    _data.writeInt(permission);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void setIpForwardingEnabled(boolean enable, String requester) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    _data.writeString(requester);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void setIMSProtect(String[] addrs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeStringArray(addrs);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public String[] getNetQosStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void setMultiNetworkMobileLimitation(boolean limitation) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeBoolean(limitation);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public boolean isMultiNetworkMobileLimitation() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public boolean isDnsServerBroken() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void triggerGameNetworkLatencyUpdate(String pkg, boolean isPeriodLatencyEnable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeBoolean(isPeriodLatencyEnable);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void registerGameNetworkInfoCallback(IGameNetworkLatencyInfoCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void unregisterGameNetworkInfoCallback(IGameNetworkLatencyInfoCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public Bundle getGameLatencyInfo(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public int getGameCurrentOptimization(String pkg) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeString(pkg);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void notifyGameNetworkOptimize(String pkg, int optimizeType, boolean enabled, int reverseLatency) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(optimizeType);
                    _data.writeBoolean(enabled);
                    _data.writeInt(reverseLatency);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public void notifyGameLatency(String pkg, int latency, int networkType, String serverIp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeString(pkg);
                    _data.writeInt(latency);
                    _data.writeInt(networkType);
                    _data.writeString(serverIp);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public boolean isGameCubeNetworkDisplaySupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public List<String> getSupportGameList(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.net.IVivoNetworkAssistanceService
            public boolean isClosingExtraSubSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVivoNetworkAssistanceService.DESCRIPTOR);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 31;
        }
    }
}
