package com.android.internal.graphics.drawable;

import android.content.Context;
import android.graphics.HDRRegion;
import android.hardware.display.DisplayManager;
import android.inputmethodservice.navigationbar.NavigationBarInflaterView;
import android.util.ArraySet;
import android.util.Log;
import android.view.SurfaceView;
import android.view.ViewRootImpl;
import java.util.Iterator;

/* loaded from: classes5.dex */
public final class XdrEffectDrawable {
    private final Aggregator mAggregator;
    private ArraySet<HDRRegion> mRegions;
    private boolean mVisible;
    private static final String TAG = XdrEffectDrawable.class.getSimpleName();
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);

    private XdrEffectDrawable(Aggregator aggregator) {
        this.mVisible = true;
        this.mRegions = new ArraySet<>();
        this.mAggregator = aggregator;
    }

    public String toString() {
        return TAG + ":{visible=" + this.mVisible + "," + regionsString() + "}";
    }

    private String regionsString() {
        String regionsStr = "regions=[";
        Iterator<HDRRegion> it = this.mRegions.iterator();
        while (it.hasNext()) {
            HDRRegion region = it.next();
            regionsStr = regionsStr + region.toString();
        }
        return regionsStr + NavigationBarInflaterView.SIZE_MOD_END;
    }

    public void setRegions(ArraySet<HDRRegion> regions) {
        if (this.mRegions.equals(regions)) {
            this.mAggregator.onXdrRegionsChanged(false);
            return;
        }
        if (regions == null) {
            this.mRegions.clear();
        } else {
            this.mRegions = regions;
            this.mAggregator.onXdrRegionsChanged(true);
        }
        this.mAggregator.onXdrDrawableUpdated(this);
    }

    public static final class Aggregator {
        private XdrEffectDrawable mDrawable;
        private boolean mHasUiUpdates;
        private DisplayManager mService;
        private final SurfaceView mSurfaceView;
        private HDRRegion[] mTmpHDRRegions;
        private final ViewRootImpl mViewRoot;

        public Aggregator(ViewRootImpl viewRoot) {
            Context context;
            this.mTmpHDRRegions = new HDRRegion[0];
            this.mService = null;
            this.mViewRoot = viewRoot;
            this.mSurfaceView = null;
            if (this.mViewRoot != null && this.mViewRoot.getView() != null && (context = this.mViewRoot.getView().getContext()) != null) {
                this.mService = (DisplayManager) context.getSystemService(Context.DISPLAY_SERVICE);
            }
        }

        public Aggregator(SurfaceView surfaceView) {
            Context context;
            this.mTmpHDRRegions = new HDRRegion[0];
            this.mService = null;
            this.mViewRoot = null;
            this.mSurfaceView = surfaceView;
            if (this.mSurfaceView != null && (context = this.mSurfaceView.getContext()) != null) {
                this.mService = (DisplayManager) context.getSystemService(Context.DISPLAY_SERVICE);
            }
        }

        public XdrEffectDrawable createXdrEffectDrawable() {
            return new XdrEffectDrawable(this);
        }

        public void onXdrRegionsChanged(boolean changed) {
        }

        void onXdrDrawableUpdated(XdrEffectDrawable drawable) {
            boolean shouldBeDrawn = !drawable.mRegions.isEmpty() && drawable.mVisible;
            this.mHasUiUpdates = true;
            this.mDrawable = shouldBeDrawn ? drawable : null;
            dispatchXdrTransactionIfNeeded();
        }

        public boolean hasUpdates() {
            return this.mHasUiUpdates;
        }

        public boolean hasRegions() {
            return (this.mDrawable == null || this.mDrawable.mRegions.isEmpty()) ? false : true;
        }

        public HDRRegion[] getXdrRegionsToDispatchToSf() {
            if (this.mHasUiUpdates) {
                this.mHasUiUpdates = false;
                if (this.mDrawable == null) {
                    this.mTmpHDRRegions = new HDRRegion[0];
                    return this.mTmpHDRRegions;
                }
                int size = this.mDrawable.mRegions.size();
                this.mTmpHDRRegions = new HDRRegion[size];
                for (int i = 0; i < size; i++) {
                    this.mTmpHDRRegions[i] = (HDRRegion) this.mDrawable.mRegions.valueAt(i);
                }
            }
            return this.mTmpHDRRegions;
        }

        public void dispatchXdrTransactionIfNeeded() {
            if (hasUpdates() || hasRegions()) {
                if (XdrEffectDrawable.DEBUG) {
                    Log.i(XdrEffectDrawable.TAG, "dispatchXdrTransaction for " + (this.mViewRoot != null ? "ViewRootImpl " : "SurfaceView ") + this.mDrawable);
                }
                if (this.mViewRoot != null) {
                    this.mViewRoot.dispatchXdrRegions(getXdrRegionsToDispatchToSf());
                }
                if (this.mSurfaceView != null) {
                    this.mSurfaceView.dispatchXdrRegions(getXdrRegionsToDispatchToSf());
                }
            }
        }
    }
}
