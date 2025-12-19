package android.window;

import android.app.ActivityManager;
import android.content.pm.ActivityInfo;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.window.IWindowlessStartingSurfaceCallback;

/* loaded from: classes4.dex */
public final class StartingWindowInfo implements Parcelable {
    public static final Parcelable.Creator<StartingWindowInfo> CREATOR = new Parcelable.Creator<StartingWindowInfo>() { // from class: android.window.StartingWindowInfo.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public StartingWindowInfo createFromParcel(Parcel source) {
            return new StartingWindowInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        public StartingWindowInfo[] newArray(int size) {
            return new StartingWindowInfo[size];
        }
    };
    public static final int STARTING_WINDOW_TYPE_LEGACY_SPLASH_SCREEN = 4;
    public static final int STARTING_WINDOW_TYPE_NONE = 0;
    public static final int STARTING_WINDOW_TYPE_SNAPSHOT = 2;
    public static final int STARTING_WINDOW_TYPE_SOLID_COLOR_SPLASH_SCREEN = 3;
    public static final int STARTING_WINDOW_TYPE_SPLASH_SCREEN = 1;
    public static final int STARTING_WINDOW_TYPE_WINDOWLESS = 5;
    public static final int TYPE_PARAMETER_ACTIVITY_CREATED = 16;
    public static final int TYPE_PARAMETER_ACTIVITY_DRAWN = 64;
    public static final int TYPE_PARAMETER_ALLOW_HANDLE_SOLID_COLOR_SCREEN = 128;
    public static final int TYPE_PARAMETER_ALLOW_TASK_SNAPSHOT = 8;
    public static final int TYPE_PARAMETER_APP_PREFERS_ICON = 512;
    public static final int TYPE_PARAMETER_LEGACY_SPLASH_SCREEN = Integer.MIN_VALUE;
    public static final int TYPE_PARAMETER_NEW_TASK = 1;
    public static final int TYPE_PARAMETER_PROCESS_RUNNING = 4;
    public static final int TYPE_PARAMETER_TASK_SWITCH = 2;
    public static final int TYPE_PARAMETER_USE_SOLID_COLOR_SPLASH_SCREEN = 32;
    public static final int TYPE_PARAMETER_WINDOWLESS = 256;
    public boolean adaptToMultiEn;
    public IBinder appToken;
    public String clssName;
    public int foldState;
    public String intentForCaller;
    public boolean isKeyguardOccluded;
    public boolean isNeedReplaceForCold;
    public WindowManager.LayoutParams mainWindowLayoutParams;
    public String packageName;
    public int requestedVisibleTypes;
    public SurfaceControl rootSurface;
    public int rotation;
    public String sourcePkg;
    public int splashScreenThemeResId;
    public int startingWindowTypeParameter;
    public int tabId;
    public ActivityInfo targetActivityInfo;
    public final Rect taskBounds;
    public ActivityManager.RunningTaskInfo taskInfo;
    public TaskSnapshot taskSnapshot;
    public InsetsState topOpaqueWindowInsetsState;
    public WindowManager.LayoutParams topOpaqueWindowLayoutParams;
    public int userId;
    public IWindowlessStartingSurfaceCallback windowlessStartingSurfaceCallback;

    public @interface StartingTypeParams {
    }

    public @interface StartingWindowType {
    }

    /* synthetic */ StartingWindowInfo(Parcel parcel, StartingWindowInfoIA startingWindowInfoIA) {
        this(parcel);
    }

    public void notifyAddComplete(SurfaceControl addedSurface) {
        if (this.windowlessStartingSurfaceCallback != null) {
            try {
                this.windowlessStartingSurfaceCallback.onSurfaceAdded(addedSurface);
            } catch (RemoteException e) {
            }
        }
    }

    public StartingWindowInfo() {
        this.taskBounds = new Rect();
        this.isKeyguardOccluded = false;
        this.requestedVisibleTypes = WindowInsets.Type.defaultVisible();
        this.isNeedReplaceForCold = false;
        this.adaptToMultiEn = false;
        this.rotation = 0;
        this.tabId = -1;
        this.foldState = -1;
        this.userId = 0;
    }

    private StartingWindowInfo(Parcel source) {
        this.taskBounds = new Rect();
        this.isKeyguardOccluded = false;
        this.requestedVisibleTypes = WindowInsets.Type.defaultVisible();
        this.isNeedReplaceForCold = false;
        this.adaptToMultiEn = false;
        this.rotation = 0;
        this.tabId = -1;
        this.foldState = -1;
        this.userId = 0;
        readFromParcel(source);
    }

