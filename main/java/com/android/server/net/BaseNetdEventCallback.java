package com.android.server.net;

import android.net.INetdEventCallback;

/* loaded from: classes5.dex */
public class BaseNetdEventCallback extends INetdEventCallback.Stub {
    @Override // android.net.INetdEventCallback
    public void onDnsEvent(int netId, int eventType, int returnCode, String hostname, String[] ipAddresses, int ipAddressesCount, long timestamp, int uid) {
    }

    @Override // android.net.INetdEventCallback
    public void onNat64PrefixEvent(int netId, boolean added, String prefixString, int prefixLength) {
    }

    @Override // android.net.INetdEventCallback
    public void onPrivateDnsValidationEvent(int netId, String ipAddress, String hostname, boolean validated) {
    }

    @Override // android.net.INetdEventCallback
    public void onConnectEvent(String ipAddr, int port, long timestamp, int uid) {
    }

    @Override // android.net.INetdEventCallback
    public void onWifiWakeupEvent(String iface, int uid, String srcIp, String dstIp, int srcPort, int dstPort) {
    }

    @Override // android.net.INetdEventCallback
    public void onConnectDetailEvent(int netId, int error, int latencyMs, String ipAddr, int port, int uid) {
    }

    @Override // android.net.INetdEventCallback
    public void onTcpSocketStatsEvent(int networkId, int sentPacket, int lostPacket, int rttUs, int sentAckDiffMs) {
    }
}
