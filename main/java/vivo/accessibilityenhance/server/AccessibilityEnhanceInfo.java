package vivo.accessibilityenhance.server;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public final class AccessibilityEnhanceInfo implements Parcelable {
    public static final Parcelable.Creator<AccessibilityEnhanceInfo> CREATOR = new Parcelable.Creator<AccessibilityEnhanceInfo>() { // from class: vivo.accessibilityenhance.server.AccessibilityEnhanceInfo.1
        @Override // android.os.Parcelable.Creator
        public AccessibilityEnhanceInfo createFromParcel(Parcel in) {
            return new AccessibilityEnhanceInfo(in);
        }

        @Override // android.os.Parcelable.Creator
        public AccessibilityEnhanceInfo[] newArray(int size) {
            return new AccessibilityEnhanceInfo[size];
        }
    };
    private String mActionType;
    private ComponentName mComponentName;
    private Bundle mData;
    private String mRequestId;
    private int mResultCode;

    public AccessibilityEnhanceInfo() {
    }

    private AccessibilityEnhanceInfo(Parcel in) {
        this.mRequestId = in.readString();
        this.mResultCode = in.readInt();
        this.mActionType = in.readString();
        this.mComponentName = (ComponentName) in.readParcelable(ComponentName.class.getClassLoader());
        this.mData = in.readBundle(Bundle.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mRequestId);
        dest.writeInt(this.mResultCode);
        dest.writeString(this.mActionType);
        dest.writeParcelable(this.mComponentName, flags);
        dest.writeBundle(this.mData);
    }

    public String getRequestId() {
        return this.mRequestId;
    }

    public void setRequestId(String requestId) {
        this.mRequestId = requestId;
    }

    public int getResultCode() {
        return this.mResultCode;
    }

    public void setResultCode(int resultCode) {
        this.mResultCode = resultCode;
    }

    public String getActionType() {
        return this.mActionType;
    }

    public void setActionType(String actionType) {
        this.mActionType = actionType;
    }

    public ComponentName getComponentName() {
        return this.mComponentName;
    }

    public void setComponentName(ComponentName componentName) {
        this.mComponentName = componentName;
    }

    public Bundle getData() {
        return this.mData == null ? new Bundle() : this.mData;
    }

    public void setData(Bundle data) {
        this.mData = data;
    }

    public String toString() {
        return "AccessibilityEnhanceInfo = {  requestId = " + this.mRequestId + " resultCode = " + this.mResultCode + " actionType = " + this.mActionType + " componentName = " + this.mComponentName + " data = " + this.mData + "}";
    }
}
