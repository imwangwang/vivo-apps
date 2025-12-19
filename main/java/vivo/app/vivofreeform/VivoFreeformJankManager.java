package vivo.app.vivofreeform;

import android.hardware.display.DisplayManagerGlobal;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import android.os.Trace;
import android.view.Choreographer;
import android.view.DisplayInfo;
import com.android.internal.telephony.TelephonyIntents;
import com.vivo.bluetooth.BluetoothParameters;
import java.util.HashMap;
import java.util.Map;
import vivo.app.VivoFrameworkFactory;
import vivo.util.VSlog;

/* loaded from: classes5.dex */
public class VivoFreeformJankManager {
    private static int ANIMATION_FRAME_RATIO = 0;
    private static final long ANIMATION_MAX_TIME = 5000000;
    private static final long ANIMATION_MIN_TIME = 100000;
    public static final int EVENT_TYPE_FFPM = 1;
    public static final int EVENT_TYPE_JANK = 2;
    private static Map<String, String> FREEFORM_JANK_MAP = new HashMap();
    private static Map<Integer, String> FREEFORM_TRANSITTYPE_JANKTYPE_MAP = null;
    private static Map<Integer, String> FREEFORM_TRANSITTYPE_TRACETAG_MAP = null;
    private static final int JANK_DETECT_TIMEOUT = 3000;
    public static final String JANK_TYPE_FREEFORM_EXIT = "304705";
    public static final String JANK_TYPE_FREEFORM_MINIMIZE = "304707";
    public static final String JANK_TYPE_FREEFORM_OPEN = "304704";
    public static final String JANK_TYPE_FREEFORM_RESIZE = "304710";
    public static final String JANK_TYPE_FREEFORM_TO_FULLSCREEN = "304706";
    public static final String JANK_TYPE_MINI_FREEFORM_DRAG = "304709";
    public static final String JANK_TYPE_MINI_NORMAL_FREEFORM_CHANGE = "304711";
    public static final String JANK_TYPE_NORMAL_FREEFORM_DRAG = "304708";
    public static final String JANK_TYPE_THUMBNAIL_ENTER = "304712";
    public static final String JANK_TYPE_THUMBNAIL_EXIT = "304713";
    private static final int MSG_JANK_DETECT_END_TIMEOUT = 1;
    private static final int MSG_TRACE_BEGIN_TIMEOUT = 2;
    private static final String TAG = "VivoFreeformJankManager";
    private static final int TRACE_END_TIMEOUT = 3000;
    public static final String TRACE_TAG_FREEFORM_EXIT = "freeform_exit";
    public static final String TRACE_TAG_FREEFORM_MINIMIZE = "freeform_minimize";
    public static final String TRACE_TAG_FREEFORM_OPEN = "freeform_open";
    public static final String TRACE_TAG_FREEFORM_RESIZE = "freeform_resize";
    public static final String TRACE_TAG_FREEFORM_TO_FULLSCREEN = "freeform_to_fullscreen";
    public static final String TRACE_TAG_MINI_FREEFORM_DRAG = "mini_freeform_drag";
    public static final String TRACE_TAG_MINI_NORMAL_FREEFORM_CHANGE = "mini_normal_freeform_change";
    public static final String TRACE_TAG_NORMAL_FREEFORM_DRAG = "normal_freeform_drag";
    public static final String TRACE_TAG_THUMBNAIL_ENTER = "thumbnail_enter";
    public static final String TRACE_TAG_THUMBNAIL_EXIT = "thumbnail_exit";
    private static final long VSYNC_TIME_60 = 16666;
    private static VivoFreeformJankManager mInstance;
    private Handler mHandler;
    private final VsyncFrameCallback mFrameCallback = new VsyncFrameCallback();
    boolean mDetected = false;
    private long mBeginTime = 0;
    private String mJankType = null;
    private HandlerThread mHandlerThread = new HandlerThread("freeform_jank_manager");

