package android.view;

import android.graphics.RecordingCanvas;
import android.graphics.Rect;

/* loaded from: classes4.dex */
public interface IVivoViewTreeObserver {

    public interface OnInvalidateListener {
        boolean onInvalidate(View view, Rect rect);
    }

    public interface OnPostDrawListener {
        void onPostDraw(Rect rect);
    }

    public interface OnPostRootDrawListener {
        void onPostRootDraw(RecordingCanvas recordingCanvas);
    }

    void addOnInvalidateListener(OnInvalidateListener onInvalidateListener);

    void addOnPostDrawListener(OnPostDrawListener onPostDrawListener);

    void addOnPostRootDrawListener(OnPostRootDrawListener onPostRootDrawListener, boolean z);

    boolean dispatchOnInvalidate(View view, Rect rect);

    void dispatchOnPostDraw(Rect rect);

    void dispatchOnPostRootDraw(RecordingCanvas recordingCanvas);

    void dummy();

    void merge(IVivoViewTreeObserver iVivoViewTreeObserver);

    void removeOnInvalidateListener(OnInvalidateListener onInvalidateListener);

    void removeOnPostDrawListener(OnPostDrawListener onPostDrawListener);

    void removeOnPostRootDrawListener(OnPostRootDrawListener onPostRootDrawListener);
}
