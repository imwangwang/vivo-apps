package com.android.internal.telephony;

import android.content.Context;
import android.os.Message;
import android.os.Messenger;
import android.os.SystemProperties;
import android.telephony.PinResult;
import android.telephony.SubscriptionManager;
import android.util.Log;
import android.util.UniFrameworkComponentFactory;
import com.android.internal.telephony.gsm.SmsMessage;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* loaded from: classes5.dex */
public class UniFrameworkTelephonyManager {
    private static final String BOOT_PRODUCT_HARDWARE_SKU = "ro.boot.product.hardware.sku";
    public static final String CB_FACILITY_BA_PC = "PC";
    public static final String CB_FACILITY_BA_PC_PUK = "PCP";
    public static final String CB_FACILITY_BA_PN = "PN";
    public static final String CB_FACILITY_BA_PN_PUK = "PNP";
    public static final String CB_FACILITY_BA_PP = "PP";
    public static final String CB_FACILITY_BA_PP_PUK = "PPP";
    public static final String CB_FACILITY_BA_PS = "PS";
    public static final String CB_FACILITY_BA_PS_PUK = "PSP";
    public static final String CB_FACILITY_BA_PU = "PU";
    public static final String CB_FACILITY_BA_PU_PUK = "PUP";
    public static final int CUSTOM_MODE = 2;
    public static final int DATA_MODE = 5;
    private static final String DATA_ONLY = "dataonly";
    public static final int ERROR_MODE = 4;
    private static final String LTE_INDICATOR = "L";
    public static final String MOBILE_DATA_ALWAYS_ONLINE = "mobile_data_always_online";
    private static final String MODEM_CONFIG_PROP = "persist.vendor.radio.modem.config";
    public static final int MVNO_TYPE_PNN = 4;
    public static final int NETWORK_MODE = 1;
    private static final String NR_INDICATOR = "NR";
    public static final int PAY_STATE_UNKNOWN = -1;
    public static final int POST_STATE = 1;
    public static final int POWER_MODE = 3;
    public static final int PRE_STATE = 0;
    public static final int SIMLOCK_CONFIG_AIRTEL = 4;
    public static final int SIMLOCK_CONFIG_JIO = 7;
    public static final int SIMLOCK_CONFIG_MTN = 1;
    public static final int SIMLOCK_CONFIG_ORANGE = 2;
    public static final int SIMLOCK_CONFIG_TIGO = 3;
    public static final int SIMLOCK_CONFIG_TRUE = 5;
    public static final int SIMLOCK_CONFIG_TRUE_EXTENDED = 6;
    public static final int SIMLOCK_VERSION_2 = 2;
    public static final int SIMLOCK_VERSION_4 = 4;
    public static final int SIMLOCK_VERSION_5 = 5;
    public static final int SIM_STATE_BASE = 11;
    public static final int SIM_STATE_CORPORATE_LOCKED = 15;
    public static final int SIM_STATE_CORPORATE_LOCKED_PUK = 20;
    public static final int SIM_STATE_NETWORK_LOCKED = 4;
    public static final int SIM_STATE_NETWORK_LOCKED_PUK = 17;
    public static final int SIM_STATE_NETWORK_SUBSET_LOCKED = 13;
    public static final int SIM_STATE_NETWORK_SUBSET_LOCKED_PUK = 18;
    public static final int SIM_STATE_SERVICE_PROVIDER_LOCKED = 14;
    public static final int SIM_STATE_SERVICE_PROVIDER_LOCKED_PUK = 19;
    public static final int SIM_STATE_SIM_LOCKED = 12;
    public static final int SIM_STATE_SIM_LOCKED_PERMANENTLY = 21;
    public static final int SIM_STATE_SIM_LOCKED_PUK = 16;
    private static final String SINGLE_CONFIG = "ssss";
    private static final String TAG = UniFrameworkTelephonyManager.class.getSimpleName();
    public static final int UNLOCK_BASE = 0;
    public static final int UNLOCK_CORPORATE = 5;
    public static final int UNLOCK_CORPORATE_PUK = 10;
    public static final int UNLOCK_NETWORK = 2;
    public static final int UNLOCK_NETWORK_PUK = 7;
    public static final int UNLOCK_NETWORK_SUBSET = 3;
    public static final int UNLOCK_NETWORK_SUBSET_PUK = 8;
    public static final int UNLOCK_SERVICE_PORIVDER = 4;
    public static final int UNLOCK_SERVICE_PORIVDER_PUK = 9;
    public static final int UNLOCK_SIM = 1;
    public static final int UNLOCK_SIM_PUK = 6;
    public static final int VENDOR_DATA_ENABLED_REASON_FDN = 13;
    public static final int VENDOR_DATA_ENABLED_REASON_MOBILE_DATA_ALWAYS_ONLINE = 12;
    public static final int VENDOR_DATA_ENABLED_REASON_NETWORK_SCAN = 11;
    private static final String WIFI_ONLY = "wifionly";
    private static UniFrameworkTelephonyManager sUniFrameworkTelephonyManager;

