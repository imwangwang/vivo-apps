package com.vivo.content;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import com.vivo.common.utils.VLog;

/* loaded from: classes5.dex */
public class DefaultIconRedraw {
    private static final int DEFAULT_EXPLORE_STYLE = 1;
    private static final int DefaultThemePathMode = 0;
    private static final String TAG = "DefaultIconRedraw";
    private static final String THEME_ICONS_STYLE_EXPLORE = "theme_icons_style_explore";
    IconRedrawUtil mIconRedrawUtil;
    private int mIconSize;

    public DefaultIconRedraw(Context context) {
        this.mIconRedrawUtil = null;
        this.mIconRedrawUtil = new IconRedrawUtil();
    }

    public Bitmap getDefaultVivoThemeIcon(Context context, String packageName, String activityName, boolean addBorder) {
        this.mIconSize = context.getResources().getDimensionPixelSize(51118402);
        if (this.mIconRedrawUtil.isDynamicIcon(packageName, activityName)) {
            return getDefaultVivoThemeDynamicIcon(context, packageName, activityName, addBorder);
        }
        return getDefaultVivoThemeStaticIcon(context, packageName, activityName, addBorder);
    }

    private Bitmap getDefaultVivoThemeDynamicIcon(Context context, String packageName, String activityName, boolean addBorder) {
        Bitmap clipBitmap;
        String dynamicIconThemePath = this.mIconRedrawUtil.calculateThemePath(0, 2);
        if (dynamicIconThemePath == null) {
            VLog.d(TAG, "dynamicIconThemePath == null, return null");
            return null;
        }
        String iconMaskPath = dynamicIconThemePath + "launcher/icon_mask_two.png";
        String iconBorderPath = dynamicIconThemePath + "launcher/icon_border.png";
        VLog.d(TAG, "use system theme DynamicIcon, path is:" + dynamicIconThemePath + ", iconMask path:" + iconMaskPath + ", iconBorderPath:" + iconBorderPath + ", packageName:" + packageName + ", activityName:" + activityName + ", addBorder:" + addBorder);
        Bitmap dynamicIconBitmap = this.mIconRedrawUtil.createDynamicIconInternal(context, packageName, activityName, dynamicIconThemePath, 2, 0, this.mIconSize);
        if (dynamicIconBitmap == null) {
            VLog.d(TAG, "con't getIcon from createDynamicIconInternal, use app's own icon");
            Drawable appDrawable = this.mIconRedrawUtil.getAppUnbagedDrawable(context, packageName);
            dynamicIconBitmap = this.mIconRedrawUtil.drawableToBitmap(appDrawable, true, this.mIconSize);
        }
        if (dynamicIconBitmap == null) {
            return null;
        }
        Bitmap iconMask = BitmapFactory.decodeFile(iconMaskPath);
        if (iconMask != null) {
            Bitmap iconMask2 = Bitmap.createScaledBitmap(iconMask, this.mIconSize, this.mIconSize, true);
            clipBitmap = this.mIconRedrawUtil.addIconMask(dynamicIconBitmap, iconMask2, this.mIconSize);
            iconMask2.recycle();
        } else {
            VLog.d(TAG, "con't getMaskIcon, use original dynamicIconBitmap");
            clipBitmap = dynamicIconBitmap;
        }
        if (addBorder) {
            Bitmap iconBorder = BitmapFactory.decodeFile(iconBorderPath);
            if (iconBorder != null) {
                Bitmap iconBorder2 = Bitmap.createScaledBitmap(iconBorder, this.mIconSize, this.mIconSize, true);
                clipBitmap = this.mIconRedrawUtil.addIconBorder(clipBitmap, iconBorder2);
                iconBorder2.recycle();
            } else {
                VLog.d(TAG, "con't getBorderIcon, use original clipBitmap");
            }
        }
        dynamicIconBitmap.recycle();
        return clipBitmap;
    }

    private Bitmap getDefaultVivoThemeStaticIcon(Context context, String packageName, String activityName, boolean addBorder) {
        Bitmap staticIcon;
        Bitmap clipBitmap;
        int styleMode = this.mIconRedrawUtil.getSettingsProviderIntValue(context, THEME_ICONS_STYLE_EXPLORE, 1, 0);
        String staticIconThemePath = this.mIconRedrawUtil.calculateThemePath(0, styleMode);
        if (staticIconThemePath == null) {
            VLog.d(TAG, "staticIconThemePath == null, return null");
            return null;
        }
        String iconMaskPath = staticIconThemePath + "launcher/icon_mask_two.png";
        String iconBorderPath = staticIconThemePath + "launcher/icon_border.png";
        String staticIconPath = staticIconThemePath + "icons/" + packageName + ".png";
        VLog.d(TAG, "use system theme StaticIcon, path is:" + staticIconThemePath + ", iconMask path:" + iconMaskPath + ", iconBorderPath:" + iconBorderPath + ", staticIconPath:" + staticIconPath + ", packageName:" + packageName + ", activityName:" + activityName + ", addBorder:" + addBorder);
        Bitmap staticIcon2 = BitmapFactory.decodeFile(staticIconPath);
        if (staticIcon2 != null) {
            staticIcon = Bitmap.createScaledBitmap(staticIcon2, this.mIconSize, this.mIconSize, true);
        } else {
            VLog.d(TAG, "con't getIcon from " + staticIconPath + ", use app's own icon");
            Drawable appDrawable = this.mIconRedrawUtil.getAppUnbagedDrawable(context, packageName);
            staticIcon = this.mIconRedrawUtil.drawableToBitmap(appDrawable, true, this.mIconSize);
        }
        if (staticIcon == null) {
            return null;
        }
        Bitmap iconMask = BitmapFactory.decodeFile(iconMaskPath);
        if (iconMask != null) {
            Bitmap iconMask2 = Bitmap.createScaledBitmap(iconMask, this.mIconSize, this.mIconSize, true);
            clipBitmap = this.mIconRedrawUtil.addIconMask(staticIcon, iconMask2, this.mIconSize);
            iconMask2.recycle();
        } else {
            VLog.d(TAG, "con't getMaskIcon, use original staticIcon");
            clipBitmap = staticIcon;
        }
        if (addBorder) {
            Bitmap iconBorder = BitmapFactory.decodeFile(iconBorderPath);
            if (iconBorder != null) {
                Bitmap iconBorder2 = Bitmap.createScaledBitmap(iconBorder, this.mIconSize, this.mIconSize, true);
                clipBitmap = this.mIconRedrawUtil.addIconBorder(clipBitmap, iconBorder2);
                iconBorder2.recycle();
            } else {
                VLog.d(TAG, "con't getBorderIcon, use original clipBitmap");
            }
        }
        staticIcon.recycle();
        return clipBitmap;
    }
}
