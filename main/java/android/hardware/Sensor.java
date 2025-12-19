package android.hardware;

import android.annotation.SystemApi;
import android.hardware.input.InputSensorInfo;
import java.util.UUID;

/* loaded from: classes.dex */
public final class Sensor {
    private static final int ADDITIONAL_INFO_MASK = 64;
    private static final int ADDITIONAL_INFO_SHIFT = 6;
    private static final int DATA_INJECTION_MASK = 16;
    private static final int DATA_INJECTION_SHIFT = 4;
    private static final int DIRECT_CHANNEL_MASK = 3072;
    private static final int DIRECT_CHANNEL_SHIFT = 10;
    private static final int DIRECT_REPORT_MASK = 896;
    private static final int DIRECT_REPORT_SHIFT = 7;
    private static final int DYNAMIC_SENSOR_MASK = 32;
    private static final int DYNAMIC_SENSOR_SHIFT = 5;
    public static final int REPORTING_MODE_CONTINUOUS = 0;
    private static final int REPORTING_MODE_MASK = 14;
    public static final int REPORTING_MODE_ONE_SHOT = 2;
    public static final int REPORTING_MODE_ON_CHANGE = 1;
    private static final int REPORTING_MODE_SHIFT = 1;
    public static final int REPORTING_MODE_SPECIAL_TRIGGER = 3;
    private static final int SENSOR_FLAG_WAKE_UP_SENSOR = 1;
    public static final String SENSOR_STRING_TYPE_AMBIENT_LIGHT_SCENE = "android.sensor.ambient_light_scene";
    public static final String SENSOR_STRING_TYPE_TILT_DETECTOR = "android.sensor.tilt_detector";
    public static final int SENSOR_TYPE_AMBIENT_LIGHT_SCENE = 66544;
    public static final String STRING_TYPE_ACCELEROMETER = "android.sensor.accelerometer";
    public static final String STRING_TYPE_ACCELEROMETER_LIMITED_AXES = "android.sensor.accelerometer_limited_axes";
    public static final String STRING_TYPE_ACCELEROMETER_LIMITED_AXES_UNCALIBRATED = "android.sensor.accelerometer_limited_axes_uncalibrated";
    public static final String STRING_TYPE_ACCELEROMETER_UNCALIBRATED = "android.sensor.accelerometer_uncalibrated";
    public static final String STRING_TYPE_ACTIVITY = "android.sensor.vivo_activity";
    public static final String STRING_TYPE_AIRPLANE_IDENTIFY = "android.sensor.airplane_identify";
    public static final String STRING_TYPE_AMBIENT_TEMPERATURE = "android.sensor.ambient_temperature";
    public static final String STRING_TYPE_AMD = "android.sensor.amd";
    public static final String STRING_TYPE_ANGLE_DIRECTION = "android.sensor.angle_direction";
    public static final String STRING_TYPE_ANGLE_JUDGE = "android.sensor.angle_judge";
    public static final String STRING_TYPE_DEVICE_ORIENTATION = "android.sensor.device_orientation";
    public static final String STRING_TYPE_DROP_DEPTH = "android.sensor.drop_depth";
    public static final String STRING_TYPE_DROP_DET = "android.sensor.drop_det";
    public static final String STRING_TYPE_DROP_DOWN = "android.sensor.drop_down";