    static {
        FREEFORM_JANK_MAP.put(JANK_TYPE_FREEFORM_OPEN, TRACE_TAG_FREEFORM_OPEN);
        FREEFORM_JANK_MAP.put(JANK_TYPE_FREEFORM_EXIT, TRACE_TAG_FREEFORM_EXIT);
        FREEFORM_JANK_MAP.put(JANK_TYPE_FREEFORM_TO_FULLSCREEN, TRACE_TAG_FREEFORM_TO_FULLSCREEN);
        FREEFORM_JANK_MAP.put(JANK_TYPE_FREEFORM_MINIMIZE, TRACE_TAG_FREEFORM_MINIMIZE);
        FREEFORM_JANK_MAP.put(JANK_TYPE_NORMAL_FREEFORM_DRAG, TRACE_TAG_NORMAL_FREEFORM_DRAG);
        FREEFORM_JANK_MAP.put(JANK_TYPE_MINI_FREEFORM_DRAG, TRACE_TAG_MINI_FREEFORM_DRAG);
        FREEFORM_JANK_MAP.put(JANK_TYPE_FREEFORM_RESIZE, TRACE_TAG_FREEFORM_RESIZE);
        FREEFORM_JANK_MAP.put(JANK_TYPE_MINI_NORMAL_FREEFORM_CHANGE, TRACE_TAG_MINI_NORMAL_FREEFORM_CHANGE);
        FREEFORM_JANK_MAP.put(JANK_TYPE_THUMBNAIL_ENTER, TRACE_TAG_THUMBNAIL_ENTER);
        FREEFORM_JANK_MAP.put(JANK_TYPE_THUMBNAIL_EXIT, TRACE_TAG_THUMBNAIL_EXIT);
        FREEFORM_TRANSITTYPE_JANKTYPE_MAP = new HashMap();
        FREEFORM_TRANSITTYPE_JANKTYPE_MAP.put(1, JANK_TYPE_FREEFORM_OPEN);
        FREEFORM_TRANSITTYPE_JANKTYPE_MAP.put(1500, JANK_TYPE_FREEFORM_OPEN);
        FREEFORM_TRANSITTYPE_JANKTYPE_MAP.put(1507, JANK_TYPE_FREEFORM_OPEN);
        FREEFORM_TRANSITTYPE_JANKTYPE_MAP.put(1501, JANK_TYPE_FREEFORM_EXIT);
        FREEFORM_TRANSITTYPE_JANKTYPE_MAP.put(1503, JANK_TYPE_FREEFORM_TO_FULLSCREEN);
        FREEFORM_TRANSITTYPE_JANKTYPE_MAP.put(1505, JANK_TYPE_FREEFORM_TO_FULLSCREEN);
        FREEFORM_TRANSITTYPE_JANKTYPE_MAP.put(1504, JANK_TYPE_FREEFORM_TO_FULLSCREEN);
        FREEFORM_TRANSITTYPE_JANKTYPE_MAP.put(1502, JANK_TYPE_FREEFORM_MINIMIZE);
        FREEFORM_TRANSITTYPE_JANKTYPE_MAP.put(1508, JANK_TYPE_MINI_NORMAL_FREEFORM_CHANGE);
        FREEFORM_TRANSITTYPE_TRACETAG_MAP = new HashMap();
        FREEFORM_TRANSITTYPE_TRACETAG_MAP.put(1, TRACE_TAG_FREEFORM_OPEN);
        FREEFORM_TRANSITTYPE_TRACETAG_MAP.put(1500, TRACE_TAG_FREEFORM_OPEN);
        FREEFORM_TRANSITTYPE_TRACETAG_MAP.put(1507, TRACE_TAG_FREEFORM_OPEN);
        FREEFORM_TRANSITTYPE_TRACETAG_MAP.put(1501, TRACE_TAG_FREEFORM_EXIT);
        FREEFORM_TRANSITTYPE_TRACETAG_MAP.put(1503, TRACE_TAG_FREEFORM_TO_FULLSCREEN);
        FREEFORM_TRANSITTYPE_TRACETAG_MAP.put(1505, TRACE_TAG_FREEFORM_TO_FULLSCREEN);
        FREEFORM_TRANSITTYPE_TRACETAG_MAP.put(1504, TRACE_TAG_FREEFORM_TO_FULLSCREEN);
        FREEFORM_TRANSITTYPE_TRACETAG_MAP.put(1502, TRACE_TAG_FREEFORM_MINIMIZE);
        FREEFORM_TRANSITTYPE_TRACETAG_MAP.put(1508, TRACE_TAG_MINI_NORMAL_FREEFORM_CHANGE);
        ANIMATION_FRAME_RATIO = 80;
    }

