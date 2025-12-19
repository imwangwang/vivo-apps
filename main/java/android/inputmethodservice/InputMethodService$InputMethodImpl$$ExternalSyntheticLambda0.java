package android.inputmethodservice;

import android.view.MotionEvent;
import java.util.function.Consumer;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class InputMethodService$InputMethodImpl$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ InputMethodService f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0.onStylusHandwritingMotionEvent((MotionEvent) obj);
    }
}
