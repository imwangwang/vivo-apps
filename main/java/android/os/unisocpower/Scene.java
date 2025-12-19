package android.os.unisocpower;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class Scene implements Parcelable {
    public static final Parcelable.Creator<Scene> CREATOR = new Parcelable.Creator<Scene>() { // from class: android.os.unisocpower.Scene.1
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public Scene createFromParcel(Parcel in) {
            return new Scene(in);
        }

        @Override // android.os.Parcelable.Creator
        public Scene[] newArray(int size) {
            return new Scene[size];
        }
    };
    public static final String EXTRA_FPS = "scene.fps";
    public static final String EXTRA_PACKAGENAME = "scene.extra.PACKAGENAME";
    public static final String EXTRA_RAW = "scene.extra.RAW_DATA";
    public static final String EXTRA_UID = "scene.extra.UID";
    public static final int SCENE_HIERARCHIAL_TYPE_BACKGROUND = 2;
    public static final int SCENE_HIERARCHIAL_TYPE_FOREGROUND = 1;
    public static final int SCENE_HIERARCHIAL_TYPE_WHOLE = 3;
    public static final int SCENE_ID_APP_FINISH = 17;
    public static final int SCENE_ID_APP_MOVE_TO_BACKGROUND = 33;
    public static final int SCENE_ID_APP_MOVE_TO_FORGROUND = 32;
    public static final int SCENE_ID_APP_START = 16;
    public static final int SCENE_ID_AUDIO_END = 2;
    public static final int SCENE_ID_AUDIO_IN_END = 4;
    public static final int SCENE_ID_AUDIO_IN_START = 3;
    public static final int SCENE_ID_AUDIO_OUT_END = 6;
    public static final int SCENE_ID_AUDIO_OUT_START = 5;
    public static final int SCENE_ID_AUDIO_PAUSE = 13;
    public static final int SCENE_ID_AUDIO_START = 1;
    public static final int SCENE_ID_BENCH_MARK_FINISH = 81;
    public static final int SCENE_ID_BENCH_MARK_START = 80;
    public static final int SCENE_ID_CAMERA_FINISH = 65;
    public static final int SCENE_ID_CAMERA_START = 64;
    public static final int SCENE_ID_EVENT_FPS = 30;
    public static final int SCENE_ID_FLING_APP_FINISH = 49;
    public static final int SCENE_ID_FLING_APP_START = 48;
    public static final int SCENE_ID_GAME_EXIT = 21;
    public static final int SCENE_ID_GAME_START = 20;
    public static final int SCENE_ID_NONE = 0;
    public static final int SCENE_ID_VIDEO_CHAT_FINISH = 51;
    public static final int SCENE_ID_VIDEO_CHAT_START = 50;
    public static final int SCENE_ID_VIDEO_END = 8;
    public static final int SCENE_ID_VIDEO_PAUSE = 12;
    public static final int SCENE_ID_VIDEO_START = 7;
    public static final int SCENE_ID_VIDEO_START_HFULL = 10;
    public static final int SCENE_ID_VIDEO_START_HFULL_MATCH = 11;
    public static final int SCENE_ID_VIDEO_START_VFULL = 9;
    public static final int SCENE_TYPE_ALL = 0;
    public static final int SCENE_TYPE_APP = 16;
    public static final int SCENE_TYPE_AUDIO = 2;
    public static final int SCENE_TYPE_BENCH_MARK = 512;
    public static final int SCENE_TYPE_CAMERA = 256;
    public static final int SCENE_TYPE_EVENT = 32;
    public static final int SCENE_TYPE_FLING_APP = 64;
    public static final int SCENE_TYPE_GAME = 8;
    public static final int SCENE_TYPE_NONE = -1;
    public static final int SCENE_TYPE_VIDEO = 4;
    public static final int SCENE_TYPE_VIDEO_CHAT = 128;
    static final String TAG = "SceneRecognize.Scene";
    private boolean DEBUG;
    private Bundle mExtras;
    private int mHierarchialType;
    private int mSceneId;
    private int mSceneType;

    public Scene() {
        this.DEBUG = true;
        this.mSceneType = -1;
        this.mSceneId = 0;
    }

    public Scene(int type) {
        this.DEBUG = true;
        this.mSceneType = type;
        this.mSceneId = 0;
    }

    public Scene(Scene scene) {
        this.DEBUG = true;
        this.mSceneType = scene.getSceneType();
        this.mSceneId = scene.getSceneId();
        this.mHierarchialType = scene.getHierarchialType();
        if (scene.getSceneExtras() != null) {
            this.mExtras = new Bundle(scene.getSceneExtras());
        }
    }

    public int getSceneType() {
        return this.mSceneType;
    }

    public void setSceneType(int type) {
        this.mSceneType = type;
    }

    public void setHierarchialType(int type) {
        this.mHierarchialType = type;
    }

    public int getHierarchialType() {
        return this.mHierarchialType;
    }

    public void setSceneId(int id) {
        this.mSceneId = id;
    }

    public int getSceneId() {
        return this.mSceneId;
    }

    public void setSceneExtras(Bundle data) {
        this.mExtras = data;
    }

    public Bundle getSceneExtras() {
        return this.mExtras;
    }

    Scene(Parcel in) {
        this.DEBUG = true;
        this.DEBUG = in.readByte() != 0;
        this.mSceneId = in.readInt();
        this.mHierarchialType = in.readInt();
        this.mExtras = in.readBundle();
    }

    /* renamed from: android.os.unisocpower.Scene$1 */
    class AnonymousClass1 implements Parcelable.Creator<Scene> {
        AnonymousClass1() {
        }

        @Override // android.os.Parcelable.Creator
        public Scene createFromParcel(Parcel in) {
            return new Scene(in);
        }

        @Override // android.os.Parcelable.Creator
        public Scene[] newArray(int size) {
            return new Scene[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.DEBUG ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mSceneId);
        parcel.writeInt(this.mHierarchialType);
        parcel.writeBundle(this.mExtras);
    }
}