    public boolean allowHandleSolidColorSplashScreen() {
        return (this.startingWindowTypeParameter & 128) != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedObject(this.taskInfo, flags);
        this.taskBounds.writeToParcel(dest, flags);
        dest.writeTypedObject(this.targetActivityInfo, flags);
        dest.writeInt(this.startingWindowTypeParameter);
        dest.writeTypedObject(this.topOpaqueWindowInsetsState, flags);
        dest.writeTypedObject(this.topOpaqueWindowLayoutParams, flags);
        dest.writeTypedObject(this.mainWindowLayoutParams, flags);
        dest.writeInt(this.splashScreenThemeResId);
        dest.writeBoolean(this.isKeyguardOccluded);
        dest.writeTypedObject(this.taskSnapshot, flags);
        dest.writeInt(this.requestedVisibleTypes);
        dest.writeStrongBinder(this.appToken);
        dest.writeStrongInterface(this.windowlessStartingSurfaceCallback);
        dest.writeTypedObject(this.rootSurface, flags);
        dest.writeBoolean(this.isNeedReplaceForCold);
        dest.writeBoolean(this.adaptToMultiEn);
        dest.writeInt(this.rotation);
        dest.writeInt(this.tabId);
        dest.writeInt(this.foldState);
        dest.writeString(this.packageName);
        dest.writeString(this.sourcePkg);
        dest.writeString(this.clssName);
        dest.writeString(this.intentForCaller);
        dest.writeInt(this.userId);
    }

    void readFromParcel(Parcel source) {
        this.taskInfo = (ActivityManager.RunningTaskInfo) source.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
        this.taskBounds.readFromParcel(source);
        this.targetActivityInfo = (ActivityInfo) source.readTypedObject(ActivityInfo.CREATOR);
        this.startingWindowTypeParameter = source.readInt();
        this.topOpaqueWindowInsetsState = (InsetsState) source.readTypedObject(InsetsState.CREATOR);
        this.topOpaqueWindowLayoutParams = (WindowManager.LayoutParams) source.readTypedObject(WindowManager.LayoutParams.CREATOR);
        this.mainWindowLayoutParams = (WindowManager.LayoutParams) source.readTypedObject(WindowManager.LayoutParams.CREATOR);
        this.splashScreenThemeResId = source.readInt();
        this.isKeyguardOccluded = source.readBoolean();
        this.taskSnapshot = (TaskSnapshot) source.readTypedObject(TaskSnapshot.CREATOR);
        this.requestedVisibleTypes = source.readInt();
        this.appToken = source.readStrongBinder();
        this.windowlessStartingSurfaceCallback = IWindowlessStartingSurfaceCallback.Stub.asInterface(source.readStrongBinder());
        this.rootSurface = (SurfaceControl) source.readTypedObject(SurfaceControl.CREATOR);
        this.isNeedReplaceForCold = source.readBoolean();
        this.adaptToMultiEn = source.readBoolean();
        this.rotation = source.readInt();
        this.tabId = source.readInt();
        this.foldState = source.readInt();
        this.packageName = source.readString();
        this.sourcePkg = source.readString();
        this.clssName = source.readString();
        this.intentForCaller = source.readString();
        this.userId = source.readInt();
    }

    public String toString() {
        return "StartingWindowInfo{taskId=" + this.taskInfo.taskId + " targetActivityInfo=" + this.targetActivityInfo + " displayId=" + this.taskInfo.displayId + " topActivityType=" + this.taskInfo.topActivityType + " preferredStartingWindowType=" + Integer.toHexString(this.startingWindowTypeParameter) + " insetsState=" + this.topOpaqueWindowInsetsState + " topWindowLayoutParams=" + this.topOpaqueWindowLayoutParams + " mainWindowLayoutParams=" + this.mainWindowLayoutParams + " splashScreenThemeResId " + Integer.toHexString(this.splashScreenThemeResId) + " isNeedReplaceForCold=" + this.isNeedReplaceForCold;
    }

    /* renamed from: android.window.StartingWindowInfo$1 */
    class AnonymousClass1 implements Parcelable.Creator<StartingWindowInfo> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public StartingWindowInfo createFromParcel(Parcel source) {
            return new StartingWindowInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        public StartingWindowInfo[] newArray(int size) {
            return new StartingWindowInfo[size];
        }
    }
}
