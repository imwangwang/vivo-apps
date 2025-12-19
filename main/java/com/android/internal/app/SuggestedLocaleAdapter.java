package com.android.internal.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.media.MediaMetrics;
import android.os.SystemProperties;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.android.internal.R;
import com.android.internal.app.LocaleHelper;
import com.android.internal.app.LocaleStore;
import com.vivo.VivoSystemFrameworkFactory;
import com.vivo.common.utils.VLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes4.dex */
public class SuggestedLocaleAdapter extends BaseAdapter implements Filterable {
    protected static final int APP_LANGUAGE_PICKER_TYPE_COUNT = 5;
    private static final boolean DEBUG = MediaMetrics.Value.YES.equals(SystemProperties.get("persist.sys.log.ctrl", MediaMetrics.Value.NO));
    protected static final int MIN_REGIONS_FOR_SUGGESTIONS = 6;
    protected static final int SYSTEM_LANGUAGE_TYPE_COUNT = 3;
    protected static final int SYSTEM_LANGUAGE_WITHOUT_HEADER_TYPE_COUNT = 1;
    private static final String TAG = "SuggestedLocaleAdapter";
    protected static final int TYPE_CURRENT_LOCALE = 4;
    protected static final int TYPE_HEADER_ALL_OTHERS = 1;
    protected static final int TYPE_HEADER_SUGGESTED = 0;
    protected static final int TYPE_LOCALE = 2;
    protected static final int TYPE_SYSTEM_LANGUAGE_FOR_APP_LANGUAGE_PICKER = 3;
    protected Context mContextOverride;
    protected final boolean mCountryMode;
    protected Locale mDisplayLocale;
    private boolean mHasSpecificAppPackageName;
    protected LayoutInflater mInflater;
    protected boolean mIsNumberingMode;
    private ListView mListView;
    protected ArrayList<LocaleStore.LocaleInfo> mLocaleOptions;
    protected ArrayList<LocaleStore.LocaleInfo> mOriginalLocaleOptions;
    private TextView mResultView;
    protected int mSuggestionCount;
    private IVivoSuggestedLocaleAdapter mVivoSuggestedLocaleAdapter;

    public SuggestedLocaleAdapter(Set<LocaleStore.LocaleInfo> localeOptions, boolean countryMode) {
        this(localeOptions, countryMode, false);
    }

    public SuggestedLocaleAdapter(Set<LocaleStore.LocaleInfo> localeOptions, boolean countryMode, boolean hasSpecificAppPackageName) {
        this.mDisplayLocale = null;
        this.mContextOverride = null;
        this.mCountryMode = countryMode;
        this.mLocaleOptions = new ArrayList<>(localeOptions.size());
        this.mHasSpecificAppPackageName = hasSpecificAppPackageName;
        for (LocaleStore.LocaleInfo li : localeOptions) {
            if (li.isSuggested()) {
                this.mSuggestionCount++;
            }
            this.mLocaleOptions.add(li);
        }
        VivoSystemFrameworkFactory vivoSystemFrameworkFactory = VivoSystemFrameworkFactory.getSystemFrameworkFactoryImpl();
        if (vivoSystemFrameworkFactory != null) {
            this.mVivoSuggestedLocaleAdapter = vivoSystemFrameworkFactory.createVivoSuggestedLocaleAdapter();
        }
    }

    public void setNumberingSystemMode(boolean isNumberSystemMode) {
        this.mIsNumberingMode = isNumberSystemMode;
    }

    public boolean getIsForNumberingSystem() {
        return this.mIsNumberingMode;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return getItemViewType(position) == 2 || getItemViewType(position) == 3 || getItemViewType(position) == 4;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (!showHeaders()) {
            LocaleStore.LocaleInfo item = (LocaleStore.LocaleInfo) getItem(position);
            if (item.isSystemLocale()) {
                return 3;
            }
            return item.isAppCurrentLocale() ? 4 : 2;
        }
        if (position == 0) {
            return 0;
        }
        if (position == this.mSuggestionCount + 1) {
            return 1;
        }
        LocaleStore.LocaleInfo item2 = (LocaleStore.LocaleInfo) getItem(position);
        if (item2 == null) {
            throw new NullPointerException("Non header locale cannot be null");
        }
        if (item2.isSystemLocale()) {
            return 3;
        }
        return item2.isAppCurrentLocale() ? 4 : 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        if (this.mHasSpecificAppPackageName && showHeaders()) {
            return 5;
        }
        if (showHeaders()) {
            return 3;
        }
        return 1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (showHeaders()) {
            return this.mLocaleOptions.size() + 2;
        }
        return this.mLocaleOptions.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        if (isHeaderPosition(position)) {
            return null;
        }
        int offset = 0;
        if (showHeaders()) {
            offset = position > this.mSuggestionCount ? -2 : -1;
        }
        return this.mLocaleOptions.get(position + offset);
    }

