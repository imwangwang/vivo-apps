package android.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;

/* loaded from: classes4.dex */
class RemoteTaskWindowInsetHelper {
    public static final int NAV_BAR_MODE_THREE_BUTTON = 0;
    private final Context mContext;
    private int mCurrentDisplayId;
    private int mLastDisplayId;

    public RemoteTaskWindowInsetHelper(Context context) {
        this.mContext = context;
        this.mLastDisplayId = this.mContext.getDisplayId();
        this.mCurrentDisplayId = this.mContext.getDisplayId();
    }

    public void updateDisplayId(int id) {
        if (this.mCurrentDisplayId != id) {
            this.mLastDisplayId = this.mCurrentDisplayId;
            this.mCurrentDisplayId = id;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public InsetsSource updateInsetSourceIfNeeded(InsetsSource source, Rect frame) {
        if (!isDisplayChanged() || source == null) {
            return source;
        }
        int type = source.getType();
        if (this.mCurrentDisplayId <= 0) {
            switch (type) {
                case 1:
                    int rotation = frame.right;
                    source.setFrame(0, 0, rotation, getStatusBarHeight());
                    break;
                case 2:
                    int rotation2 = ((DisplayManager) this.mContext.getSystemService(DisplayManager.class)).getDisplay(this.mCurrentDisplayId).getRotation();
                    switch (rotation2) {
                        case 0:
                        case 2:
                            source.setFrame(0, frame.bottom - getNavigationBarHeight(1), frame.right, frame.bottom);
                            break;
                        case 1:
                            if (getNavigationBarInteractionMode() == 0) {
                                source.setFrame(frame.right - getNavigationBarHeight(2), 0, frame.right, frame.bottom);
                                break;
                            } else {
                                source.setFrame(0, frame.bottom - getNavigationBarHeight(2), frame.right, frame.bottom);
                                break;
                            }
                        case 3:
                            if (getNavigationBarInteractionMode() != 0) {
                                source.setFrame(0, frame.bottom - getNavigationBarHeight(2), frame.right, frame.bottom);
                                break;
                            } else {
                                source.setFrame(0, 0, getNavigationBarHeight(2), frame.bottom);
                                break;
                            }
                    }
            }
        } else {
            source.setFrame(0, 0, 0, 0);
        }
        return source;
    }

    public boolean isDisplayChanged() {
        return this.mCurrentDisplayId != this.mLastDisplayId;
    }

    private int getStatusBarHeight() {
        int statusBarHeightId = this.mContext.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return this.mContext.getResources().getDimensionPixelSize(statusBarHeightId);
    }

    private int getNavigationBarHeight(int orientation) {
        String name;
        if (orientation == 1) {
            name = "navigation_bar_height";
        } else {
            name = "navigation_bar_height_landscape";
        }
        int navBarHeightId = this.mContext.getResources().getIdentifier(name, "dimen", "android");
        return this.mContext.getResources().getDimensionPixelSize(navBarHeightId);
    }

    private int getNavigationBarInteractionMode() {
        Resources resources = this.mContext.getResources();
        int resourceId = resources.getIdentifier("config_navBarInteractionMode", "integer", "android");
        if (resourceId > 0) {
            return resources.getInteger(resourceId);
        }
        return 0;
    }
}
