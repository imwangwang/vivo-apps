package com.android.internal.app;

import android.app.AlertDialog;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.media.MediaRouter;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.ModemStatusTracker;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.IVigourTierConfig;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.internal.R;
import com.vivo.common.utils.VLog;
import java.util.Comparator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MediaRouteChooserDialog extends AlertDialog {
    private static final String TAG = "MediaRouteChooserDialog";
    private static boolean isOverTierOS2 = IVigourTierConfig.VIGOUR_OVER_SEAS_VOS2;
    private static boolean mIsSystemApp;
    private RouteAdapter mAdapter;
    private boolean mAttachedToWindow;
    private final MediaRouterCallback mCallback;
    private Button mExtendedSettingsButton;
    private View.OnClickListener mExtendedSettingsClickListener;
    private ListView mListView;
    private ProgressBar mProgressBar;
    private int mRouteTypes;
    private final MediaRouter mRouter;
    private final boolean mShowProgressBarWhenEmpty;

    private static boolean isSystemApp(Context context) {
        try {
            String packageName = context.getPackageName();
            PackageInfo pInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            boolean isSystemPackageName = packageName.contains("com.android.") || packageName.contains("com.bbk.") || packageName.contains("com.vivo.") || packageName.contains("com.iqoo.") || packageName.contains("com.mediatek.") || packageName.contains("com.qualcomm.") || packageName.equals("android") || packageName.contains("com.quicinc.") || packageName.contains("com.baidu.input_bbk.");
            if ((pInfo.applicationInfo.flags & 1) == 0) {
                if ((pInfo.applicationInfo.flags & 128) == 0) {
                    return false;
                }
            }
            return isSystemPackageName;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    private int dp2px(int dp) {
        try {
            getContext().getResources();
            float density = Resources.getSystem().getDisplayMetrics().density;
            return (int) ((dp * density) + 0.5f);
        } catch (Exception e) {
            return 0;
        }
    }

    public MediaRouteChooserDialog(Context context, int theme) {
        this(context, theme, true);
    }

    public MediaRouteChooserDialog(Context context, int theme, boolean showProgressBarWhenEmpty) {
        super(context, theme);
        this.mRouter = (MediaRouter) context.getSystemService(Context.MEDIA_ROUTER_SERVICE);
        this.mCallback = new MediaRouterCallback();
        this.mShowProgressBarWhenEmpty = showProgressBarWhenEmpty;
    }

    public int getRouteTypes() {
        return this.mRouteTypes;
    }

    public void setRouteTypes(int types) {
        if (this.mRouteTypes != types) {
            this.mRouteTypes = types;
            VLog.i(TAG, "setRouteTypes mRouteTypes = " + this.mRouteTypes);
            if (this.mAttachedToWindow) {
                this.mRouter.removeCallback(this.mCallback);
                this.mRouter.addCallback(types, this.mCallback, 1);
            }
            refreshRoutes();
        }
    }

    public void setExtendedSettingsClickListener(View.OnClickListener listener) {
        if (listener != this.mExtendedSettingsClickListener) {
            this.mExtendedSettingsClickListener = listener;
            updateExtendedSettingsButton();
        }
    }

    public boolean onFilterRoute(MediaRouter.RouteInfo route) {
        return !route.isDefault() && route.isEnabled() && route.matchesTypes(this.mRouteTypes);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) throws Resources.NotFoundException {
        int i;
        Settings.Global.putInt(getContext().getContentResolver(), Settings.Global.WIFI_DISPLAY_ON, 1);
        VLog.i(TAG, "onCreate mRouteTypes = " + this.mRouteTypes);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int layout = R.layout.media_route_chooser_dialog;
        setView(layoutInflaterFrom.inflate(R.layout.media_route_chooser_dialog, (ViewGroup) null));
        boolean isVosStyle = mIsSystemApp && isOverTierOS2;
        if (!isVosStyle) {
            getWindow().requestFeature(3);
        }
        if (isVosStyle) {
            layout = 50528338;
        }
        setContentView(layout);
        if (isVosStyle) {
            int textViewTopPadding = dp2px(20);
            TextView textView = (TextView) getWindow().getDecorView().findViewById(16908310);
            if (textView != null) {
                textView.setPadding(textView.getPaddingLeft(), textViewTopPadding, textView.getPaddingRight(), textView.getPaddingBottom());
                Typeface typeface = Typeface.create("sans-serif-medium", 0);
                textView.setTypeface(typeface);
                textView.setTextSize(16.0f);
            }
            int width = (int) (getContext().getResources().getDisplayMetrics().widthPixels * 0.91d);
            int orientation = getContext().getResources().getConfiguration().orientation;
            if (orientation == 2) {
                width = (int) (getContext().getResources().getDisplayMetrics().heightPixels * 0.91d);
            }
            Window window = getWindow();
            getWindow().getAttributes();
            window.setLayout(width, -2);
        }
        int width2 = this.mRouteTypes;
        if (width2 == 4) {
            i = R.string.media_route_chooser_title_for_remote_display;
        } else {
            i = R.string.media_route_chooser_title;
        }
        setTitle(i);
        boolean zIsLightTheme = isLightTheme(getContext());
        int i2 = R.drawable.ic_media_route_off_holo_light;
        setIcon(zIsLightTheme ? 17302767 : 17302766);
        super.onCreate(savedInstanceState);
        View emptyView = findViewById(16908292);
        if (!isVosStyle) {
            Window window2 = getWindow();
            if (!isLightTheme(getContext())) {
                i2 = 17302766;
            }
            window2.setFeatureDrawableResource(3, i2);
        }
        this.mAdapter = new RouteAdapter(getContext());
        this.mListView = (ListView) findViewById(R.id.media_route_list);
        this.mListView.setAdapter((ListAdapter) this.mAdapter);
        this.mListView.setOnItemClickListener(this.mAdapter);
        this.mListView.setEmptyView(emptyView);
        this.mExtendedSettingsButton = (Button) findViewById(R.id.media_route_extended_settings_button);
        if (isVosStyle && checkMaterialYouOverlayEnable(getContext())) {
            int color = getContext().getResources().getColor(17170495);
            this.mProgressBar = (ProgressBar) findViewById(R.id.media_route_progress_bar);
            this.mProgressBar.setIndeterminateTintList(ColorStateList.valueOf(color));
            this.mProgressBar.setProgressBackgroundTintMode(PorterDuff.Mode.SRC_IN);
            this.mExtendedSettingsButton.setTextColor(color);
        }
        updateExtendedSettingsButton();
        if (!this.mShowProgressBarWhenEmpty) {
            findViewById(R.id.media_route_progress_bar).setVisibility(8);
            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) emptyView.getLayoutParams();
            params.gravity = 17;
            emptyView.setLayoutParams(params);
        }
    }

    private void updateExtendedSettingsButton() {
        if (this.mExtendedSettingsButton != null) {
            this.mExtendedSettingsButton.setOnClickListener(this.mExtendedSettingsClickListener);
            this.mExtendedSettingsButton.setVisibility(this.mExtendedSettingsClickListener != null ? 0 : 8);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mAttachedToWindow = true;
        this.mRouter.addCallback(this.mRouteTypes, this.mCallback, 1);
        refreshRoutes();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.mAttachedToWindow = false;
        this.mRouter.removeCallback(this.mCallback);
        super.onDetachedFromWindow();
    }

    public void refreshRoutes() {
        if (this.mAttachedToWindow) {
            this.mAdapter.update();
        }
    }

    static boolean isLightTheme(Context context) {
        int currentNightMode = context.getResources().getConfiguration().uiMode & 48;
        mIsSystemApp = isSystemApp(context);
        if (isOverTierOS2 && mIsSystemApp) {
            if (currentNightMode == 16) {
                return true;
            }
            if (currentNightMode == 32) {
                return false;
            }
        }
        TypedValue value = new TypedValue();
        return context.getTheme().resolveAttribute(16844176, value, true) && value.data != 0;
    }

    private static boolean checkMaterialYouOverlayEnable(Context context) {
        try {
            String overlayPackageJson = Settings.Secure.getString(context.getContentResolver(), Settings.Secure.THEME_CUSTOMIZATION_OVERLAY_PACKAGES);
            JSONObject jsonObject = overlayPackageJson == null ? new JSONObject() : new JSONObject(overlayPackageJson);
            if (ModemStatusTracker.MODEM_RESET_ENABLE.equals(jsonObject.optString("material_you_overlay_enable"))) {
                return true;
            }
            return false;
        } catch (JSONException e) {
            return false;
        }
    }

    private final class RouteAdapter extends ArrayAdapter<MediaRouter.RouteInfo> implements AdapterView.OnItemClickListener {
        private final LayoutInflater mInflater;

        public RouteAdapter(Context context) {
            super(context, 0);
            this.mInflater = LayoutInflater.from(context);
        }

        public void update() {
            clear();
            int count = MediaRouteChooserDialog.this.mRouter.getRouteCount();
            for (int i = 0; i < count; i++) {
                MediaRouter.RouteInfo route = MediaRouteChooserDialog.this.mRouter.getRouteAt(i);
                if (MediaRouteChooserDialog.this.onFilterRoute(route)) {
                    add(route);
                }
            }
            sort(RouteComparator.sInstance);
            notifyDataSetChanged();
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return getItem(position).isEnabled();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) throws Resources.NotFoundException {
            View view = convertView;
            if (view == null) {
                view = this.mInflater.inflate(R.layout.media_route_list_item, parent, false);
            }
            MediaRouter.RouteInfo route = getItem(position);
            TextView text1 = (TextView) view.findViewById(16908308);
            TextView text2 = (TextView) view.findViewById(16908309);
            text1.lambda$setTextAsync$0(route.getName());
            CharSequence description = route.getDescription();
            if (TextUtils.isEmpty(description)) {
                text2.setVisibility(8);
                text2.lambda$setTextAsync$0("");
            } else {
                text2.setVisibility(0);
                text2.lambda$setTextAsync$0(description);
            }
            view.setEnabled(route.isEnabled());
            return view;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            MediaRouter.RouteInfo route = getItem(position);
            if (route.isEnabled()) {
                route.select();
                MediaRouteChooserDialog.this.dismiss();
            }
        }
    }

    private final class MediaRouterCallback extends MediaRouter.SimpleCallback {
        private MediaRouterCallback() {
        }

        @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
        public void onRouteAdded(MediaRouter router, MediaRouter.RouteInfo info) {
            MediaRouteChooserDialog.this.refreshRoutes();
        }

        @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
        public void onRouteRemoved(MediaRouter router, MediaRouter.RouteInfo info) {
            MediaRouteChooserDialog.this.refreshRoutes();
        }

        @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
        public void onRouteChanged(MediaRouter router, MediaRouter.RouteInfo info) {
            MediaRouteChooserDialog.this.refreshRoutes();
        }

        @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
        public void onRouteSelected(MediaRouter router, int type, MediaRouter.RouteInfo info) {
            MediaRouteChooserDialog.this.dismiss();
        }
    }

    private static final class RouteComparator implements Comparator<MediaRouter.RouteInfo> {
        public static final RouteComparator sInstance = new RouteComparator();

        private RouteComparator() {
        }

        @Override // java.util.Comparator
        public int compare(MediaRouter.RouteInfo lhs, MediaRouter.RouteInfo rhs) {
            return lhs.getName().toString().compareTo(rhs.getName().toString());
        }
    }
}
