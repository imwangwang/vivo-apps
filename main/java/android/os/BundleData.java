package android.os;

import android.os.unisocpower.Util;
import android.security.keystore.KeyProperties;
import android.util.ArrayMap;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class BundleData {
    public static final String DATA_EXTRA_APP_STATE_EVENT = "data.extra.APP_STATE_EVENT";
    public static final String DATA_EXTRA_BATTERY_PLUGGED = "data.extra.BATTERY_PLUGGED";
    public static final String DATA_EXTRA_GPS_START_APPS = "data.extra.GPS_START_APPS";
    public static final String DATA_EXTRA_GPS_STOP_APPS = "data.extra.GPS_STOP_APPS";
    public static final String DATA_EXTRA_NOTIFICATION_ACTIVE = "data.extra.NOTIFICATION_ACTIVE";
    public static final String DATA_EXTRA_NOTIFICATION_NOCLEARABLE = "data.extra.NOTIFICATION_NOCLEARABLE";
    public static final String DATA_EXTRA_PACKAGENAME = "data.extra.PACKAGENAME";
    public static final String DATA_EXTRA_PROCESS_STATE = "data.extra.PROCESS_STATE";
    public static final String DATA_EXTRA_RATE = "data.extra.RATE";
    public static final String DATA_EXTRA_RAW_DATA = "data.extra.RAW_DATA";
    public static final String DATA_EXTRA_SCREEN_ON = "data.extra.SCREEN_ON";
    public static final String DATA_EXTRA_SENSOR = "data.extra.SENSOR";
    public static final String DATA_EXTRA_STATE = "data.extra.STATE";
    public static final String DATA_EXTRA_SUBTYPE = "data.extra.SUBTYPE";
    public static final String DATA_EXTRA_TOUCH_EVENT = "data.extra.TOUCH_EVENT";
    public static final String DATA_EXTRA_UID = "data.extra.UID";
    public static final String DATA_EXTRA_USER_SWITCHED = "data.extra.USER_SWITCHED";
    public static final String DATA_EXTRA_VIDEO_HEIGHT = "data.extra.VIDEO_HEIGHT";
    public static final String DATA_EXTRA_VIDEO_WIDTH = "data.extra.VIDEO_WIDTH";
    public static final String DATA_EXTRA_VISIBLE_APPS = "data.extra.VISIBLE_APPS";
    public static final int DATA_SUBTYPE_AUDIO = 1;
    public static final int DATA_SUBTYPE_BATTERY = 6;
    public static final int DATA_SUBTYPE_DEFAULT = 0;
    public static final int DATA_SUBTYPE_GPS = 4;
    public static final int DATA_SUBTYPE_NETWORK = 7;
    public static final int DATA_SUBTYPE_SCREEN = 5;
    public static final int DATA_SUBTYPE_SENSOR = 3;
    public static final int DATA_SUBTYPE_USER_SWITCHED = 8;
    public static final int DATA_SUBTYPE_VIDEO = 2;
    public static final int DATA_TYPE_APP_NOTIFICATION_EVENT = 8;
    public static final int DATA_TYPE_APP_STATE_EVENT = 1;
    public static final int DATA_TYPE_APP_TRANSITION = 2;
    public static final int DATA_TYPE_APP_VIDEO = 6;
    public static final int DATA_TYPE_BATTERY_EVENT = 3;
    public static final int DATA_TYPE_DEV_STATUS = 4;
    public static final int DATA_TYPE_INPUT = 5;
    public static final int DATA_TYPE_PROCESS_STATE = 0;
    public static final int DATA_TYPE_SYSTEM_EVENT = 7;
    public static final int PROCESS_STATE_VENDOR_FINISH = 22;
    public static final int PROCESS_STATE_VENDOR_FIRST = 21;
    public static final int PROCESS_STATE_VENDOR_START = 21;
    public static final int STATE_START = 1;
    public static final int STATE_STOP = 0;
    public static final int SYSTEM_EVENT_FPS_CHANGED = 2;
    public static final int SYSTEM_EVENT_TOUCHRATE_CHANGED = 3;
    public static final int SYSTEM_EVENT_WINDOW_CHANGED = 1;
    static final String TAG = "BundleData";
    public static final int TOUCH_EVENT_DOUBLE_TAP = 3;
    public static final int TOUCH_EVENT_DOWN = 0;
    public static final int TOUCH_EVENT_FLING = 6;
    public static final int TOUCH_EVENT_LONG_PRESS = 4;
    public static final int TOUCH_EVENT_SCROLL = 5;
    public static final int TOUCH_EVENT_SINGLE_TAP = 2;
    public static final int TOUCH_EVENT_UP = 1;
    private Bundle mExtras;
    private int mType;

    public BundleData() {
        this(-1);
    }

    public BundleData(int type) {
        this.mType = type;
    }

    public int getType() {
        return this.mType;
    }

    public BundleData setType(int type) {
        this.mType = type;
        return this;
    }

    public void clear() {
        this.mType = -1;
        if (this.mExtras != null) {
            this.mExtras.clear();
        }
    }

    public boolean getBooleanExtra(String name, boolean defaultValue) {
        return this.mExtras == null ? defaultValue : this.mExtras.getBoolean(name, defaultValue);
    }

    public byte getByteExtra(String name, byte defaultValue) {
        return this.mExtras == null ? defaultValue : this.mExtras.getByte(name, defaultValue).byteValue();
    }

    public short getShortExtra(String name, short defaultValue) {
        return this.mExtras == null ? defaultValue : this.mExtras.getShort(name, defaultValue);
    }

    public char getCharExtra(String name, char defaultValue) {
        return this.mExtras == null ? defaultValue : this.mExtras.getChar(name, defaultValue);
    }

    public int getIntExtra(String name, int defaultValue) {
        return this.mExtras == null ? defaultValue : this.mExtras.getInt(name, defaultValue);
    }

    public long getLongExtra(String name, long defaultValue) {
        return this.mExtras == null ? defaultValue : this.mExtras.getLong(name, defaultValue);
    }

    public float getFloatExtra(String name, float defaultValue) {
        return this.mExtras == null ? defaultValue : this.mExtras.getFloat(name, defaultValue);
    }

    public double getDoubleExtra(String name, double defaultValue) {
        return this.mExtras == null ? defaultValue : this.mExtras.getDouble(name, defaultValue);
    }

    public String getStringExtra(String name) {
        if (this.mExtras == null) {
            return null;
        }
        return this.mExtras.getString(name);
    }

    public ArrayList<String> getStringArrayListExtra(String name) {
        if (this.mExtras == null) {
            return null;
        }
        return this.mExtras.getStringArrayList(name);
    }

    public ArrayList<Integer> getIntegerArrayListExtra(String name) {
        if (this.mExtras == null) {
            return null;
        }
        return this.mExtras.getIntegerArrayList(name);
    }

    public Bundle getBundleExtra(String name) {
        if (this.mExtras == null) {
            return null;
        }
        return this.mExtras.getBundle(name);
    }

    public BundleData putExtra(String name, Bundle value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putBundle(name, value);
        return this;
    }

    public BundleData putExtra(String name, boolean value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putBoolean(name, value);
        return this;
    }

    public BundleData putExtra(String name, byte value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putByte(name, value);
        return this;
    }

    public BundleData putExtra(String name, char value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putChar(name, value);
        return this;
    }

    public BundleData putExtra(String name, short value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putShort(name, value);
        return this;
    }

    public BundleData putExtra(String name, int value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putInt(name, value);
        return this;
    }

    public BundleData putExtra(String name, long value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putLong(name, value);
        return this;
    }

    public BundleData putExtra(String name, float value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putFloat(name, value);
        return this;
    }

    public BundleData putExtra(String name, double value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putDouble(name, value);
        return this;
    }

    public BundleData putExtra(String name, String value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putString(name, value);
        return this;
    }

    public void putExtra(String name, ArrayMap map) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        Bundle bundle = new Bundle();
        bundle.putAll(map);
        this.mExtras.putBundle(name, bundle);
    }

    public BundleData putStringArrayListExtra(String name, ArrayList<String> value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putStringArrayList(name, value);
        return this;
    }

    public BundleData putIntegerArrayListExtra(String name, ArrayList<Integer> value) {
        if (this.mExtras == null) {
            this.mExtras = new Bundle();
        }
        this.mExtras.putIntegerArrayList(name, value);
        return this;
    }

    private String typeToString(int type) {
        String[] str = {"PROCESS_STATE", "APP_STATE_EVENT", "APP_TRANSITION", "BATTERY_EVENT", "DEV_STATUS", "INPUT", "DATA_TYPE_APP_VIDEO", "DATA_TYPE_SYSTEM_EVENT"};
        if (type >= 0 && type < str.length) {
            return str[type];
        }
        return "Unknown Type: " + type;
    }

    private String subTypeToString(int subType) {
        String[] str = {KeyProperties.DIGEST_NONE, "AUDIO", "VIDEO", "SENSOR", "GPS", "SCREEN", "BATTERY", "NETWORK"};
        if (subType >= 0 && subType < str.length) {
            return str[subType];
        }
        return "Unknown subType: " + subType;
    }

    private String stateToString(int state) {
        String[] str = {"STOP", "START"};
        if (state >= 0 && state < str.length) {
            return str[state];
        }
        return "Unknown state: " + state;
    }

    private String touchEventToString(int touchEvent) {
        String[] str = {"DOWN", "UP", "SINGLE_TAP", "DOUBLE_TAP", "LONG_PRESS", "SCROLL", "FLING"};
        if (touchEvent >= 0 && touchEvent < str.length) {
            return str[touchEvent];
        }
        return "Unknown touchEvent: " + touchEvent;
    }

    private String sensorTypeToString(int sensor) {
        String[] str = {KeyProperties.DIGEST_NONE, "TYPE_ACCELEROMETER", "TYPE_MAGNETIC_FIELD", "TYPE_ORIENTATION", "TYPE_GYROSCOPE", "TYPE_LIGHT", "TYPE_PRESSURE", "TYPE_TEMPERATURE", "TYPE_PROXIMITY", "TYPE_GRAVITY", "TYPE_LINEAR_ACCELERATION", "TYPE_ROTATION_VECTOR", "TYPE_RELATIVE_HUMIDITY", "TYPE_AMBIENT_TEMPERATURE", "TYPE_MAGNETIC_FIELD_UNCALIBRATED", "TYPE_GAME_ROTATION_VECTOR", "TYPE_GYROSCOPE_UNCALIBRATED", "TYPE_SIGNIFICANT_MOTION", "TYPE_STEP_DETECTOR", "TYPE_STEP_COUNTER", "TYPE_GEOMAGNETIC_ROTATION_VECTOR", "TYPE_HEART_RATE", "TYPE_TILT_DETECTOR", "TYPE_WAKE_GESTURE", "TYPE_GLANCE_GESTURE", "TYPE_PICK_UP_GESTURE", "TYPE_WRIST_TILT_GESTURE", "TYPE_DEVICE_ORIENTATION", "TYPE_POSE_6DOF", "TYPE_STATIONARY_DETECT", "TYPE_MOTION_DETECT", "TYPE_HEART_BEAT", "TYPE_DYNAMIC_SENSOR_META", "TYPE_ADDITIONAL_INFO", "TYPE_LOW_LATENCY_OFFBODY_DETECT", "TYPE_ACCELEROMETER_UNCALIBRATED"};
        if (sensor < 0 || sensor >= str.length) {
            return "Unknown sensor: " + sensor;
        }
        return str[sensor];
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append(TAG);
        switch (this.mType) {
            case 0:
                int procState = getIntExtra(DATA_EXTRA_PROCESS_STATE, -1);
                int uid = getIntExtra(DATA_EXTRA_UID, -1);
                String packName = getStringExtra(DATA_EXTRA_PACKAGENAME);
                result.append("{ type: " + typeToString(this.mType) + ", packageName: " + packName + ", uid: " + uid + ", processState: " + Util.ProcState2Str(procState) + " }");
                break;
            case 1:
                int stateEvent = getIntExtra(DATA_EXTRA_APP_STATE_EVENT, 0);
                int uid2 = getIntExtra(DATA_EXTRA_UID, -1);
                String packName2 = getStringExtra(DATA_EXTRA_PACKAGENAME);
                result.append("{ type: " + typeToString(this.mType) + ", packageName: " + packName2 + ", uid: " + uid2 + ", stateEvent: " + Util.AppState2Str(stateEvent) + " }");
                break;
            case 2:
                ArrayList<String> appList = getStringArrayListExtra(DATA_EXTRA_VISIBLE_APPS);
                result.append("{ type: " + typeToString(this.mType) + ", visiable apps:");
                if (appList != null) {
                    for (int i = 0; i < appList.size(); i++) {
                        result.append(" " + appList.get(i));
                    }
                }
                result.append(" }");
                break;
            case 3:
                int state = getIntExtra(DATA_EXTRA_STATE, -1);
                int subType = getIntExtra(DATA_EXTRA_SUBTYPE, -1);
                result.append("{ type: " + typeToString(this.mType) + ", subType: " + subTypeToString(subType) + ", state: " + stateToString(state));
                int uid3 = getIntExtra(DATA_EXTRA_UID, -1);
                if (uid3 != -1) {
                    String packName3 = getStringExtra(DATA_EXTRA_PACKAGENAME);
                    result.append(", packageName: " + packName3 + ", uid: " + uid3);
                }
                if (subType == 3) {
                    int sensorType = getIntExtra(DATA_EXTRA_SENSOR, -1);
                    result.append(", sensorType: " + sensorTypeToString(sensorType));
                }
                result.append(" }");
                break;
            case 4:
                int subType2 = getIntExtra(DATA_EXTRA_SUBTYPE, -1);
                if (subType2 == 5) {
                    boolean screenOn = getBooleanExtra(DATA_EXTRA_SCREEN_ON, false);
                    result.append("{ type: " + typeToString(this.mType) + ", subType: " + subTypeToString(subType2) + ", screenOn: " + screenOn + " }");
                    break;
                } else if (subType2 == 6) {
                    boolean plugged = getBooleanExtra(DATA_EXTRA_BATTERY_PLUGGED, false);
                    result.append("{ type: " + typeToString(this.mType) + ", subType: " + subTypeToString(subType2) + ", plugged: " + plugged + " }");
                    break;
                } else {
                    result.append("{ type: " + typeToString(this.mType) + ", subType: " + subTypeToString(subType2) + " }");
                    break;
                }
            case 5:
                int event = getIntExtra(DATA_EXTRA_TOUCH_EVENT, -1);
                result.append("{ type: " + typeToString(this.mType) + ", touchEvent: " + touchEventToString(event) + " }");
                break;
            default:
                result.append("{ type: " + typeToString(this.mType) + " }");
                break;
        }
        return result.toString();
    }
}
