package android.view;

import android.app.ActivityThread;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.display.DisplayManager;
import android.util.Log;
import android.util.VivoMwUtils;

/* loaded from: classes4.dex */
public abstract class OrientationEventListener {
    private static final boolean DEBUG = false;
    public static final int ORIENTATION_UNKNOWN = -1;
    private static final String TAG = "OrientationEventListener";
    private static final boolean localLOGV = false;
    private boolean HasGyro;
    private boolean mEnabled;
    private OrientationListener mOldListener;
    private int mOrientation;
    private int mRate;
    private int mScreenBaseX;
    private int mScreenBaseY;
    private Sensor mSensor;
    private SensorEventListener mSensorEventListener;
    private SensorManager mSensorManager;

    public abstract void onOrientationChanged(int i);

    public OrientationEventListener(Context context) {
        this(context, 3);
    }

    public void initSizeInfo(Context context) {
        ActivityThread thread = ActivityThread.currentActivityThread();
        if (thread != null) {
            Point sizePoint = ((DisplayManager) thread.getApplication().getApplicationContext().getSystemService(Context.DISPLAY_SERVICE)).getStableDisplaySize();
            this.mScreenBaseX = sizePoint.x;
            this.mScreenBaseY = sizePoint.y;
        }
    }

    public OrientationEventListener(Context context, int rate) {
        this.mOrientation = -1;
        this.mEnabled = false;
        this.HasGyro = false;
        this.mScreenBaseX = 0;
        this.mScreenBaseY = 0;
        ActivityThread thread = ActivityThread.currentActivityThread();
        if (VivoMwUtils.ENABLED || (thread != null && ActivityThread.isMwVirtualDisplayEnabled())) {
            initSizeInfo(context);
        }
        this.mSensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        this.mRate = rate;
        Sensor GyroSensor = this.mSensorManager.getDefaultSensor(4);
        if (GyroSensor != null && !GyroSensor.getName().contains("pseudo")) {
            this.HasGyro = true;
            this.mRate = 2;
        } else {
            this.HasGyro = false;
        }
        if (!this.HasGyro) {
            this.mSensor = this.mSensorManager.getDefaultSensor(1);
        } else {
            this.mSensor = this.mSensorManager.getDefaultSensor(9);
        }
        if (this.mSensor != null) {
            this.mSensorEventListener = new SensorEventListenerImpl();
        }
    }

    void registerListener(OrientationListener lis) {
        this.mOldListener = lis;
    }

    public void enable() {
        if (this.mSensor == null) {
            Log.w(TAG, "Cannot detect sensors. Not enabled");
        } else if (!this.mEnabled) {
            this.mSensorManager.registerListener(this.mSensorEventListener, this.mSensor, this.mRate);
            this.mEnabled = true;
        }
    }

    public void disable() {
        if (this.mSensor == null) {
            Log.w(TAG, "Cannot detect sensors. Invalid disable");
        } else if (this.mEnabled) {
            this.mSensorManager.unregisterListener(this.mSensorEventListener);
            this.mEnabled = false;
        }
    }

    class SensorEventListenerImpl implements SensorEventListener {
        private static final int VIDEO_FULLSCREEN_TYPE_BLACK = 1;
        private static final int VIDEO_FULLSCREEN_TYPE_DEFAULT = 0;
        private static final int VIDEO_FULLSCREEN_TYPE_TOGGLE_ONCE = 2;
        private static final int VIDEO_FULLSCREEN_TYPE_TOGGLE_REVERSE = 4;
        private static final int VIDEO_FULLSCREEN_TYPE_TOGGLE_TWICE = 3;
        private static final int _DATA_X = 0;
        private static final int _DATA_Y = 1;
        private static final int _DATA_Z = 2;
        private int mHoverModifyTime = 0;
        private int mHoverModifyTpye = -1;
        private boolean mNeedDragFullModified = false;
        private int mDragFullModifyTime = 0;

