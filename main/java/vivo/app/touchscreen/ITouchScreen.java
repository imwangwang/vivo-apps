package vivo.app.touchscreen;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: classes5.dex */
public interface ITouchScreen extends IInterface {
    public static final String DESCRIPTOR = "vivo.app.touchscreen.ITouchScreen";

    int TouchScreenCallingSwitch(int i) throws RemoteException;

    int TouchScreenDclickSimulateSwitch(int i) throws RemoteException;

    int TouchScreenGetDriverICName() throws RemoteException;

    int TouchScreenGlovesModeSwitch(int i) throws RemoteException;

    int TouchScreenUserDefineGestureGetAttn() throws RemoteException;

    int TouchScreenUserDefineGestureGetScore() throws RemoteException;

    int TouchScreenUserDefineGestureGetThreshold() throws RemoteException;

    int TouchScreenUserDefineGestureSetEnable(int i) throws RemoteException;

    int TouchScreenUserDefineGestureSetEnroll(int i) throws RemoteException;

    int TouchScreenUserDefineGestureSetMode(int i) throws RemoteException;

    int TouchScreenUserDefineGestureSetThreshold(int i) throws RemoteException;

    int TouchScreenUserDefineGestureSetgestureEnable(int i) throws RemoteException;

    int TouchScreenUserDefineGestureWriteIndex(int i) throws RemoteException;

    int TouchScreenUserDefineGestureWriteSignature(byte[] bArr) throws RemoteException;

    int TouchScreenUserDefineGetCoordinates(byte[] bArr) throws RemoteException;

    int TouchScreenUserDefineGetGesturePoints(byte[] bArr) throws RemoteException;

    int TouchScreenUserDefineGetGesturePointsLength() throws RemoteException;

    int TouchScreenUserDefineGetMatchScore(byte[] bArr, byte[] bArr2) throws RemoteException;

    int TouchScreenUserDefineGetMaxNumberSigs() throws RemoteException;

    int TouchScreenUserDefineGetMaxSigLength() throws RemoteException;

    int TouchScreenUserDefineGetgestureEnable() throws RemoteException;

    byte TouchScreenUserDefineReadDetection() throws RemoteException;

    int TouchScreenUserDefineReadIndex() throws RemoteException;

    int TouchScreenUserDefineReadSignature(byte[] bArr) throws RemoteException;

    int TouchSensorRxTx() throws RemoteException;

    void TouchscreenAccStateSet(int i) throws RemoteException;

    void TouchscreenForceNormalEnable(int i, int i2) throws RemoteException;

    void TouchscreenLcdBacklightStateSet(boolean z) throws RemoteException;

    void TouchscreenLcdBacklightStateSetEx(String str, int i, int i2) throws RemoteException;

    int TouchscreenSetFingerGestureSwitch(int i) throws RemoteException;

    int TouchscreenUserDefineGestureClearTemplate() throws RemoteException;

    int TouchscreenUserDefineGestureGetDetectionScore() throws RemoteException;

    int TouchscreenUserDefineGestureGetRegistrationStatus() throws RemoteException;

    int TouchscreenUserDefineGestureGetTemplateData(float[] fArr, float[] fArr2, byte[] bArr) throws RemoteException;

    int TouchscreenUserDefineGestureGetTemplateSize() throws RemoteException;

    int TouchscreenUserDefineGestureGetTraceData(int[] iArr, int[] iArr2, byte[] bArr) throws RemoteException;

    int TouchscreenUserDefineGestureGetTraceSize() throws RemoteException;

    int TouchscreenUserDefineGestureReadDetectionIndex() throws RemoteException;

    int TouchscreenUserDefineGestureReadTemplateDetection() throws RemoteException;

    int TouchscreenUserDefineGestureReadTemplateMaxIndex() throws RemoteException;

    int TouchscreenUserDefineGestureReadTemplateValid() throws RemoteException;

    int TouchscreenUserDefineGestureSetDetectionEnable(int i) throws RemoteException;

    int TouchscreenUserDefineGestureSetEngineEnable(int i) throws RemoteException;

    int TouchscreenUserDefineGestureSetRegistrationBegin(int i) throws RemoteException;

    int TouchscreenUserDefineGestureSetRegistrationEnable(int i) throws RemoteException;

    int TouchscreenUserDefineGestureSetTemplateValid(int i) throws RemoteException;

    int TouchscreenUserDefineGestureWriteTemplateData(float[] fArr, float[] fArr2, byte[] bArr) throws RemoteException;

