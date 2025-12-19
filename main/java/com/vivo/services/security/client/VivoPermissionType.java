package com.vivo.services.security.client;

import android.Manifest;
import java.util.HashMap;

/* loaded from: classes5.dex */
public enum VivoPermissionType {
    SEND_SMS(0, VivoPermissionCategory.COMMUNICATION, VivoPermissionGroup.SMS, true),
    SEND_MMS(1, VivoPermissionCategory.COMMUNICATION, VivoPermissionGroup.CUSTOM, true),
    CALL_PHONE(2, VivoPermissionCategory.COMMUNICATION, VivoPermissionGroup.PHONE, true),
    READ_SMS(4, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.SMS, true),
    WRITE_SMS(5, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CUSTOM, true),
    READ_MMS(6, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, false),
    WRITE_MMS(7, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, false),
    READ_CONTACTS(8, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CONTACTS, true),
    WRITE_CONTACTS(9, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CONTACTS, true),
    GET_ACCOUNTS(32, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CONTACTS, true),
    READ_CALL_LOG(10, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CALL_LOG, true),
    WRITE_CALL_LOG(11, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CALL_LOG, true),
    ACCESS_LOCATION(12, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.LOCATION, true),
    READ_PHONE_STATE(13, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.PHONE, true),
    CAMERA_IMAGE(14, VivoPermissionCategory.DEVICE, VivoPermissionGroup.CAMERA, true),
    CAMERA_VIDEO(15, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, false),
    RECORD_AUDIO(16, VivoPermissionCategory.DEVICE, VivoPermissionGroup.MICROPHONE, true),
    CHANGE_NETWORK_STATE(17, VivoPermissionCategory.DEVICE, VivoPermissionGroup.CUSTOM, true),
    CHANGE_WIFI_STATE(18, VivoPermissionCategory.DEVICE, VivoPermissionGroup.CUSTOM, true),
    BLUETOOTH(19, VivoPermissionCategory.DEVICE, VivoPermissionGroup.CUSTOM, true),
    NFC(20, VivoPermissionCategory.DEVICE, VivoPermissionGroup.CUSTOM, true),
    SEND_EMAIL(21, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, false),
    RW_FILE(22, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, true),
    INTERNET(23, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, false),
    THIRD_PHONE(24, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, false),
    SCREENSHOT(25, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, false),
    READ_CALENDAR(26, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CALENDAR, true),
    WRITE_CALENDAR(27, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CALENDAR, true),
    READ_INTERNET_RECORDS(28, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, false),
    WHITE_INTERNET_RECORDS(29, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, false),
    SET_WALLPAPER(30, VivoPermissionCategory.DEVICE, VivoPermissionGroup.CUSTOM, true),
    CUSTOM_WRITE_CLIPBOARD(33, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CUSTOM, true),
    CUSTOM_READ_CLIPBOARD(34, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CUSTOM, true),
    ACTIVITY_RECOGNITION(31, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, true),
    CUSTOM_BODY_SENSOR(35, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, true),
    DEVICE_VISIT_LAN(36, VivoPermissionCategory.DEVICE, VivoPermissionGroup.CUSTOM, true),
    ACCESS_COARSE_LOCATION(37, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.LOCATION, true),
    READ_MEDIA_AUDIO(39, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, true),
    READ_MEDIA_IMAGES(40, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, true),
    READ_MEDIA_VIDEO(41, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, true),
    POST_NOTIFICATIONS(42, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, true),
    NEARBY_DEVICES(38, VivoPermissionCategory.DEVICE, VivoPermissionGroup.NEARBY_DEVICES, true),
    AUTO_START(43, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, true),
    RECORD_PERMISSION(44, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, true),
    INSTALLED_APPS(45, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CUSTOM, true),
    RECEIVE_SMS(46, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.SMS, true),
    READ_MEDIA_VISUAL_USER_SELECTED(47, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.STORAGE, true),
    BACKGROUND_SCREENSHOT_RECORDING(48, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, true),
    READ_WRITE_HEALTH_DATA(49, VivoPermissionCategory.OTHERS, VivoPermissionGroup.CUSTOM, true),
    CUSTOM_ACCESS_SENSOR(50, VivoPermissionCategory.PRIVACY, VivoPermissionGroup.CUSTOM, true),
    LAST(51, VivoPermissionCategory.LAST_CATEGORY, VivoPermissionGroup.CUSTOM);