        SensorEventListenerImpl() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent event) {
            int i;
            int i2;
            Configuration overrideConfig;
            boolean z;
            float[] values = event.values;
            int orientation = -1;
            float X = -values[0];
            float Y = -values[1];
            float Z = -values[2];
            float magnitude = (X * X) + (Y * Y);
            if (4.0f * magnitude >= Z * Z) {
                float angle = ((float) Math.atan2(-Y, X)) * 57.29578f;
                orientation = 90 - Math.round(angle);
                while (orientation >= 360) {
                    orientation -= 360;
                }
                while (orientation < 0) {
                    orientation += 360;
                }
            }
            if (VivoMwUtils.ENABLED && VivoMwUtils.IS_TABLET) {
                ActivityThread thread = ActivityThread.currentActivityThread();
                boolean isFullScreenFrame = false;
                if (thread != null && thread.isEnableMagic && (overrideConfig = thread.getConfiguration()) != null && !overrideConfig.equals(Configuration.EMPTY) && overrideConfig.windowConfiguration.inVivoMagicWindowingMode()) {
                    Rect bounds = overrideConfig.windowConfiguration.getBounds();
                    if (bounds != null) {
                        if (((bounds.width() != OrientationEventListener.this.mScreenBaseX || bounds.height() != OrientationEventListener.this.mScreenBaseY) && (bounds.width() != OrientationEventListener.this.mScreenBaseY || bounds.height() != OrientationEventListener.this.mScreenBaseX)) || bounds.width() <= bounds.height()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        isFullScreenFrame = z;
                    }
                    if (!isFullScreenFrame) {
                        OrientationEventListener.this.onOrientationChanged(0);
                        return;
                    } else if (orientation > 160 && orientation < 200) {
                        return;
                    }
                }
            }
            if (OrientationEventListener.this.mOldListener != null) {
                if (!OrientationEventListener.this.HasGyro) {
                    OrientationEventListener.this.mOldListener.onSensorChanged(1, event.values);
                } else {
                    OrientationEventListener.this.mOldListener.onSensorChanged(9, event.values);
                }
            }
            if (VivoMwUtils.IS_FOLD_SCREEN_DEVICE && VivoMwUtils.IS_SUPPORT_HOVERMODE_FEATURE) {
                ActivityThread thread2 = ActivityThread.currentActivityThread();
                if (thread2 != null && !thread2.getConfiguration().equals(Configuration.EMPTY) && thread2.getConfiguration().windowConfiguration.isVivoHoverWindowingMode()) {
                    if (this.mHoverModifyTpye == -1) {
                        this.mHoverModifyTpye = ActivityThread.getHoverOrientationModifyType();
                        Log.w(OrientationEventListener.TAG, "HoverMode, mHoverModifyTpye " + this.mHoverModifyTpye);
                        this.mHoverModifyTime = 0;
                    }
                    if (this.mHoverModifyTpye == -1 || this.mHoverModifyTime > 30 || this.mHoverModifyTpye == 1) {
                        return;
                    }
                    int hoverOrientation = OrientationEventListener.this.mOrientation >= 180 ? 270 : 90;
                    if (this.mHoverModifyTpye == 2) {
                        if (this.mHoverModifyTime < 5) {
                            hoverOrientation = OrientationEventListener.this.mOrientation >= 180 ? 355 : 175;
                        }
                    } else if (this.mHoverModifyTpye == 3) {
                        if (this.mHoverModifyTime > 10 && this.mHoverModifyTime < 20) {
                            hoverOrientation = OrientationEventListener.this.mOrientation >= 180 ? 355 : 175;
                        }
                    } else if (this.mHoverModifyTpye == 4 && this.mHoverModifyTime < 10) {
                        hoverOrientation = OrientationEventListener.this.mOrientation >= 180 ? OrientationEventListener.this.mOrientation - 180 : OrientationEventListener.this.mOrientation + 180;
                    }
                    Log.w(OrientationEventListener.TAG, "HoverMode, modifyorientation: " + hoverOrientation + " mHoverModifyTime " + this.mHoverModifyTime);
                    OrientationEventListener.this.onOrientationChanged(hoverOrientation);
                    this.mHoverModifyTime++;
                    return;
                }
                this.mHoverModifyTpye = -1;
                this.mHoverModifyTime = 0;
            }
            if (VivoMwUtils.ENABLED && VivoMwUtils.IS_TABLET) {
                ActivityThread thread3 = ActivityThread.currentActivityThread();
                Configuration config = thread3 != null ? thread3.getConfiguration() : null;
                if (config != null && config.windowConfiguration.isDragFullscreen()) {
                    if (thread3.mNeedRestoreForDragFull) {
                        thread3.mNeedRestoreForDragFull = false;
                        this.mDragFullModifyTime = 0;
                        this.mNeedDragFullModified = false;
                        Log.w(OrientationEventListener.TAG, "DragFull, reset");
                    }
                    int rotation = thread3.getConfiguration().windowConfiguration.getRotation();
                    if (!this.mNeedDragFullModified) {
                        this.mNeedDragFullModified = ActivityThread.isDragFullNeedToggleOriActivityOnTop();
                        Log.w(OrientationEventListener.TAG, "DragFull, mDragFullModified " + this.mNeedDragFullModified);
                    }
                    if (this.mNeedDragFullModified && this.mDragFullModifyTime < 5) {
                        this.mDragFullModifyTime++;
                        if (orientation == -1) {
                            i = rotation == 1 ? 270 : 90;
                        } else {
                            i = orientation >= 180 ? 270 : 90;
                        }
                        int dragFullOrientation = i;
                        if (this.mDragFullModifyTime < 2) {
                            if (orientation == -1) {
                                i2 = rotation == 1 ? 355 : 175;
                            } else {
                                i2 = orientation >= 180 ? 355 : 175;
                            }
                            dragFullOrientation = i2;
                        }
                        Log.w(OrientationEventListener.TAG, "DragFull, modifyorientation: " + dragFullOrientation + " mDragFullModifyTime " + this.mDragFullModifyTime);
                        OrientationEventListener.this.onOrientationChanged(dragFullOrientation);
                        return;
                    }
                }
            }
            if (orientation != OrientationEventListener.this.mOrientation) {
                OrientationEventListener.this.mOrientation = orientation;
                OrientationEventListener.this.onOrientationChanged(orientation);
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
        }
    }

    public boolean canDetectOrientation() {
        return this.mSensor != null;
    }
}
