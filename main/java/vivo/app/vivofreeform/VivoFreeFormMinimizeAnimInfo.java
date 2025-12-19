package vivo.app.vivofreeform;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public class VivoFreeFormMinimizeAnimInfo implements Parcelable {
    public static final Parcelable.Creator<VivoFreeFormMinimizeAnimInfo> CREATOR = new Parcelable.Creator<VivoFreeFormMinimizeAnimInfo>() { // from class: vivo.app.vivofreeform.VivoFreeFormMinimizeAnimInfo.1
        @Override // android.os.Parcelable.Creator
        public VivoFreeFormMinimizeAnimInfo createFromParcel(Parcel source) {
            return new VivoFreeFormMinimizeAnimInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        public VivoFreeFormMinimizeAnimInfo[] newArray(int size) {
            return new VivoFreeFormMinimizeAnimInfo[size];
        }
    };
    private Bitmap mAppIcon;
    private boolean mBgScaled;
    private boolean mFirstBoot;
    private Point mFreeFormPos;
    private Rect mFromClipBound;
    private float mFromRadius;
    private Point mHangUpPosition;
    private int mIconOffset;
    private int mIconSize;
    public int mImeInset;
    public boolean mImeTarget;
    private boolean mMoveOutScreen;
    private Point mOffset;
    private boolean mRepeatAnim;
    private int mSpringBackX;
    private String mThemePath;
    private Rect mToClipBound;
    private float mToRadius;
    private Point mTranslate;

    public VivoFreeFormMinimizeAnimInfo() {
        this.mFromClipBound = new Rect();
        this.mToClipBound = new Rect();
        this.mHangUpPosition = new Point();
        this.mTranslate = new Point();
        this.mFreeFormPos = new Point();
        this.mOffset = new Point();
        this.mThemePath = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedObject(this.mFromClipBound, flags);
        dest.writeTypedObject(this.mToClipBound, flags);
        dest.writeTypedObject(this.mHangUpPosition, flags);
        dest.writeTypedObject(this.mTranslate, flags);
        dest.writeTypedObject(this.mFreeFormPos, flags);
        dest.writeTypedObject(this.mOffset, flags);
        dest.writeTypedObject(this.mAppIcon, flags);
        dest.writeString(this.mThemePath);
        dest.writeFloat(this.mFromRadius);
        dest.writeFloat(this.mToRadius);
        dest.writeInt(this.mIconSize);
        dest.writeInt(this.mIconOffset);
        dest.writeInt(this.mSpringBackX);
        dest.writeBoolean(this.mRepeatAnim);
        dest.writeBoolean(this.mMoveOutScreen);
        dest.writeBoolean(this.mFirstBoot);
        dest.writeBoolean(this.mBgScaled);
        dest.writeBoolean(this.mImeTarget);
        dest.writeInt(this.mImeInset);
    }

    public void readFromParcel(Parcel source) {
        this.mFromClipBound = (Rect) source.readTypedObject(Rect.CREATOR);
        this.mToClipBound = (Rect) source.readTypedObject(Rect.CREATOR);
        this.mHangUpPosition = (Point) source.readTypedObject(Point.CREATOR);
        this.mTranslate = (Point) source.readTypedObject(Point.CREATOR);
        this.mFreeFormPos = (Point) source.readTypedObject(Point.CREATOR);
        this.mOffset = (Point) source.readTypedObject(Point.CREATOR);
        this.mAppIcon = (Bitmap) source.readTypedObject(Bitmap.CREATOR);
        this.mThemePath = source.readString();
        this.mFromRadius = source.readFloat();
        this.mToRadius = source.readFloat();
        this.mIconSize = source.readInt();
        this.mIconOffset = source.readInt();
        this.mSpringBackX = source.readInt();
        this.mRepeatAnim = source.readBoolean();
        this.mMoveOutScreen = source.readBoolean();
        this.mFirstBoot = source.readBoolean();
        this.mBgScaled = source.readBoolean();
        this.mImeTarget = source.readBoolean();
        this.mImeInset = source.readInt();
    }

    private VivoFreeFormMinimizeAnimInfo(Parcel source) {
        this.mFromClipBound = new Rect();
        this.mToClipBound = new Rect();
        this.mHangUpPosition = new Point();
        this.mTranslate = new Point();
        this.mFreeFormPos = new Point();
        this.mOffset = new Point();
        this.mThemePath = "";
        readFromParcel(source);
    }

    public void setFromClipBound(Rect fromClipBound) {
        this.mFromClipBound.set(fromClipBound);
    }

    public void setToClipBound(Rect toClipBound) {
        this.mToClipBound.set(toClipBound);
    }

    public void setFromRadius(float fromRadius) {
        this.mFromRadius = fromRadius;
    }

    public void setToRadius(float toRadius) {
        this.mToRadius = toRadius;
    }

    public void setIconSize(int iconSize) {
        this.mIconSize = iconSize;
    }

    public void setIconOffset(int iconOffset) {
        this.mIconOffset = iconOffset;
    }

    public void setSpringBackX(int springBackX) {
        this.mSpringBackX = springBackX;
    }

    public void setHangUpPosition(Point position) {
        this.mHangUpPosition.set(position.x, position.y);
    }

    public void setTranslate(Point translate) {
        this.mTranslate.set(translate.x, translate.y);
    }

    public void setOffset(Point offset) {
        this.mOffset.set(offset.x, offset.y);
    }

    public void setFreeFormPos(Point pos) {
        this.mFreeFormPos.set(pos.x, pos.y);
    }

    public void setAppIcon(Bitmap appIcon) {
        this.mAppIcon = appIcon;
    }

    public void setRepeatAnim(boolean repeatAnim) {
        this.mRepeatAnim = repeatAnim;
    }

    public void setMoveOutScreen(boolean mMoveOutScreen) {
        this.mMoveOutScreen = mMoveOutScreen;
    }

    public void setFirstBoot(boolean first) {
        this.mFirstBoot = first;
    }

    public void setBgScaled(boolean scaled) {
        this.mBgScaled = scaled;
    }

    public void setThemePath(String path) {
        this.mThemePath = path;
    }

    public Rect getFromClipBound() {
        return this.mFromClipBound;
    }

    public Rect getToClipBound() {
        return this.mToClipBound;
    }

    public float getFromRadius() {
        return this.mFromRadius;
    }

    public float getToRadius() {
        return this.mToRadius;
    }

    public int getIconSize() {
        return this.mIconSize;
    }

    public int getIconOffset() {
        return this.mIconOffset;
    }

    public int getSpringBackX() {
        return this.mSpringBackX;
    }

    public Point getHangUpPosition() {
        return this.mHangUpPosition;
    }

    public Point getTranslate() {
        return this.mTranslate;
    }

    public Point getOffset() {
        return this.mOffset;
    }

    public Point getFreeFormPos() {
        return this.mFreeFormPos;
    }

    public Bitmap getAppIcon() {
        return this.mAppIcon;
    }

    public boolean getRepeatAnimStatus() {
        return this.mRepeatAnim;
    }

    public boolean isMoveOutScreen() {
        return this.mMoveOutScreen;
    }

    public boolean isFirstBoot() {
        return this.mFirstBoot;
    }

    public boolean isBgScaled() {
        return this.mBgScaled;
    }

    public String getThemePath() {
        return this.mThemePath;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("VivoFreeFormMinimizeAnimInfo = { ");
        sb.append("mFromClipBound = " + this.mFromClipBound);
        sb.append(", mToClipBound = " + this.mToClipBound);
        sb.append(", mHangUpPosition = " + this.mHangUpPosition);
        sb.append(", mTranslate = " + this.mTranslate);
        sb.append(", mFreeFormPos = " + this.mFreeFormPos);
        sb.append(", mOffset = " + this.mOffset);
        sb.append(", mAppIcon = " + this.mAppIcon);
        sb.append("\r\n");
        sb.append("mThemePath = " + this.mThemePath);
        sb.append(", mFromRadius = " + this.mFromRadius);
        sb.append(", mToRadius = " + this.mToRadius);
        sb.append(", mIconSize = " + this.mIconSize);
        sb.append(", mIconOffset = " + this.mIconOffset);
        sb.append(", mSpringBackX = " + this.mSpringBackX);
        sb.append(", mRepeatAnim = " + this.mRepeatAnim);
        sb.append(", mMoveOutScreen = " + this.mMoveOutScreen);
        sb.append(", mFirstBoot = " + this.mFirstBoot);
        sb.append(", mBgScaled = " + this.mBgScaled);
        sb.append(", mImeTarget = " + this.mImeTarget);
        sb.append(", mImeInset = " + this.mImeInset);
        sb.append("}");
        return sb.toString();
    }
}
