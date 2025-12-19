package android.hardware;

import android.content.Context;

/* loaded from: classes.dex */
public interface IVivoSensorEventQueue {
    void appShakeFilter(SensorEvent sensorEvent);

    boolean dealWithSensorData(SensorEvent sensorEvent, String str);

    void getIsGravityNeedRotation(String str);

    void getIsNeedFilter(String str);

    void initAccSampleDelayTime(int i, int i2);

    boolean isMicroMsg();

    boolean isQqShake();

    void resetAccSampleDelayTime(int i);

    void setContext(Context context);

    int updateAccSampleDelayTime(int i, int i2);
}
