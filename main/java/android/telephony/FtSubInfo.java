package android.telephony;

import android.graphics.Bitmap;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public class FtSubInfo {
    String tostr;
    public int mSubId = -1;
    public String mIccId = "";
    public int mSlotId = -1;
    public String mDisplayName = "";
    public String mCarrierName = "";
    public int mNameSource = 0;
    public int mColor = 0;
    public String mNumber = "";
    public int mDispalyNumberFormat = 0;
    public int mDataRoaming = 0;
    public int mSimIconRes = 0;
    public Bitmap mIconBitmap = null;
    public int mMcc = 0;
    public int mMnc = 0;
    public String mCountryIso = "";
    public int mStatus = 0;
    public int mNwMode = -1;

    public String toString() {
        if (this.tostr == null) {
            StringBuilder s = new StringBuilder();
            s.append("vvvvvvvvvvvvvvvv FtSubInfo is:");
            s.append("\nFtSubInfo.mSubId:                " + this.mSubId);
            s.append("\nFtSubInfo.mIccId:                ");
            if (TextUtils.isEmpty(this.mIccId)) {
                s.append("null");
            } else {
                s.append(this.mIccId);
            }
            s.append("\nFtSubInfo.mSlotId:                 " + this.mSlotId);
            s.append("\nFtSubInfo.mDisplayName:          ");
            if (TextUtils.isEmpty(this.mDisplayName)) {
                s.append("null");
            } else {
                s.append(this.mDisplayName);
            }
            s.append("\nFtSubInfo.mCarrierName:          ");
            if (TextUtils.isEmpty(this.mCarrierName)) {
                s.append("null");
            } else {
                s.append(this.mCarrierName);
            }
            s.append("\nFtSubInfo.mNameSource:           " + this.mNameSource);
            s.append("\nFtSubInfo.mColor:                " + this.mColor);
            s.append("\nFtSubInfo.mNumber:               ");
            if (TextUtils.isEmpty(this.mNumber)) {
                s.append("null");
            } else {
                s.append(this.mNumber);
            }
            s.append("\nFtSubInfo.mDispalyNumberFormat:  " + this.mDispalyNumberFormat);
            s.append("\nFtSubInfo.mDataRoaming:     " + this.mDataRoaming);
            s.append("\nFtSubInfo.mSimIconRes:     " + this.mSimIconRes);
            s.append("\nFtSubInfo.mMcc:     " + this.mMcc);
            s.append("\nFtSubInfo.mMnc:     " + this.mMnc);
            s.append("\nFtSubInfo.mCountryIso:               ");
            if (TextUtils.isEmpty(this.mCountryIso)) {
                s.append("null");
            } else {
                s.append(this.mCountryIso);
            }
            s.append("\nFtSubInfo.mStatus:     " + this.mStatus);
            s.append("\nFtSubInfo.mNwMode:     " + this.mNwMode);
            this.tostr = s.toString();
        }
        return this.tostr;
    }
}
