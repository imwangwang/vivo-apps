package android.net;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes3.dex */
public interface INetdEventCallback extends IInterface {
    public static final int CALLBACK_CALLER_CELLUAR_DNS_EVENT = 5;
    public static final int CALLBACK_CALLER_CONNECTIVITY_SERVICE = 0;
    public static final int CALLBACK_CALLER_DEVICE_POLICY = 1;
    public static final int CALLBACK_CALLER_DNS_STATISTICAL_ANALYSIS = 3;
    public static final int CALLBACK_CALLER_NETWORK_WATCHLIST = 2;
    public static final int CALLBACK_CALLER_WIFI_WAKEUP_EVENT = 4;

    void onConnectDetailEvent(int i, int i2, int i3, String str, int i4, int i5) throws RemoteException;

    void onConnectEvent(String str, int i, long j, int i2) throws RemoteException;

    void onDnsEvent(int i, int i2, int i3, String str, String[] strArr, int i4, long j, int i5) throws RemoteException;

    void onNat64PrefixEvent(int i, boolean z, String str, int i2) throws RemoteException;

    void onPrivateDnsValidationEvent(int i, String str, String str2, boolean z) throws RemoteException;

    void onTcpSocketStatsEvent(int i, int i2, int i3, int i4, int i5) throws RemoteException;

    void onWifiWakeupEvent(String str, int i, String str2, String str3, int i2, int i3) throws RemoteException;

    public static class Default implements INetdEventCallback {
        @Override // android.net.INetdEventCallback
        public void onDnsEvent(int netId, int eventType, int returnCode, String hostname, String[] ipAddresses, int ipAddressesCount, long timestamp, int uid) throws RemoteException {
        }

        @Override // android.net.INetdEventCallback
        public void onNat64PrefixEvent(int netId, boolean added, String prefixString, int prefixLength) throws RemoteException {
        }

        @Override // android.net.INetdEventCallback
        public void onPrivateDnsValidationEvent(int netId, String ipAddress, String hostname, boolean validated) throws RemoteException {
        }

        @Override // android.net.INetdEventCallback
        public void onConnectEvent(String ipAddr, int port, long timestamp, int uid) throws RemoteException {
        }

        @Override // android.net.INetdEventCallback
        public void onWifiWakeupEvent(String iface, int uid, String srcIp, String dstIp, int srcPort, int dstPort) throws RemoteException {
        }

        @Override // android.net.INetdEventCallback
        public void onConnectDetailEvent(int netId, int error, int latencyMs, String ipAddr, int port, int uid) throws RemoteException {
        }