    public @interface OperatorSimLockConfig {
    }

    public @interface SimLockVersion {
    }

    public static UniFrameworkTelephonyManager getInstance() {
        if (sUniFrameworkTelephonyManager == null) {
            sUniFrameworkTelephonyManager = UniFrameworkComponentFactory.getInstance().makeUniFrameworkTelephonyManager();
        }
        return sUniFrameworkTelephonyManager;
    }

    public static boolean isDeviceSupportLte() {
        String prop = SystemProperties.get(MODEM_CONFIG_PROP, "");
        if (!prop.isEmpty() && prop.toUpperCase().contains("L")) {
            return true;
        }
        return false;
    }

    public static boolean isDeviceSupportNr() {
        String config = SystemProperties.get(MODEM_CONFIG_PROP, "");
        if (!config.isEmpty() && config.toUpperCase().contains(NR_INDICATOR)) {
            return true;
        }
        return false;
    }

    public static boolean isDeviceSupportDualNr() {
        String[] modemConfigs = SystemProperties.get(MODEM_CONFIG_PROP, "").split(",");
        boolean isMultiSim = !SINGLE_CONFIG.equals(SystemProperties.get(TelephonyProperties.PROPERTY_MULTI_SIM_CONFIG, SINGLE_CONFIG));
        return modemConfigs.length > 1 && modemConfigs[0].contains(NR_INDICATOR) && modemConfigs[1].contains(NR_INDICATOR) && isMultiSim;
    }

    public static boolean isWifiOnlyDevice() {
        return SystemProperties.get(BOOT_PRODUCT_HARDWARE_SKU, "").contains(WIFI_ONLY);
    }

    public static boolean isDataOnlyDevice() {
        return SystemProperties.get(BOOT_PRODUCT_HARDWARE_SKU, "").contains(DATA_ONLY);
    }

    private static void log(String s) {
        Log.d(TAG, s);
    }

    public static void setTelephonyProperty(int phoneId, String property, String value) {
        String propVal = "";
        String[] p = null;
        String prop = SystemProperties.get(property);
        if (value == null) {
            value = "";
        }
        value.replace(',', ' ');
        if (prop != null) {
            p = prop.split(",");
        }
        if (!SubscriptionManager.isValidPhoneId(phoneId)) {
            log("setTelephonyProperty: invalid phoneId=" + phoneId + " property=" + property + " value: " + value + " prop=" + prop);
            return;
        }
        for (int i = 0; i < phoneId; i++) {
            String str = "";
            if (p != null && i < p.length) {
                str = p[i];
            }
            propVal = propVal + str + ",";
        }
        String propVal2 = propVal + value;
        if (p != null) {
            for (int i2 = phoneId + 1; i2 < p.length; i2++) {
                propVal2 = propVal2 + "," + p[i2];
            }
        }
        int propValLen = propVal2.length();
        try {
            propValLen = propVal2.getBytes("utf-8").length;
        } catch (UnsupportedEncodingException e) {
            log("setTelephonyProperty: utf-8 not supported");
        }
        if (propValLen > 91) {
            log("setTelephonyProperty: property too long phoneId=" + phoneId + " property=" + property + " value: " + value + " propVal=" + propVal2);
        } else {
            SystemProperties.set(property, propVal2);
        }
    }

    public boolean isAllowedEditNum(Context context, int subId) {
        return false;
    }

    public boolean setMsisdnNumber(int subId, String alphaTag, String number, Message onComplete) {
        return false;
    }

    public String getMsisdnNumber(int subId) {
        return "";
    }

    public int getHomeExceptService(int phoneId) {
        return -1;
    }

    public int getRomingExceptService(int phoneId) {
        return -1;
    }

    public boolean areUiccAppsEnabledCard(Context context, int subId) {
        if (context == null) {
            return false;
        }
        SubscriptionManager subManager = SubscriptionManager.from(context);
        return subManager.isActiveSubscriptionId(subId);
    }

    public void setPsDataOff(int phoneId, boolean onOff, int exceptService) {
    }

    public void setDataRoamingEnabled(int subId, boolean isEnabled) {
    }

    public boolean isDefaultDataRoamingEnabled(int subId) {
        return false;
    }

