package com.motion.core;

import android.content.Context;
import android.text.TextUtils;
import com.motion.core.VLivePhoto;
import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;

/* loaded from: classes5.dex */
public abstract class VLivePhotoBase implements VLivePhoto {
    protected Context mContext;
    protected int mVersion;

    @Override // com.motion.core.VLivePhoto
    public int initCore(Context context, int version) {
        this.mContext = context;
        this.mVersion = version;
        return LivePhotoCore.INIT_CODE_OK;
    }

    @Override // com.motion.core.VLivePhoto
    public int getVersion() {
        return this.mVersion;
    }

    public String toString() {
        return "{version=" + this.mVersion + ", hashCode:" + hashCode() + "}";
    }

    @Override // com.motion.core.VLivePhoto
    public HashMap<Long, Boolean> isLivePhoto(List<VLivePhoto.MediaInfo> imageInfos) {
        final HashMap<Long, Boolean> livePhotos = new HashMap<>();
        if (imageInfos == null || imageInfos.isEmpty()) {
            return livePhotos;
        }
        imageInfos.forEach(new Consumer() { // from class: com.motion.core.VLivePhotoBase$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                livePhotos.put(Long.valueOf(((VLivePhoto.MediaInfo) obj).getId()), Boolean.valueOf(!TextUtils.isEmpty(r2.getLivePhoto())));
            }
        });
        return livePhotos;
    }
}