    @SystemApi
    public static final String STRING_TYPE_DYNAMIC_SENSOR_META = "android.sensor.dynamic_sensor_meta";
    public static final String STRING_TYPE_ELEVATOR_DETECT = "android.sensor.elevator_detect";
    public static final String STRING_TYPE_FOLDANGLE = "android.sensor.foldangle";
    public static final String STRING_TYPE_GAME_GESTURE = "android.sensor.game_gesture";
    public static final String STRING_TYPE_GAME_ROTATION_VECTOR = "android.sensor.game_rotation_vector";
    public static final String STRING_TYPE_GEOMAGNETIC_ROTATION_VECTOR = "android.sensor.geomagnetic_rotation_vector";
    public static final String STRING_TYPE_GLANCE_GESTURE = "android.sensor.glance_gesture";
    public static final String STRING_TYPE_GRAVITY = "android.sensor.gravity";
    public static final String STRING_TYPE_GYROSCOPE = "android.sensor.gyroscope";
    public static final String STRING_TYPE_GYROSCOPE_LIMITED_AXES = "android.sensor.gyroscope_limited_axes";
    public static final String STRING_TYPE_GYROSCOPE_LIMITED_AXES_UNCALIBRATED = "android.sensor.gyroscope_limited_axes_uncalibrated";
    public static final String STRING_TYPE_GYROSCOPE_UNCALIBRATED = "android.sensor.gyroscope_uncalibrated";
    public static final String STRING_TYPE_HALLSWITCH = "android.sensor.hallswitch";
    public static final String STRING_TYPE_HEADING = "android.sensor.heading";
    public static final String STRING_TYPE_HEAD_TRACKER = "android.sensor.head_tracker";
    public static final String STRING_TYPE_HEART_BEAT = "android.sensor.heart_beat";
    public static final String STRING_TYPE_HEART_RATE = "android.sensor.heart_rate";
    public static final String STRING_TYPE_HINGE_ANGLE = "android.sensor.hinge_angle";
    public static final String STRING_TYPE_LIGHT = "android.sensor.light";
    public static final String STRING_TYPE_LIGHT_A = "android.sensor.light_a";
    public static final String STRING_TYPE_LIGHT_B = "android.sensor.light_b";
    public static final String STRING_TYPE_LIGHT_CCT = "android.sensor.light_cct";
    public static final String STRING_TYPE_LINEAR_ACCELERATION = "android.sensor.linear_acceleration";
    public static final String STRING_TYPE_LOW_LATENCY_OFFBODY_DETECT = "android.sensor.low_latency_offbody_detect";
    public static final String STRING_TYPE_MAGNETIC_FIELD = "android.sensor.magnetic_field";
    public static final String STRING_TYPE_MAGNETIC_FIELD_UNCALIBRATED = "android.sensor.magnetic_field_uncalibrated";
    public static final String STRING_TYPE_MAG_CALI_RT = "android.sensor.mag_cali_rt";
    public static final String STRING_TYPE_MOTION_DETECT = "android.sensor.motion_detect";
    public static final String STRING_TYPE_OFFSCREEN_ICON = "android.sensor.vivo_offscreen_icon";
    public static final String STRING_TYPE_OIS = "android.sensor.ois";

    @Deprecated
    public static final String STRING_TYPE_ORIENTATION = "android.sensor.orientation";
    public static final String STRING_TYPE_PICK_UP_GESTURE = "android.sensor.pick_up_gesture";
    public static final String STRING_TYPE_POSE_6DOF = "android.sensor.pose_6dof";
    public static final String STRING_TYPE_PRESSURE = "android.sensor.pressure";
    public static final String STRING_TYPE_PROXIMITY = "android.sensor.proximity";
    public static final String STRING_TYPE_PROXIMITYFRONT = "android.sensor.proximityfront";
    public static final String STRING_TYPE_PROXIMITY_A = "android.sensor.proximity_a";
    public static final String STRING_TYPE_PROXIMITY_B = "android.sensor.proximity_b";
    public static final String STRING_TYPE_PROXIMITY_C = "android.sensor.proximity_c";
    public static final String STRING_TYPE_PUTDOWN_DETECT = "android.sensor.raiseup_detect";
    public static final String STRING_TYPE_RAISEUP_DETECT = "android.sensor.raiseup_detect";
    public static final String STRING_TYPE_RELATIVE_HUMIDITY = "android.sensor.relative_humidity";
    public static final String STRING_TYPE_ROTATION_VECTOR = "android.sensor.rotation_vector";
    public static final String STRING_TYPE_SAR_A = "android.sensor.sar_a";
    public static final String STRING_TYPE_SAR_B = "android.sensor.sar_b";
    public static final String STRING_TYPE_SHEATH_HALL = "android.sensor.sheath_hall";
    public static final String STRING_TYPE_SIGNIFICANT_MOTION = "android.sensor.significant_motion";
    public static final String STRING_TYPE_SMARTPROX = "android.sensor.smartprox";
    public static final String STRING_TYPE_SMARTPROX_TP = "android.sensor.smartprox_tp";
    public static final String STRING_TYPE_SMART_SCRN = "android.sensor.smart_scrn";
    public static final String STRING_TYPE_STATIONARY_DETECT = "android.sensor.stationary_detect";
    public static final String STRING_TYPE_STEP_COUNTER = "android.sensor.step_counter";
    public static final String STRING_TYPE_STEP_DETECTOR = "android.sensor.step_detector";

