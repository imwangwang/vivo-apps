package vivo.app.adaptiveui.strategy;

/* loaded from: classes5.dex */
public class ViewFlag {
    private static final int MASK_CHANGE_PROPERTY = 1;
    private static final int MASK_CHANGE_RECYCLER = 2;
    private static final int MASK_CHECK_NOT_MATCHED = 4;
    private String mId = null;
    private String mName = null;
    private String mActivityName = null;
    private String mCurScene = null;
    private byte mBooleanProperty = 0;

    public String getId() {
        return this.mId;
    }

    public void setId(String id) {
        this.mId = id;
    }

    public String getName() {
        return this.mName;
    }

    public void setName(String name) {
        this.mName = name;
    }

    public String getActivityName() {
        return this.mActivityName;
    }

    public void setActivityName(String activityName) {
        this.mActivityName = activityName;
    }

    public boolean isChangeProperty() {
        return (this.mBooleanProperty & 1) != 0;
    }

    public void setChangeProperty(boolean z) {
        this.mBooleanProperty = (byte) ((this.mBooleanProperty & (-2)) | (z ? 1 : 0));
    }

    public void setChangeRecycler(boolean changeRecycler) {
        this.mBooleanProperty = (byte) ((this.mBooleanProperty & (-3)) | (changeRecycler ? 2 : 0));
    }

    public boolean isChangeRecycler() {
        return (this.mBooleanProperty & 2) != 0;
    }

    public void setCheckNotMatched(boolean checked) {
        this.mBooleanProperty = (byte) ((this.mBooleanProperty & (-5)) | (checked ? 4 : 0));
    }

    public boolean isCheckNotMatched() {
        return (this.mBooleanProperty & 4) != 0;
    }

    public String getCurScene() {
        return this.mCurScene;
    }

    public void setCurScene(String mCurScene) {
        this.mCurScene = mCurScene;
    }
}