    private static final HashMap<String, VivoPermissionType> sPermissionMap = new HashMap<>();
    private boolean mBackup;
    private VivoPermissionCategory mCategory;
    private VivoPermissionGroup mGroup;
    private int mTypeId;

    public static final class Constants {
        public static final String AUTO_START = "android.permission.AUTO_START";
        public static final String BACKGROUND_SCREENSHOT_RECORDING = "com.vivo.permission.BACKGROUND_SCREENSHOT_RECORDING";
        public static final String CAMERA_VIDEO = "android.permission.CAMERA_VIDEO";
        public static final String CUSTOM_ACCESS_SENSOR = "com.vivo.permission.CUSTOM_ACCESS_SENSOR";
        public static final String CUSTOM_READ_CLIPBOARD = "com.vivo.permission.clipboard.CLIPBOARD_READ";
        public static final String CUSTOM_READ_MMS = "android.permission.READ_MMS";
        public static final String CUSTOM_SEND_EMAIL = "android.permission.SEND_EMAIL";
        public static final String CUSTOM_SEND_MMS = "android.permission.SEND_MMS";
        public static final String CUSTOM_WRITE_CLIPBOARD = "com.vivo.permission.clipboard.CLIPBOARD_WRITE";
        public static final String CUSTOM_WRITE_MMS = "android.permission.WRITE_MMS";
        public static final String DEVICE_VISIT_LAN = "android.permission.VISIT_LAN";
        public static final String INSTALLED_APPS = "com.android.permission.GET_INSTALLED_APPS";
        public static final String READ_WRITE_HEALTH_DATA = "android.permission.READ_WRITE_HEALTH_DATA";
        public static final String RECORD_PERMISSION = "android.permission.RECORD_PERMISSION";
        public static final int VALUE_ACCESS_COARSE_LOCATION = 37;
        public static final int VALUE_ACCESS_LOCATION = 12;
        public static final int VALUE_ACTIVITY_RECOGNITION = 31;
        public static final int VALUE_AUTO_START = 43;
        public static final int VALUE_BACKGROUND_SCREENSHOT_RECORDING = 48;
        public static final int VALUE_BLUETOOTH = 19;
        public static final int VALUE_CALL_PHONE = 2;
        public static final int VALUE_CAMERA_IMAGE = 14;
        public static final int VALUE_CAMERA_VIDEO = 15;
        public static final int VALUE_CHANGE_NETWORK_STATE = 17;
        public static final int VALUE_CHANGE_WIFI_STATE = 18;
        public static final int VALUE_CUSTOM_ACCESS_SENSOR = 50;
        public static final int VALUE_CUSTOM_BODY_SENSOR = 35;
        public static final int VALUE_CUSTOM_READ_CLIPBOARD = 34;
        public static final int VALUE_CUSTOM_WRITE_CLIPBOARD = 33;
        public static final int VALUE_DEVICE_VISIT_LAN = 36;
        public static final int VALUE_GET_ACCOUNTS = 32;
        public static final int VALUE_INSTALLED_APPS = 45;
        public static final int VALUE_INTERNET = 23;
        public static final int VALUE_LAST = 51;
        public static final int VALUE_NEARBY_DEVICES = 38;
        public static final int VALUE_NFC = 20;
        public static final int VALUE_POST_NOTIFICATIONS = 42;
        public static final int VALUE_READ_CALENDAR = 26;
        public static final int VALUE_READ_CALL_LOG = 10;
        public static final int VALUE_READ_CONTACTS = 8;
        public static final int VALUE_READ_INTERNET_RECORDS = 28;
        public static final int VALUE_READ_MEDIA_AUDIO = 39;
        public static final int VALUE_READ_MEDIA_IMAGES = 40;
        public static final int VALUE_READ_MEDIA_VIDEO = 41;
        public static final int VALUE_READ_MEDIA_VISUAL_USER_SELECTED = 47;
        public static final int VALUE_READ_MMS = 6;
        public static final int VALUE_READ_PHONE_STATE = 13;
        public static final int VALUE_READ_SMS = 4;
        public static final int VALUE_READ_WRITE_HEALTH_DATA = 49;
        public static final int VALUE_RECEIVE_SMS = 46;
        public static final int VALUE_RECORD_AUDIO = 16;
        public static final int VALUE_RECORD_PERMISSION = 44;
        public static final int VALUE_RW_FILE = 22;
        public static final int VALUE_SCREENSHOT = 25;
        public static final int VALUE_SEND_EMAIL = 21;
        public static final int VALUE_SEND_MMS = 1;
        public static final int VALUE_SEND_SMS = 0;
        public static final int VALUE_SET_WALLPAPER = 30;
        public static final int VALUE_THIRD_PHONE = 24;
        public static final int VALUE_WHITE_INTERNET_RECORDS = 29;
        public static final int VALUE_WRITE_CALENDAR = 27;
        public static final int VALUE_WRITE_CALL_LOG = 11;
        public static final int VALUE_WRITE_CONTACTS = 9;
        public static final int VALUE_WRITE_MMS = 7;
        public static final int VALUE_WRITE_SMS = 5;
    }