    @Deprecated
    public static final String STRING_TYPE_TEMPERATURE = "android.sensor.temperature";
    public static final String STRING_TYPE_VIVOMOTION_DETECT = "android.sensor.vivomotion_detect";
    public static final String STRING_TYPE_VLOGGER = "android.sensor.vlogger";
    public static final String STRING_TYPE_WAKE_GESTURE = "android.sensor.wake_gesture";
    public static final String STRING_TYPE_WINDOW_ORIENTATION = "android.sensor.window_orientation";

    @SystemApi
    public static final String STRING_TYPE_WRIST_TILT_GESTURE = "android.sensor.wrist_tilt_gesture";
    public static final int TYPE_ACCELEROMETER = 1;
    public static final int TYPE_ACCELEROMETER_LIMITED_AXES = 38;
    public static final int TYPE_ACCELEROMETER_LIMITED_AXES_UNCALIBRATED = 40;
    public static final int TYPE_ACCELEROMETER_UNCALIBRATED = 35;
    public static final int TYPE_ACTIVITY = 66601;
    public static final int TYPE_AIRPLANE_IDENTIFY = 66585;
    public static final int TYPE_ALL = -1;
    public static final int TYPE_AMBIENT_TEMPERATURE = 13;
    public static final int TYPE_AMD = 33171006;
    public static final int TYPE_ANGLE_DIRECTION = 66543;
    public static final int TYPE_ANGLE_JUDGE = 66542;
    public static final int TYPE_DEVICE_ORIENTATION = 27;
    public static final int TYPE_DEVICE_PRIVATE_BASE = 65536;
    public static final int TYPE_DROP_DEPTH = 66561;
    public static final int TYPE_DROP_DET = 66548;
    public static final int TYPE_DROP_DOWN = 66556;

    @SystemApi
    public static final int TYPE_DYNAMIC_SENSOR_META = 32;
    public static final int TYPE_ELEVATOR_DETECT = 66584;
    public static final int TYPE_FOLDANGLE = 66582;
    public static final int TYPE_GAME_GESTURE = 66590;
    public static final int TYPE_GAME_ROTATION_VECTOR = 15;
    public static final int TYPE_GEOMAGNETIC_ROTATION_VECTOR = 20;
    public static final int TYPE_GESTURE = 31;
    public static final int TYPE_GLANCE_GESTURE = 24;
    public static final int TYPE_GRAVITY = 9;
    public static final int TYPE_GYROSCOPE = 4;
    public static final int TYPE_GYROSCOPE_LIMITED_AXES = 39;
    public static final int TYPE_GYROSCOPE_LIMITED_AXES_UNCALIBRATED = 41;
    public static final int TYPE_GYROSCOPE_UNCALIBRATED = 16;
    public static final int TYPE_HALLSWITCH = 66586;
    public static final int TYPE_HEADING = 42;
    public static final int TYPE_HEAD_TRACKER = 37;
    public static final int TYPE_HEART_BEAT = 31;
    public static final int TYPE_HEART_RATE = 21;
    public static final int TYPE_HINGE_ANGLE = 36;
    public static final int TYPE_LIGHT = 5;
    public static final int TYPE_LIGHT_A = 66553;
    public static final int TYPE_LIGHT_B = 66551;
    public static final int TYPE_LIGHT_CCT = 66557;
    public static final int TYPE_LINEAR_ACCELERATION = 10;
    public static final int TYPE_LOW_LATENCY_OFFBODY_DETECT = 34;
    public static final int TYPE_MAGNETIC_FIELD = 2;
    public static final int TYPE_MAGNETIC_FIELD_UNCALIBRATED = 14;
    public static final int TYPE_MAG_CALI_RT = 66545;
    public static final int TYPE_MOTION_DETECT = 30;
    public static final int TYPE_OFFSCREEN_ICON = 66605;
    public static final int TYPE_OIS = 65609;

