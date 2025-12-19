package android.telephony.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class IpDescriptor implements Parcelable {
    public static final Parcelable.Creator<IpDescriptor> CREATOR = new Parcelable.Creator<IpDescriptor>() { // from class: android.telephony.data.IpDescriptor.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IpDescriptor createFromParcel(Parcel in) {
            String ipv4 = in.readString();
            String maskV4 = in.readString();
            String ipv6 = in.readString();
            int prefixLength = in.readInt();
            int destPort = in.readInt();
            int destPortStartRange = in.readInt();
            int destPortEndRange = in.readInt();
            int protocol = in.readInt();
            return new IpDescriptor(ipv4, maskV4, ipv6, prefixLength, destPort, destPortStartRange, destPortEndRange, protocol);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public IpDescriptor[] newArray(int size) {
            return new IpDescriptor[size];
        }
    };
    private int mDestPort;
    private int mDestPortEndRange;
    private int mDestPortStartRange;
    private String mIpv4;
    private String mIpv6;
    private String mMaskV4;
    private int mPrefixLength;
    private int mProtocol;

    public void setIpv4(String ipv4) {
        this.mIpv4 = ipv4;
    }

    public void setMaskV4(String maskV4) {
        this.mMaskV4 = maskV4;
    }

    public void setIpv6(String ipv6) {
        this.mIpv6 = ipv6;
    }

    public void setPrefixLength(int prefixLength) {
        this.mPrefixLength = prefixLength;
    }

    public void setDestPort(int destPort) {
        this.mDestPort = destPort;
    }

    public void setDestPortStartRange(int destPortStartRange) {
        this.mDestPortStartRange = destPortStartRange;
    }

    public void setDestPortEndRange(int destPortEndRange) {
        this.mDestPortEndRange = destPortEndRange;
    }

    public void setProtocol(int protocol) {
        this.mProtocol = protocol;
    }

    public String getIpv4() {
        return this.mIpv4;
    }

    public String getMaskV4() {
        return this.mMaskV4;
    }

    public String getIpv6() {
        return this.mIpv6;
    }

    public int getPrefixLength() {
        return this.mPrefixLength;
    }

    public int getDestPort() {
        return this.mDestPort;
    }

    public int getDestPortStartRange() {
        return this.mDestPortStartRange;
    }

    public int getDestPortEndRange() {
        return this.mDestPortEndRange;
    }

    public int getProtocol() {
        return this.mProtocol;
    }

    public IpDescriptor() {
        this.mIpv4 = "";
        this.mMaskV4 = "";
        this.mIpv6 = "";
        this.mPrefixLength = 0;
        this.mDestPort = 0;
        this.mDestPortStartRange = 0;
        this.mDestPortEndRange = 0;
        this.mProtocol = 0;
    }

    public IpDescriptor(String ipv4, String maskV4, String ipv6, int prefixLength, int destPort, int destPortStartRange, int destPortEndRange, int protocol) {
        this.mIpv4 = "";
        this.mMaskV4 = "";
        this.mIpv6 = "";
        this.mPrefixLength = 0;
        this.mDestPort = 0;
        this.mDestPortStartRange = 0;
        this.mDestPortEndRange = 0;
        this.mProtocol = 0;
        this.mIpv4 = ipv4;
        this.mMaskV4 = maskV4;
        this.mIpv6 = ipv6;
        this.mPrefixLength = prefixLength;
        this.mDestPort = destPort;
        this.mDestPortStartRange = destPortStartRange;
        this.mDestPortEndRange = destPortEndRange;
        this.mProtocol = protocol;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.mIpv4);
        dest.writeString(this.mMaskV4);
        dest.writeString(this.mIpv6);
        dest.writeInt(this.mPrefixLength);
        dest.writeInt(this.mDestPort);
        dest.writeInt(this.mDestPortStartRange);
        dest.writeInt(this.mDestPortEndRange);
        dest.writeInt(this.mProtocol);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "IpDescriptor{ipv4=" + this.mIpv4 + ", maskV4=" + this.mMaskV4 + ", ipv6=" + this.mIpv6 + ", prefixLength=" + this.mPrefixLength + ", destPort=" + this.mDestPort + ", destPortStartRange=" + this.mDestPortStartRange + ", destPortEndRange=" + this.mDestPortEndRange + ", protocol=" + this.mProtocol + "}";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        IpDescriptor ipDescriptor = (IpDescriptor) obj;
        if (TextUtils.equals(ipDescriptor.getIpv4(), this.mIpv4) && TextUtils.equals(ipDescriptor.getMaskV4(), this.mMaskV4) && TextUtils.equals(ipDescriptor.getIpv6(), this.mIpv6) && ipDescriptor.getPrefixLength() == this.mPrefixLength && ipDescriptor.getDestPort() == this.mDestPort && ipDescriptor.getProtocol() == this.mProtocol && ipDescriptor.getDestPortStartRange() == this.mDestPortStartRange && ipDescriptor.getDestPortEndRange() == this.mDestPortEndRange) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.mIpv4, this.mMaskV4, this.mIpv6, Integer.valueOf(this.mPrefixLength), Integer.valueOf(this.mDestPort), Integer.valueOf(this.mDestPortStartRange), Integer.valueOf(this.mDestPortEndRange), Integer.valueOf(this.mProtocol));
    }
}