    public VivoFreeformJankManager() {
        this.mHandlerThread.start();
        this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: vivo.app.vivofreeform.VivoFreeformJankManager.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                switch (msg.what) {
                    case 1:
                        VivoFreeformJankManager.this.endDetect(VivoFreeformJankManager.this.mJankType);
                        break;
                    case 2:
                        Bundle data = msg.getData();
                        if (data != null) {
                            String jankType = data.getString("jankType");
                            VivoFreeformJankManager.this.traceEnd(jankType);
                            break;
                        }
                        break;
                }
            }
        };
    }

    public static VivoFreeformJankManager getInstance() {
        if (mInstance == null) {
            synchronized (VivoFreeformJankManager.class) {
                if (mInstance == null) {
                    mInstance = new VivoFreeformJankManager();
                }
            }
        }
        return mInstance;
    }

    public void beginDetect(String jankType) {
        if (jankType == null) {
            return;
        }
        VSlog.d(TAG, "beginDetect " + jankType);
        try {
            Choreographer.getInstance().removeFrameCallback(this.mFrameCallback);
            Choreographer.getInstance().postFrameCallback(this.mFrameCallback);
            this.mFrameCallback.resetStatus();
            this.mBeginTime = System.nanoTime();
            this.mDetected = true;
            this.mJankType = jankType;
            this.mHandler.removeMessages(1);
            this.mHandler.sendEmptyMessageDelayed(1, 3000L);
        } catch (Exception e) {
            VSlog.e(TAG, "frame Detect error:" + e);
        }
    }

    public void endDetect(String jankType) {
        if (jankType == null) {
            return;
        }
        VSlog.d(TAG, "endDetect : " + jankType + " " + this.mJankType);
        this.mHandler.removeMessages(1);
        if (jankType != null && !jankType.equals(this.mJankType)) {
            VSlog.d(TAG, "start jankType is not same as end jankType, not report this time!");
            this.mJankType = null;
            return;
        }
        this.mJankType = null;
        this.mDetected = false;
        long endTime = System.nanoTime();
        long animDuration = (endTime - this.mBeginTime) / 1000;
        VSlog.d(TAG, "endDetect animDuration:" + animDuration);
        if (animDuration >= ANIMATION_MIN_TIME && animDuration < ANIMATION_MAX_TIME) {
            long vSyncTime = getVsyncTime();
            int frameRatio = Math.min(Math.round((this.mFrameCallback.mTotalFrameVsyncTime * 100.0f) / animDuration), 100);
            VSlog.d(TAG, "endDetect--->minInterTime frames:" + this.mFrameCallback.mFrames + ",frameRatio = " + frameRatio + ",jankType = " + jankType + " ,mTotalFrameVsyncTime = " + this.mFrameCallback.mTotalFrameVsyncTime);
            if (frameRatio < ANIMATION_FRAME_RATIO) {
                try {
                    Bundle jankData = new Bundle();
                    jankData.putInt(TelephonyIntents.EXTRA_EVENT_TYPE, 2);
                    jankData.putString("jankType", jankType);
                    jankData.putInt("frameRatio", frameRatio);
                    jankData.putInt("dropTime", 0);
                    jankData.putLong("vSyncTime", vSyncTime);
                    jankData.putString(BluetoothParameters.PKG_NAME, Process.myProcessName());
                    if (VivoFrameworkFactory.getFrameworkFactoryImpl() != null) {
                        VivoFreeformEventInfo info = new VivoFreeformEventInfo();
                        info.mAction = 15;
                        info.mExtra = jankData;
                        VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager().onVivoFreeformEvent(info);
                    }
                } catch (Exception e) {
                    VSlog.e(TAG, "end Detect error:" + e);
                }
            }
        }
    }

    private long getVsyncTime() {
        long vSyncTime = this.mFrameCallback.mMinInterTime;
        VSlog.d(TAG, "getVsyncTime vSyncTime:" + vSyncTime);
        return vSyncTime;
    }

    public class VsyncFrameCallback implements Choreographer.FrameCallback {
        long mMinInterTime = VivoFreeformJankManager.VSYNC_TIME_60;
        int mFrames = 0;
        long mTotalFrameVsyncTime = 0;

        public VsyncFrameCallback() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void resetStatus() {
            this.mFrames = 0;
            this.mMinInterTime = VivoFreeformJankManager.VSYNC_TIME_60;
            this.mTotalFrameVsyncTime = 0L;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long frameTimeNanos) {
            long realtimeVsync = VivoFreeformJankManager.this.getRealtimeVsyncTime();
            this.mMinInterTime = Math.min(this.mMinInterTime, realtimeVsync);
            this.mTotalFrameVsyncTime += realtimeVsync;
            this.mFrames++;
            try {
                if (VivoFreeformJankManager.this.mDetected) {
                    Choreographer.getInstance().postFrameCallback(VivoFreeformJankManager.this.mFrameCallback);
                }
            } catch (Exception e) {
                VSlog.e(VivoFreeformJankManager.TAG, "doFrame Detect error:" + e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getRealtimeVsyncTime() {
        DisplayInfo di = DisplayManagerGlobal.getInstance().getDisplayInfo(0);
        float refreshRate = di.getRefreshRate();
        if (refreshRate != 0.0f) {
            return (long) (1000000.0f / refreshRate);
        }
        return VSYNC_TIME_60;
    }

    public void traceBegin(String jankType) {
        String traceTag = FREEFORM_JANK_MAP.get(jankType);
        if (traceTag == null) {
            VSlog.d(TAG, "traceBegin get tag failed " + jankType);
            return;
        }
        Trace.asyncTraceBegin(32L, traceTag, string2Int(jankType));
        this.mHandler.removeMessages(2);
        Message msg = this.mHandler.obtainMessage();
        msg.what = 2;
        Bundle data = new Bundle();
        data.putString("jankType", jankType);
        msg.setData(data);
        this.mHandler.sendMessageDelayed(msg, 3000L);
    }

    public void traceEnd(String jankType) {
        String traceTag = FREEFORM_JANK_MAP.get(jankType);
        if (traceTag == null) {
            VSlog.d(TAG, "traceEnd get tag failed " + jankType);
        } else {
            this.mHandler.removeMessages(2);
            Trace.asyncTraceEnd(32L, traceTag, string2Int(jankType));
        }
    }

    public static int string2Int(String s) throws NumberFormatException {
        try {
            int result = Integer.parseInt(s);
            return result;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void beginDetect(int transitionType) {
        beginDetect(FREEFORM_TRANSITTYPE_JANKTYPE_MAP.get(Integer.valueOf(transitionType)));
    }

    public void endDetect(int transitionType) {
        endDetect(FREEFORM_TRANSITTYPE_JANKTYPE_MAP.get(Integer.valueOf(transitionType)));
    }

    public void traceBegin(int transitionType) {
        traceBegin(FREEFORM_TRANSITTYPE_JANKTYPE_MAP.get(Integer.valueOf(transitionType)));
    }

    public void traceEnd(int transitionType) {
        traceEnd(FREEFORM_TRANSITTYPE_JANKTYPE_MAP.get(Integer.valueOf(transitionType)));
    }

    public void adjustQosForFreeformAnim(boolean begin, int qosLevel) {
        VSlog.d(TAG, "adjustQosForFreeformAnim " + begin);
        try {
            if (VivoFrameworkFactory.getFrameworkFactoryImpl() != null) {
                VivoFreeformEventInfo info = new VivoFreeformEventInfo();
                Bundle bundle = new Bundle();
                bundle.putBoolean("begin", begin);
                bundle.putInt("qosLevel", qosLevel);
                if (qosLevel > 0) {
                    bundle.putInt("tid", Process.myPid());
                } else {
                    bundle.putInt("tid", Process.myTid());
                }
                info.mAction = 16;
                info.mExtra = bundle;
                VivoFrameworkFactory.getFrameworkFactoryImpl().getVivoFreeformManager().onVivoFreeformEvent(info);
            }
        } catch (Exception e) {
            VSlog.e(TAG, "adjustQosForFreeformAnim error:" + e);
        }
    }
}