    @Deprecated
    public static final int TYPE_ORIENTATION = 3;
    public static final int TYPE_PICK_UP_GESTURE = 25;
    public static final int TYPE_POSE_6DOF = 28;
    public static final int TYPE_PRESSURE = 6;
    public static final int TYPE_PROXIMITY = 8;
    public static final int TYPE_PROXIMITYFRONT = 66558;
    public static final int TYPE_PROXIMITY_A = 66552;
    public static final int TYPE_PROXIMITY_B = 66550;
    public static final int TYPE_PROXIMITY_C = 66563;
    public static final int TYPE_PROXIMITY_RAW = 32;
    public static final int TYPE_PUTDOWN_DETECT = 66539;
    public static final int TYPE_RAISEUP_DETECT = 66538;
    public static final int TYPE_RELATIVE_HUMIDITY = 12;
    public static final int TYPE_ROTATION_VECTOR = 11;
    public static final int TYPE_SAR_A = 66559;
    public static final int TYPE_SAR_B = 66560;
    public static final int TYPE_SHEATH_HALL = 66581;
    public static final int TYPE_SIGNIFICANT_MOTION = 17;
    public static final int TYPE_SMARTPROX = 66554;
    public static final int TYPE_SMARTPROX_TP = 66555;
    public static final int TYPE_SMART_SCRN = 66549;
    public static final int TYPE_STATIONARY_DETECT = 29;
    public static final int TYPE_STEP_COUNTER = 19;
    public static final int TYPE_STEP_DETECTOR = 18;

    @Deprecated
    public static final int TYPE_TEMPERATURE = 7;
    public static final int TYPE_TILT_DETECTOR = 22;
    public static final int TYPE_VIVOMOTION_DETECT = 66540;
    public static final int TYPE_VLOGGER = 66566;
    public static final int TYPE_WAKE_GESTURE = 23;
    public static final int TYPE_WINDOW_ORIENTATION = 66537;

    @SystemApi
    public static final int TYPE_WRIST_TILT_GESTURE = 26;
    private static final int[] sSensorReportingModes = {0, 3, 3, 3, 3, 16, 1, 1, 3, 3, 3, 5, 1, 1, 6, 4, 6, 1, 1, 1, 5, 1, 1, 1, 1, 1, 1, 1, 16, 1, 1, 1, 2, 16, 1, 6, 6, 6, 6, 6, 9, 9, 2};
    private int mFifoMaxEventCount;
    private int mFifoReservedEventCount;
    private int mFlags;
    private int mHandle;
    private int mId;
    private int mMaxDelay;
    private float mMaxRange;
    private int mMinDelay;
    private String mName;
    private float mPower;
    private String mRequiredPermission;
    private float mResolution;
    private String mStringType;
    private int mType;
    private UUID mUuid;
    private String mVendor;
    private int mVersion;

    public int getReportingMode() {
        return (this.mFlags & 14) >> 1;
    }

    public int getHighestDirectReportRateLevel() {
        int rateLevel = (this.mFlags & 896) >> 7;
        if (rateLevel > 3) {
            return 3;
        }
        return rateLevel;
    }

