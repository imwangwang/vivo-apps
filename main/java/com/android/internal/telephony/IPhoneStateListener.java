package com.android.internal.telephony;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.telephony.BarringInfo;
import android.telephony.CallState;
import android.telephony.CellIdentity;
import android.telephony.CellInfo;
import android.telephony.DataConnectionRealTimeInfo;
import android.telephony.LinkCapacityEstimate;
import android.telephony.PhoneCapability;
import android.telephony.PhysicalChannelConfig;
import android.telephony.PreciseCallState;
import android.telephony.PreciseDataConnectionState;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.emergency.EmergencyNumber;
import android.telephony.ims.ImsReasonInfo;
import android.telephony.ims.MediaQualityStatus;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public interface IPhoneStateListener extends IInterface {
    void onActiveDataSubIdChanged(int i) throws RemoteException;

    void onAllowedNetworkTypesChanged(int i, long j) throws RemoteException;

    void onBarringInfoChanged(BarringInfo barringInfo) throws RemoteException;

    void onCallBackModeStarted(int i) throws RemoteException;

    void onCallBackModeStopped(int i, int i2) throws RemoteException;

    void onCallDisconnectCauseChanged(int i, int i2) throws RemoteException;

    void onCallForwardingIndicatorChanged(boolean z) throws RemoteException;

    void onCallStateChanged(int i) throws RemoteException;

    void onCallStatesChanged(List<CallState> list) throws RemoteException;

    void onCarrierNetworkChange(boolean z) throws RemoteException;

    void onCarrierRoamingNtnModeChanged(boolean z) throws RemoteException;

    void onCellInfoChanged(List<CellInfo> list) throws RemoteException;

    void onCellLocationChanged(CellIdentity cellIdentity) throws RemoteException;

    void onDataActivationStateChanged(int i) throws RemoteException;

    void onDataActivity(int i) throws RemoteException;

    void onDataConnectionRealTimeInfoChanged(DataConnectionRealTimeInfo dataConnectionRealTimeInfo) throws RemoteException;

    void onDataConnectionStateChanged(int i, int i2) throws RemoteException;

    void onDataEnabledChanged(boolean z, int i) throws RemoteException;

    void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) throws RemoteException;

    void onEmergencyNumberListChanged(Map map) throws RemoteException;

    void onImsCallDisconnectCauseChanged(ImsReasonInfo imsReasonInfo) throws RemoteException;

    void onLegacyCallStateChanged(int i, String str) throws RemoteException;

    void onLinkCapacityEstimateChanged(List<LinkCapacityEstimate> list) throws RemoteException;

    void onMediaQualityStatusChanged(MediaQualityStatus mediaQualityStatus) throws RemoteException;

    void onMessageWaitingIndicatorChanged(boolean z) throws RemoteException;

    void onOemHookRawEvent(byte[] bArr) throws RemoteException;

    void onOutgoingEmergencyCall(EmergencyNumber emergencyNumber, int i) throws RemoteException;

    void onOutgoingEmergencySms(EmergencyNumber emergencyNumber, int i) throws RemoteException;

    void onPhoneCapabilityChanged(PhoneCapability phoneCapability) throws RemoteException;

    void onPhysicalChannelConfigChanged(List<PhysicalChannelConfig> list) throws RemoteException;

    void onPreciseCallStateChanged(PreciseCallState preciseCallState) throws RemoteException;

    void onPreciseDataConnectionStateChanged(PreciseDataConnectionState preciseDataConnectionState) throws RemoteException;

    void onRadioPowerStateChanged(int i) throws RemoteException;

    void onRegistrationFailed(CellIdentity cellIdentity, String str, int i, int i2, int i3) throws RemoteException;

    void onServiceStateChanged(ServiceState serviceState) throws RemoteException;

    void onSignalStrengthChanged(int i) throws RemoteException;

    void onSignalStrengthsChanged(SignalStrength signalStrength) throws RemoteException;

    void onSimultaneousCallingStateChanged(int[] iArr) throws RemoteException;

    void onSrvccStateChanged(int i) throws RemoteException;

    void onUserMobileDataStateChanged(boolean z) throws RemoteException;

    void onVivoDataConnectionStateChanged(int i, int i2) throws RemoteException;

    void onVivoDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) throws RemoteException;

    void onVivoServiceStateChanged(ServiceState serviceState) throws RemoteException;

    void onVoiceActivationStateChanged(int i) throws RemoteException;

    public static class Default implements IPhoneStateListener {
        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onServiceStateChanged(ServiceState serviceState) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onVivoServiceStateChanged(ServiceState serviceState) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onSignalStrengthChanged(int asu) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onMessageWaitingIndicatorChanged(boolean mwi) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onCallForwardingIndicatorChanged(boolean cfi) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onCellLocationChanged(CellIdentity location) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onLegacyCallStateChanged(int state, String incomingNumber) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onCallStateChanged(int state) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onDataConnectionStateChanged(int state, int networkType) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onVivoDataConnectionStateChanged(int state, int networkType) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onDataActivity(int direction) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onSignalStrengthsChanged(SignalStrength signalStrength) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onCellInfoChanged(List<CellInfo> cellInfo) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onPreciseCallStateChanged(PreciseCallState callState) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onPreciseDataConnectionStateChanged(PreciseDataConnectionState dataConnectionState) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onDataConnectionRealTimeInfoChanged(DataConnectionRealTimeInfo dcRtInfo) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onSrvccStateChanged(int state) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onVoiceActivationStateChanged(int activationState) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onDataActivationStateChanged(int activationState) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onOemHookRawEvent(byte[] rawData) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onCarrierNetworkChange(boolean active) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onUserMobileDataStateChanged(boolean enabled) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onVivoDisplayInfoChanged(TelephonyDisplayInfo vivoTelephonyDisplayInfo) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onPhoneCapabilityChanged(PhoneCapability capability) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onActiveDataSubIdChanged(int subId) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onRadioPowerStateChanged(int state) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onCallStatesChanged(List<CallState> callStateList) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onEmergencyNumberListChanged(Map emergencyNumberList) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onOutgoingEmergencyCall(EmergencyNumber placedEmergencyNumber, int subscriptionId) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onOutgoingEmergencySms(EmergencyNumber sentEmergencyNumber, int subscriptionId) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onCallDisconnectCauseChanged(int disconnectCause, int preciseDisconnectCause) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onImsCallDisconnectCauseChanged(ImsReasonInfo imsReasonInfo) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onRegistrationFailed(CellIdentity cellIdentity, String chosenPlmn, int domain, int causeCode, int additionalCauseCode) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onBarringInfoChanged(BarringInfo barringInfo) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onPhysicalChannelConfigChanged(List<PhysicalChannelConfig> configs) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onDataEnabledChanged(boolean enabled, int reason) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onAllowedNetworkTypesChanged(int reason, long allowedNetworkType) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onLinkCapacityEstimateChanged(List<LinkCapacityEstimate> linkCapacityEstimateList) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onMediaQualityStatusChanged(MediaQualityStatus mediaQualityStatus) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onCallBackModeStarted(int type) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onCallBackModeStopped(int type, int reason) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onSimultaneousCallingStateChanged(int[] subIds) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListener
        public void onCarrierRoamingNtnModeChanged(boolean active) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IPhoneStateListener {
        public static final String DESCRIPTOR = "com.android.internal.telephony.IPhoneStateListener";
        static final int TRANSACTION_onActiveDataSubIdChanged = 26;
        static final int TRANSACTION_onAllowedNetworkTypesChanged = 38;
        static final int TRANSACTION_onBarringInfoChanged = 35;
        static final int TRANSACTION_onCallBackModeStarted = 41;
        static final int TRANSACTION_onCallBackModeStopped = 42;
        static final int TRANSACTION_onCallDisconnectCauseChanged = 32;
        static final int TRANSACTION_onCallForwardingIndicatorChanged = 5;
        static final int TRANSACTION_onCallStateChanged = 8;
        static final int TRANSACTION_onCallStatesChanged = 28;
        static final int TRANSACTION_onCarrierNetworkChange = 21;
        static final int TRANSACTION_onCarrierRoamingNtnModeChanged = 44;
        static final int TRANSACTION_onCellInfoChanged = 13;
        static final int TRANSACTION_onCellLocationChanged = 6;
        static final int TRANSACTION_onDataActivationStateChanged = 19;
        static final int TRANSACTION_onDataActivity = 11;
        static final int TRANSACTION_onDataConnectionRealTimeInfoChanged = 16;
        static final int TRANSACTION_onDataConnectionStateChanged = 9;
        static final int TRANSACTION_onDataEnabledChanged = 37;
        static final int TRANSACTION_onDisplayInfoChanged = 23;
        static final int TRANSACTION_onEmergencyNumberListChanged = 29;
        static final int TRANSACTION_onImsCallDisconnectCauseChanged = 33;
        static final int TRANSACTION_onLegacyCallStateChanged = 7;
        static final int TRANSACTION_onLinkCapacityEstimateChanged = 39;
        static final int TRANSACTION_onMediaQualityStatusChanged = 40;
        static final int TRANSACTION_onMessageWaitingIndicatorChanged = 4;
        static final int TRANSACTION_onOemHookRawEvent = 20;
        static final int TRANSACTION_onOutgoingEmergencyCall = 30;
        static final int TRANSACTION_onOutgoingEmergencySms = 31;
        static final int TRANSACTION_onPhoneCapabilityChanged = 25;
        static final int TRANSACTION_onPhysicalChannelConfigChanged = 36;
        static final int TRANSACTION_onPreciseCallStateChanged = 14;
        static final int TRANSACTION_onPreciseDataConnectionStateChanged = 15;
        static final int TRANSACTION_onRadioPowerStateChanged = 27;
        static final int TRANSACTION_onRegistrationFailed = 34;
        static final int TRANSACTION_onServiceStateChanged = 1;
        static final int TRANSACTION_onSignalStrengthChanged = 3;
        static final int TRANSACTION_onSignalStrengthsChanged = 12;
        static final int TRANSACTION_onSimultaneousCallingStateChanged = 43;
        static final int TRANSACTION_onSrvccStateChanged = 17;
        static final int TRANSACTION_onUserMobileDataStateChanged = 22;
        static final int TRANSACTION_onVivoDataConnectionStateChanged = 10;
        static final int TRANSACTION_onVivoDisplayInfoChanged = 24;
        static final int TRANSACTION_onVivoServiceStateChanged = 2;
        static final int TRANSACTION_onVoiceActivationStateChanged = 18;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IPhoneStateListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IPhoneStateListener)) {
                return (IPhoneStateListener) iin;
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
                    return "onServiceStateChanged";
                case 2:
                    return "onVivoServiceStateChanged";
                case 3:
                    return "onSignalStrengthChanged";
                case 4:
                    return "onMessageWaitingIndicatorChanged";
                case 5:
                    return "onCallForwardingIndicatorChanged";
                case 6:
                    return "onCellLocationChanged";
                case 7:
                    return "onLegacyCallStateChanged";
                case 8:
                    return "onCallStateChanged";
                case 9:
                    return "onDataConnectionStateChanged";
                case 10:
                    return "onVivoDataConnectionStateChanged";
                case 11:
                    return "onDataActivity";
                case 12:
                    return "onSignalStrengthsChanged";
                case 13:
                    return "onCellInfoChanged";
                case 14:
                    return "onPreciseCallStateChanged";
                case 15:
                    return "onPreciseDataConnectionStateChanged";
                case 16:
                    return "onDataConnectionRealTimeInfoChanged";
                case 17:
                    return "onSrvccStateChanged";
                case 18:
                    return "onVoiceActivationStateChanged";
                case 19:
                    return "onDataActivationStateChanged";
                case 20:
                    return "onOemHookRawEvent";
                case 21:
                    return "onCarrierNetworkChange";
                case 22:
                    return "onUserMobileDataStateChanged";
                case 23:
                    return "onDisplayInfoChanged";
                case 24:
                    return "onVivoDisplayInfoChanged";
                case 25:
                    return "onPhoneCapabilityChanged";
                case 26:
                    return "onActiveDataSubIdChanged";
                case 27:
                    return "onRadioPowerStateChanged";
                case 28:
                    return "onCallStatesChanged";
                case 29:
                    return "onEmergencyNumberListChanged";
                case 30:
                    return "onOutgoingEmergencyCall";
                case 31:
                    return "onOutgoingEmergencySms";
                case 32:
                    return "onCallDisconnectCauseChanged";
                case 33:
                    return "onImsCallDisconnectCauseChanged";
                case 34:
                    return "onRegistrationFailed";
                case 35:
                    return "onBarringInfoChanged";
                case 36:
                    return "onPhysicalChannelConfigChanged";
                case 37:
                    return "onDataEnabledChanged";
                case 38:
                    return "onAllowedNetworkTypesChanged";
                case 39:
                    return "onLinkCapacityEstimateChanged";
                case 40:
                    return "onMediaQualityStatusChanged";
                case 41:
                    return "onCallBackModeStarted";
                case 42:
                    return "onCallBackModeStopped";
                case 43:
                    return "onSimultaneousCallingStateChanged";
                case 44:
                    return "onCarrierRoamingNtnModeChanged";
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
                    ServiceState _arg0 = (ServiceState) data.readTypedObject(ServiceState.CREATOR);
                    data.enforceNoDataAvail();
                    onServiceStateChanged(_arg0);
                    return true;
                case 2:
                    ServiceState _arg02 = (ServiceState) data.readTypedObject(ServiceState.CREATOR);
                    data.enforceNoDataAvail();
                    onVivoServiceStateChanged(_arg02);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    onSignalStrengthChanged(_arg03);
                    return true;
                case 4:
                    boolean _arg04 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onMessageWaitingIndicatorChanged(_arg04);
                    return true;
                case 5:
                    boolean _arg05 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onCallForwardingIndicatorChanged(_arg05);
                    return true;
                case 6:
                    CellIdentity _arg06 = (CellIdentity) data.readTypedObject(CellIdentity.CREATOR);
                    data.enforceNoDataAvail();
                    onCellLocationChanged(_arg06);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    onLegacyCallStateChanged(_arg07, _arg1);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    data.enforceNoDataAvail();
                    onCallStateChanged(_arg08);
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    onDataConnectionStateChanged(_arg09, _arg12);
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    onVivoDataConnectionStateChanged(_arg010, _arg13);
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    data.enforceNoDataAvail();
                    onDataActivity(_arg011);
                    return true;
                case 12:
                    SignalStrength _arg012 = (SignalStrength) data.readTypedObject(SignalStrength.CREATOR);
                    data.enforceNoDataAvail();
                    onSignalStrengthsChanged(_arg012);
                    return true;
                case 13:
                    List<CellInfo> _arg013 = data.createTypedArrayList(CellInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onCellInfoChanged(_arg013);
                    return true;
                case 14:
                    PreciseCallState _arg014 = (PreciseCallState) data.readTypedObject(PreciseCallState.CREATOR);
                    data.enforceNoDataAvail();
                    onPreciseCallStateChanged(_arg014);
                    return true;
                case 15:
                    PreciseDataConnectionState _arg015 = (PreciseDataConnectionState) data.readTypedObject(PreciseDataConnectionState.CREATOR);
                    data.enforceNoDataAvail();
                    onPreciseDataConnectionStateChanged(_arg015);
                    return true;
                case 16:
                    DataConnectionRealTimeInfo _arg016 = (DataConnectionRealTimeInfo) data.readTypedObject(DataConnectionRealTimeInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onDataConnectionRealTimeInfoChanged(_arg016);
                    return true;
                case 17:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    onSrvccStateChanged(_arg017);
                    return true;
                case 18:
                    int _arg018 = data.readInt();
                    data.enforceNoDataAvail();
                    onVoiceActivationStateChanged(_arg018);
                    return true;
                case 19:
                    int _arg019 = data.readInt();
                    data.enforceNoDataAvail();
                    onDataActivationStateChanged(_arg019);
                    return true;
                case 20:
                    byte[] _arg020 = data.createByteArray();
                    data.enforceNoDataAvail();
                    onOemHookRawEvent(_arg020);
                    return true;
                case 21:
                    boolean _arg021 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onCarrierNetworkChange(_arg021);
                    return true;
                case 22:
                    boolean _arg022 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onUserMobileDataStateChanged(_arg022);
                    return true;
                case 23:
                    TelephonyDisplayInfo _arg023 = (TelephonyDisplayInfo) data.readTypedObject(TelephonyDisplayInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onDisplayInfoChanged(_arg023);
                    return true;
                case 24:
                    TelephonyDisplayInfo _arg024 = (TelephonyDisplayInfo) data.readTypedObject(TelephonyDisplayInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onVivoDisplayInfoChanged(_arg024);
                    return true;
                case 25:
                    PhoneCapability _arg025 = (PhoneCapability) data.readTypedObject(PhoneCapability.CREATOR);
                    data.enforceNoDataAvail();
                    onPhoneCapabilityChanged(_arg025);
                    return true;
                case 26:
                    int _arg026 = data.readInt();
                    data.enforceNoDataAvail();
                    onActiveDataSubIdChanged(_arg026);
                    return true;
                case 27:
                    int _arg027 = data.readInt();
                    data.enforceNoDataAvail();
                    onRadioPowerStateChanged(_arg027);
                    return true;
                case 28:
                    List<CallState> _arg028 = data.createTypedArrayList(CallState.CREATOR);
                    data.enforceNoDataAvail();
                    onCallStatesChanged(_arg028);
                    return true;
                case 29:
                    ClassLoader cl = getClass().getClassLoader();
                    Map _arg029 = data.readHashMap(cl);
                    data.enforceNoDataAvail();
                    onEmergencyNumberListChanged(_arg029);
                    return true;
                case 30:
                    EmergencyNumber _arg030 = (EmergencyNumber) data.readTypedObject(EmergencyNumber.CREATOR);
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    onOutgoingEmergencyCall(_arg030, _arg14);
                    return true;
                case 31:
                    EmergencyNumber _arg031 = (EmergencyNumber) data.readTypedObject(EmergencyNumber.CREATOR);
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    onOutgoingEmergencySms(_arg031, _arg15);
                    return true;
                case 32:
                    int _arg032 = data.readInt();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    onCallDisconnectCauseChanged(_arg032, _arg16);
                    return true;
                case 33:
                    ImsReasonInfo _arg033 = (ImsReasonInfo) data.readTypedObject(ImsReasonInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onImsCallDisconnectCauseChanged(_arg033);
                    return true;
                case 34:
                    CellIdentity _arg034 = (CellIdentity) data.readTypedObject(CellIdentity.CREATOR);
                    String _arg17 = data.readString();
                    int _arg2 = data.readInt();
                    int _arg3 = data.readInt();
                    int _arg4 = data.readInt();
                    data.enforceNoDataAvail();
                    onRegistrationFailed(_arg034, _arg17, _arg2, _arg3, _arg4);
                    return true;
                case 35:
                    BarringInfo _arg035 = (BarringInfo) data.readTypedObject(BarringInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onBarringInfoChanged(_arg035);
                    return true;
                case 36:
                    List<PhysicalChannelConfig> _arg036 = data.createTypedArrayList(PhysicalChannelConfig.CREATOR);
                    data.enforceNoDataAvail();
                    onPhysicalChannelConfigChanged(_arg036);
                    return true;
                case 37:
                    boolean _arg037 = data.readBoolean();
                    int _arg18 = data.readInt();
                    data.enforceNoDataAvail();
                    onDataEnabledChanged(_arg037, _arg18);
                    return true;
                case 38:
                    int _arg038 = data.readInt();
                    long _arg19 = data.readLong();
                    data.enforceNoDataAvail();
                    onAllowedNetworkTypesChanged(_arg038, _arg19);
                    return true;
                case 39:
                    List<LinkCapacityEstimate> _arg039 = data.createTypedArrayList(LinkCapacityEstimate.CREATOR);
                    data.enforceNoDataAvail();
                    onLinkCapacityEstimateChanged(_arg039);
                    return true;
                case 40:
                    MediaQualityStatus _arg040 = (MediaQualityStatus) data.readTypedObject(MediaQualityStatus.CREATOR);
                    data.enforceNoDataAvail();
                    onMediaQualityStatusChanged(_arg040);
                    return true;
                case 41:
                    int _arg041 = data.readInt();
                    data.enforceNoDataAvail();
                    onCallBackModeStarted(_arg041);
                    return true;
                case 42:
                    int _arg042 = data.readInt();
                    int _arg110 = data.readInt();
                    data.enforceNoDataAvail();
                    onCallBackModeStopped(_arg042, _arg110);
                    return true;
                case 43:
                    int[] _arg043 = data.createIntArray();
                    data.enforceNoDataAvail();
                    onSimultaneousCallingStateChanged(_arg043);
                    return true;
                case 44:
                    boolean _arg044 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onCarrierRoamingNtnModeChanged(_arg044);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IPhoneStateListener {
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

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onServiceStateChanged(ServiceState serviceState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(serviceState, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onVivoServiceStateChanged(ServiceState serviceState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(serviceState, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onSignalStrengthChanged(int asu) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(asu);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onMessageWaitingIndicatorChanged(boolean mwi) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(mwi);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onCallForwardingIndicatorChanged(boolean cfi) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(cfi);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onCellLocationChanged(CellIdentity location) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(location, 0);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onLegacyCallStateChanged(int state, String incomingNumber) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(state);
                    _data.writeString(incomingNumber);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onCallStateChanged(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onDataConnectionStateChanged(int state, int networkType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(state);
                    _data.writeInt(networkType);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onVivoDataConnectionStateChanged(int state, int networkType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(state);
                    _data.writeInt(networkType);
                    this.mRemote.transact(10, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onDataActivity(int direction) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(direction);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onSignalStrengthsChanged(SignalStrength signalStrength) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(signalStrength, 0);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onCellInfoChanged(List<CellInfo> cellInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedList(cellInfo, 0);
                    this.mRemote.transact(13, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onPreciseCallStateChanged(PreciseCallState callState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(callState, 0);
                    this.mRemote.transact(14, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onPreciseDataConnectionStateChanged(PreciseDataConnectionState dataConnectionState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(dataConnectionState, 0);
                    this.mRemote.transact(15, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onDataConnectionRealTimeInfoChanged(DataConnectionRealTimeInfo dcRtInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(dcRtInfo, 0);
                    this.mRemote.transact(16, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onSrvccStateChanged(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(17, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onVoiceActivationStateChanged(int activationState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(activationState);
                    this.mRemote.transact(18, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onDataActivationStateChanged(int activationState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(activationState);
                    this.mRemote.transact(19, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onOemHookRawEvent(byte[] rawData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeByteArray(rawData);
                    this.mRemote.transact(20, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onCarrierNetworkChange(boolean active) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(active);
                    this.mRemote.transact(21, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onUserMobileDataStateChanged(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(22, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(telephonyDisplayInfo, 0);
                    this.mRemote.transact(23, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onVivoDisplayInfoChanged(TelephonyDisplayInfo vivoTelephonyDisplayInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(vivoTelephonyDisplayInfo, 0);
                    this.mRemote.transact(24, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onPhoneCapabilityChanged(PhoneCapability capability) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(capability, 0);
                    this.mRemote.transact(25, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onActiveDataSubIdChanged(int subId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(subId);
                    this.mRemote.transact(26, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onRadioPowerStateChanged(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(27, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onCallStatesChanged(List<CallState> callStateList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedList(callStateList, 0);
                    this.mRemote.transact(28, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onEmergencyNumberListChanged(Map emergencyNumberList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeMap(emergencyNumberList);
                    this.mRemote.transact(29, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onOutgoingEmergencyCall(EmergencyNumber placedEmergencyNumber, int subscriptionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(placedEmergencyNumber, 0);
                    _data.writeInt(subscriptionId);
                    this.mRemote.transact(30, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onOutgoingEmergencySms(EmergencyNumber sentEmergencyNumber, int subscriptionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(sentEmergencyNumber, 0);
                    _data.writeInt(subscriptionId);
                    this.mRemote.transact(31, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onCallDisconnectCauseChanged(int disconnectCause, int preciseDisconnectCause) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(disconnectCause);
                    _data.writeInt(preciseDisconnectCause);
                    this.mRemote.transact(32, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onImsCallDisconnectCauseChanged(ImsReasonInfo imsReasonInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(imsReasonInfo, 0);
                    this.mRemote.transact(33, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onRegistrationFailed(CellIdentity cellIdentity, String chosenPlmn, int domain, int causeCode, int additionalCauseCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(cellIdentity, 0);
                    _data.writeString(chosenPlmn);
                    _data.writeInt(domain);
                    _data.writeInt(causeCode);
                    _data.writeInt(additionalCauseCode);
                    this.mRemote.transact(34, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onBarringInfoChanged(BarringInfo barringInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(barringInfo, 0);
                    this.mRemote.transact(35, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onPhysicalChannelConfigChanged(List<PhysicalChannelConfig> configs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedList(configs, 0);
                    this.mRemote.transact(36, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onDataEnabledChanged(boolean enabled, int reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    _data.writeInt(reason);
                    this.mRemote.transact(37, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onAllowedNetworkTypesChanged(int reason, long allowedNetworkType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(reason);
                    _data.writeLong(allowedNetworkType);
                    this.mRemote.transact(38, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onLinkCapacityEstimateChanged(List<LinkCapacityEstimate> linkCapacityEstimateList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedList(linkCapacityEstimateList, 0);
                    this.mRemote.transact(39, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onMediaQualityStatusChanged(MediaQualityStatus mediaQualityStatus) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(mediaQualityStatus, 0);
                    this.mRemote.transact(40, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onCallBackModeStarted(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(41, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onCallBackModeStopped(int type, int reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(reason);
                    this.mRemote.transact(42, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onSimultaneousCallingStateChanged(int[] subIds) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(subIds);
                    this.mRemote.transact(43, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListener
            public void onCarrierRoamingNtnModeChanged(boolean active) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(active);
                    this.mRemote.transact(44, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 43;
        }
    }
}
