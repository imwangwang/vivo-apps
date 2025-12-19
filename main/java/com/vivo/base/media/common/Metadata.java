package com.vivo.base.media.common;

import android.os.Parcelable;

/* loaded from: classes5.dex */
public interface Metadata extends Parcelable {
    default long getPresentationTimeUs() {
        return 0L;
    }

    default byte[] getWrappedMetadataBytes() {
        return null;
    }
}
