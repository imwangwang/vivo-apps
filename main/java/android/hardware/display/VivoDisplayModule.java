package android.hardware.display;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Size;

/* loaded from: classes2.dex */
public final class VivoDisplayModule implements Parcelable {
    public static final Parcelable.Creator<VivoDisplayModule> CREATOR = new Parcelable.Creator<VivoDisplayModule>() { // from class: android.hardware.display.VivoDisplayModule.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VivoDisplayModule createFromParcel(Parcel in) {
            return new VivoDisplayModule(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VivoDisplayModule[] newArray(int size) {
            return new VivoDisplayModule[size];
        }
    };
    private int mDisplayId;
    private int mHeight;
    private int mModuleId;
    private CharSequence mName;
    private int mPositionX;
    private int mPositionY;
    private boolean mVisible;
    private int mWidth;

    public VivoDisplayModule(int displayId, CharSequence moduleStr) {
        this.mDisplayId = displayId;
        this.mName = moduleStr;
        this.mVisible = false;
    }

    public VivoDisplayModule(int displayId, int moduleId, CharSequence moduleStr) {
        this.mDisplayId = displayId;
        this.mModuleId = moduleId;
        this.mName = moduleStr;
    }

    public void setPosition(Point position) {
        this.mPositionX = position.x;
        this.mPositionY = position.y;
    }

    public void setSize(Size size) {
        this.mWidth = size.getWidth();
        this.mHeight = size.getHeight();
    }

    public void setVisibleState(boolean visible) {
        this.mVisible = visible;
    }

    private VivoDisplayModule(Parcel in) {
        this.mName = in.readString();
        this.mDisplayId = in.readInt();
        this.mModuleId = in.readInt();
        this.mPositionX = in.readInt();
        this.mPositionY = in.readInt();
        this.mWidth = in.readInt();
        this.mHeight = in.readInt();
        this.mVisible = in.readBoolean();
    }

    public CharSequence getName() {
        return this.mName;
    }

    public int getDisplayId() {
        return this.mDisplayId;
    }

    public int getModuleId() {
        return this.mModuleId;
    }

    public Point getPosition() {
        Point position = new Point(this.mPositionX, this.mPositionY);
        return position;
    }

    public Size getSize() {
        Size size = new Size(this.mWidth, this.mHeight);
        return size;
    }

    public boolean getVisibleState() {
        return this.mVisible;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeString(this.mName.toString());
        out.writeInt(this.mDisplayId);
        out.writeInt(this.mModuleId);
        out.writeInt(this.mPositionX);
        out.writeInt(this.mPositionY);
        out.writeInt(this.mWidth);
        out.writeInt(this.mHeight);
        out.writeBoolean(this.mVisible);
    }
}