    int TouchscreenUserDefineGestureWriteTemplateIndex(char c) throws RemoteException;

    int touchScreenClockZoneSet(int[] iArr) throws RemoteException;

    int touchScreenEdgeRejectZoneSet(int i, int i2, int[] iArr, boolean z) throws RemoteException;

    int touchScreenEdgeRejectionLyingGet() throws RemoteException;

    int touchScreenEdgeRejectionSceneGet() throws RemoteException;

    void touchScreenEnterHighRate(int i) throws RemoteException;

    void touchScreenEnterLeatherCoverMode(String str, int i) throws RemoteException;

    String touchScreenGetHigtRateList() throws RemoteException;

    void touchScreenPhoneStateSet(String str) throws RemoteException;

    void touchScreenSetFingerprint(boolean z, int i) throws RemoteException;

    int touchScreenSupportHighRateMode() throws RemoteException;

    String touchServiceInformationGet(String str) throws RemoteException;

    public static class Default implements ITouchScreen {
        @Override // vivo.app.touchscreen.ITouchScreen
        public void TouchscreenLcdBacklightStateSet(boolean isScreenOn) throws RemoteException {
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public void TouchscreenForceNormalEnable(int displayId, int enable) throws RemoteException {
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public void TouchscreenLcdBacklightStateSetEx(String uniqueId, int state, int brigtness) throws RemoteException {
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public void touchScreenEnterLeatherCoverMode(String PackageName, int enterMode) throws RemoteException {
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public void touchScreenSetFingerprint(boolean isSupport, int fingerUnlock) throws RemoteException {
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenSetFingerGestureSwitch(int state) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenDclickSimulateSwitch(int on) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenGlovesModeSwitch(int on) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenCallingSwitch(int on) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchSensorRxTx() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenGetDriverICName() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int touchScreenEdgeRejectZoneSet(int index, int flag, int[] coordinate, boolean enable) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int touchScreenSupportHighRateMode() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public void touchScreenEnterHighRate(int enterHighRate) throws RemoteException {
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public String touchScreenGetHigtRateList() throws RemoteException {
            return null;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public void TouchscreenAccStateSet(int isLandscape) throws RemoteException {
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGestureSetThreshold(int setting) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGestureWriteIndex(int setting) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGestureWriteSignature(byte[] signature) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGestureSetgestureEnable(int setting) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGestureSetEnroll(int setting) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGestureSetEnable(int setting) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGestureSetMode(int setting) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGestureGetAttn() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGestureGetThreshold() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGestureGetScore() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineReadIndex() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineReadSignature(byte[] signature) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public byte TouchScreenUserDefineReadDetection() throws RemoteException {
            return (byte) 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGetMaxSigLength() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGetMaxNumberSigs() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGetgestureEnable() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGetCoordinates(byte[] coordinates) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGetGesturePoints(byte[] points) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGetGesturePointsLength() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchScreenUserDefineGetMatchScore(byte[] signature1, byte[] signature2) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureSetEngineEnable(int setting) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureSetDetectionEnable(int setting) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureSetRegistrationEnable(int setting) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureSetRegistrationBegin(int setting) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureWriteTemplateIndex(char index) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureSetTemplateValid(int setting) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureClearTemplate() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureReadDetectionIndex() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureGetDetectionScore() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureGetRegistrationStatus() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureGetTemplateSize() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureReadTemplateMaxIndex() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureReadTemplateDetection() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureReadTemplateValid() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureGetTraceSize() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureGetTraceData(int[] x_trace, int[] y_trace, byte[] segments) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureGetTemplateData(float[] data, float[] scalefac, byte[] segments) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int TouchscreenUserDefineGestureWriteTemplateData(float[] data, float[] scalefac, byte[] segments) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int touchScreenClockZoneSet(int[] coordinate) throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int touchScreenEdgeRejectionSceneGet() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public int touchScreenEdgeRejectionLyingGet() throws RemoteException {
            return 0;
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public void touchScreenPhoneStateSet(String state) throws RemoteException {
        }

        @Override // vivo.app.touchscreen.ITouchScreen
        public String touchServiceInformationGet(String cmd) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements ITouchScreen {
        static final int TRANSACTION_TouchScreenCallingSwitch = 9;
        static final int TRANSACTION_TouchScreenDclickSimulateSwitch = 7;
        static final int TRANSACTION_TouchScreenGetDriverICName = 11;
        static final int TRANSACTION_TouchScreenGlovesModeSwitch = 8;
        static final int TRANSACTION_TouchScreenUserDefineGestureGetAttn = 24;
        static final int TRANSACTION_TouchScreenUserDefineGestureGetScore = 26;
        static final int TRANSACTION_TouchScreenUserDefineGestureGetThreshold = 25;
        static final int TRANSACTION_TouchScreenUserDefineGestureSetEnable = 22;
        static final int TRANSACTION_TouchScreenUserDefineGestureSetEnroll = 21;
        static final int TRANSACTION_TouchScreenUserDefineGestureSetMode = 23;
        static final int TRANSACTION_TouchScreenUserDefineGestureSetThreshold = 17;
        static final int TRANSACTION_TouchScreenUserDefineGestureSetgestureEnable = 20;
        static final int TRANSACTION_TouchScreenUserDefineGestureWriteIndex = 18;
        static final int TRANSACTION_TouchScreenUserDefineGestureWriteSignature = 19;
        static final int TRANSACTION_TouchScreenUserDefineGetCoordinates = 33;
        static final int TRANSACTION_TouchScreenUserDefineGetGesturePoints = 34;
        static final int TRANSACTION_TouchScreenUserDefineGetGesturePointsLength = 35;
        static final int TRANSACTION_TouchScreenUserDefineGetMatchScore = 36;
        static final int TRANSACTION_TouchScreenUserDefineGetMaxNumberSigs = 31;
        static final int TRANSACTION_TouchScreenUserDefineGetMaxSigLength = 30;
        static final int TRANSACTION_TouchScreenUserDefineGetgestureEnable = 32;
        static final int TRANSACTION_TouchScreenUserDefineReadDetection = 29;
        static final int TRANSACTION_TouchScreenUserDefineReadIndex = 27;
        static final int TRANSACTION_TouchScreenUserDefineReadSignature = 28;
        static final int TRANSACTION_TouchSensorRxTx = 10;
        static final int TRANSACTION_TouchscreenAccStateSet = 16;
        static final int TRANSACTION_TouchscreenForceNormalEnable = 2;
        static final int TRANSACTION_TouchscreenLcdBacklightStateSet = 1;
        static final int TRANSACTION_TouchscreenLcdBacklightStateSetEx = 3;
        static final int TRANSACTION_TouchscreenSetFingerGestureSwitch = 6;
        static final int TRANSACTION_TouchscreenUserDefineGestureClearTemplate = 43;
        static final int TRANSACTION_TouchscreenUserDefineGestureGetDetectionScore = 45;
        static final int TRANSACTION_TouchscreenUserDefineGestureGetRegistrationStatus = 46;
        static final int TRANSACTION_TouchscreenUserDefineGestureGetTemplateData = 53;
        static final int TRANSACTION_TouchscreenUserDefineGestureGetTemplateSize = 47;
        static final int TRANSACTION_TouchscreenUserDefineGestureGetTraceData = 52;
        static final int TRANSACTION_TouchscreenUserDefineGestureGetTraceSize = 51;
        static final int TRANSACTION_TouchscreenUserDefineGestureReadDetectionIndex = 44;
        static final int TRANSACTION_TouchscreenUserDefineGestureReadTemplateDetection = 49;
        static final int TRANSACTION_TouchscreenUserDefineGestureReadTemplateMaxIndex = 48;
        static final int TRANSACTION_TouchscreenUserDefineGestureReadTemplateValid = 50;
        static final int TRANSACTION_TouchscreenUserDefineGestureSetDetectionEnable = 38;
        static final int TRANSACTION_TouchscreenUserDefineGestureSetEngineEnable = 37;
        static final int TRANSACTION_TouchscreenUserDefineGestureSetRegistrationBegin = 40;
        static final int TRANSACTION_TouchscreenUserDefineGestureSetRegistrationEnable = 39;
        static final int TRANSACTION_TouchscreenUserDefineGestureSetTemplateValid = 42;
        static final int TRANSACTION_TouchscreenUserDefineGestureWriteTemplateData = 54;
        static final int TRANSACTION_TouchscreenUserDefineGestureWriteTemplateIndex = 41;
        static final int TRANSACTION_touchScreenClockZoneSet = 55;
        static final int TRANSACTION_touchScreenEdgeRejectZoneSet = 12;
        static final int TRANSACTION_touchScreenEdgeRejectionLyingGet = 57;
        static final int TRANSACTION_touchScreenEdgeRejectionSceneGet = 56;
        static final int TRANSACTION_touchScreenEnterHighRate = 14;
        static final int TRANSACTION_touchScreenEnterLeatherCoverMode = 4;
        static final int TRANSACTION_touchScreenGetHigtRateList = 15;
        static final int TRANSACTION_touchScreenPhoneStateSet = 58;
        static final int TRANSACTION_touchScreenSetFingerprint = 5;
        static final int TRANSACTION_touchScreenSupportHighRateMode = 13;
        static final int TRANSACTION_touchServiceInformationGet = 59;

        public Stub() {
            attachInterface(this, ITouchScreen.DESCRIPTOR);
        }

        public static ITouchScreen asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ITouchScreen.DESCRIPTOR);
            if (iin != null && (iin instanceof ITouchScreen)) {
                return (ITouchScreen) iin;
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
                    return "TouchscreenLcdBacklightStateSet";
                case 2:
                    return "TouchscreenForceNormalEnable";
                case 3:
                    return "TouchscreenLcdBacklightStateSetEx";
                case 4:
                    return "touchScreenEnterLeatherCoverMode";
                case 5:
                    return "touchScreenSetFingerprint";
                case 6:
                    return "TouchscreenSetFingerGestureSwitch";
                case 7:
                    return "TouchScreenDclickSimulateSwitch";
                case 8:
                    return "TouchScreenGlovesModeSwitch";
                case 9:
                    return "TouchScreenCallingSwitch";
                case 10:
                    return "TouchSensorRxTx";
                case 11:
                    return "TouchScreenGetDriverICName";
                case 12:
                    return "touchScreenEdgeRejectZoneSet";
                case 13:
                    return "touchScreenSupportHighRateMode";
                case 14:
                    return "touchScreenEnterHighRate";
                case 15:
                    return "touchScreenGetHigtRateList";
                case 16:
                    return "TouchscreenAccStateSet";
                case 17:
                    return "TouchScreenUserDefineGestureSetThreshold";
                case 18:
                    return "TouchScreenUserDefineGestureWriteIndex";
                case 19:
                    return "TouchScreenUserDefineGestureWriteSignature";
                case 20:
                    return "TouchScreenUserDefineGestureSetgestureEnable";
                case 21:
                    return "TouchScreenUserDefineGestureSetEnroll";
                case 22:
                    return "TouchScreenUserDefineGestureSetEnable";
                case 23:
                    return "TouchScreenUserDefineGestureSetMode";
                case 24:
                    return "TouchScreenUserDefineGestureGetAttn";
                case 25:
                    return "TouchScreenUserDefineGestureGetThreshold";
                case 26:
                    return "TouchScreenUserDefineGestureGetScore";
                case 27:
                    return "TouchScreenUserDefineReadIndex";
                case 28:
                    return "TouchScreenUserDefineReadSignature";
                case 29:
                    return "TouchScreenUserDefineReadDetection";
                case 30:
                    return "TouchScreenUserDefineGetMaxSigLength";
                case 31:
                    return "TouchScreenUserDefineGetMaxNumberSigs";
                case 32:
                    return "TouchScreenUserDefineGetgestureEnable";
                case 33:
                    return "TouchScreenUserDefineGetCoordinates";
                case 34:
                    return "TouchScreenUserDefineGetGesturePoints";
                case 35:
                    return "TouchScreenUserDefineGetGesturePointsLength";
                case 36:
                    return "TouchScreenUserDefineGetMatchScore";
                case 37:
                    return "TouchscreenUserDefineGestureSetEngineEnable";
                case 38:
                    return "TouchscreenUserDefineGestureSetDetectionEnable";
                case 39:
                    return "TouchscreenUserDefineGestureSetRegistrationEnable";
                case 40:
                    return "TouchscreenUserDefineGestureSetRegistrationBegin";
                case 41:
                    return "TouchscreenUserDefineGestureWriteTemplateIndex";
                case 42:
                    return "TouchscreenUserDefineGestureSetTemplateValid";
                case 43:
                    return "TouchscreenUserDefineGestureClearTemplate";
                case 44:
                    return "TouchscreenUserDefineGestureReadDetectionIndex";
                case 45:
                    return "TouchscreenUserDefineGestureGetDetectionScore";
                case 46:
                    return "TouchscreenUserDefineGestureGetRegistrationStatus";
                case 47:
                    return "TouchscreenUserDefineGestureGetTemplateSize";
                case 48:
                    return "TouchscreenUserDefineGestureReadTemplateMaxIndex";
                case 49:
                    return "TouchscreenUserDefineGestureReadTemplateDetection";
                case 50:
                    return "TouchscreenUserDefineGestureReadTemplateValid";
                case 51:
                    return "TouchscreenUserDefineGestureGetTraceSize";
                case 52:
                    return "TouchscreenUserDefineGestureGetTraceData";
                case 53:
                    return "TouchscreenUserDefineGestureGetTemplateData";
                case 54:
                    return "TouchscreenUserDefineGestureWriteTemplateData";
                case 55:
                    return "touchScreenClockZoneSet";
                case 56:
                    return "touchScreenEdgeRejectionSceneGet";
                case 57:
                    return "touchScreenEdgeRejectionLyingGet";
                case 58:
                    return "touchScreenPhoneStateSet";
                case 59:
                    return "touchServiceInformationGet";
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
            byte[] _arg0;
            byte[] _arg02;
            byte[] _arg03;
            int[] _arg04;
            int[] _arg1;
            byte[] _arg2;
            float[] _arg05;
            float[] _arg12;
            byte[] _arg22;
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ITouchScreen.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ITouchScreen.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _arg06 = data.readBoolean();
                    data.enforceNoDataAvail();
                    TouchscreenLcdBacklightStateSet(_arg06);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _arg07 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    TouchscreenForceNormalEnable(_arg07, _arg13);
                    reply.writeNoException();
                    return true;
                case 3:
                    String _arg08 = data.readString();
                    int _arg14 = data.readInt();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    TouchscreenLcdBacklightStateSetEx(_arg08, _arg14, _arg23);
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg09 = data.readString();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    touchScreenEnterLeatherCoverMode(_arg09, _arg15);
                    reply.writeNoException();
                    return true;
                case 5:
                    boolean _arg010 = data.readBoolean();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    touchScreenSetFingerprint(_arg010, _arg16);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg011 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result = TouchscreenSetFingerGestureSwitch(_arg011);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 7:
                    int _arg012 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result2 = TouchScreenDclickSimulateSwitch(_arg012);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 8:
                    int _arg013 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result3 = TouchScreenGlovesModeSwitch(_arg013);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 9:
                    int _arg014 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result4 = TouchScreenCallingSwitch(_arg014);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 10:
                    int _result5 = TouchSensorRxTx();
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 11:
                    int _result6 = TouchScreenGetDriverICName();
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 12:
                    int _arg015 = data.readInt();
                    int _arg17 = data.readInt();
                    int[] _arg24 = data.createIntArray();
                    boolean _arg3 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result7 = touchScreenEdgeRejectZoneSet(_arg015, _arg17, _arg24, _arg3);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 13:
                    int _result8 = touchScreenSupportHighRateMode();
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 14:
                    int _arg016 = data.readInt();
                    data.enforceNoDataAvail();
                    touchScreenEnterHighRate(_arg016);
                    reply.writeNoException();
                    return true;
                case 15:
                    String _result9 = touchScreenGetHigtRateList();
                    reply.writeNoException();
                    reply.writeString(_result9);
                    return true;
                case 16:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    TouchscreenAccStateSet(_arg017);
                    reply.writeNoException();
                    return true;
                case 17:
                    int _arg018 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result10 = TouchScreenUserDefineGestureSetThreshold(_arg018);
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 18:
                    int _arg019 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result11 = TouchScreenUserDefineGestureWriteIndex(_arg019);
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 19:
                    byte[] _arg020 = data.createByteArray();
                    data.enforceNoDataAvail();
                    int _result12 = TouchScreenUserDefineGestureWriteSignature(_arg020);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 20:
                    int _arg021 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result13 = TouchScreenUserDefineGestureSetgestureEnable(_arg021);
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 21:
                    int _arg022 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result14 = TouchScreenUserDefineGestureSetEnroll(_arg022);
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 22:
                    int _arg023 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result15 = TouchScreenUserDefineGestureSetEnable(_arg023);
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 23:
                    int _arg024 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result16 = TouchScreenUserDefineGestureSetMode(_arg024);
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    return true;
                case 24:
                    int _result17 = TouchScreenUserDefineGestureGetAttn();
                    reply.writeNoException();
                    reply.writeInt(_result17);
                    return true;
                case 25:
                    int _result18 = TouchScreenUserDefineGestureGetThreshold();
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 26:
                    int _result19 = TouchScreenUserDefineGestureGetScore();
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 27:
                    int _result20 = TouchScreenUserDefineReadIndex();
                    reply.writeNoException();
                    reply.writeInt(_result20);
                    return true;
                case 28:
                    int _arg0_length = data.readInt();
                    if (_arg0_length < 0) {
                        _arg0 = null;
                    } else {
                        _arg0 = new byte[_arg0_length];
                    }
                    data.enforceNoDataAvail();
                    int _result21 = TouchScreenUserDefineReadSignature(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result21);
                    reply.writeByteArray(_arg0);
                    return true;
                case 29:
                    byte _result22 = TouchScreenUserDefineReadDetection();
                    reply.writeNoException();
                    reply.writeByte(_result22);
                    return true;
                case 30:
                    int _result23 = TouchScreenUserDefineGetMaxSigLength();
                    reply.writeNoException();
                    reply.writeInt(_result23);
                    return true;
                case 31:
                    int _result24 = TouchScreenUserDefineGetMaxNumberSigs();
                    reply.writeNoException();
                    reply.writeInt(_result24);
                    return true;
                case 32:
                    int _result25 = TouchScreenUserDefineGetgestureEnable();
                    reply.writeNoException();
                    reply.writeInt(_result25);
                    return true;
                case 33:
                    int _arg0_length2 = data.readInt();
                    if (_arg0_length2 < 0) {
                        _arg02 = null;
                    } else {
                        _arg02 = new byte[_arg0_length2];
                    }
                    data.enforceNoDataAvail();
                    int _result26 = TouchScreenUserDefineGetCoordinates(_arg02);
                    reply.writeNoException();
                    reply.writeInt(_result26);
                    reply.writeByteArray(_arg02);
                    return true;
                case 34:
                    int _arg0_length3 = data.readInt();
                    if (_arg0_length3 < 0) {
                        _arg03 = null;
                    } else {
                        _arg03 = new byte[_arg0_length3];
                    }
                    data.enforceNoDataAvail();
                    int _result27 = TouchScreenUserDefineGetGesturePoints(_arg03);
                    reply.writeNoException();
                    reply.writeInt(_result27);
                    reply.writeByteArray(_arg03);
                    return true;
                case 35:
                    int _result28 = TouchScreenUserDefineGetGesturePointsLength();
                    reply.writeNoException();
                    reply.writeInt(_result28);
                    return true;
                case 36:
                    byte[] _arg025 = data.createByteArray();
                    byte[] _arg18 = data.createByteArray();
                    data.enforceNoDataAvail();
                    int _result29 = TouchScreenUserDefineGetMatchScore(_arg025, _arg18);
                    reply.writeNoException();
                    reply.writeInt(_result29);
                    return true;
                case 37:
                    int _arg026 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result30 = TouchscreenUserDefineGestureSetEngineEnable(_arg026);
                    reply.writeNoException();
                    reply.writeInt(_result30);
                    return true;
                case 38:
                    int _arg027 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result31 = TouchscreenUserDefineGestureSetDetectionEnable(_arg027);
                    reply.writeNoException();
                    reply.writeInt(_result31);
                    return true;
                case 39:
                    int _arg028 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result32 = TouchscreenUserDefineGestureSetRegistrationEnable(_arg028);
                    reply.writeNoException();
                    reply.writeInt(_result32);
                    return true;
                case 40:
                    int _arg029 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result33 = TouchscreenUserDefineGestureSetRegistrationBegin(_arg029);
                    reply.writeNoException();
                    reply.writeInt(_result33);
                    return true;
                case 41:
                    int _arg030 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result34 = TouchscreenUserDefineGestureWriteTemplateIndex((char) _arg030);
                    reply.writeNoException();
                    reply.writeInt(_result34);
                    return true;
                case 42:
                    int _arg031 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result35 = TouchscreenUserDefineGestureSetTemplateValid(_arg031);
                    reply.writeNoException();
                    reply.writeInt(_result35);
                    return true;
                case 43:
                    int _result36 = TouchscreenUserDefineGestureClearTemplate();
                    reply.writeNoException();
                    reply.writeInt(_result36);
                    return true;
                case 44:
                    int _result37 = TouchscreenUserDefineGestureReadDetectionIndex();
                    reply.writeNoException();
                    reply.writeInt(_result37);
                    return true;
                case 45:
                    int _result38 = TouchscreenUserDefineGestureGetDetectionScore();
                    reply.writeNoException();
                    reply.writeInt(_result38);
                    return true;
                case 46:
                    int _result39 = TouchscreenUserDefineGestureGetRegistrationStatus();
                    reply.writeNoException();
                    reply.writeInt(_result39);
                    return true;
                case 47:
                    int _result40 = TouchscreenUserDefineGestureGetTemplateSize();
                    reply.writeNoException();
                    reply.writeInt(_result40);
                    return true;
                case 48:
                    int _result41 = TouchscreenUserDefineGestureReadTemplateMaxIndex();
                    reply.writeNoException();
                    reply.writeInt(_result41);
                    return true;
                case 49:
                    int _result42 = TouchscreenUserDefineGestureReadTemplateDetection();
                    reply.writeNoException();
                    reply.writeInt(_result42);
                    return true;
                case 50:
                    int _result43 = TouchscreenUserDefineGestureReadTemplateValid();
                    reply.writeNoException();
                    reply.writeInt(_result43);
                    return true;
                case 51:
                    int _result44 = TouchscreenUserDefineGestureGetTraceSize();
                    reply.writeNoException();
                    reply.writeInt(_result44);
                    return true;
                case 52:
                    int _arg0_length4 = data.readInt();
                    if (_arg0_length4 < 0) {
                        _arg04 = null;
                    } else {
                        _arg04 = new int[_arg0_length4];
                    }
                    int _arg1_length = data.readInt();
                    if (_arg1_length < 0) {
                        _arg1 = null;
                    } else {
                        _arg1 = new int[_arg1_length];
                    }
                    int _arg2_length = data.readInt();
                    if (_arg2_length < 0) {
                        _arg2 = null;
                    } else {
                        _arg2 = new byte[_arg2_length];
                    }
                    data.enforceNoDataAvail();
                    int _result45 = TouchscreenUserDefineGestureGetTraceData(_arg04, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeInt(_result45);
                    reply.writeIntArray(_arg04);
                    reply.writeIntArray(_arg1);
                    reply.writeByteArray(_arg2);
                    return true;
                case 53:
                    int _arg0_length5 = data.readInt();
                    if (_arg0_length5 < 0) {
                        _arg05 = null;
                    } else {
                        _arg05 = new float[_arg0_length5];
                    }
                    int _arg1_length2 = data.readInt();
                    if (_arg1_length2 < 0) {
                        _arg12 = null;
                    } else {
                        _arg12 = new float[_arg1_length2];
                    }
                    int _arg2_length2 = data.readInt();
                    if (_arg2_length2 < 0) {
                        _arg22 = null;
                    } else {
                        _arg22 = new byte[_arg2_length2];
                    }
                    data.enforceNoDataAvail();
                    int _result46 = TouchscreenUserDefineGestureGetTemplateData(_arg05, _arg12, _arg22);
                    reply.writeNoException();
                    reply.writeInt(_result46);
                    reply.writeFloatArray(_arg05);
                    reply.writeFloatArray(_arg12);
                    reply.writeByteArray(_arg22);
                    return true;
                case 54:
                    float[] _arg032 = data.createFloatArray();
                    float[] _arg19 = data.createFloatArray();
                    byte[] _arg25 = data.createByteArray();
                    data.enforceNoDataAvail();
                    int _result47 = TouchscreenUserDefineGestureWriteTemplateData(_arg032, _arg19, _arg25);
                    reply.writeNoException();
                    reply.writeInt(_result47);
                    return true;
                case 55:
                    int[] _arg033 = data.createIntArray();
                    data.enforceNoDataAvail();
                    int _result48 = touchScreenClockZoneSet(_arg033);
                    reply.writeNoException();
                    reply.writeInt(_result48);
                    return true;
                case 56:
                    int _result49 = touchScreenEdgeRejectionSceneGet();
                    reply.writeNoException();
                    reply.writeInt(_result49);
                    return true;
                case 57:
                    int _result50 = touchScreenEdgeRejectionLyingGet();
                    reply.writeNoException();
                    reply.writeInt(_result50);
                    return true;
                case 58:
                    String _arg034 = data.readString();
                    data.enforceNoDataAvail();
                    touchScreenPhoneStateSet(_arg034);
                    reply.writeNoException();
                    return true;
                case 59:
                    String _arg035 = data.readString();
                    data.enforceNoDataAvail();
                    String _result51 = touchServiceInformationGet(_arg035);
                    reply.writeNoException();
                    reply.writeString(_result51);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements ITouchScreen {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITouchScreen.DESCRIPTOR;
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public void TouchscreenLcdBacklightStateSet(boolean isScreenOn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeBoolean(isScreenOn);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public void TouchscreenForceNormalEnable(int displayId, int enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeInt(enable);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public void TouchscreenLcdBacklightStateSetEx(String uniqueId, int state, int brigtness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeString(uniqueId);
                    _data.writeInt(state);
                    _data.writeInt(brigtness);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public void touchScreenEnterLeatherCoverMode(String PackageName, int enterMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeString(PackageName);
                    _data.writeInt(enterMode);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public void touchScreenSetFingerprint(boolean isSupport, int fingerUnlock) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeBoolean(isSupport);
                    _data.writeInt(fingerUnlock);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenSetFingerGestureSwitch(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenDclickSimulateSwitch(int on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(on);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenGlovesModeSwitch(int on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(on);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenCallingSwitch(int on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(on);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchSensorRxTx() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenGetDriverICName() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int touchScreenEdgeRejectZoneSet(int index, int flag, int[] coordinate, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(index);
                    _data.writeInt(flag);
                    _data.writeIntArray(coordinate);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int touchScreenSupportHighRateMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public void touchScreenEnterHighRate(int enterHighRate) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(enterHighRate);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public String touchScreenGetHigtRateList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public void TouchscreenAccStateSet(int isLandscape) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(isLandscape);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGestureSetThreshold(int setting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(setting);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGestureWriteIndex(int setting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(setting);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGestureWriteSignature(byte[] signature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeByteArray(signature);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGestureSetgestureEnable(int setting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(setting);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGestureSetEnroll(int setting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(setting);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGestureSetEnable(int setting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(setting);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGestureSetMode(int setting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(setting);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGestureGetAttn() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGestureGetThreshold() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGestureGetScore() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineReadIndex() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineReadSignature(byte[] signature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(signature.length);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    _reply.readByteArray(signature);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public byte TouchScreenUserDefineReadDetection() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    byte _result = _reply.readByte();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGetMaxSigLength() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGetMaxNumberSigs() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGetgestureEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGetCoordinates(byte[] coordinates) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(coordinates.length);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    _reply.readByteArray(coordinates);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGetGesturePoints(byte[] points) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(points.length);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    _reply.readByteArray(points);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGetGesturePointsLength() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchScreenUserDefineGetMatchScore(byte[] signature1, byte[] signature2) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeByteArray(signature1);
                    _data.writeByteArray(signature2);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureSetEngineEnable(int setting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(setting);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureSetDetectionEnable(int setting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(setting);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureSetRegistrationEnable(int setting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(setting);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureSetRegistrationBegin(int setting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(setting);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureWriteTemplateIndex(char index) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(index);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureSetTemplateValid(int setting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(setting);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureClearTemplate() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureReadDetectionIndex() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureGetDetectionScore() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureGetRegistrationStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureGetTemplateSize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureReadTemplateMaxIndex() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureReadTemplateDetection() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureReadTemplateValid() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureGetTraceSize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureGetTraceData(int[] x_trace, int[] y_trace, byte[] segments) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(x_trace.length);
                    _data.writeInt(y_trace.length);
                    _data.writeInt(segments.length);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    _reply.readIntArray(x_trace);
                    _reply.readIntArray(y_trace);
                    _reply.readByteArray(segments);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureGetTemplateData(float[] data, float[] scalefac, byte[] segments) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeInt(data.length);
                    _data.writeInt(scalefac.length);
                    _data.writeInt(segments.length);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    _reply.readFloatArray(data);
                    _reply.readFloatArray(scalefac);
                    _reply.readByteArray(segments);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int TouchscreenUserDefineGestureWriteTemplateData(float[] data, float[] scalefac, byte[] segments) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeFloatArray(data);
                    _data.writeFloatArray(scalefac);
                    _data.writeByteArray(segments);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int touchScreenClockZoneSet(int[] coordinate) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeIntArray(coordinate);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int touchScreenEdgeRejectionSceneGet() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public int touchScreenEdgeRejectionLyingGet() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public void touchScreenPhoneStateSet(String state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeString(state);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vivo.app.touchscreen.ITouchScreen
            public String touchServiceInformationGet(String cmd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITouchScreen.DESCRIPTOR);
                    _data.writeString(cmd);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 58;
        }
    }
}