    static {
        sPermissionMap.put(Manifest.permission.SEND_SMS, SEND_SMS);
        sPermissionMap.put(Constants.CUSTOM_SEND_MMS, SEND_MMS);
        sPermissionMap.put(Manifest.permission.CALL_PHONE, CALL_PHONE);
        sPermissionMap.put(Manifest.permission.READ_SMS, READ_SMS);
        sPermissionMap.put(Manifest.permission.RECEIVE_SMS, RECEIVE_SMS);
        sPermissionMap.put(Manifest.permission.WRITE_SMS, WRITE_SMS);
        sPermissionMap.put(Manifest.permission.RECEIVE_MMS, READ_SMS);
        sPermissionMap.put(Manifest.permission.RECEIVE_WAP_PUSH, READ_SMS);
        sPermissionMap.put(Constants.CUSTOM_READ_MMS, READ_SMS);
        sPermissionMap.put(Constants.CUSTOM_WRITE_MMS, WRITE_SMS);
        sPermissionMap.put(Manifest.permission.READ_CONTACTS, READ_CONTACTS);
        sPermissionMap.put(Manifest.permission.WRITE_CONTACTS, WRITE_CONTACTS);
        sPermissionMap.put(Manifest.permission.GET_ACCOUNTS, GET_ACCOUNTS);
        sPermissionMap.put(Manifest.permission.READ_CALL_LOG, READ_CALL_LOG);
        sPermissionMap.put(Manifest.permission.WRITE_CALL_LOG, WRITE_CALL_LOG);
        sPermissionMap.put(Manifest.permission.ACCESS_FINE_LOCATION, ACCESS_LOCATION);
        sPermissionMap.put(Manifest.permission.ACCESS_COARSE_LOCATION, ACCESS_LOCATION);
        sPermissionMap.put(Manifest.permission.ACCESS_BACKGROUND_LOCATION, ACCESS_LOCATION);
        sPermissionMap.put(Manifest.permission.READ_PHONE_STATE, READ_PHONE_STATE);
        sPermissionMap.put(Manifest.permission.CAMERA, CAMERA_IMAGE);
        sPermissionMap.put(Constants.CAMERA_VIDEO, CAMERA_IMAGE);
        sPermissionMap.put(Manifest.permission.RECORD_AUDIO, RECORD_AUDIO);
        sPermissionMap.put(Constants.CUSTOM_SEND_EMAIL, SEND_EMAIL);
        sPermissionMap.put(Manifest.permission.READ_EXTERNAL_STORAGE, RW_FILE);
        sPermissionMap.put(Manifest.permission.WRITE_EXTERNAL_STORAGE, RW_FILE);
        sPermissionMap.put(Manifest.permission.ACCESS_MEDIA_LOCATION, READ_MEDIA_IMAGES);
        sPermissionMap.put(Manifest.permission.CHANGE_NETWORK_STATE, CHANGE_NETWORK_STATE);
        sPermissionMap.put(Manifest.permission.CHANGE_WIFI_STATE, CHANGE_WIFI_STATE);
        sPermissionMap.put(Manifest.permission.INTERNET, INTERNET);
        sPermissionMap.put(Manifest.permission.NFC, NFC);
        sPermissionMap.put(Manifest.permission.BLUETOOTH, BLUETOOTH);
        sPermissionMap.put(Manifest.permission.READ_CALENDAR, READ_CALENDAR);
        sPermissionMap.put(Manifest.permission.WRITE_CALENDAR, WRITE_CALENDAR);
        sPermissionMap.put(Manifest.permission.SET_WALLPAPER, SET_WALLPAPER);
        sPermissionMap.put(Manifest.permission.ACTIVITY_RECOGNITION, ACTIVITY_RECOGNITION);
        sPermissionMap.put(Constants.CUSTOM_WRITE_CLIPBOARD, CUSTOM_WRITE_CLIPBOARD);
        sPermissionMap.put("com.vivo.permission.clipboard.CLIPBOARD_READ", CUSTOM_READ_CLIPBOARD);
        sPermissionMap.put(Constants.CUSTOM_ACCESS_SENSOR, CUSTOM_ACCESS_SENSOR);
        sPermissionMap.put(Manifest.permission.BODY_SENSORS, CUSTOM_BODY_SENSOR);
        sPermissionMap.put(Constants.DEVICE_VISIT_LAN, DEVICE_VISIT_LAN);
        sPermissionMap.put(Manifest.permission.ACCESS_COARSE_LOCATION, ACCESS_COARSE_LOCATION);
        sPermissionMap.put(Manifest.permission.ACCESS_BACKGROUND_LOCATION, ACCESS_COARSE_LOCATION);
        sPermissionMap.put(Manifest.permission.READ_MEDIA_AUDIO, READ_MEDIA_AUDIO);
        sPermissionMap.put(Manifest.permission.READ_MEDIA_IMAGES, READ_MEDIA_IMAGES);
        sPermissionMap.put(Manifest.permission.READ_MEDIA_VIDEO, READ_MEDIA_VIDEO);
        sPermissionMap.put(Manifest.permission.BODY_SENSORS_BACKGROUND, CUSTOM_BODY_SENSOR);
        sPermissionMap.put(Manifest.permission.POST_NOTIFICATIONS, POST_NOTIFICATIONS);
        sPermissionMap.put(Manifest.permission.BLUETOOTH_SCAN, NEARBY_DEVICES);
        sPermissionMap.put(Manifest.permission.BLUETOOTH_CONNECT, NEARBY_DEVICES);
        sPermissionMap.put(Manifest.permission.BLUETOOTH_ADVERTISE, NEARBY_DEVICES);
        sPermissionMap.put(Manifest.permission.UWB_RANGING, NEARBY_DEVICES);
        sPermissionMap.put(Manifest.permission.NEARBY_WIFI_DEVICES, NEARBY_DEVICES);
        sPermissionMap.put(Constants.AUTO_START, AUTO_START);
        sPermissionMap.put(Constants.RECORD_PERMISSION, RECORD_PERMISSION);
        sPermissionMap.put(Constants.INSTALLED_APPS, INSTALLED_APPS);
        sPermissionMap.put(Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED, READ_MEDIA_VISUAL_USER_SELECTED);
        sPermissionMap.put(Constants.BACKGROUND_SCREENSHOT_RECORDING, BACKGROUND_SCREENSHOT_RECORDING);
        sPermissionMap.put(Constants.READ_WRITE_HEALTH_DATA, READ_WRITE_HEALTH_DATA);
    }

