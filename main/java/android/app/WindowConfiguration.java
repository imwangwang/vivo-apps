package android.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.hardware.input.KeyboardLayout;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.util.proto.ProtoInputStream;
import android.util.proto.ProtoOutputStream;
import android.util.proto.WireTypeMismatchException;
import android.view.Surface;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* loaded from: classes.dex */
public class WindowConfiguration implements Parcelable, Comparable<WindowConfiguration> {
    public static final int ACTIVITY_TYPE_ASSISTANT = 4;
    public static final int ACTIVITY_TYPE_DREAM = 5;
    public static final int ACTIVITY_TYPE_HOME = 2;
    public static final int ACTIVITY_TYPE_RECENTS = 3;
    public static final int ACTIVITY_TYPE_STANDARD = 1;
    public static final int ACTIVITY_TYPE_UNDEFINED = 0;
    private static final int ALWAYS_ON_TOP_OFF = 2;
    private static final int ALWAYS_ON_TOP_ON = 1;
    private static final int ALWAYS_ON_TOP_UNDEFINED = 0;
    public static final Parcelable.Creator<WindowConfiguration> CREATOR = new Parcelable.Creator<WindowConfiguration>() { // from class: android.app.WindowConfiguration.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public WindowConfiguration createFromParcel(Parcel in) {
            return new WindowConfiguration(in);
        }