    public String getPnnHomeName(int subId) {
        return "";
    }

    public void setVendorDataEnabled(int phoneId, boolean enabled, int reason) {
    }

    public boolean isAllDataDisconnected(int phoneId) {
        return false;
    }

    public boolean isPsDataOffSupported(Context context, int subId) {
        return false;
    }

    public boolean isNationalRoamingSupported(Context context, int subId) {
        return false;
    }

    public boolean isEmptyApnAllowed(Context context, int subId) {
        return false;
    }

    public boolean isPayStateSupported(Context context, int subId) {
        return false;
    }

    public int getPayState(int phoneId) {
        return -1;
    }

    public void registerUniDataNetworkStateCallback(int subId, android.telephony.IIntegerConsumer consumer) {
    }

    public void unregisterUniDataNetworkStateCallback(int subId) {
    }

    public int getPreferredPrimaryCard() {
        return -1;
    }

    public long getRestrictedNetworkTypeBitMask(int phoneId) {
        return -1L;
    }

    public boolean isNeedPopupPrimaryCardSettingPrompt() {
        return false;
    }

    public boolean isRestrictPreference(int carrierlistType) {
        return false;
    }

    public int getRestrictPreferencePhoneId(int carrierlistType) {
        return -1;
    }

    public boolean isOperatorSimLockEnabled(int config) {
        return false;
    }

    public void initSimLockController(Context context) {
    }

    public int getSimLockVersion() {
        return 2;
    }

    public boolean isWhiteListCard(int phoneId) {
        return true;
    }

    public boolean isDefaultDataCardSwitchAllowed() {
        return true;
    }

    public boolean isSubscriptionPersoEnabled(int phoneId) {
        return false;
    }

    public boolean restrictedNetworkTypeNeeded(int phoneId) {
        return false;
    }

    public int getRestrictedNetTypePhoneId() {
        return -1;
    }

    public int getOpPreferredPrimaryCard() {
        return -1;
    }

    public boolean isDataAllowedForSlot(int phoneId) {
        return true;
    }

    public boolean isSmsAllowedForSlot(int phoneId) {
        return true;
    }

    public boolean isCallAllowedForSlot(int phoneId) {
        return true;
    }

    public boolean isDataRestrictBySimLock(int phoneId) {
        return false;
    }

    public boolean isDataSwitchAllowedForSubsidy() {
        return true;
    }

    public boolean isDisableSimAllowedForSubsidy(int phoneId) {
        return true;
    }

    public boolean isDisableSimAllowedByIccId(String iccId) {
        return true;
    }

    public boolean isOperatorCardForSubsidy(int phoneId) {
        return false;
    }

    public void setUserDataEnabledForSubsidy(int subId, boolean enabled) {
    }

    public void popupDataEnabledForSubsidy(int oldSubId, int newSubId) {
    }

    public int getSubsidyLockStatus(int phoneId) {
        return 0;
    }

    public int getSimLockStatus(int type, int phoneId) {
        return 0;
    }

    public int getSimLockRemainTimes(int unlockType, int phoneId) {
        return 0;
    }

    public String getSimLockWhiteList(int type, int phoneId) {
        return null;
    }

    public int[] getSimLockDummys(int phoneId) {
        return new int[8];
    }

    public void setFacilityLock(String facility, boolean lockState, String password, int serviceClass, String appId, Messenger messenger, int messageWhat, int phoneId) {
    }

    public void setEmergencyOnly(boolean emergencyOnly, Messenger messenger, int messageWhat, int phoneId) {
    }

    public PinResult supplySimDepersonalization(int subId, int type, String pin) {
        return PinResult.getDefaultFailedResult();
    }

    public void forceDetachDataConn(Messenger messenger, int what, int phoneId) {
    }

    public boolean isImpl() {
        return false;
    }

    public SmsMessage.SubmitPdu destPortZeroGetSubmitPdu(byte[] data, SmsMessage.SubmitPdu ret, ByteArrayOutputStream bo) {
        return ret;
    }

    public void endAllLiveCalls(Context context) {
    }

    public boolean getIccFdnEnabled(int subId) {
        return false;
    }

    public int getTypeLabelResourceEx(int type) {
        return -1;
    }

    public void setRadioPower(int phoneId, boolean onOff) {
    }

    public void setSa(int state, int mode, Messenger messenger, int what, int phoneId) {
    }

    public long getAllowedNetworkTypesBitmask(int phoneId) {
        return 0L;
    }

    public void getAllowedNetworkTypes(Messenger messenger, int messageWhat, int phoneId) {
    }
}
