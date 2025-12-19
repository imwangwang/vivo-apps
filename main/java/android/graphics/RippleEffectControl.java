package android.graphics;

import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.function.BiConsumer;

/* loaded from: classes.dex */
public final class RippleEffectControl {
    private static volatile RippleEffectControl INSTANCE = null;
    private static final String ISURFACECOMPOSER = "android.ui.ISurfaceComposer";
    private static final String SURFACEFLINGER = "SurfaceFlinger";
    private static final String TAG = "RippleEffectControl";
    private IBinder mSurfaceFlinger = null;

    @Retention(RetentionPolicy.SOURCE)
    private @interface IMAGE_TYPE {
        public static final int EdgeRainbow = 7;
        public static final int LightGatherBottom = 1;
        public static final int LightGatherTopB = 5;
        public static final int LightGatherTopML = 4;
        public static final int LightGatherTopRainbow = 2;
        public static final int LightGatherTopT = 3;
        public static final int LowerRainbow = 8;
        public static final int TopWhiteLight = 6;
    }

    @Retention(RetentionPolicy.SOURCE)
    private @interface TRANSACTION_CODE {
        public static final int ABORT = 120071;
        public static final int FAIL = 120070;
        public static final int START = 120068;
        public static final int SUCCESS = 120069;
    }

    public static RippleEffectControl getInstance() {
        if (INSTANCE == null) {
            synchronized (RippleEffectControl.class) {
                if (INSTANCE == null) {
                    INSTANCE = new RippleEffectControl();
                }
            }
        }
        return INSTANCE;
    }

    private RippleEffectControl() {
    }

    private IBinder getComposerService() {
        if (this.mSurfaceFlinger == null) {
            this.mSurfaceFlinger = ServiceManager.getService(SURFACEFLINGER);
        }
        if (this.mSurfaceFlinger == null) {
            Log.e(TAG, "can not get composer service.");
        }
        return this.mSurfaceFlinger;
    }

    private void transact(int code, HashMap<Integer, Bitmap> images) {
        IBinder flinger = getComposerService();
        if (flinger != null) {
            final Parcel data = Parcel.obtain();
            try {
                try {
                    data.writeInterfaceToken(ISURFACECOMPOSER);
                    int count = images != null ? images.size() : 0;
                    data.writeInt(count);
                    if (count > 0) {
                        images.forEach(new BiConsumer() { // from class: android.graphics.RippleEffectControl$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                RippleEffectControl.lambda$transact$0(data, (Integer) obj, (Bitmap) obj2);
                            }
                        });
                    }
                    flinger.transact(code, data, null, 0);
                } catch (RemoteException e) {
                    Log.e(TAG, "failed to transact " + code, e);
                }
            } finally {
                data.recycle();
            }
        }
    }

    static /* synthetic */ void lambda$transact$0(Parcel data, Integer type, Bitmap image) {
        data.writeInt(type.intValue());
        boolean isHardware = image != null && image.getConfig() == Bitmap.Config.HARDWARE;
        data.writeBoolean(isHardware);
        if (isHardware) {
            data.writeParcelable(image.getHardwareBuffer(), 0);
            ColorSpace colorSpace = image.getColorSpace();
            data.writeInt(colorSpace != null ? colorSpace.getDataSpace() : 0);
        }
    }

    public void playConnectStart(HashMap<Integer, Bitmap> images) {
        transact(TRANSACTION_CODE.START, images);
    }

    public void playConnectedSuccess(HashMap<Integer, Bitmap> images) {
        transact(TRANSACTION_CODE.SUCCESS, images);
    }

    public void playConnectedFail(HashMap<Integer, Bitmap> images) {
        transact(TRANSACTION_CODE.FAIL, images);
    }

    public void playConnectAbort() {
        transact(TRANSACTION_CODE.ABORT, null);
    }
}
