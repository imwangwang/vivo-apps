package android.hardware.fingerprint;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.biometrics.common.CommonProps;
import android.hardware.biometrics.fingerprint.SensorLocation;
import android.hardware.biometrics.fingerprint.SensorProps;
import com.android.internal.R;
import com.android.internal.logging.nano.MetricsProto;
import com.android.internal.util.ArrayUtils;

/* loaded from: classes2.dex */
public final class HidlFingerprintSensorConfig extends SensorProps {
    private int mModality;
    private int mSensorId;
    private int mStrength;

    public void parse(String config, Context context) throws Resources.NotFoundException, IllegalArgumentException {
        String[] elems = config.split(":");
        if (elems.length < 3) {
            throw new IllegalArgumentException();
        }
        this.mSensorId = Integer.parseInt(elems[0]);
        this.mModality = Integer.parseInt(elems[1]);
        this.mStrength = Integer.parseInt(elems[2]);
        mapHidlToAidlSensorConfiguration(context);
    }

    public int getModality() {
        return this.mModality;
    }

    private void mapHidlToAidlSensorConfiguration(Context context) throws Resources.NotFoundException {
        this.commonProps = new CommonProps();
        this.commonProps.componentInfo = null;
        this.commonProps.sensorId = this.mSensorId;
        this.commonProps.sensorStrength = authenticatorStrengthToPropertyStrength(this.mStrength);
        this.commonProps.maxEnrollmentsPerUser = context.getResources().getInteger(R.integer.config_fingerprintMaxTemplatesPerUser);
        this.halControlsIllumination = false;
        this.sensorLocations = new SensorLocation[1];
        int[] udfpsProps = context.getResources().getIntArray(R.array.config_udfps_sensor_props);
        boolean isUdfps = !ArrayUtils.isEmpty(udfpsProps);
        boolean isPowerbuttonFps = context.getResources().getBoolean(R.bool.config_is_powerbutton_fps);
        if (isUdfps) {
            this.sensorType = (byte) 0;
        } else if (isPowerbuttonFps) {
            this.sensorType = (byte) 4;
        } else {
            this.sensorType = (byte) 1;
        }
        if (isUdfps && udfpsProps.length == 3) {
            setSensorLocation(udfpsProps[0], udfpsProps[1], udfpsProps[2]);
        } else {
            setSensorLocation(540, MetricsProto.MetricsEvent.FIELD_TEXT_CLASSIFIER_SECOND_ENTITY_TYPE, 130);
        }
    }

    private void setSensorLocation(int sensorLocationX, int sensorLocationY, int sensorRadius) {
        this.sensorLocations[0] = new SensorLocation();
        this.sensorLocations[0].display = "";
        this.sensorLocations[0].sensorLocationX = sensorLocationX;
        this.sensorLocations[0].sensorLocationY = sensorLocationY;
        this.sensorLocations[0].sensorRadius = sensorRadius;
    }

    private byte authenticatorStrengthToPropertyStrength(int strength) {
        switch (strength) {
            case 15:
                return (byte) 2;
            case 255:
                return (byte) 1;
            case 4095:
                return (byte) 0;
            default:
                throw new IllegalArgumentException("Unknown strength: " + strength);
        }
    }
}
