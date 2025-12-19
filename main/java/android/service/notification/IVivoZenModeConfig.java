package android.service.notification;

import android.app.NotificationManager;
import android.os.Parcel;
import android.service.notification.ZenModeConfig;
import com.android.modules.utils.TypedXmlPullParser;
import com.android.modules.utils.TypedXmlSerializer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public interface IVivoZenModeConfig {
    public static final String AUTO_FOCUS_REQUESTS_TAG = "focus_requests";
    public static final int DELIVERY_CALL = 1;
    public static final int DRIVE_CALL = 2;
    public static final String FOCUS_ALLOWED_CONTACTS_TAG = "tag_allow_contacts";
    public static final String FOCUS_ATT_ALLOWED_CONTACTS_CALL = "allow_contacts_call";
    public static final String FOCUS_ATT_ALLOWED_CONTACTS_MESSAGE = "allow_contacts_message";
    public static final String FOCUS_ATT_AUTOMATICALLY_FOCUS_FLAGS = "automaticallyFocusFlags";
    public static final String FOCUS_ATT_AUTOMATIC_PKGS = "autoPkgs";
    public static final String FOCUS_ATT_AUTO_FOCUS = "autoFocus";
    public static final String FOCUS_ATT_COLOR = "color";
    public static final String FOCUS_ATT_ICON = "icon";
    public static final String FOCUS_ATT_MODE = "mode";
    public static final String FOCUS_ATT_NAME = "name";
    public static final String FOCUS_ATT_NOT_ALLOW_INTERCEPTION = "notAllowInterception";
    public static final String FOCUS_ATT_ORDER = "order";
    public static final String FOCUS_ATT_PACKAGES = "packages";
    public static final String FOCUS_ATT_SHOULD_MEDIA_MUTE = "shouldMediaMute";
    public static final String FOCUS_ATT_STATUS = "status";
    public static final String FOCUS_TAG = "focus";
    public static final int STATUS_DELETED = 0;
    public static final int STATUS_MODIFIED = 2;
    public static final int STATUS_UNINITIALIZED = 1;
    public static final String STRANGE_CALL = "strangeCall";

    void applyNotificationPolicy(NotificationManager.Policy policy);

    List<AllowedContact> getAllowedContactsForCall();

    List<AllowedContact> getAllowedContactsForMessage();

    List<String> getAllowedPackages();

    int getAllowedStrangeCall();

    List<ZenModeConfig.ZenRule> getAutoFocusRequests();

    List<String> getAutomaticZenUidWithPkgs();

    int getAutomaticallyFocusFlags();

    int getColor();

    String getDefaultPackages();

    int getFocusMode();

    int getIcon();

    int getLatestFocusModeSwitch();

    int getLatestManualRuleId();

    long getLatestManualTimeStamp();

    String getName();

    int getOrder();

    int getStatus();

    int getWatchLatestFocusManualFlag();

    boolean isAutoFocus();

    boolean isNotAllowInterception();

    boolean isShouldMediaMute();

    void populate(ZenModeConfig zenModeConfig);

    void readXml(String str, TypedXmlPullParser typedXmlPullParser);

    void setAllowedContactsForCall(List<AllowedContact> list);

    void setAllowedContactsForMessage(List<AllowedContact> list);

    void setAllowedPackages(List<String> list);

    void setAllowedStrangeCall(int i);

    void setAutoFocus(boolean z);

    void setAutoFocusRequests(List<ZenModeConfig.ZenRule> list);

    void setAutomaticZenUidWithPkgs(List<String> list);

    void setAutomaticallyFocusFlags(int i);

    void setColor(int i);

    void setDefaultPackages(String str);

    void setFocusMode(int i);

    void setIcon(int i);

    void setLatestFocusModeSwitch(int i);

    void setLatestManualRuleId(int i);

    void setLatestManualTimeStamp(long j);

    void setName(String str);

    void setNotAllowInterception(boolean z);

    void setOrder(int i);

    void setShouldMediaMute(boolean z);

    void setStatus(int i);

    void setWatchLatestFocusManualFlag(int i);

    void toNotificationPolicy(NotificationManager.Policy policy);

    String toShortString();

    void writeToParcel(Parcel parcel);

    void writeXml(TypedXmlSerializer typedXmlSerializer) throws IOException;

    public interface IVivoZenModeConfigExport {
        IVivoZenModeConfig getVivoInjectInstance();

        default int getFocusMode() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getFocusMode();
            }
            return 0;
        }

        default void setFocusMode(int focusMode) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setFocusMode(focusMode);
            }
        }

        default boolean isShouldMediaMute() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().isShouldMediaMute();
            }
            return false;
        }

        default void setShouldMediaMute(boolean shouldMediaMute) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setShouldMediaMute(shouldMediaMute);
            }
        }

        default boolean isNotAllowInterception() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().isNotAllowInterception();
            }
            return false;
        }

        default void setNotAllowInterception(boolean notAllowInterception) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setNotAllowInterception(notAllowInterception);
            }
        }

        default String getName() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getName();
            }
            return "";
        }

        default void setName(String name) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setName(name);
            }
        }

        default int getIcon() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getIcon();
            }
            return 0;
        }

        default void setIcon(int icon) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setIcon(icon);
            }
        }

        default int getColor() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getColor();
            }
            return 0;
        }

        default void setColor(int color) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setColor(color);
            }
        }

        default boolean isAutoFocus() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().isAutoFocus();
            }
            return false;
        }

        default void setAutoFocus(boolean autoFocus) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setAutoFocus(autoFocus);
            }
        }

        default int getAutomaticallyFocusFlags() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getAutomaticallyFocusFlags();
            }
            return 0;
        }

        default void setAutomaticallyFocusFlags(int automaticallyFocusFlags) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setAutomaticallyFocusFlags(automaticallyFocusFlags);
            }
        }

        default List<String> getAllowedPackages() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getAllowedPackages();
            }
            return new ArrayList(0);
        }

        default void setAllowedPackages(List<String> allowedPackages) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setAllowedPackages(allowedPackages);
            }
        }

        default String getDefaultPackages() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getDefaultPackages();
            }
            return "";
        }

        default void setDefaultPackages(String defaultPackages) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setDefaultPackages(defaultPackages);
            }
        }

        default List<ZenModeConfig.ZenRule> getAutoFocusRequests() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getAutoFocusRequests();
            }
            return new ArrayList(0);
        }

        default void setAutoFocusRequests(List<ZenModeConfig.ZenRule> autoFocusRequests) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setAutoFocusRequests(autoFocusRequests);
            }
        }

        default int getStatus() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getStatus();
            }
            return -1;
        }

        default void setStatus(int status) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setStatus(status);
            }
        }

        default List<String> getAutomaticZenUidWithPkgs() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getAutomaticZenUidWithPkgs();
            }
            return null;
        }

        default void setAutomaticZenUidWithPkgs(List<String> automaticZenPkgs) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setAutomaticZenUidWithPkgs(automaticZenPkgs);
            }
        }

        default void setOrder(int order) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setOrder(order);
            }
        }

        default int getOrder() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getOrder();
            }
            return -1;
        }

        default List<AllowedContact> getAllowedContactsForCall() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getAllowedContactsForCall();
            }
            return null;
        }

        default List<AllowedContact> getAllowedContactsForMessage() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getAllowedContactsForMessage();
            }
            return null;
        }

        default void setAllowedContactsForCall(List<AllowedContact> allowedContacts) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setAllowedContactsForCall(allowedContacts);
            }
        }

        default void setAllowedContactsForMessage(List<AllowedContact> allowedContacts) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setAllowedContactsForMessage(allowedContacts);
            }
        }

        default long getLatestManualTimeStamp() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getLatestManualTimeStamp();
            }
            return -1L;
        }

        default int getLatestFocusModeSwitch() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getLatestFocusModeSwitch();
            }
            return -1;
        }

        default int getWatchLatestFocusManualFlag() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getWatchLatestFocusManualFlag();
            }
            return -1;
        }

        default int getLatestManualRuleId() {
            if (getVivoInjectInstance() != null) {
                return getVivoInjectInstance().getLatestManualRuleId();
            }
            return -1;
        }

        default void setLatestManualTimeStamp(long latestManualTimeStamp) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setLatestManualTimeStamp(latestManualTimeStamp);
            }
        }

        default void setLatestFocusModeSwitch(int latestFocusModeSwitch) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setLatestFocusModeSwitch(latestFocusModeSwitch);
            }
        }

        default void setWatchLatestFocusManualFlag(int manualFlag) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setWatchLatestFocusManualFlag(manualFlag);
            }
        }

        default void setLatestManualRuleId(int ruleId) {
            if (getVivoInjectInstance() != null) {
                getVivoInjectInstance().setLatestManualRuleId(ruleId);
            }
        }
    }
}