    VivoPermissionType(int typeId, VivoPermissionCategory category) {
        this.mBackup = false;
        this.mTypeId = typeId;
        this.mCategory = category;
    }

    VivoPermissionType(int typeId, VivoPermissionCategory category, VivoPermissionGroup group) {
        this.mBackup = false;
        this.mTypeId = typeId;
        this.mCategory = category;
        this.mGroup = group;
    }

    VivoPermissionType(int typeId, VivoPermissionCategory category, VivoPermissionGroup group, boolean backup) {
        this.mBackup = false;
        this.mTypeId = typeId;
        this.mCategory = category;
        this.mGroup = group;
        this.mBackup = backup;
    }

    public static VivoPermissionType getVPType(int id) {
        VivoPermissionType vivoPermissionType = LAST;
        switch (id) {
            case 0:
                VivoPermissionType type = SEND_SMS;
                return type;
            case 1:
                VivoPermissionType type2 = SEND_MMS;
                return type2;
            case 2:
                VivoPermissionType type3 = CALL_PHONE;
                return type3;
            case 3:
            default:
                VivoPermissionType type4 = LAST;
                return type4;
            case 4:
                VivoPermissionType type5 = READ_SMS;
                return type5;
            case 5:
                VivoPermissionType type6 = WRITE_SMS;
                return type6;
            case 6:
                VivoPermissionType type7 = READ_MMS;
                return type7;
            case 7:
                VivoPermissionType type8 = WRITE_MMS;
                return type8;
            case 8:
                VivoPermissionType type9 = READ_CONTACTS;
                return type9;
            case 9:
                VivoPermissionType type10 = WRITE_CONTACTS;
                return type10;
            case 10:
                VivoPermissionType type11 = READ_CALL_LOG;
                return type11;
            case 11:
                VivoPermissionType type12 = WRITE_CALL_LOG;
                return type12;
            case 12:
                VivoPermissionType type13 = ACCESS_LOCATION;
                return type13;
            case 13:
                VivoPermissionType type14 = READ_PHONE_STATE;
                return type14;
            case 14:
                VivoPermissionType type15 = CAMERA_IMAGE;
                return type15;
            case 15:
                VivoPermissionType type16 = CAMERA_VIDEO;
                return type16;
            case 16:
                VivoPermissionType type17 = RECORD_AUDIO;
                return type17;
            case 17:
                VivoPermissionType type18 = CHANGE_NETWORK_STATE;
                return type18;
            case 18:
                VivoPermissionType type19 = CHANGE_WIFI_STATE;
                return type19;
            case 19:
                VivoPermissionType type20 = BLUETOOTH;
                return type20;
            case 20:
                VivoPermissionType type21 = NFC;
                return type21;
            case 21:
                VivoPermissionType type22 = SEND_EMAIL;
                return type22;
            case 22:
                VivoPermissionType type23 = RW_FILE;
                return type23;
            case 23:
                VivoPermissionType type24 = INTERNET;
                return type24;
            case 24:
                VivoPermissionType type25 = THIRD_PHONE;
                return type25;
            case 25:
                VivoPermissionType type26 = SCREENSHOT;
                return type26;
            case 26:
                VivoPermissionType type27 = READ_CALENDAR;
                return type27;
            case 27:
                VivoPermissionType type28 = WRITE_CALENDAR;
                return type28;
            case 28:
                VivoPermissionType type29 = READ_INTERNET_RECORDS;
                return type29;
            case 29:
                VivoPermissionType type30 = WHITE_INTERNET_RECORDS;
                return type30;
            case 30:
                VivoPermissionType type31 = SET_WALLPAPER;
                return type31;
            case 31:
                VivoPermissionType type32 = ACTIVITY_RECOGNITION;
                return type32;
            case 32:
                VivoPermissionType type33 = GET_ACCOUNTS;
                return type33;
            case 33:
                VivoPermissionType type34 = CUSTOM_WRITE_CLIPBOARD;
                return type34;
            case 34:
                VivoPermissionType type35 = CUSTOM_READ_CLIPBOARD;
                return type35;
            case 35:
                VivoPermissionType type36 = CUSTOM_BODY_SENSOR;
                return type36;
            case 36:
                VivoPermissionType type37 = DEVICE_VISIT_LAN;
                return type37;
            case 37:
                VivoPermissionType type38 = ACCESS_COARSE_LOCATION;
                return type38;
            case 38:
                VivoPermissionType type39 = NEARBY_DEVICES;
                return type39;
            case 39:
                VivoPermissionType type40 = READ_MEDIA_AUDIO;
                return type40;
            case 40:
                VivoPermissionType type41 = READ_MEDIA_IMAGES;
                return type41;
            case 41:
                VivoPermissionType type42 = READ_MEDIA_VIDEO;
                return type42;
            case 42:
                VivoPermissionType type43 = POST_NOTIFICATIONS;
                return type43;
            case 43:
                VivoPermissionType type44 = AUTO_START;
                return type44;
            case 44:
                VivoPermissionType type45 = RECORD_PERMISSION;
                return type45;
            case 45:
                VivoPermissionType type46 = INSTALLED_APPS;
                return type46;
            case 46:
                VivoPermissionType type47 = RECEIVE_SMS;
                return type47;
            case 47:
                VivoPermissionType type48 = READ_MEDIA_VISUAL_USER_SELECTED;
                return type48;
            case 48:
                VivoPermissionType type49 = BACKGROUND_SCREENSHOT_RECORDING;
                return type49;
            case 49:
                VivoPermissionType type50 = READ_WRITE_HEALTH_DATA;
                return type50;
            case 50:
                VivoPermissionType type51 = CUSTOM_ACCESS_SENSOR;
                return type51;
        }
    }

