package android.view;

import android.inputmethodservice.navigationbar.NavigationBarInflaterView;

/* loaded from: classes4.dex */
public class TransactionInitInfo {
    private boolean isParcel;
    private String mCallers;
    private String mNativeObject;
    private String mTimeStamp;

    public TransactionInitInfo(String nativeObject, String timeStamp, boolean isParcel, String callers) {
        this.mNativeObject = nativeObject;
        this.mTimeStamp = timeStamp;
        this.isParcel = isParcel;
        this.mCallers = callers;
    }

    public String toString() {
        return "TransactionInitInfo[nativeObject=" + this.mNativeObject + ", timeStamp=" + this.mTimeStamp + ", isParcel=" + this.isParcel + ", callers=" + this.mCallers + NavigationBarInflaterView.SIZE_MOD_END;
    }
}
