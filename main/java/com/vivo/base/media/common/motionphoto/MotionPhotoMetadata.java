package com.vivo.base.media.common.motionphoto;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.vivo.base.media.common.Metadata;

/* loaded from: classes5.dex */
public final class MotionPhotoMetadata implements Metadata {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new Parcelable.Creator<MotionPhotoMetadata>() { // from class: com.vivo.base.media.common.motionphoto.MotionPhotoMetadata.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MotionPhotoMetadata[] newArray(int i) {
            return new MotionPhotoMetadata[i];
        }
    };
    public final String mediaKitVersion;
    public boolean motionPhoto;
    public final long photoPresentationTimestampUs;
    public final long photoSize;
    public final long photoStartPosition;
    public final int vMotionPhotoSource;
    public final int vMotionPhotoVersion;
    public final long videoSize;
    public final long videoStartPosition;

    public MotionPhotoMetadata(long j, long j2, long j3, long j4, long j5) {
        this(j, j2, j3, j4, j5, -1, -1, null, true);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MotionPhotoMetadata.class != obj.getClass()) {
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
        return this.photoStartPosition == motionPhotoMetadata.photoStartPosition && this.photoSize == motionPhotoMetadata.photoSize && this.photoPresentationTimestampUs == motionPhotoMetadata.photoPresentationTimestampUs && this.videoStartPosition == motionPhotoMetadata.videoStartPosition && this.videoSize == motionPhotoMetadata.videoSize && this.vMotionPhotoVersion == motionPhotoMetadata.vMotionPhotoVersion && this.vMotionPhotoSource == motionPhotoMetadata.vMotionPhotoSource && TextUtils.equals(this.mediaKitVersion, motionPhotoMetadata.mediaKitVersion) && this.motionPhoto == motionPhotoMetadata.motionPhoto;
    }

    public String toString() {
        return "MotionPhotoMetadata{photoStartPosition=" + this.photoStartPosition + ", photoSize=" + this.photoSize + ", photoPresentationTimestampUs=" + this.photoPresentationTimestampUs + ", videoStartPosition=" + this.videoStartPosition + ", videoSize=" + this.videoSize + ", motionPhoto=" + this.motionPhoto + ", vMotionPhotoVersion=" + this.vMotionPhotoVersion + ", vMotionPhotoSource=" + this.vMotionPhotoSource + ", mediaKitVersion='" + this.mediaKitVersion + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.photoStartPosition);
        parcel.writeLong(this.photoSize);
        parcel.writeLong(this.photoPresentationTimestampUs);
        parcel.writeLong(this.videoStartPosition);
        parcel.writeLong(this.videoSize);
        parcel.writeInt(this.vMotionPhotoVersion);
        parcel.writeInt(this.vMotionPhotoSource);
        parcel.writeString(this.mediaKitVersion);
        parcel.writeBoolean(this.motionPhoto);
    }

    public MotionPhotoMetadata(long j, long j2, long j3, long j4, long j5, int i, int i2, String str, boolean z) {
        this.photoStartPosition = j;
        this.photoSize = j2;
        this.photoPresentationTimestampUs = j3;
        this.videoStartPosition = j4;
        this.videoSize = j5;
        this.vMotionPhotoVersion = i;
        this.vMotionPhotoSource = i2;
        this.mediaKitVersion = str;
        this.motionPhoto = z;
    }

    public MotionPhotoMetadata(Parcel parcel) {
        this.photoStartPosition = parcel.readLong();
        this.photoSize = parcel.readLong();
        this.photoPresentationTimestampUs = parcel.readLong();
        this.videoStartPosition = parcel.readLong();
        this.videoSize = parcel.readLong();
        this.vMotionPhotoVersion = parcel.readInt();
        this.vMotionPhotoSource = parcel.readInt();
        this.mediaKitVersion = parcel.readString();
        this.motionPhoto = parcel.readBoolean();
    }
}