        @Override // android.net.INetdEventCallback
        public void onTcpSocketStatsEvent(int networkId, int sentPacket, int lostPacket, int rttUs, int sentAckDiffMs) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements INetdEventCallback {
        public static final String DESCRIPTOR = "android.net.INetdEventCallback";
        static final int TRANSACTION_onConnectDetailEvent = 6;
        static final int TRANSACTION_onConnectEvent = 4;
        static final int TRANSACTION_onDnsEvent = 1;
        static final int TRANSACTION_onNat64PrefixEvent = 2;
        static final int TRANSACTION_onPrivateDnsValidationEvent = 3;
        static final int TRANSACTION_onTcpSocketStatsEvent = 7;
        static final int TRANSACTION_onWifiWakeupEvent = 5;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static INetdEventCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof INetdEventCallback)) {
                return (INetdEventCallback) iin;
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
                    return "onDnsEvent";
                case 2:
                    return "onNat64PrefixEvent";
                case 3:
                    return "onPrivateDnsValidationEvent";
                case 4:
                    return "onConnectEvent";
                case 5:
                    return "onWifiWakeupEvent";
                case 6:
                    return "onConnectDetailEvent";
                case 7:
                    return "onTcpSocketStatsEvent";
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
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    String _arg3 = data.readString();
                    String[] _arg4 = data.createStringArray();
                    int _arg5 = data.readInt();
                    long _arg6 = data.readLong();
                    int _arg7 = data.readInt();
                    data.enforceNoDataAvail();
                    onDnsEvent(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    boolean _arg12 = data.readBoolean();
                    String _arg22 = data.readString();
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    onNat64PrefixEvent(_arg02, _arg12, _arg22, _arg32);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    String _arg13 = data.readString();
                    String _arg23 = data.readString();
                    boolean _arg33 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onPrivateDnsValidationEvent(_arg03, _arg13, _arg23, _arg33);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    int _arg14 = data.readInt();
                    long _arg24 = data.readLong();
                    int _arg34 = data.readInt();
                    data.enforceNoDataAvail();
                    onConnectEvent(_arg04, _arg14, _arg24, _arg34);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    int _arg15 = data.readInt();
                    String _arg25 = data.readString();
                    String _arg35 = data.readString();
                    int _arg42 = data.readInt();
                    int _arg52 = data.readInt();
                    data.enforceNoDataAvail();
                    onWifiWakeupEvent(_arg05, _arg15, _arg25, _arg35, _arg42, _arg52);
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    int _arg16 = data.readInt();
                    int _arg26 = data.readInt();
                    String _arg36 = data.readString();
                    int _arg43 = data.readInt();
                    int _arg53 = data.readInt();
                    data.enforceNoDataAvail();
                    onConnectDetailEvent(_arg06, _arg16, _arg26, _arg36, _arg43, _arg53);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    int _arg17 = data.readInt();
                    int _arg27 = data.readInt();
                    int _arg37 = data.readInt();
                    int _arg44 = data.readInt();
                    data.enforceNoDataAvail();
                    onTcpSocketStatsEvent(_arg07, _arg17, _arg27, _arg37, _arg44);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements INetdEventCallback {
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

            @Override // android.net.INetdEventCallback
            public void onDnsEvent(int netId, int eventType, int returnCode, String hostname, String[] ipAddresses, int ipAddressesCount, long timestamp, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(netId);
                    _data.writeInt(eventType);
                    _data.writeInt(returnCode);
                    _data.writeString(hostname);
                    _data.writeStringArray(ipAddresses);
                    _data.writeInt(ipAddressesCount);
                    _data.writeLong(timestamp);
                    _data.writeInt(uid);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetdEventCallback
            public void onNat64PrefixEvent(int netId, boolean added, String prefixString, int prefixLength) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(netId);
                    _data.writeBoolean(added);
                    _data.writeString(prefixString);
                    _data.writeInt(prefixLength);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetdEventCallback
            public void onPrivateDnsValidationEvent(int netId, String ipAddress, String hostname, boolean validated) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(netId);
                    _data.writeString(ipAddress);
                    _data.writeString(hostname);
                    _data.writeBoolean(validated);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetdEventCallback
            public void onConnectEvent(String ipAddr, int port, long timestamp, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(ipAddr);
                    _data.writeInt(port);
                    _data.writeLong(timestamp);
                    _data.writeInt(uid);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetdEventCallback
            public void onWifiWakeupEvent(String iface, int uid, String srcIp, String dstIp, int srcPort, int dstPort) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(iface);
                    _data.writeInt(uid);
                    _data.writeString(srcIp);
                    _data.writeString(dstIp);
                    _data.writeInt(srcPort);
                    _data.writeInt(dstPort);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetdEventCallback
            public void onConnectDetailEvent(int netId, int error, int latencyMs, String ipAddr, int port, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(netId);
                    _data.writeInt(error);
                    _data.writeInt(latencyMs);
                    _data.writeString(ipAddr);
                    _data.writeInt(port);
                    _data.writeInt(uid);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetdEventCallback
            public void onTcpSocketStatsEvent(int networkId, int sentPacket, int lostPacket, int rttUs, int sentAckDiffMs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(networkId);
                    _data.writeInt(sentPacket);
                    _data.writeInt(lostPacket);
                    _data.writeInt(rttUs);
                    _data.writeInt(sentAckDiffMs);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 6;
        }
    }
}