    public boolean isDirectChannelTypeSupported(int sharedMemType) {
        switch (sharedMemType) {
            case 1:
                if ((this.mFlags & 1024) <= 0) {
                    break;
                }
                break;
            case 2:
                if ((this.mFlags & 2048) <= 0) {
                    break;
                }
                break;
        }
        return false;
    }

    public static int getMaxLengthValuesArray(Sensor sensor, int sdkLevel) {
        if (sensor.mType == 11 && sdkLevel <= 17) {
            return 3;
        }
        int offset = sensor.mType;
        if (offset >= sSensorReportingModes.length) {
            return 16;
        }
        return sSensorReportingModes[offset];
    }

    Sensor() {
    }

    public Sensor(InputSensorInfo sensorInfo) {
        this.mName = sensorInfo.getName();
        this.mVendor = sensorInfo.getVendor();
        this.mVersion = sensorInfo.getVersion();
        this.mHandle = sensorInfo.getHandle();
        this.mType = sensorInfo.getType();
        this.mMaxRange = sensorInfo.getMaxRange();
        this.mResolution = sensorInfo.getResolution();
        this.mPower = sensorInfo.getPower();
        this.mMinDelay = sensorInfo.getMinDelay();
        this.mFifoReservedEventCount = sensorInfo.getFifoReservedEventCount();
        this.mFifoMaxEventCount = sensorInfo.getFifoMaxEventCount();
        this.mStringType = sensorInfo.getStringType();
        this.mRequiredPermission = sensorInfo.getRequiredPermission();
        this.mMaxDelay = sensorInfo.getMaxDelay();
        this.mFlags = sensorInfo.getFlags();
        this.mId = sensorInfo.getId();
        this.mUuid = new UUID(this.mId, 0L);
    }

    public String getName() {
        return this.mName;
    }

    public String getVendor() {
        return this.mVendor;
    }

    public int getType() {
        return this.mType;
    }

    public int getVersion() {
        return this.mVersion;
    }

    public float getMaximumRange() {
        return this.mMaxRange;
    }

    public float getResolution() {
        return this.mResolution;
    }

    public float getPower() {
        return this.mPower;
    }

    public int getMinDelay() {
        return this.mMinDelay;
    }

    public int getFifoReservedEventCount() {
        return this.mFifoReservedEventCount;
    }

    public int getFifoMaxEventCount() {
        return this.mFifoMaxEventCount;
    }

    public String getStringType() {
        return this.mStringType;
    }

    @SystemApi
    public UUID getUuid() {
        return this.mUuid;
    }

    public int getId() {
        return this.mId;
    }

    public String getRequiredPermission() {
        return this.mRequiredPermission;
    }

    public int getHandle() {
        return this.mHandle;
    }

    public int getMaxDelay() {
        return this.mMaxDelay;
    }

    public boolean isWakeUpSensor() {
        return (this.mFlags & 1) != 0;
    }

    public boolean isDynamicSensor() {
        return (this.mFlags & 32) != 0;
    }

    public boolean isAdditionalInfoSupported() {
        return (this.mFlags & 64) != 0;
    }

    @SystemApi
    public boolean isDataInjectionSupported() {
        return ((this.mFlags & 16) >> 4) != 0;
    }

    void setRange(float max, float res) {
        this.mMaxRange = max;
        this.mResolution = res;
    }

    public String toString() {
        return "{Sensor name=\"" + this.mName + "\", vendor=\"" + this.mVendor + "\", version=" + this.mVersion + ", type=" + this.mType + ", maxRange=" + this.mMaxRange + ", resolution=" + this.mResolution + ", power=" + this.mPower + ", minDelay=" + this.mMinDelay + "}";
    }

