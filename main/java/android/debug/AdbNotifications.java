package android.debug;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.hardware.usb.VivoUsbUtils;
import android.os.Bundle;
import android.os.UserHandle;
import android.provider.Settings;
import com.android.internal.notification.SystemNotificationChannels;
import java.io.IOException;

/* loaded from: classes.dex */
public final class AdbNotifications {
    private static final String ADB_NOTIFICATION_CHANNEL_ID_TV = "usbdevicemanager.adb.tv";

    public static Notification createNotification(Context context, byte transportType) throws Resources.NotFoundException, IOException {
        int titleId;
        int messageId;
        PendingIntent pIntent;
        Resources resources = context.getResources();
        if (transportType == 0) {
            titleId = 17039665;
            messageId = 17039664;
        } else if (transportType == 1) {
            titleId = 17039668;
            messageId = 17039667;
        } else {
            throw new IllegalArgumentException("createNotification called with unknown transport type=" + ((int) transportType));
        }
        CharSequence title = resources.getText(titleId);
        CharSequence message = resources.getText(messageId);
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS);
        intent.addFlags(268468224);
        ResolveInfo resolveInfo = context.getPackageManager().resolveActivity(intent, 1048576);
        if (resolveInfo == null) {
            pIntent = null;
        } else {
            intent.setPackage(resolveInfo.activityInfo.packageName);
            PendingIntent pIntent2 = PendingIntent.getActivityAsUser(context, 0, intent, 67108864, null, UserHandle.CURRENT);
            pIntent = pIntent2;
        }
        Bundle bundle = new Bundle();
        if (VivoUsbUtils.IS_VOS) {
            bundle.putInt("vivo.summaryIconRes", 17366799);
        } else {
            bundle.putInt("vivo.summaryIconRes", 50464276);
        }
        return new Notification.Builder(context, SystemNotificationChannels.DEVELOPER_IMPORTANT).setSmallIcon(VivoUsbUtils.IS_VOS ? 17366799 : 50464275).setExtras(bundle).setWhen(System.currentTimeMillis()).setOngoing(true).setTicker(title).setDefaults(0).setColor(context.getColor(17170460)).setContentTitle(title).setContentText(message).setContentIntent(pIntent).setVisibility(1).extend(new Notification.TvExtender().setChannelId(ADB_NOTIFICATION_CHANNEL_ID_TV)).build();
    }
}