    public static VivoPermissionType getVPType(String key) {
        VivoPermissionType type = sPermissionMap.get(key);
        if (type != null) {
            return type;
        }
        VivoPermissionManager.printfDebug("Permission=" + key + ", return LAST.");
        return LAST;
    }

    public VivoPermissionCategory getVPCategory() {
        float osVer = VivoPermissionManager.getOSVersion();
        if (osVer < 3.0f && this.mTypeId == 26) {
            this.mCategory = VivoPermissionCategory.OTHERS;
        }
        return this.mCategory;
    }

    public VivoPermissionGroup getVPGroup() {
        return this.mGroup;
    }

    public boolean isBackup() {
        return this.mBackup;
    }

    public int getVPTypeId() {
        return this.mTypeId;
    }

    public static boolean isValidTypeId(int type) {
        if (type < 0 || type >= 51) {
            return false;
        }
        return true;
    }

    public enum VivoPermissionCategory {
        COMMUNICATION(0),
        PRIVACY(1),
        DEVICE(2),
        OTHERS(3),
        LAST_CATEGORY(4);

        private int mValue;

        VivoPermissionCategory(int value) {
            this.mValue = value;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    public enum VivoPermissionGroup {
        PHONE(Manifest.permission_group.PHONE),
        CALL_LOG(Manifest.permission_group.CALL_LOG),
        CONTACTS(Manifest.permission_group.CONTACTS),
        CALENDAR(Manifest.permission_group.CALENDAR),
        SMS(Manifest.permission_group.SMS),
        STORAGE(Manifest.permission_group.STORAGE),
        LOCATION(Manifest.permission_group.LOCATION),
        MICROPHONE(Manifest.permission_group.MICROPHONE),
        CAMERA(Manifest.permission_group.CAMERA),
        SENSORS(Manifest.permission_group.SENSORS),
        NEARBY_DEVICES(Manifest.permission_group.NEARBY_DEVICES),
        CUSTOM("vivo.permission-group.CUSTOM");

        private String mName;

        VivoPermissionGroup(String value) {
            this.mName = value;
        }

        public String getValue() {
            return this.mName;
        }
    }
}
