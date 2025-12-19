package android.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* loaded from: classes3.dex */
public interface IVivoPreference {
    void bindSummaryExView(View view);

    CharSequence getSummaryEx();

    void initSummaryEx(Context context, AttributeSet attributeSet);

    int initVivoPreferenceLayout(AttributeSet attributeSet, int i);

    void setSummaryEx(CharSequence charSequence);

    void setSummaryExFontLevel(int i);
}