        @Override // android.os.Parcelable.Creator
        public WindowConfiguration[] newArray(int size) {
            return new WindowConfiguration[size];
        }
    };
    public static final int DRAG_FULLSCREEN_STATE_FALSE = 1;
    public static final int DRAG_FULLSCREEN_STATE_TRUE = 2;
    public static final int DRAG_FULLSCREEN_STATE_UNDEFINED = 0;
    public static final int EMBEDDING_STATE_FALSE = 1;
    public static final int EMBEDDING_STATE_TRUE = 2;
    public static final int EMBEDDING_STATE_UNDEFINED = 0;
    public static final int ROTATION_UNDEFINED = -1;
    public static final int STATE_FALSE = 1;
    public static final int STATE_TRUE = 2;
    public static final int STATE_UNDEFINED = 0;
    public static final int WINDOWING_MODE_FOLDLARGE_RATIO = 92;
    public static final int WINDOWING_MODE_FREEFORM = 5;
    public static final int WINDOWING_MODE_FULLSCREEN = 1;
    public static final int WINDOWING_MODE_MULTI_LANDSCAPE = 86;
    public static final int WINDOWING_MODE_MULTI_LANDSCAPE_MULTI_WINDOW = 90;
    public static final int WINDOWING_MODE_MULTI_TASK = 100;
    public static final int WINDOWING_MODE_MULTI_WINDOW = 6;
    public static final int WINDOWING_MODE_PINNED = 2;
    public static final int WINDOWING_MODE_UNDEFINED = 0;
    public static final int WINDOWING_MODE_VIVO_FREEFORM = 106;
    public static final int WINDOW_CONFIG_ACTIVITY_TYPE = 16;
    public static final int WINDOW_CONFIG_ALWAYS_ON_TOP = 32;
    public static final int WINDOW_CONFIG_APP_BOUNDS = 2;
    public static final int WINDOW_CONFIG_BOUNDS = 1;
    public static final int WINDOW_CONFIG_DISPLAY_ROTATION = 128;
    public static final int WINDOW_CONFIG_MAX_BOUNDS = 4;
    public static final int WINDOW_CONFIG_ROTATION = 64;
    public static final int WINDOW_CONFIG_WINDOWING_MODE = 8;
    private int mActivityType;
    private int mAlwaysOnTop;
    private Rect mAppBounds;
    private final Rect mBounds;
    private int mDisplayRotation;
    public int mDragFullscreenState;
    public int mEmbeddingState;
    public int mInSplitHoverMode;
    public int mInSplitScreenMode;
    private final Rect mMaxBounds;
    private int mRotation;
    public float mSplitCompatScale;
    private int mWindowingMode;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ActivityType {
    }

    private @interface AlwaysOnTop {
    }

    public @interface WindowConfig {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface WindowingMode {
    }

    /* synthetic */ WindowConfiguration(Parcel parcel, WindowConfigurationIA windowConfigurationIA) {
        this(parcel);
    }

    public WindowConfiguration() {
        this.mBounds = new Rect();
        this.mMaxBounds = new Rect();
        this.mDisplayRotation = -1;
        this.mRotation = -1;
        this.mEmbeddingState = 0;
        this.mDragFullscreenState = 0;
        this.mInSplitScreenMode = 0;
        this.mSplitCompatScale = 0.0f;
        this.mInSplitHoverMode = 0;
        unset();
    }

    public WindowConfiguration(WindowConfiguration configuration) {
        this.mBounds = new Rect();
        this.mMaxBounds = new Rect();
        this.mDisplayRotation = -1;
        this.mRotation = -1;
        this.mEmbeddingState = 0;
        this.mDragFullscreenState = 0;
        this.mInSplitScreenMode = 0;
        this.mSplitCompatScale = 0.0f;
        this.mInSplitHoverMode = 0;
        setTo(configuration);
    }

    private WindowConfiguration(Parcel in) {
        this.mBounds = new Rect();
        this.mMaxBounds = new Rect();
        this.mDisplayRotation = -1;
        this.mRotation = -1;
        this.mEmbeddingState = 0;
        this.mDragFullscreenState = 0;
        this.mInSplitScreenMode = 0;
        this.mSplitCompatScale = 0.0f;
        this.mInSplitHoverMode = 0;
        readFromParcel(in);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        this.mBounds.writeToParcel(dest, flags);
        dest.writeTypedObject(this.mAppBounds, flags);
        this.mMaxBounds.writeToParcel(dest, flags);
        dest.writeInt(this.mWindowingMode);
        dest.writeInt(this.mActivityType);
        dest.writeInt(this.mAlwaysOnTop);
        dest.writeInt(this.mRotation);
        dest.writeInt(this.mDisplayRotation);
        dest.writeInt(this.mEmbeddingState);
        dest.writeInt(this.mDragFullscreenState);
        dest.writeInt(this.mInSplitScreenMode);
        dest.writeFloat(this.mSplitCompatScale);
        dest.writeInt(this.mInSplitHoverMode);
    }

    public void readFromParcel(Parcel source) {
        this.mBounds.readFromParcel(source);
        this.mAppBounds = (Rect) source.readTypedObject(Rect.CREATOR);
        this.mMaxBounds.readFromParcel(source);
        this.mWindowingMode = source.readInt();
        this.mActivityType = source.readInt();
        this.mAlwaysOnTop = source.readInt();
        this.mRotation = source.readInt();
        this.mDisplayRotation = source.readInt();
        this.mEmbeddingState = source.readInt();
        this.mDragFullscreenState = source.readInt();
        this.mInSplitScreenMode = source.readInt();
        this.mSplitCompatScale = source.readFloat();
        this.mInSplitHoverMode = source.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: android.app.WindowConfiguration$1 */
    class AnonymousClass1 implements Parcelable.Creator<WindowConfiguration> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public WindowConfiguration createFromParcel(Parcel in) {
            return new WindowConfiguration(in);
        }

        @Override // android.os.Parcelable.Creator
        public WindowConfiguration[] newArray(int size) {
            return new WindowConfiguration[size];
        }
    }

    public void setBounds(Rect rect) {
        if (rect == null) {
            this.mBounds.setEmpty();
        } else {
            this.mBounds.set(rect);
        }
    }

    public void setAppBounds(Rect rect) {
        if (rect == null) {
            this.mAppBounds = null;
        } else {
            setAppBounds(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    public void setMaxBounds(Rect rect) {
        if (rect == null) {
            this.mMaxBounds.setEmpty();
        } else {
            this.mMaxBounds.set(rect);
        }
    }

    public void setMaxBounds(int left, int top, int right, int bottom) {
        this.mMaxBounds.set(left, top, right, bottom);
    }

    public void setDisplayRotation(int rotation) {
        this.mDisplayRotation = rotation;
    }

    public void setAlwaysOnTop(boolean alwaysOnTop) {
        this.mAlwaysOnTop = alwaysOnTop ? 1 : 2;
    }

    public void unsetAlwaysOnTop() {
        this.mAlwaysOnTop = 0;
    }

    private void setAlwaysOnTop(int alwaysOnTop) {
        this.mAlwaysOnTop = alwaysOnTop;
    }

    public void setAppBounds(int left, int top, int right, int bottom) {
        if (this.mAppBounds == null) {
            this.mAppBounds = new Rect();
        }
        this.mAppBounds.set(left, top, right, bottom);
    }

    public Rect getAppBounds() {
        return this.mAppBounds;
    }

    public Rect getBounds() {
        return this.mBounds;
    }

    public Rect getMaxBounds() {
        return this.mMaxBounds;
    }

    public int getDisplayRotation() {
        return this.mDisplayRotation;
    }

    public int getRotation() {
        return this.mRotation;
    }

    public void setRotation(int rotation) {
        this.mRotation = rotation;
    }

    public void setWindowingMode(int windowingMode) {
        this.mWindowingMode = windowingMode;
    }

    public int getWindowingMode() {
        return this.mWindowingMode;
    }

    public void setEmbedding(int state) {
        this.mEmbeddingState = state;
    }

    public boolean isEmbedding() {
        return this.mEmbeddingState == 2;
    }

    public void setDragFullscreen(int state) {
        this.mDragFullscreenState = state;
    }

    public boolean isDragFullscreen() {
        return this.mDragFullscreenState == 2;
    }

    public void setActivityType(int activityType) {
        if (this.mActivityType == activityType) {
            return;
        }
        if (ActivityThread.isSystem() && this.mActivityType != 0 && activityType != 0) {
            throw new IllegalStateException("Can't change activity type once set: " + this + " activityType=" + activityTypeToString(activityType));
        }
        this.mActivityType = activityType;
    }

    public int getActivityType() {
        return this.mActivityType;
    }

    public void setInSplitScreenMode(boolean inSplitScreenMode) {
        this.mInSplitScreenMode = inSplitScreenMode ? 2 : 1;
    }

    public void setSplitCompatScale(float splitCompatScale) {
        this.mSplitCompatScale = splitCompatScale;
    }

    public void setInSplitHoverMode(boolean inSplitHoverMode) {
        this.mInSplitHoverMode = inSplitHoverMode ? 2 : 1;
    }

    public void setTo(WindowConfiguration other) {
        setBounds(other.mBounds);
        setAppBounds(other.mAppBounds);
        setMaxBounds(other.mMaxBounds);
        setDisplayRotation(other.mDisplayRotation);
        setWindowingMode(other.mWindowingMode);
        setActivityType(other.mActivityType);
        setAlwaysOnTop(other.mAlwaysOnTop);
        setRotation(other.mRotation);
        setEmbedding(other.mEmbeddingState);
        setDragFullscreen(other.mDragFullscreenState);
        this.mInSplitScreenMode = other.mInSplitScreenMode;
        this.mSplitCompatScale = other.mSplitCompatScale;
        this.mInSplitHoverMode = other.mInSplitHoverMode;
    }

    public void unset() {
        setToDefaults();
    }

    public void setToDefaults() {
        setAppBounds(null);
        setBounds(null);
        setMaxBounds(null);
        setDisplayRotation(-1);
        setWindowingMode(0);
        setActivityType(0);
        setAlwaysOnTop(0);
        setRotation(-1);
        setEmbedding(0);
        setDragFullscreen(0);
        this.mInSplitScreenMode = 0;
        this.mSplitCompatScale = 0.0f;
        this.mInSplitHoverMode = 0;
    }

    public void scale(float scale) {
        scaleBounds(scale, this.mBounds);
        scaleBounds(scale, this.mMaxBounds);
        if (this.mAppBounds != null) {
            scaleBounds(scale, this.mAppBounds);
        }
    }

    private static void scaleBounds(float scale, Rect bounds) {
        int w = bounds.width();
        int h = bounds.height();
        bounds.left = (int) ((bounds.left * scale) + 0.5f);
        bounds.top = (int) ((bounds.top * scale) + 0.5f);
        bounds.right = bounds.left + ((int) ((w * scale) + 0.5f));
        bounds.bottom = bounds.top + ((int) ((h * scale) + 0.5f));
    }

    public int updateFrom(WindowConfiguration delta) {
        int changed = 0;
        if (!delta.mBounds.isEmpty() && !delta.mBounds.equals(this.mBounds)) {
            changed = 0 | 1;
            setBounds(delta.mBounds);
        }
        if (delta.mAppBounds != null && !delta.mAppBounds.equals(this.mAppBounds)) {
            changed |= 2;
            setAppBounds(delta.mAppBounds);
        }
        if (!delta.mMaxBounds.isEmpty() && !delta.mMaxBounds.equals(this.mMaxBounds)) {
            changed |= 4;
            setMaxBounds(delta.mMaxBounds);
        }
        if (delta.mWindowingMode != 0 && this.mWindowingMode != delta.mWindowingMode) {
            changed |= 8;
            setWindowingMode(delta.mWindowingMode);
        }
        if (delta.mActivityType != 0 && this.mActivityType != delta.mActivityType) {
            changed |= 16;
            setActivityType(delta.mActivityType);
        }
        if (delta.mAlwaysOnTop != 0 && this.mAlwaysOnTop != delta.mAlwaysOnTop) {
            changed |= 32;
            setAlwaysOnTop(delta.mAlwaysOnTop);
        }
        if (delta.mRotation != -1 && delta.mRotation != this.mRotation) {
            changed |= 64;
            setRotation(delta.mRotation);
        }
        if (delta.mDisplayRotation != -1 && delta.mDisplayRotation != this.mDisplayRotation) {
            changed |= 128;
            setDisplayRotation(delta.mDisplayRotation);
        }
        if (delta.mEmbeddingState != 0 && delta.mEmbeddingState != this.mEmbeddingState) {
            changed |= 8;
            setEmbedding(delta.mEmbeddingState);
        }
        if (delta.mDragFullscreenState != 0 && delta.mDragFullscreenState != this.mDragFullscreenState) {
            changed |= 8;
            setDragFullscreen(delta.mDragFullscreenState);
        }
        if (delta.mInSplitScreenMode != 0 && delta.mInSplitScreenMode != this.mInSplitScreenMode) {
            changed |= 8;
            this.mInSplitScreenMode = delta.mInSplitScreenMode;
        }
        if (delta.mSplitCompatScale != 0.0f && delta.mSplitCompatScale != this.mSplitCompatScale) {
            changed |= 8;
            this.mSplitCompatScale = delta.mSplitCompatScale;
        }
        if (delta.mInSplitHoverMode != 0 && delta.mInSplitHoverMode != this.mInSplitHoverMode) {
            int changed2 = changed | 8;
            this.mInSplitHoverMode = delta.mInSplitHoverMode;
            return changed2;
        }
        return changed;
    }

    public void setTo(WindowConfiguration delta, int mask) {
        if ((mask & 1) != 0) {
            setBounds(delta.mBounds);
        }
        if ((mask & 2) != 0) {
            setAppBounds(delta.mAppBounds);
        }
        if ((mask & 4) != 0) {
            setMaxBounds(delta.mMaxBounds);
        }
        if ((mask & 8) != 0) {
            setWindowingMode(delta.mWindowingMode);
        }
        if ((mask & 16) != 0) {
            setActivityType(delta.mActivityType);
        }
        if ((mask & 32) != 0) {
            setAlwaysOnTop(delta.mAlwaysOnTop);
        }
        if ((mask & 64) != 0) {
            setRotation(delta.mRotation);
        }
        if ((mask & 128) != 0) {
            setDisplayRotation(delta.mDisplayRotation);
        }
        if ((mask & 8) != 0) {
            setEmbedding(delta.mEmbeddingState);
            setDragFullscreen(delta.mDragFullscreenState);
        }
        if ((mask & 8) != 0) {
            this.mInSplitScreenMode = delta.mInSplitScreenMode;
            this.mSplitCompatScale = delta.mSplitCompatScale;
        }
        if ((mask & 8) != 0) {
            this.mInSplitHoverMode = delta.mInSplitHoverMode;
        }
    }

    public long diff(WindowConfiguration other, boolean compareUndefined) {
        long changes = this.mBounds.equals(other.mBounds) ? 0L : 0 | 1;
        if ((compareUndefined || other.mAppBounds != null) && this.mAppBounds != other.mAppBounds && (this.mAppBounds == null || !this.mAppBounds.equals(other.mAppBounds))) {
            changes |= 2;
        }
        if (!this.mMaxBounds.equals(other.mMaxBounds)) {
            changes |= 4;
        }
        if ((compareUndefined || other.mWindowingMode != 0) && this.mWindowingMode != other.mWindowingMode) {
            changes |= 8;
        }
        if ((compareUndefined || other.mActivityType != 0) && this.mActivityType != other.mActivityType) {
            changes |= 16;
        }
        if ((compareUndefined || other.mAlwaysOnTop != 0) && this.mAlwaysOnTop != other.mAlwaysOnTop) {
            changes |= 32;
        }
        if ((compareUndefined || other.mRotation != -1) && this.mRotation != other.mRotation) {
            changes |= 64;
        }
        if ((compareUndefined || other.mDisplayRotation != -1) && this.mDisplayRotation != other.mDisplayRotation) {
            changes |= 128;
        }
        if ((compareUndefined || other.mEmbeddingState != 0) && this.mEmbeddingState != other.mEmbeddingState) {
            changes |= 8;
        }
        if ((compareUndefined || other.mDragFullscreenState != 0) && this.mDragFullscreenState != other.mDragFullscreenState) {
            changes |= 8;
        }
        if ((compareUndefined || other.mInSplitScreenMode != 0) && this.mInSplitScreenMode != other.mInSplitScreenMode) {
            changes |= 8;
        }
        if ((compareUndefined || other.mSplitCompatScale != 0.0f) && this.mSplitCompatScale != other.mSplitCompatScale) {
            changes |= 8;
        }
        if ((compareUndefined || other.mInSplitHoverMode != 0) && this.mInSplitHoverMode != other.mInSplitHoverMode) {
            return changes | 8;
        }
        return changes;
    }

    @Override // java.lang.Comparable
    public int compareTo(WindowConfiguration that) {
        if (this.mAppBounds == null && that.mAppBounds != null) {
            return 1;
        }
        if (this.mAppBounds != null && that.mAppBounds == null) {
            return -1;
        }
        if (this.mAppBounds != null && that.mAppBounds != null) {
            int n = this.mAppBounds.left - that.mAppBounds.left;
            if (n != 0) {
                return n;
            }
            int n2 = this.mAppBounds.top - that.mAppBounds.top;
            if (n2 != 0) {
                return n2;
            }
            int n3 = this.mAppBounds.right - that.mAppBounds.right;
            if (n3 != 0) {
                return n3;
            }
            int n4 = this.mAppBounds.bottom - that.mAppBounds.bottom;
            if (n4 != 0) {
                return n4;
            }
        }
        int n5 = this.mMaxBounds.left - that.mMaxBounds.left;
        if (n5 != 0) {
            return n5;
        }
        int n6 = this.mMaxBounds.top - that.mMaxBounds.top;
        if (n6 != 0) {
            return n6;
        }
        int n7 = this.mMaxBounds.right - that.mMaxBounds.right;
        if (n7 != 0) {
            return n7;
        }
        int n8 = this.mMaxBounds.bottom - that.mMaxBounds.bottom;
        if (n8 != 0) {
            return n8;
        }
        int n9 = this.mBounds.left - that.mBounds.left;
        if (n9 != 0) {
            return n9;
        }
        int n10 = this.mBounds.top - that.mBounds.top;
        if (n10 != 0) {
            return n10;
        }
        int n11 = this.mBounds.right - that.mBounds.right;
        if (n11 != 0) {
            return n11;
        }
        int n12 = this.mBounds.bottom - that.mBounds.bottom;
        if (n12 != 0) {
            return n12;
        }
        int n13 = this.mWindowingMode - that.mWindowingMode;
        if (n13 != 0) {
            return n13;
        }
        int n14 = this.mActivityType - that.mActivityType;
        if (n14 != 0) {
            return n14;
        }
        int n15 = this.mAlwaysOnTop - that.mAlwaysOnTop;
        if (n15 != 0) {
            return n15;
        }
        int n16 = this.mRotation - that.mRotation;
        if (n16 != 0) {
            return n16;
        }
        int n17 = this.mDisplayRotation - that.mDisplayRotation;
        if (n17 != 0) {
            return n17;
        }
        int n18 = this.mEmbeddingState - that.mEmbeddingState;
        if (n18 != 0) {
            return n18;
        }
        int n19 = this.mDragFullscreenState - that.mDragFullscreenState;
        if (n19 != 0) {
            return n19;
        }
        int n20 = this.mInSplitScreenMode - that.mInSplitScreenMode;
        if (n20 != 0) {
            return n20;
        }
        float fn = this.mSplitCompatScale - that.mSplitCompatScale;
        if (fn != 0.0f) {
            n20 = 1;
        }
        return n20 != 0 ? n20 : this.mInSplitHoverMode - that.mInSplitHoverMode;
    }

    public boolean equals(Object that) {
        if (that == null) {
            return false;
        }
        if (that == this) {
            return true;
        }
        if (!(that instanceof WindowConfiguration) || compareTo((WindowConfiguration) that) != 0) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int result = (0 * 31) + Objects.hashCode(this.mAppBounds);
        return (((((((((((((((((((((((result * 31) + Objects.hashCode(this.mBounds)) * 31) + Objects.hashCode(this.mMaxBounds)) * 31) + this.mWindowingMode) * 31) + this.mActivityType) * 31) + this.mAlwaysOnTop) * 31) + this.mRotation) * 31) + this.mDisplayRotation) * 31) + this.mEmbeddingState) * 31) + this.mDragFullscreenState) * 31) + this.mInSplitScreenMode) * 31) + ((this.mSplitCompatScale == 1.0f || this.mSplitCompatScale == 0.0f) ? 0 : (int) (this.mSplitCompatScale * 100.0f))) * 31) + this.mInSplitHoverMode;
    }

    public String toString() {
        StringBuilder sbAppend = new StringBuilder().append("{ mBounds=").append(this.mBounds).append(" mAppBounds=").append(this.mAppBounds).append(" mMaxBounds=").append(this.mMaxBounds).append(" mDisplayRotation=");
        int i = this.mRotation;
        String strRotationToString = KeyboardLayout.LAYOUT_TYPE_UNDEFINED;
        StringBuilder sbAppend2 = sbAppend.append(i == -1 ? KeyboardLayout.LAYOUT_TYPE_UNDEFINED : Surface.rotationToString(this.mDisplayRotation)).append(" mWindowingMode=").append(windowingModeToString(this.mWindowingMode)).append(" mActivityType=").append(activityTypeToString(this.mActivityType)).append(" mAlwaysOnTop=").append(alwaysOnTopToString(this.mAlwaysOnTop)).append(" mRotation=");
        if (this.mRotation != -1) {
            strRotationToString = Surface.rotationToString(this.mRotation);
        }
        return sbAppend2.append(strRotationToString).append(" isEmbedding:").append(this.mEmbeddingState == 2 ? "true|compat-multi-landscape" : "false").append(this.mDragFullscreenState == 2 ? " dragfull" : "").append(this.mInSplitScreenMode == 2 ? " split-screen" : "").append(inSplitScreenCompat() ? " split-screen-compat" : "").append(this.mInSplitHoverMode == 2 ? " hovermode" : "").append("}").toString();
    }

    public void dumpDebug(ProtoOutputStream protoOutputStream, long fieldId) {
        long token = protoOutputStream.start(fieldId);
        if (this.mAppBounds != null) {
            this.mAppBounds.dumpDebug(protoOutputStream, 1146756268033L);
        }
        protoOutputStream.write(1120986464258L, this.mWindowingMode);
        protoOutputStream.write(1120986464259L, this.mActivityType);
        this.mBounds.dumpDebug(protoOutputStream, 1146756268036L);
        this.mMaxBounds.dumpDebug(protoOutputStream, 1146756268037L);
        protoOutputStream.end(token);
    }

    public void readFromProto(ProtoInputStream proto, long fieldId) throws WireTypeMismatchException, IOException {
        long token = proto.start(fieldId);
        while (proto.nextField() != -1) {
            try {
                switch (proto.getFieldNumber()) {
                    case 1:
                        this.mAppBounds = new Rect();
                        this.mAppBounds.readFromProto(proto, 1146756268033L);
                        break;
                    case 2:
                        this.mWindowingMode = proto.readInt(1120986464258L);
                        break;
                    case 3:
                        this.mActivityType = proto.readInt(1120986464259L);
                        break;
                    case 4:
                        this.mBounds.readFromProto(proto, 1146756268036L);
                        break;
                    case 5:
                        this.mMaxBounds.readFromProto(proto, 1146756268037L);
                        break;
                }
            } finally {
                proto.end(token);
            }
        }
    }

    public boolean hasWindowShadow() {
        return this.mWindowingMode != 6 && tasksAreFloating();
    }

    public boolean canResizeTask() {
        return this.mWindowingMode == 5 || this.mWindowingMode == 6 || this.mWindowingMode == 106;
    }

    public boolean persistTaskBounds() {
        return this.mWindowingMode == 5;
    }

    public boolean tasksAreFloating() {
        return isFloating(this.mWindowingMode);
    }

    public static boolean isFloating(int windowingMode) {
        return windowingMode == 5 || windowingMode == 2 || windowingMode == 106;
    }

    public static boolean inMultiWindowMode(int windowingMode) {
        return (windowingMode == 1 || windowingMode == 0 || windowingMode == 92 || windowingMode == 106 || windowingMode == 100) ? false : true;
    }

    public boolean canReceiveKeys() {
        return this.mWindowingMode != 2;
    }

    public boolean isAlwaysOnTop() {
        if (this.mWindowingMode == 2 || this.mActivityType == 5) {
            return true;
        }
        if (this.mAlwaysOnTop != 1) {
            return false;
        }
        return this.mWindowingMode == 5 || this.mWindowingMode == 6 || this.mWindowingMode == 106;
    }

    public boolean useWindowFrameForBackdrop() {
        return this.mWindowingMode == 5 || this.mWindowingMode == 2;
    }

    public boolean hasMovementAnimations() {
        return this.mWindowingMode != 2;
    }

    public boolean supportSplitScreenWindowingMode() {
        return supportSplitScreenWindowingMode(this.mActivityType);
    }

    public static boolean supportSplitScreenWindowingMode(int activityType) {
        return (activityType == 4 || activityType == 5) ? false : true;
    }

    public static boolean areConfigurationsEqualForDisplay(Configuration newConfig, Configuration oldConfig) {
        return newConfig.windowConfiguration.getMaxBounds().equals(oldConfig.windowConfiguration.getMaxBounds()) && newConfig.windowConfiguration.getDisplayRotation() == oldConfig.windowConfiguration.getDisplayRotation();
    }

    public static String windowingModeToString(int windowingMode) {
        switch (windowingMode) {
            case 0:
                return KeyboardLayout.LAYOUT_TYPE_UNDEFINED;
            case 1:
                return "fullscreen";
            case 2:
                return ContactsContract.ContactOptionsColumns.PINNED;
            case 5:
                return "freeform";
            case 6:
                return "multi-window";
            case 86:
                return "multi-landscape";
            case 90:
                return "multi-landscape-multi-window";
            case 100:
                return "vivo-multi-task";
            case 106:
                return "vivofreeform";
            default:
                return String.valueOf(windowingMode);
        }
    }

    public static String activityTypeToString(int applicationType) {
        switch (applicationType) {
            case 0:
                return KeyboardLayout.LAYOUT_TYPE_UNDEFINED;
            case 1:
                return "standard";
            case 2:
                return "home";
            case 3:
                return "recents";
            case 4:
                return Settings.Secure.ASSISTANT;
            case 5:
                return Context.DREAM_SERVICE;
            default:
                return String.valueOf(applicationType);
        }
    }

    public static String alwaysOnTopToString(int alwaysOnTop) {
        switch (alwaysOnTop) {
            case 0:
                return KeyboardLayout.LAYOUT_TYPE_UNDEFINED;
            case 1:
                return "on";
            case 2:
                return "off";
            default:
                return String.valueOf(alwaysOnTop);
        }
    }

    public static boolean isVivoMagicWindowingMode(int windowingMode) {
        return windowingMode == 86;
    }

    public boolean inVivoMagicWindowingMode() {
        return isVivoMagicWindowingMode(this.mWindowingMode);
    }

    public boolean inSplitScreenMode() {
        return this.mWindowingMode == 6 && this.mInSplitScreenMode == 2;
    }

    public boolean inSplitScreenCompat() {
        return (!inSplitScreenMode() || this.mSplitCompatScale == 0.0f || this.mSplitCompatScale == 1.0f) ? false : true;
    }

    public boolean isVivoHoverWindowingMode() {
        return inSplitScreenMode() && this.mInSplitHoverMode == 2;
    }

    public static boolean isVivoFreeformWindowingMode(int windowingMode) {
        return windowingMode == 106;
    }

    public boolean inVivoFreeformWindowingMode() {
        return isVivoFreeformWindowingMode(this.mWindowingMode);
    }

    public static boolean inVivoMultiTaskWindowingMode(int windowingMode) {
        return windowingMode == 100;
    }

    public boolean inVivoMultiTaskWindowingMode() {
        return inVivoMultiTaskWindowingMode(this.mWindowingMode);
    }

    public static boolean inFoldRatioWindowingMode(int windowingMode) {
        return windowingMode == 92;
    }

    public boolean inFoldRatioWindowingMode() {
        return inFoldRatioWindowingMode(this.mWindowingMode);
    }
}