    private boolean isHeaderPosition(int position) {
        return showHeaders() && (position == 0 || position == this.mSuggestionCount + 1);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    public void setDisplayLocale(Context context, Locale locale) {
        if (locale == null) {
            this.mDisplayLocale = null;
            this.mContextOverride = null;
        } else if (!locale.equals(this.mDisplayLocale)) {
            this.mDisplayLocale = locale;
            Configuration configOverride = new Configuration();
            configOverride.setLocale(locale);
            this.mContextOverride = context.createConfigurationContext(configOverride);
        }
    }

    protected void setTextTo(TextView textView, int resId) {
        if (this.mContextOverride == null) {
            textView.setText(resId);
        } else {
            textView.lambda$setTextAsync$0(this.mContextOverride.getText(resId));
        }
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
        TextView title;
        if (convertView == null && this.mInflater == null) {
            this.mInflater = LayoutInflater.from(parent.getContext());
        }
        int itemType = getItemViewType(position);
        View itemView = getNewViewIfNeeded(convertView, parent, itemType, position);
        switch (itemType) {
            case 0:
            case 1:
                TextView textView = (TextView) itemView;
                if (itemType == 0) {
                    if (this.mCountryMode && !this.mIsNumberingMode) {
                        setTextTo(textView, R.string.language_picker_regions_section_suggested);
                    } else {
                        setTextTo(textView, R.string.language_picker_section_suggested);
                    }
                } else if (this.mCountryMode && !this.mIsNumberingMode) {
                    setTextTo(textView, R.string.region_picker_section_all);
                } else {
                    setTextTo(textView, R.string.language_picker_section_all);
                }
                textView.setTextLocale(this.mDisplayLocale != null ? this.mDisplayLocale : Locale.getDefault());
                return itemView;
            case 2:
            default:
                updateTextView(itemView, (TextView) itemView.findViewById(R.id.locale), position);
                return itemView;
            case 3:
                LocaleStore.LocaleInfo info = (LocaleStore.LocaleInfo) getItem(position);
                if (info == null) {
                    throw new NullPointerException("Non header locale cannot be null.");
                }
                if (info.isAppCurrentLocale()) {
                    title = (TextView) itemView.findViewById(R.id.language_picker_item);
                } else {
                    title = (TextView) itemView.findViewById(R.id.locale);
                }
                title.setText(R.string.system_locale_title);
                return itemView;
            case 4:
                updateTextView(itemView, (TextView) itemView.findViewById(R.id.language_picker_item), position);
                return itemView;
        }
    }

    private View getNewViewIfNeeded(View convertView, ViewGroup parent, int itemType, int position) throws Resources.NotFoundException {
        switch (itemType) {
            case 0:
            case 1:
                boolean shouldReuseView = convertView instanceof TextView;
                boolean shouldReuseView2 = shouldReuseView && convertView.findViewById(R.id.language_picker_header) != null;
                if (!shouldReuseView2) {
                    View updatedView = this.mInflater.inflate(R.layout.language_picker_section_header, parent, false);
                    break;
                }
                break;
            case 2:
            default:
                boolean shouldReuseView3 = (convertView instanceof TextView) && convertView.findViewById(R.id.locale) != null;
                if (!shouldReuseView3) {
                    View updatedView2 = this.mInflater.inflate(R.layout.language_picker_item, parent, false);
                    break;
                } else {
                    break;
                }
            case 3:
                if (((LocaleStore.LocaleInfo) getItem(position)).isAppCurrentLocale()) {
                    boolean shouldReuseView4 = (convertView instanceof LinearLayout) && convertView.findViewById(R.id.language_picker_item) != null;
                    if (!shouldReuseView4) {
                        View updatedView3 = this.mInflater.inflate(R.layout.app_language_picker_current_locale_item, parent, false);
                        break;
                    }
                } else {
                    boolean shouldReuseView5 = (convertView instanceof TextView) && convertView.findViewById(R.id.locale) != null;
                    if (!shouldReuseView5) {
                        View updatedView4 = this.mInflater.inflate(R.layout.language_picker_item, parent, false);
                        break;
                    } else {
                        break;
                    }
                }
                break;
            case 4:
                boolean shouldReuseView6 = (convertView instanceof LinearLayout) && convertView.findViewById(R.id.language_picker_item) != null;
                if (!shouldReuseView6) {
                    View updatedView5 = this.mInflater.inflate(R.layout.app_language_picker_current_locale_item, parent, false);
                    break;
                }
                break;
        }
        return convertView;
    }

    protected boolean showHeaders() {
        return ((this.mCountryMode && this.mLocaleOptions.size() < 6) || this.mSuggestionCount == 0 || this.mSuggestionCount == this.mLocaleOptions.size()) ? false : true;
    }

    public void sort(LocaleHelper.LocaleInfoComparator comp) {
        Collections.sort(this.mLocaleOptions, comp);
        if (isILEffectiveCountry() && this.mCountryMode && this.mLocaleOptions.size() > 0) {
            LocaleStore.LocaleInfo languageInfo = this.mLocaleOptions.get(0);
            if ("ar".equals(languageInfo.getLocale().getLanguage())) {
                int positionIL = -1;
                int positionLB = -1;
                for (int i = 0; i < this.mLocaleOptions.size(); i++) {
                    LocaleStore.LocaleInfo localeInfo = this.mLocaleOptions.get(i);
                    String countryInfo = localeInfo.getLocale().getCountry();
                    if (countryInfo.equals("IL")) {
                        positionIL = i;
                    } else if (countryInfo.equals("LB")) {
                        positionLB = i;
                    }
                }
                if (positionIL != -1 && positionLB != -1) {
                    LocaleStore.LocaleInfo arIL = this.mLocaleOptions.remove(positionIL);
                    this.mLocaleOptions.add(positionLB, arIL);
                }
            }
        }
    }

    class FilterByNativeAndUiNames extends Filter {
        FilterByNativeAndUiNames() {
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence prefix) {
            Filter.FilterResults results = new Filter.FilterResults();
            if (SuggestedLocaleAdapter.this.mOriginalLocaleOptions == null) {
                SuggestedLocaleAdapter.this.mOriginalLocaleOptions = new ArrayList<>(SuggestedLocaleAdapter.this.mLocaleOptions);
            }
            ArrayList<LocaleStore.LocaleInfo> values = new ArrayList<>(SuggestedLocaleAdapter.this.mOriginalLocaleOptions);
            if (prefix == null || prefix.length() == 0) {
                results.values = values;
                results.count = values.size();
            } else {
                Locale locale = Locale.getDefault();
                String prefixString = LocaleHelper.normalizeForSearch(prefix.toString(), locale);
                int count = values.size();
                ArrayList<LocaleStore.LocaleInfo> newValues = new ArrayList<>();
                for (int i = 0; i < count; i++) {
                    LocaleStore.LocaleInfo value = values.get(i);
                    String nameToCheck = LocaleHelper.normalizeForSearch(value.getFullNameInUiLanguage(), locale);
                    String nativeNameToCheck = LocaleHelper.normalizeForSearch(value.getFullNameNative(), locale);
                    if (wordMatches(nativeNameToCheck, prefixString) || wordMatches(nameToCheck, prefixString)) {
                        newValues.add(value);
                    }
                }
                results.values = newValues;
                results.count = newValues.size();
            }
            return results;
        }

        boolean wordMatches(String valueText, String prefixString) {
            if (valueText.startsWith(prefixString)) {
                return true;
            }
            String[] words = valueText.split(" ");
            for (String word : words) {
                if (word.startsWith(prefixString)) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence constraint, Filter.FilterResults results) {
            SuggestedLocaleAdapter.this.mLocaleOptions = (ArrayList) results.values;
            SuggestedLocaleAdapter.this.mSuggestionCount = 0;
            Iterator<LocaleStore.LocaleInfo> it = SuggestedLocaleAdapter.this.mLocaleOptions.iterator();
            while (it.hasNext()) {
                LocaleStore.LocaleInfo li = it.next();
                if (li.isSuggested()) {
                    SuggestedLocaleAdapter.this.mSuggestionCount++;
                }
            }
            if (results.count > 0) {
                SuggestedLocaleAdapter.this.notifyDataSetChanged();
                if (SuggestedLocaleAdapter.this.mResultView != null && SuggestedLocaleAdapter.this.mResultView.getVisibility() != 4) {
                    SuggestedLocaleAdapter.this.mResultView.post(new Runnable() { // from class: com.android.internal.app.SuggestedLocaleAdapter.FilterByNativeAndUiNames.1
                        AnonymousClass1() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            SuggestedLocaleAdapter.this.mResultView.setVisibility(4);
                            SuggestedLocaleAdapter.this.mListView.setVisibility(0);
                        }
                    });
                    return;
                }
                return;
            }
            SuggestedLocaleAdapter.this.notifyDataSetInvalidated();
            if (SuggestedLocaleAdapter.this.mResultView != null && SuggestedLocaleAdapter.this.mResultView.getVisibility() != 0) {
                SuggestedLocaleAdapter.this.mResultView.post(new Runnable() { // from class: com.android.internal.app.SuggestedLocaleAdapter.FilterByNativeAndUiNames.2
                    AnonymousClass2() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        SuggestedLocaleAdapter.this.mResultView.setVisibility(0);
                        if ("".equals(SuggestedLocaleAdapter.this.mResultView.getText())) {
                            SuggestedLocaleAdapter.this.mResultView.lambda$setTextAsync$0((String) SuggestedLocaleAdapter.this.mListView.getTag());
                            Log.d(SuggestedLocaleAdapter.TAG, "string:" + ((Object) SuggestedLocaleAdapter.this.mResultView.getText()));
                        }
                        SuggestedLocaleAdapter.this.mListView.setVisibility(4);
                    }
                });
            }
        }

        /* renamed from: com.android.internal.app.SuggestedLocaleAdapter$FilterByNativeAndUiNames$1 */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SuggestedLocaleAdapter.this.mResultView.setVisibility(4);
                SuggestedLocaleAdapter.this.mListView.setVisibility(0);
            }
        }

        /* renamed from: com.android.internal.app.SuggestedLocaleAdapter$FilterByNativeAndUiNames$2 */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SuggestedLocaleAdapter.this.mResultView.setVisibility(0);
                if ("".equals(SuggestedLocaleAdapter.this.mResultView.getText())) {
                    SuggestedLocaleAdapter.this.mResultView.lambda$setTextAsync$0((String) SuggestedLocaleAdapter.this.mListView.getTag());
                    Log.d(SuggestedLocaleAdapter.TAG, "string:" + ((Object) SuggestedLocaleAdapter.this.mResultView.getText()));
                }
                SuggestedLocaleAdapter.this.mListView.setVisibility(4);
            }
        }
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return new FilterByNativeAndUiNames();
    }

    private void updateTextView(View convertView, TextView text, int position) {
        int i;
        LocaleStore.LocaleInfo item = (LocaleStore.LocaleInfo) getItem(position);
        if (this.mIsNumberingMode) {
            text.lambda$setTextAsync$0(item.getNumberingSystem());
        } else if (this.mVivoSuggestedLocaleAdapter != null) {
            text.lambda$setTextAsync$0(this.mVivoSuggestedLocaleAdapter.getItemLabel(item, this.mCountryMode));
        } else {
            text.lambda$setTextAsync$0(item.getLabel(this.mCountryMode));
        }
        text.setTextLocale(item.getLocale());
        text.setContentDescription(this.mIsNumberingMode ? item.getNumberingSystem() : item.getContentDescription(this.mCountryMode));
        if (this.mCountryMode) {
            int layoutDir = TextUtils.getLayoutDirectionFromLocale(item.getParent());
            convertView.setLayoutDirection(layoutDir);
            if (layoutDir == 1) {
                i = 4;
            } else {
                i = 3;
            }
            text.setTextDirection(i);
        }
    }

    private void addStateDescriptionIntoCurrentLocaleItem(View root) throws Resources.NotFoundException {
        String description = root.getContext().getResources().getString(R.string.checked);
        root.setStateDescription(description);
    }

    public void onCreateView(ViewGroup parent) throws Resources.NotFoundException {
        if (parent instanceof FrameLayout) {
            this.mResultView = new TextView(parent.getContext());
            FrameLayout.LayoutParams p = new FrameLayout.LayoutParams(-2, -2, 17);
            parent.addView(this.mResultView, p);
            this.mResultView.setVisibility(4);
            this.mResultView.setGravity(17);
            TypedArray ta = parent.getContext().obtainStyledAttributes(new int[]{16842816});
            if (ta != null) {
                int rid = ta.getResourceId(0, 0);
                this.mResultView.setTextAppearance(rid);
                ta.recycle();
            }
            this.mListView = (ListView) parent.findViewById(16908298);
            this.mResultView.setCompoundDrawablePadding((int) TypedValue.applyDimension(1, 60.0f, parent.getContext().getResources().getDisplayMetrics()));
            this.mResultView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, this.mResultView.getContext().getResources().getDrawable(50464187), (Drawable) null, (Drawable) null);
        }
    }

    public boolean isILEffectiveCountry() {
        String countryCode = SystemProperties.get("ro.product.customize.bbk", "unknow");
        if (DEBUG) {
            VLog.d(TAG, "countryCode is " + countryCode);
        }
        if ("MEA".equals(countryCode) || "MA".equals(countryCode) || "SA".equals(countryCode) || "MDE".equals(countryCode) || "QA".equals(countryCode) || "BH".equals(countryCode) || "KW".equals(countryCode) || "OM".equals(countryCode) || "LB".equals(countryCode) || "PK".equals(countryCode)) {
            return true;
        }
        return false;
    }
}