    private boolean setType(int value) {
        this.mType = value;
        switch (this.mType) {
            case 1:
                this.mStringType = STRING_TYPE_ACCELEROMETER;
                break;
            case 2:
                this.mStringType = STRING_TYPE_MAGNETIC_FIELD;
                break;
            case 3:
                this.mStringType = STRING_TYPE_ORIENTATION;
                break;
            case 4:
                this.mStringType = STRING_TYPE_GYROSCOPE;
                break;
            case 5:
                this.mStringType = STRING_TYPE_LIGHT;
                break;
            case 6:
                this.mStringType = STRING_TYPE_PRESSURE;
                break;
            case 7:
                this.mStringType = STRING_TYPE_TEMPERATURE;
                break;
            case 8:
                this.mStringType = STRING_TYPE_PROXIMITY;
                break;
            case 9:
                this.mStringType = STRING_TYPE_GRAVITY;
                break;
            case 10:
                this.mStringType = STRING_TYPE_LINEAR_ACCELERATION;
                break;
            case 11:
                this.mStringType = STRING_TYPE_ROTATION_VECTOR;
                break;
            case 12:
                this.mStringType = STRING_TYPE_RELATIVE_HUMIDITY;
                break;
            case 13:
                this.mStringType = STRING_TYPE_AMBIENT_TEMPERATURE;
                break;
            case 14:
                this.mStringType = STRING_TYPE_MAGNETIC_FIELD_UNCALIBRATED;
                break;
            case 15:
                this.mStringType = STRING_TYPE_GAME_ROTATION_VECTOR;
                break;
            case 16:
                this.mStringType = STRING_TYPE_GYROSCOPE_UNCALIBRATED;
                break;
            case 17:
                this.mStringType = STRING_TYPE_SIGNIFICANT_MOTION;
                break;
            case 18:
                this.mStringType = STRING_TYPE_STEP_DETECTOR;
                break;
            case 19:
                this.mStringType = STRING_TYPE_STEP_COUNTER;
                break;
            case 20:
                this.mStringType = STRING_TYPE_GEOMAGNETIC_ROTATION_VECTOR;
                break;
            case 21:
                this.mStringType = STRING_TYPE_HEART_RATE;
                break;
            case 22:
                this.mStringType = SENSOR_STRING_TYPE_TILT_DETECTOR;
                break;
            case 23:
                this.mStringType = STRING_TYPE_WAKE_GESTURE;
                break;
            case 24:
                this.mStringType = STRING_TYPE_GLANCE_GESTURE;
                break;
            case 25:
                this.mStringType = STRING_TYPE_PICK_UP_GESTURE;
                break;
            case 27:
                this.mStringType = STRING_TYPE_DEVICE_ORIENTATION;
                break;
            case 32:
                this.mStringType = STRING_TYPE_DYNAMIC_SENSOR_META;
                break;
            case 34:
                this.mStringType = STRING_TYPE_LOW_LATENCY_OFFBODY_DETECT;
                break;
            case 35:
                this.mStringType = STRING_TYPE_ACCELEROMETER_UNCALIBRATED;
                break;
            case 36:
                this.mStringType = STRING_TYPE_HINGE_ANGLE;
                break;
            case 37:
                this.mStringType = STRING_TYPE_HEAD_TRACKER;
                break;
            case 38:
                this.mStringType = STRING_TYPE_ACCELEROMETER_LIMITED_AXES;
                break;
            case 39:
                this.mStringType = STRING_TYPE_GYROSCOPE_LIMITED_AXES;
                break;
            case 40:
                this.mStringType = STRING_TYPE_ACCELEROMETER_LIMITED_AXES_UNCALIBRATED;
                break;
            case 41:
                this.mStringType = STRING_TYPE_GYROSCOPE_LIMITED_AXES_UNCALIBRATED;
                break;
            case 42:
                this.mStringType = STRING_TYPE_HEADING;
                break;
        }
        return true;
    }

    private void setUuid(long msb, long lsb) {
        this.mUuid = new UUID(msb, lsb);
    }

    private void setId(int id) {
        this.mId = id;
    }
}
