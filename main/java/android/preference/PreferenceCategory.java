package android.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.vivo.common.utils.FontSizeLimitUtils;
import com.vivo.internal.R;

@Deprecated
/* loaded from: classes3.dex */
public class PreferenceCategory extends PreferenceGroup {
    private static final String TAG = "PreferenceCategory";
    private int mCategoryFontLevel;
    private Context mContext;
    private boolean mShowdivider;
    private boolean needModify;

    public PreferenceCategory(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mCategoryFontLevel = 7;
        this.needModify = true;
        this.mContext = context;
        TypedArray ta = context.obtainStyledAttributes(attrs, R.styleable.Preference);
        this.mShowdivider = ta.getBoolean(1, true);
        ta.recycle();
    }

    public PreferenceCategory(Context context, AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    public PreferenceCategory(Context context, AttributeSet attrs) {
        this(context, attrs, 16842892);
    }

    public PreferenceCategory(Context context) {
        this(context, null);
    }

    @Override // android.preference.PreferenceGroup
    protected boolean onPrepareAddPreference(Preference preference) {
        if (preference instanceof PreferenceCategory) {
            throw new IllegalArgumentException("Cannot add a PreferenceCategory directly to a PreferenceCategory");
        }
        return super.onPrepareAddPreference(preference);
    }

    @Override // android.preference.Preference
    public boolean isEnabled() {
        return false;
    }

    @Override // android.preference.Preference
    public boolean shouldDisableDependents() {
        return !super.isEnabled();
    }

    @Override // android.preference.Preference
    protected void onBindView(View view) {
        super.onBindView(view);
        view.setAccessibilityHeading(true);
        try {
            PreferenceCategoryDividerLayout dividerLayout = (PreferenceCategoryDividerLayout) view.findViewById(51183776);
            if (dividerLayout != null) {
                dividerLayout.showDivider(this.mShowdivider);
            }
            if (dividerLayout != null && this.needModify) {
                TextView titleCategory = (TextView) dividerLayout.findViewById(16908310);
                FontSizeLimitUtils.resetFontsizeIfneeded(this.mContext, titleCategory, this.mCategoryFontLevel);
                this.needModify = false;
            }
        } catch (Exception e) {
        }
    }

    private void setDividerShow(boolean mShowdivider) {
        this.mShowdivider = mShowdivider;
    }

    private void setCateFontLevel(int cateFontLevel) {
        this.mCategoryFontLevel = cateFontLevel;
    }
}
