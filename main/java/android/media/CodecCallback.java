package android.media;

import android.media.ICodecCallback;
import android.os.IBinder;

/* loaded from: classes2.dex */
public abstract class CodecCallback {
    private final CodecCallbackProxy mCodecCallbackProxy = new CodecCallbackProxy();

    public abstract void onFrameUpdate(int i, int i2, long j, long j2, boolean z);

    public abstract void onStreamEnd(int i, int i2, long j);

    public abstract void onStreamStart(int i, int i2, long j);

    public CodecCallback(int uid) {
        this.mCodecCallbackProxy.setUid(uid);
    }

    CodecCallbackProxy getProxy() {
        return this.mCodecCallbackProxy;
    }

    public void onStreamSmooth(int uid, int streamId, long frameId, long timestamp) {
    }

    public void onFrameUpdateTimeout(int uid, int streamId, long frameId, long timestamp) {
    }

    public void onFrameWithEndFlag(int uid, int streamId, long frameId, long timestamp) {
    }

    class CodecCallbackProxy extends ICodecCallback.Stub {
        private CodecCallback mCodecCallback;
        private Object mLock = new Object();
        private int mUid;

        CodecCallbackProxy() {
        }

        public void initProxy(CodecCallback codecCallback) {
            synchronized (this.mLock) {
                this.mCodecCallback = codecCallback;
            }
        }

        public void cleanUpProxy() {
            synchronized (this.mLock) {
                this.mCodecCallback = null;
            }
        }

        public void setUid(int uid) {
            this.mUid = uid;
        }

        @Override // android.media.ICodecCallback
        public int getUid() {
            return this.mUid;
        }

        @Override // android.media.ICodecCallback
        public void onStreamStart(int uid, int streamId, long timestamp) {
            if (uid != this.mUid) {
                return;
            }
            synchronized (this.mLock) {
                if (this.mCodecCallback != null) {
                    this.mCodecCallback.onStreamStart(uid, streamId, timestamp);
                }
            }
        }

        @Override // android.media.ICodecCallback
        public void onStreamEnd(int uid, int streamId, long timestamp) {
            if (uid != this.mUid) {
                return;
            }
            synchronized (this.mLock) {
                if (this.mCodecCallback != null) {
                    this.mCodecCallback.onStreamEnd(uid, streamId, timestamp);
                }
            }
        }

        @Override // android.media.ICodecCallback
        public void onFrameUpdate(int uid, int streamId, long frameId, long timestamp, boolean hasEndFlag) {
            if (uid != this.mUid) {
                return;
            }
            synchronized (this.mLock) {
                if (this.mCodecCallback != null) {
                    this.mCodecCallback.onFrameUpdate(uid, streamId, frameId, timestamp, hasEndFlag);
                }
            }
        }

        @Override // android.media.ICodecCallback
        public void onStreamSmooth(int uid, int streamId, long frameId, long timestamp) {
            if (uid != this.mUid) {
                return;
            }
            synchronized (this.mLock) {
                if (this.mCodecCallback != null) {
                    this.mCodecCallback.onStreamSmooth(uid, streamId, frameId, timestamp);
                }
            }
        }

        @Override // android.media.ICodecCallback
        public void onFrameUpdateTimeout(int uid, int streamId, long frameId, long timestamp) {
            if (uid != this.mUid) {
                return;
            }
            synchronized (this.mLock) {
                if (this.mCodecCallback != null) {
                    this.mCodecCallback.onFrameUpdateTimeout(uid, streamId, frameId, timestamp);
                }
            }
        }

        @Override // android.media.ICodecCallback
        public void onFrameWithEndFlag(int uid, int streamId, long frameId, long timestamp) {
            if (uid != this.mUid) {
                return;
            }
            synchronized (this.mLock) {
                if (this.mCodecCallback != null) {
                    this.mCodecCallback.onFrameWithEndFlag(uid, streamId, frameId, timestamp);
                }
            }
        }

        @Override // android.media.ICodecCallback.Stub, android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
