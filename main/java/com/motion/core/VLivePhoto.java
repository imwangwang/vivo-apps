package com.motion.core;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.Pair;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes5.dex */
public interface VLivePhoto {
    public static final String LIVE_PHOTO_COLUMN = "live_photo";
    public static final int LIVE_PHOTO_V1 = 1;
    public static final int LIVE_PHOTO_V2 = 2;

    int exportLivePhoto(String str, String str2, String str3, int i) throws IOException;

    int getVersion();

    Pair<Integer, VideoInfo> getVideoMetaData(MediaInfo mediaInfo, String str);

    int initCore(Context context, int i);

    HashMap<Long, Boolean> isLivePhoto(List<MediaInfo> list);

    public static class MediaInfo {
        protected int height;
        protected long id;
        protected String livePhoto;
        protected String ownerPkg;
        protected String path;
        protected long size;
        protected int width;

        protected MediaInfo(long id, String path, String livePhoto, String ownerPkg, long size, int width, int height) {
            this.id = id;
            this.path = path;
            this.livePhoto = livePhoto;
            this.ownerPkg = ownerPkg;
            this.size = size;
            this.width = width;
            this.height = height;
        }

        public long getId() {
            return this.id;
        }

        public String getPath() {
            return this.path;
        }

        public String getLivePhoto() {
            return this.livePhoto;
        }

        public String getOwnerPkg() {
            return this.ownerPkg;
        }

        public long getSize() {
            return this.size;
        }

        public int getWidth() {
            return this.width;
        }

        public int getHeight() {
            return this.height;
        }

        public static class Builder {
            protected int height;
            protected long id;
            protected String livePhoto;
            protected String ownerPkg;
            protected String path;
            protected long size;
            protected int width;

            public Builder() {
            }

            public Builder(MediaInfo mediaInfo) {
                this.id = mediaInfo.id;
                this.path = mediaInfo.path;
                this.ownerPkg = mediaInfo.ownerPkg;
                this.livePhoto = mediaInfo.livePhoto;
                this.size = mediaInfo.size;
                this.width = mediaInfo.width;
                this.height = mediaInfo.height;
            }

            public Builder setId(long id) {
                this.id = id;
                return this;
            }

            public Builder setPath(String path) {
                this.path = path;
                return this;
            }

            public Builder setLivePhoto(String livePhoto) {
                this.livePhoto = livePhoto;
                return this;
            }

            public Builder setOwnerPkg(String ownerPkg) {
                this.ownerPkg = ownerPkg;
                return this;
            }

            public Builder setSize(long size) {
                this.size = size;
                return this;
            }

            public Builder setWidth(int width) {
                this.width = width;
                return this;
            }

            public Builder setHeight(int height) {
                this.height = height;
                return this;
            }

            public MediaInfo build() {
                return new MediaInfo(this.id, this.path, this.livePhoto, this.ownerPkg, this.size, this.width, this.height);
            }
        }

        public Builder buildUpon() {
            return new Builder(this);
        }

        public String toString() {
            return "MediaInfo{id=" + this.id + ", path='" + this.path + DateFormat.QUOTE + ", livePhoto='" + this.livePhoto + DateFormat.QUOTE + ", ownerPkg='" + this.ownerPkg + DateFormat.QUOTE + ", size=" + this.size + ", width=" + this.width + ", height=" + this.height + '}';
        }
    }

    public static class VideoInfo extends MediaInfo {
        private int coverTimeStampMs;
        private long duration;

        protected VideoInfo(long id, String path, String livePhoto, String ownerPkg, long size, int width, int height, long duration, int coverTimeStampMs) {
            super(id, path, livePhoto, ownerPkg, size, width, height);
            this.duration = duration;
            this.coverTimeStampMs = coverTimeStampMs;
        }

        public long getDuration() {
            return this.duration;
        }

        public int getCoverTimeStampMs() {
            return this.coverTimeStampMs;
        }

        public static class Builder extends MediaInfo.Builder {
            private int coverTimeStampMs;
            private long duration;

            public Builder() {
            }

            public Builder(VideoInfo videoInfo) {
                super(videoInfo);
                this.duration = videoInfo.duration;
                this.coverTimeStampMs = videoInfo.coverTimeStampMs;
            }

            public Builder(MediaInfo mediaInfo) {
                super(mediaInfo);
            }

            @Override // com.motion.core.VLivePhoto.MediaInfo.Builder
            public Builder setId(long id) {
                super.setId(id);
                return this;
            }

            @Override // com.motion.core.VLivePhoto.MediaInfo.Builder
            public Builder setPath(String path) {
                super.setPath(path);
                return this;
            }

            @Override // com.motion.core.VLivePhoto.MediaInfo.Builder
            public Builder setLivePhoto(String livePhoto) {
                super.setLivePhoto(livePhoto);
                return this;
            }

            @Override // com.motion.core.VLivePhoto.MediaInfo.Builder
            public Builder setOwnerPkg(String ownerPkg) {
                super.setOwnerPkg(ownerPkg);
                return this;
            }

            @Override // com.motion.core.VLivePhoto.MediaInfo.Builder
            public Builder setSize(long size) {
                super.setSize(size);
                return this;
            }

            @Override // com.motion.core.VLivePhoto.MediaInfo.Builder
            public Builder setWidth(int width) {
                super.setWidth(width);
                return this;
            }

            @Override // com.motion.core.VLivePhoto.MediaInfo.Builder
            public Builder setHeight(int height) {
                super.setHeight(height);
                return this;
            }

            public Builder setDuration(long duration) {
                this.duration = duration;
                return this;
            }

            public Builder setCoverTimeStampMs(int coverTimeStampMs) {
                this.coverTimeStampMs = coverTimeStampMs;
                return this;
            }

            @Override // com.motion.core.VLivePhoto.MediaInfo.Builder
            public VideoInfo build() {
                return new VideoInfo(this.id, this.path, this.livePhoto, this.ownerPkg, this.size, this.width, this.height, this.duration, this.coverTimeStampMs);
            }
        }

        @Override // com.motion.core.VLivePhoto.MediaInfo
        public Builder buildUpon() {
            return new Builder(this);
        }

        @Override // com.motion.core.VLivePhoto.MediaInfo
        public String toString() {
            return "VideoInfo{duration=" + this.duration + ", coverTimeStampMs=" + this.coverTimeStampMs + ", id=" + this.id + ", path='" + this.path + DateFormat.QUOTE + ", livePhoto='" + this.livePhoto + DateFormat.QUOTE + ", ownerPkg='" + this.ownerPkg + DateFormat.QUOTE + ", size=" + this.size + ", width=" + this.width + ", height=" + this.height + '}';
        }
    }

    static VLivePhoto createVLivePhoto(Context context, int version) {
        VLivePhoto vLivePhoto;
        switch (version) {
            case 2:
                vLivePhoto = new VLivePhotoImplV2();
                break;
            default:
                vLivePhoto = new VLivePhotoImplV1();
                break;
        }
        if (vLivePhoto.initCore(context, version) != LivePhotoCore.INIT_CODE_OK) {
            return null;
        }
        return vLivePhoto;
    }
}
