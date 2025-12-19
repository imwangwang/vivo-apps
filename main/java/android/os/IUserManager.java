package android.os;

import android.content.IntentSender;
import android.content.pm.UserInfo;
import android.content.pm.UserProperties;
import android.graphics.Bitmap;
import android.os.IUserRestrictionsListener;
import android.os.UserManager;
import java.util.List;

/* loaded from: classes3.dex */
public interface IUserManager extends IInterface {
    void addUserRestrictionsListener(IUserRestrictionsListener iUserRestrictionsListener) throws RemoteException;

    boolean canAddMoreManagedProfiles(int i, boolean z) throws RemoteException;

    boolean canAddMoreProfilesToUser(String str, int i, boolean z) throws RemoteException;

    boolean canAddMoreUsersOfType(String str) throws RemoteException;

    boolean canAddPrivateProfile(int i) throws RemoteException;

    boolean canHaveRestrictedProfile(int i) throws RemoteException;

    void clearSeedAccountData(int i) throws RemoteException;

    UserInfo createProfileForUserEvenWhenDisallowedWithThrow(String str, String str2, int i, int i2, String[] strArr) throws RemoteException;

    UserInfo createProfileForUserWithThrow(String str, String str2, int i, int i2, String[] strArr) throws RemoteException;

    UserInfo createRestrictedProfileWithThrow(String str, int i) throws RemoteException;

    UserHandle createUserWithAttributes(String str, String str2, int i, Bitmap bitmap, String str3, String str4, PersistableBundle persistableBundle) throws RemoteException;

    UserInfo createUserWithThrow(String str, String str2, int i) throws RemoteException;

    void evictCredentialEncryptionKey(int i) throws RemoteException;

    Bundle getApplicationRestrictions(String str) throws RemoteException;

    Bundle getApplicationRestrictionsForUser(String str, int i) throws RemoteException;

    int getBootUser() throws RemoteException;

    int getCommunalProfileId() throws RemoteException;

    int getCredentialOwnerProfile(int i) throws RemoteException;

    Bundle getDefaultGuestRestrictions() throws RemoteException;

    int getDoubleAppUserId() throws RemoteException;

    List<UserInfo> getGuestUsers() throws RemoteException;

    int getMainDisplayIdAssignedToUser() throws RemoteException;

    int getMainUserId() throws RemoteException;

    String[] getPreInstallableSystemPackages(String str) throws RemoteException;

    int getPreviousFullUserToEnterForeground() throws RemoteException;

    UserInfo getPrimaryUser() throws RemoteException;

    int getProfileAccessibilityLabelResId(int i) throws RemoteException;

    int[] getProfileIds(int i, boolean z) throws RemoteException;

    int[] getProfileIdsExcludingHidden(int i, boolean z) throws RemoteException;

    int getProfileLabelResId(int i) throws RemoteException;

    UserInfo getProfileParent(int i) throws RemoteException;

    int getProfileParentId(int i) throws RemoteException;

    String getProfileType(int i) throws RemoteException;

    List<UserInfo> getProfiles(int i, boolean z) throws RemoteException;

    int getRemainingCreatableProfileCount(String str, int i) throws RemoteException;

    int getRemainingCreatableUserCount(String str) throws RemoteException;

    String getSeedAccountName(int i) throws RemoteException;

    PersistableBundle getSeedAccountOptions(int i) throws RemoteException;

    String getSeedAccountType(int i) throws RemoteException;

    String getUserAccount(int i) throws RemoteException;

    int getUserBadgeColorResId(int i) throws RemoteException;

    int getUserBadgeDarkColorResId(int i) throws RemoteException;

    int getUserBadgeLabelResId(int i) throws RemoteException;

    int getUserBadgeNoBackgroundResId(int i) throws RemoteException;

    int getUserBadgeResId(int i) throws RemoteException;

    long getUserCreationTime(int i) throws RemoteException;

    int getUserHandle(int i) throws RemoteException;

    ParcelFileDescriptor getUserIcon(int i) throws RemoteException;

    int getUserIconBadgeResId(int i) throws RemoteException;

    UserInfo getUserInfo(int i) throws RemoteException;

    String getUserName() throws RemoteException;

    UserProperties getUserPropertiesCopy(int i) throws RemoteException;

    int getUserRestrictionSource(String str, int i) throws RemoteException;

    List<UserManager.EnforcingUser> getUserRestrictionSources(String str, int i) throws RemoteException;

    Bundle getUserRestrictions(int i) throws RemoteException;

    int getUserSerialNumber(int i) throws RemoteException;

    long getUserStartRealtime() throws RemoteException;

    int getUserStatusBarIconResId(int i) throws RemoteException;

    int getUserSwitchability(int i) throws RemoteException;

    long getUserUnlockRealtime() throws RemoteException;

    List<UserInfo> getUsers(boolean z, boolean z2, boolean z3) throws RemoteException;

    int[] getVisibleUsers() throws RemoteException;

    boolean hasBadge(int i) throws RemoteException;

    boolean hasBaseUserRestriction(String str, int i) throws RemoteException;

    boolean hasRestrictedProfiles(int i) throws RemoteException;

    boolean hasUserRestriction(String str, int i) throws RemoteException;

    boolean hasUserRestrictionOnAnyUser(String str) throws RemoteException;

    boolean isAdminUser(int i) throws RemoteException;

    boolean isDemoUser(int i) throws RemoteException;

    boolean isDoubleAppUserExist() throws RemoteException;

    boolean isForegroundUserAdmin() throws RemoteException;

    boolean isHeadlessSystemUserMode() throws RemoteException;

    boolean isPreCreated(int i) throws RemoteException;

    boolean isQuietModeEnabled(int i) throws RemoteException;

    boolean isRestricted(int i) throws RemoteException;

    boolean isSameProfileGroup(int i, int i2) throws RemoteException;

    boolean isSettingRestrictedForUser(String str, int i, String str2, int i2) throws RemoteException;

    boolean isUserForeground(int i) throws RemoteException;

    boolean isUserNameSet(int i) throws RemoteException;

    boolean isUserOfType(int i, String str) throws RemoteException;

    boolean isUserRemoving(int i) throws RemoteException;

    boolean isUserRunning(int i) throws RemoteException;

    boolean isUserSwitcherEnabled(boolean z, int i) throws RemoteException;

    boolean isUserTypeEnabled(String str) throws RemoteException;

    boolean isUserUnlocked(int i) throws RemoteException;

    boolean isUserUnlockingOrUnlocked(int i) throws RemoteException;

    boolean isUserVisible(int i) throws RemoteException;

    boolean markGuestForDeletion(int i) throws RemoteException;

    UserInfo preCreateUserWithThrow(String str) throws RemoteException;

    boolean removeUser(int i) throws RemoteException;

    boolean removeUserDelay(int i) throws RemoteException;

    boolean removeUserEvenWhenDisallowed(int i) throws RemoteException;

    int removeUserWhenPossible(int i, boolean z) throws RemoteException;

    boolean requestQuietModeEnabled(String str, boolean z, int i, IntentSender intentSender, int i2) throws RemoteException;

    void revokeUserAdmin(int i) throws RemoteException;

    void setApplicationRestrictions(String str, Bundle bundle, int i) throws RemoteException;

    void setBootUser(int i) throws RemoteException;

    void setDefaultGuestRestrictions(Bundle bundle) throws RemoteException;

    void setSeedAccountData(int i, String str, String str2, PersistableBundle persistableBundle, boolean z) throws RemoteException;

    void setUserAccount(int i, String str) throws RemoteException;

    void setUserAdmin(int i) throws RemoteException;

    void setUserEnabled(int i) throws RemoteException;

    boolean setUserEphemeral(int i, boolean z) throws RemoteException;

    void setUserIcon(int i, Bitmap bitmap) throws RemoteException;

    void setUserName(int i, String str) throws RemoteException;

    void setUserRestriction(String str, boolean z, int i) throws RemoteException;

    boolean someUserHasAccount(String str, String str2) throws RemoteException;

    boolean someUserHasSeedAccount(String str, String str2) throws RemoteException;

    public static class Default implements IUserManager {
        @Override // android.os.IUserManager
        public int getCredentialOwnerProfile(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getProfileParentId(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public UserInfo createUserWithThrow(String name, String userType, int flags) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public UserInfo preCreateUserWithThrow(String userType) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public UserInfo createProfileForUserWithThrow(String name, String userType, int flags, int userId, String[] disallowedPackages) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public UserInfo createRestrictedProfileWithThrow(String name, int parentUserHandle) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public String[] getPreInstallableSystemPackages(String userType) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public void setUserEnabled(int userId) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public void setUserAdmin(int userId) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public void revokeUserAdmin(int userId) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public void evictCredentialEncryptionKey(int userId) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public boolean removeUser(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean removeUserDelay(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean removeUserEvenWhenDisallowed(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public void setUserName(int userId, String name) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public void setUserIcon(int userId, Bitmap icon) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public ParcelFileDescriptor getUserIcon(int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public UserInfo getPrimaryUser() throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public int getMainUserId() throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getCommunalProfileId() throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getPreviousFullUserToEnterForeground() throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public List<UserInfo> getUsers(boolean excludePartial, boolean excludeDying, boolean excludePreCreated) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public List<UserInfo> getProfiles(int userId, boolean enabledOnly) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public int[] getProfileIds(int userId, boolean enabledOnly) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public boolean isUserTypeEnabled(String userType) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean canAddMoreUsersOfType(String userType) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public int getRemainingCreatableUserCount(String userType) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getRemainingCreatableProfileCount(String userType, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public boolean canAddMoreProfilesToUser(String userType, int userId, boolean allowedToRemoveOne) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean canAddMoreManagedProfiles(int userId, boolean allowedToRemoveOne) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public UserInfo getProfileParent(int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public boolean isSameProfileGroup(int userId, int otherUserHandle) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isHeadlessSystemUserMode() throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isUserOfType(int userId, String userType) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public UserInfo getUserInfo(int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public UserProperties getUserPropertiesCopy(int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public String getUserAccount(int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public void setUserAccount(int userId, String accountName) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public long getUserCreationTime(int userId) throws RemoteException {
            return 0L;
        }

        @Override // android.os.IUserManager
        public int getUserSwitchability(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public boolean isUserSwitcherEnabled(boolean showEvenIfNotActionable, int mUserId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isRestricted(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean canHaveRestrictedProfile(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean canAddPrivateProfile(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public int getUserSerialNumber(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getUserHandle(int userSerialNumber) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getUserRestrictionSource(String restrictionKey, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public List<UserManager.EnforcingUser> getUserRestrictionSources(String restrictionKey, int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public Bundle getUserRestrictions(int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public boolean hasBaseUserRestriction(String restrictionKey, int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean hasUserRestriction(String restrictionKey, int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean hasUserRestrictionOnAnyUser(String restrictionKey) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isSettingRestrictedForUser(String setting, int userId, String value, int callingUid) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public void addUserRestrictionsListener(IUserRestrictionsListener listener) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public void setUserRestriction(String key, boolean value, int userId) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public void setApplicationRestrictions(String packageName, Bundle restrictions, int userId) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public Bundle getApplicationRestrictions(String packageName) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public Bundle getApplicationRestrictionsForUser(String packageName, int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public void setDefaultGuestRestrictions(Bundle restrictions) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public Bundle getDefaultGuestRestrictions() throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public int removeUserWhenPossible(int userId, boolean overrideDevicePolicy) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public boolean markGuestForDeletion(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public List<UserInfo> getGuestUsers() throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public boolean isQuietModeEnabled(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public UserHandle createUserWithAttributes(String userName, String userType, int flags, Bitmap userIcon, String accountName, String accountType, PersistableBundle accountOptions) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public void setSeedAccountData(int userId, String accountName, String accountType, PersistableBundle accountOptions, boolean persist) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public String getSeedAccountName(int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public String getSeedAccountType(int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public PersistableBundle getSeedAccountOptions(int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public void clearSeedAccountData(int userId) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public boolean someUserHasSeedAccount(String accountName, String accountType) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean someUserHasAccount(String accountName, String accountType) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public String getProfileType(int userId) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public boolean isDemoUser(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isAdminUser(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isPreCreated(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public UserInfo createProfileForUserEvenWhenDisallowedWithThrow(String name, String userType, int flags, int userId, String[] disallowedPackages) throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public boolean isUserUnlockingOrUnlocked(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isUserRemoving(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public int getUserIconBadgeResId(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getUserBadgeResId(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getUserBadgeNoBackgroundResId(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getUserBadgeLabelResId(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getUserBadgeColorResId(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getUserBadgeDarkColorResId(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getUserStatusBarIconResId(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public boolean hasBadge(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public int getProfileLabelResId(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int getProfileAccessibilityLabelResId(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public boolean isUserUnlocked(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isUserRunning(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isUserForeground(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isUserVisible(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public int[] getVisibleUsers() throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public int getMainDisplayIdAssignedToUser() throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public boolean isForegroundUserAdmin() throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isUserNameSet(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean isDoubleAppUserExist() throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public int getDoubleAppUserId() throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public boolean hasRestrictedProfiles(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public boolean requestQuietModeEnabled(String callingPackage, boolean enableQuietMode, int userId, IntentSender target, int flags) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public String getUserName() throws RemoteException {
            return null;
        }

        @Override // android.os.IUserManager
        public long getUserStartRealtime() throws RemoteException {
            return 0L;
        }

        @Override // android.os.IUserManager
        public long getUserUnlockRealtime() throws RemoteException {
            return 0L;
        }

        @Override // android.os.IUserManager
        public boolean setUserEphemeral(int userId, boolean enableEphemeral) throws RemoteException {
            return false;
        }

        @Override // android.os.IUserManager
        public void setBootUser(int userId) throws RemoteException {
        }

        @Override // android.os.IUserManager
        public int getBootUser() throws RemoteException {
            return 0;
        }

        @Override // android.os.IUserManager
        public int[] getProfileIdsExcludingHidden(int userId, boolean enabledOnly) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IUserManager {
        public static final String DESCRIPTOR = "android.os.IUserManager";
        static final int TRANSACTION_addUserRestrictionsListener = 54;
        static final int TRANSACTION_canAddMoreManagedProfiles = 30;
        static final int TRANSACTION_canAddMoreProfilesToUser = 29;
        static final int TRANSACTION_canAddMoreUsersOfType = 26;
        static final int TRANSACTION_canAddPrivateProfile = 44;
        static final int TRANSACTION_canHaveRestrictedProfile = 43;
        static final int TRANSACTION_clearSeedAccountData = 70;
        static final int TRANSACTION_createProfileForUserEvenWhenDisallowedWithThrow = 77;
        static final int TRANSACTION_createProfileForUserWithThrow = 5;
        static final int TRANSACTION_createRestrictedProfileWithThrow = 6;
        static final int TRANSACTION_createUserWithAttributes = 65;
        static final int TRANSACTION_createUserWithThrow = 3;
        static final int TRANSACTION_evictCredentialEncryptionKey = 11;
        static final int TRANSACTION_getApplicationRestrictions = 57;
        static final int TRANSACTION_getApplicationRestrictionsForUser = 58;
        static final int TRANSACTION_getBootUser = 107;
        static final int TRANSACTION_getCommunalProfileId = 20;
        static final int TRANSACTION_getCredentialOwnerProfile = 1;
        static final int TRANSACTION_getDefaultGuestRestrictions = 60;
        static final int TRANSACTION_getDoubleAppUserId = 99;
        static final int TRANSACTION_getGuestUsers = 63;
        static final int TRANSACTION_getMainDisplayIdAssignedToUser = 95;
        static final int TRANSACTION_getMainUserId = 19;
        static final int TRANSACTION_getPreInstallableSystemPackages = 7;
        static final int TRANSACTION_getPreviousFullUserToEnterForeground = 21;
        static final int TRANSACTION_getPrimaryUser = 18;
        static final int TRANSACTION_getProfileAccessibilityLabelResId = 89;
        static final int TRANSACTION_getProfileIds = 24;
        static final int TRANSACTION_getProfileIdsExcludingHidden = 108;
        static final int TRANSACTION_getProfileLabelResId = 88;
        static final int TRANSACTION_getProfileParent = 31;
        static final int TRANSACTION_getProfileParentId = 2;
        static final int TRANSACTION_getProfileType = 73;
        static final int TRANSACTION_getProfiles = 23;
        static final int TRANSACTION_getRemainingCreatableProfileCount = 28;
        static final int TRANSACTION_getRemainingCreatableUserCount = 27;
        static final int TRANSACTION_getSeedAccountName = 67;
        static final int TRANSACTION_getSeedAccountOptions = 69;
        static final int TRANSACTION_getSeedAccountType = 68;
        static final int TRANSACTION_getUserAccount = 37;
        static final int TRANSACTION_getUserBadgeColorResId = 84;
        static final int TRANSACTION_getUserBadgeDarkColorResId = 85;
        static final int TRANSACTION_getUserBadgeLabelResId = 83;
        static final int TRANSACTION_getUserBadgeNoBackgroundResId = 82;
        static final int TRANSACTION_getUserBadgeResId = 81;
        static final int TRANSACTION_getUserCreationTime = 39;
        static final int TRANSACTION_getUserHandle = 46;
        static final int TRANSACTION_getUserIcon = 17;
        static final int TRANSACTION_getUserIconBadgeResId = 80;
        static final int TRANSACTION_getUserInfo = 35;
        static final int TRANSACTION_getUserName = 102;
        static final int TRANSACTION_getUserPropertiesCopy = 36;
        static final int TRANSACTION_getUserRestrictionSource = 47;
        static final int TRANSACTION_getUserRestrictionSources = 48;
        static final int TRANSACTION_getUserRestrictions = 49;
        static final int TRANSACTION_getUserSerialNumber = 45;
        static final int TRANSACTION_getUserStartRealtime = 103;
        static final int TRANSACTION_getUserStatusBarIconResId = 86;
        static final int TRANSACTION_getUserSwitchability = 40;
        static final int TRANSACTION_getUserUnlockRealtime = 104;
        static final int TRANSACTION_getUsers = 22;
        static final int TRANSACTION_getVisibleUsers = 94;
        static final int TRANSACTION_hasBadge = 87;
        static final int TRANSACTION_hasBaseUserRestriction = 50;
        static final int TRANSACTION_hasRestrictedProfiles = 100;
        static final int TRANSACTION_hasUserRestriction = 51;
        static final int TRANSACTION_hasUserRestrictionOnAnyUser = 52;
        static final int TRANSACTION_isAdminUser = 75;
        static final int TRANSACTION_isDemoUser = 74;
        static final int TRANSACTION_isDoubleAppUserExist = 98;
        static final int TRANSACTION_isForegroundUserAdmin = 96;
        static final int TRANSACTION_isHeadlessSystemUserMode = 33;
        static final int TRANSACTION_isPreCreated = 76;
        static final int TRANSACTION_isQuietModeEnabled = 64;
        static final int TRANSACTION_isRestricted = 42;
        static final int TRANSACTION_isSameProfileGroup = 32;
        static final int TRANSACTION_isSettingRestrictedForUser = 53;
        static final int TRANSACTION_isUserForeground = 92;
        static final int TRANSACTION_isUserNameSet = 97;
        static final int TRANSACTION_isUserOfType = 34;
        static final int TRANSACTION_isUserRemoving = 79;
        static final int TRANSACTION_isUserRunning = 91;
        static final int TRANSACTION_isUserSwitcherEnabled = 41;
        static final int TRANSACTION_isUserTypeEnabled = 25;
        static final int TRANSACTION_isUserUnlocked = 90;
        static final int TRANSACTION_isUserUnlockingOrUnlocked = 78;
        static final int TRANSACTION_isUserVisible = 93;
        static final int TRANSACTION_markGuestForDeletion = 62;
        static final int TRANSACTION_preCreateUserWithThrow = 4;
        static final int TRANSACTION_removeUser = 12;
        static final int TRANSACTION_removeUserDelay = 13;
        static final int TRANSACTION_removeUserEvenWhenDisallowed = 14;
        static final int TRANSACTION_removeUserWhenPossible = 61;
        static final int TRANSACTION_requestQuietModeEnabled = 101;
        static final int TRANSACTION_revokeUserAdmin = 10;
        static final int TRANSACTION_setApplicationRestrictions = 56;
        static final int TRANSACTION_setBootUser = 106;
        static final int TRANSACTION_setDefaultGuestRestrictions = 59;
        static final int TRANSACTION_setSeedAccountData = 66;
        static final int TRANSACTION_setUserAccount = 38;
        static final int TRANSACTION_setUserAdmin = 9;
        static final int TRANSACTION_setUserEnabled = 8;
        static final int TRANSACTION_setUserEphemeral = 105;
        static final int TRANSACTION_setUserIcon = 16;
        static final int TRANSACTION_setUserName = 15;
        static final int TRANSACTION_setUserRestriction = 55;
        static final int TRANSACTION_someUserHasAccount = 72;
        static final int TRANSACTION_someUserHasSeedAccount = 71;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IUserManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IUserManager)) {
                return (IUserManager) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "getCredentialOwnerProfile";
                case 2:
                    return "getProfileParentId";
                case 3:
                    return "createUserWithThrow";
                case 4:
                    return "preCreateUserWithThrow";
                case 5:
                    return "createProfileForUserWithThrow";
                case 6:
                    return "createRestrictedProfileWithThrow";
                case 7:
                    return "getPreInstallableSystemPackages";
                case 8:
                    return "setUserEnabled";
                case 9:
                    return "setUserAdmin";
                case 10:
                    return "revokeUserAdmin";
                case 11:
                    return "evictCredentialEncryptionKey";
                case 12:
                    return "removeUser";
                case 13:
                    return "removeUserDelay";
                case 14:
                    return "removeUserEvenWhenDisallowed";
                case 15:
                    return "setUserName";
                case 16:
                    return "setUserIcon";
                case 17:
                    return "getUserIcon";
                case 18:
                    return "getPrimaryUser";
                case 19:
                    return "getMainUserId";
                case 20:
                    return "getCommunalProfileId";
                case 21:
                    return "getPreviousFullUserToEnterForeground";
                case 22:
                    return "getUsers";
                case 23:
                    return "getProfiles";
                case 24:
                    return "getProfileIds";
                case 25:
                    return "isUserTypeEnabled";
                case 26:
                    return "canAddMoreUsersOfType";
                case 27:
                    return "getRemainingCreatableUserCount";
                case 28:
                    return "getRemainingCreatableProfileCount";
                case 29:
                    return "canAddMoreProfilesToUser";
                case 30:
                    return "canAddMoreManagedProfiles";
                case 31:
                    return "getProfileParent";
                case 32:
                    return "isSameProfileGroup";
                case 33:
                    return "isHeadlessSystemUserMode";
                case 34:
                    return "isUserOfType";
                case 35:
                    return "getUserInfo";
                case 36:
                    return "getUserPropertiesCopy";
                case 37:
                    return "getUserAccount";
                case 38:
                    return "setUserAccount";
                case 39:
                    return "getUserCreationTime";
                case 40:
                    return "getUserSwitchability";
                case 41:
                    return "isUserSwitcherEnabled";
                case 42:
                    return "isRestricted";
                case 43:
                    return "canHaveRestrictedProfile";
                case 44:
                    return "canAddPrivateProfile";
                case 45:
                    return "getUserSerialNumber";
                case 46:
                    return "getUserHandle";
                case 47:
                    return "getUserRestrictionSource";
                case 48:
                    return "getUserRestrictionSources";
                case 49:
                    return "getUserRestrictions";
                case 50:
                    return "hasBaseUserRestriction";
                case 51:
                    return "hasUserRestriction";
                case 52:
                    return "hasUserRestrictionOnAnyUser";
                case 53:
                    return "isSettingRestrictedForUser";
                case 54:
                    return "addUserRestrictionsListener";
                case 55:
                    return "setUserRestriction";
                case 56:
                    return "setApplicationRestrictions";
                case 57:
                    return "getApplicationRestrictions";
                case 58:
                    return "getApplicationRestrictionsForUser";
                case 59:
                    return "setDefaultGuestRestrictions";
                case 60:
                    return "getDefaultGuestRestrictions";
                case 61:
                    return "removeUserWhenPossible";
                case 62:
                    return "markGuestForDeletion";
                case 63:
                    return "getGuestUsers";
                case 64:
                    return "isQuietModeEnabled";
                case 65:
                    return "createUserWithAttributes";
                case 66:
                    return "setSeedAccountData";
                case 67:
                    return "getSeedAccountName";
                case 68:
                    return "getSeedAccountType";
                case 69:
                    return "getSeedAccountOptions";
                case 70:
                    return "clearSeedAccountData";
                case 71:
                    return "someUserHasSeedAccount";
                case 72:
                    return "someUserHasAccount";
                case 73:
                    return "getProfileType";
                case 74:
                    return "isDemoUser";
                case 75:
                    return "isAdminUser";
                case 76:
                    return "isPreCreated";
                case 77:
                    return "createProfileForUserEvenWhenDisallowedWithThrow";
                case 78:
                    return "isUserUnlockingOrUnlocked";
                case 79:
                    return "isUserRemoving";
                case 80:
                    return "getUserIconBadgeResId";
                case 81:
                    return "getUserBadgeResId";
                case 82:
                    return "getUserBadgeNoBackgroundResId";
                case 83:
                    return "getUserBadgeLabelResId";
                case 84:
                    return "getUserBadgeColorResId";
                case 85:
                    return "getUserBadgeDarkColorResId";
                case 86:
                    return "getUserStatusBarIconResId";
                case 87:
                    return "hasBadge";
                case 88:
                    return "getProfileLabelResId";
                case 89:
                    return "getProfileAccessibilityLabelResId";
                case 90:
                    return "isUserUnlocked";
                case 91:
                    return "isUserRunning";
                case 92:
                    return "isUserForeground";
                case 93:
                    return "isUserVisible";
                case 94:
                    return "getVisibleUsers";
                case 95:
                    return "getMainDisplayIdAssignedToUser";
                case 96:
                    return "isForegroundUserAdmin";
                case 97:
                    return "isUserNameSet";
                case 98:
                    return "isDoubleAppUserExist";
                case 99:
                    return "getDoubleAppUserId";
                case 100:
                    return "hasRestrictedProfiles";
                case 101:
                    return "requestQuietModeEnabled";
                case 102:
                    return "getUserName";
                case 103:
                    return "getUserStartRealtime";
                case 104:
                    return "getUserUnlockRealtime";
                case 105:
                    return "setUserEphemeral";
                case 106:
                    return "setBootUser";
                case 107:
                    return "getBootUser";
                case 108:
                    return "getProfileIdsExcludingHidden";
                default:
                    return null;
            }
        }

        @Override // android.os.Binder
        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result = getCredentialOwnerProfile(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result2 = getProfileParentId(_arg02);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    String _arg1 = data.readString();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    UserInfo _result3 = createUserWithThrow(_arg03, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    data.enforceNoDataAvail();
                    UserInfo _result4 = preCreateUserWithThrow(_arg04);
                    reply.writeNoException();
                    reply.writeTypedObject(_result4, 1);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    String _arg12 = data.readString();
                    int _arg22 = data.readInt();
                    int _arg3 = data.readInt();
                    String[] _arg4 = data.createStringArray();
                    data.enforceNoDataAvail();
                    UserInfo _result5 = createProfileForUserWithThrow(_arg05, _arg12, _arg22, _arg3, _arg4);
                    reply.writeNoException();
                    reply.writeTypedObject(_result5, 1);
                    return true;
                case 6:
                    String _arg06 = data.readString();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    UserInfo _result6 = createRestrictedProfileWithThrow(_arg06, _arg13);
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 7:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    String[] _result7 = getPreInstallableSystemPackages(_arg07);
                    reply.writeNoException();
                    reply.writeStringArray(_result7);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    data.enforceNoDataAvail();
                    setUserEnabled(_arg08);
                    reply.writeNoException();
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    data.enforceNoDataAvail();
                    setUserAdmin(_arg09);
                    reply.writeNoException();
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    revokeUserAdmin(_arg010);
                    reply.writeNoException();
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    data.enforceNoDataAvail();
                    evictCredentialEncryptionKey(_arg011);
                    reply.writeNoException();
                    return true;
                case 12:
                    int _arg012 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result8 = removeUser(_arg012);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 13:
                    int _arg013 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result9 = removeUserDelay(_arg013);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 14:
                    int _arg014 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result10 = removeUserEvenWhenDisallowed(_arg014);
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 15:
                    int _arg015 = data.readInt();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    setUserName(_arg015, _arg14);
                    reply.writeNoException();
                    return true;
                case 16:
                    int _arg016 = data.readInt();
                    Bitmap _arg15 = (Bitmap) data.readTypedObject(Bitmap.CREATOR);
                    data.enforceNoDataAvail();
                    setUserIcon(_arg016, _arg15);
                    reply.writeNoException();
                    return true;
                case 17:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    ParcelFileDescriptor _result11 = getUserIcon(_arg017);
                    reply.writeNoException();
                    reply.writeTypedObject(_result11, 1);
                    return true;
                case 18:
                    UserInfo _result12 = getPrimaryUser();
                    reply.writeNoException();
                    reply.writeTypedObject(_result12, 1);
                    return true;
                case 19:
                    int _result13 = getMainUserId();
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 20:
                    int _result14 = getCommunalProfileId();
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 21:
                    int _result15 = getPreviousFullUserToEnterForeground();
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 22:
                    boolean _arg018 = data.readBoolean();
                    boolean _arg16 = data.readBoolean();
                    boolean _arg23 = data.readBoolean();
                    data.enforceNoDataAvail();
                    List<UserInfo> _result16 = getUsers(_arg018, _arg16, _arg23);
                    reply.writeNoException();
                    reply.writeTypedList(_result16, 1);
                    return true;
                case 23:
                    int _arg019 = data.readInt();
                    boolean _arg17 = data.readBoolean();
                    data.enforceNoDataAvail();
                    List<UserInfo> _result17 = getProfiles(_arg019, _arg17);
                    reply.writeNoException();
                    reply.writeTypedList(_result17, 1);
                    return true;
                case 24:
                    int _arg020 = data.readInt();
                    boolean _arg18 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int[] _result18 = getProfileIds(_arg020, _arg18);
                    reply.writeNoException();
                    reply.writeIntArray(_result18);
                    return true;
                case 25:
                    String _arg021 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result19 = isUserTypeEnabled(_arg021);
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case 26:
                    String _arg022 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result20 = canAddMoreUsersOfType(_arg022);
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 27:
                    String _arg023 = data.readString();
                    data.enforceNoDataAvail();
                    int _result21 = getRemainingCreatableUserCount(_arg023);
                    reply.writeNoException();
                    reply.writeInt(_result21);
                    return true;
                case 28:
                    String _arg024 = data.readString();
                    int _arg19 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result22 = getRemainingCreatableProfileCount(_arg024, _arg19);
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 29:
                    String _arg025 = data.readString();
                    int _arg110 = data.readInt();
                    boolean _arg24 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result23 = canAddMoreProfilesToUser(_arg025, _arg110, _arg24);
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case 30:
                    int _arg026 = data.readInt();
                    boolean _arg111 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result24 = canAddMoreManagedProfiles(_arg026, _arg111);
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 31:
                    int _arg027 = data.readInt();
                    data.enforceNoDataAvail();
                    UserInfo _result25 = getProfileParent(_arg027);
                    reply.writeNoException();
                    reply.writeTypedObject(_result25, 1);
                    return true;
                case 32:
                    int _arg028 = data.readInt();
                    int _arg112 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result26 = isSameProfileGroup(_arg028, _arg112);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 33:
                    boolean _result27 = isHeadlessSystemUserMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result27);
                    return true;
                case 34:
                    int _arg029 = data.readInt();
                    String _arg113 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result28 = isUserOfType(_arg029, _arg113);
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 35:
                    int _arg030 = data.readInt();
                    data.enforceNoDataAvail();
                    UserInfo _result29 = getUserInfo(_arg030);
                    reply.writeNoException();
                    reply.writeTypedObject(_result29, 1);
                    return true;
                case 36:
                    int _arg031 = data.readInt();
                    data.enforceNoDataAvail();
                    UserProperties _result30 = getUserPropertiesCopy(_arg031);
                    reply.writeNoException();
                    reply.writeTypedObject(_result30, 1);
                    return true;
                case 37:
                    int _arg032 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result31 = getUserAccount(_arg032);
                    reply.writeNoException();
                    reply.writeString(_result31);
                    return true;
                case 38:
                    int _arg033 = data.readInt();
                    String _arg114 = data.readString();
                    data.enforceNoDataAvail();
                    setUserAccount(_arg033, _arg114);
                    reply.writeNoException();
                    return true;
                case 39:
                    int _arg034 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result32 = getUserCreationTime(_arg034);
                    reply.writeNoException();
                    reply.writeLong(_result32);
                    return true;
                case 40:
                    int _arg035 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result33 = getUserSwitchability(_arg035);
                    reply.writeNoException();
                    reply.writeInt(_result33);
                    return true;
                case 41:
                    boolean _arg036 = data.readBoolean();
                    int _arg115 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result34 = isUserSwitcherEnabled(_arg036, _arg115);
                    reply.writeNoException();
                    reply.writeBoolean(_result34);
                    return true;
                case 42:
                    int _arg037 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result35 = isRestricted(_arg037);
                    reply.writeNoException();
                    reply.writeBoolean(_result35);
                    return true;
                case 43:
                    int _arg038 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result36 = canHaveRestrictedProfile(_arg038);
                    reply.writeNoException();
                    reply.writeBoolean(_result36);
                    return true;
                case 44:
                    int _arg039 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result37 = canAddPrivateProfile(_arg039);
                    reply.writeNoException();
                    reply.writeBoolean(_result37);
                    return true;
                case 45:
                    int _arg040 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result38 = getUserSerialNumber(_arg040);
                    reply.writeNoException();
                    reply.writeInt(_result38);
                    return true;
                case 46:
                    int _arg041 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result39 = getUserHandle(_arg041);
                    reply.writeNoException();
                    reply.writeInt(_result39);
                    return true;
                case 47:
                    String _arg042 = data.readString();
                    int _arg116 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result40 = getUserRestrictionSource(_arg042, _arg116);
                    reply.writeNoException();
                    reply.writeInt(_result40);
                    return true;
                case 48:
                    String _arg043 = data.readString();
                    int _arg117 = data.readInt();
                    data.enforceNoDataAvail();
                    List<UserManager.EnforcingUser> _result41 = getUserRestrictionSources(_arg043, _arg117);
                    reply.writeNoException();
                    reply.writeTypedList(_result41, 1);
                    return true;
                case 49:
                    int _arg044 = data.readInt();
                    data.enforceNoDataAvail();
                    Bundle _result42 = getUserRestrictions(_arg044);
                    reply.writeNoException();
                    reply.writeTypedObject(_result42, 1);
                    return true;
                case 50:
                    String _arg045 = data.readString();
                    int _arg118 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result43 = hasBaseUserRestriction(_arg045, _arg118);
                    reply.writeNoException();
                    reply.writeBoolean(_result43);
                    return true;
                case 51:
                    String _arg046 = data.readString();
                    int _arg119 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result44 = hasUserRestriction(_arg046, _arg119);
                    reply.writeNoException();
                    reply.writeBoolean(_result44);
                    return true;
                case 52:
                    String _arg047 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result45 = hasUserRestrictionOnAnyUser(_arg047);
                    reply.writeNoException();
                    reply.writeBoolean(_result45);
                    return true;
                case 53:
                    String _arg048 = data.readString();
                    int _arg120 = data.readInt();
                    String _arg25 = data.readString();
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result46 = isSettingRestrictedForUser(_arg048, _arg120, _arg25, _arg32);
                    reply.writeNoException();
                    reply.writeBoolean(_result46);
                    return true;
                case 54:
                    IUserRestrictionsListener _arg049 = IUserRestrictionsListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    addUserRestrictionsListener(_arg049);
                    reply.writeNoException();
                    return true;
                case 55:
                    String _arg050 = data.readString();
                    boolean _arg121 = data.readBoolean();
                    int _arg26 = data.readInt();
                    data.enforceNoDataAvail();
                    setUserRestriction(_arg050, _arg121, _arg26);
                    reply.writeNoException();
                    return true;
                case 56:
                    String _arg051 = data.readString();
                    Bundle _arg122 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    int _arg27 = data.readInt();
                    data.enforceNoDataAvail();
                    setApplicationRestrictions(_arg051, _arg122, _arg27);
                    reply.writeNoException();
                    return true;
                case 57:
                    String _arg052 = data.readString();
                    data.enforceNoDataAvail();
                    Bundle _result47 = getApplicationRestrictions(_arg052);
                    reply.writeNoException();
                    reply.writeTypedObject(_result47, 1);
                    return true;
                case 58:
                    String _arg053 = data.readString();
                    int _arg123 = data.readInt();
                    data.enforceNoDataAvail();
                    Bundle _result48 = getApplicationRestrictionsForUser(_arg053, _arg123);
                    reply.writeNoException();
                    reply.writeTypedObject(_result48, 1);
                    return true;
                case 59:
                    Bundle _arg054 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    setDefaultGuestRestrictions(_arg054);
                    reply.writeNoException();
                    return true;
                case 60:
                    Bundle _result49 = getDefaultGuestRestrictions();
                    reply.writeNoException();
                    reply.writeTypedObject(_result49, 1);
                    return true;
                case 61:
                    int _arg055 = data.readInt();
                    boolean _arg124 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result50 = removeUserWhenPossible(_arg055, _arg124);
                    reply.writeNoException();
                    reply.writeInt(_result50);
                    return true;
                case 62:
                    int _arg056 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result51 = markGuestForDeletion(_arg056);
                    reply.writeNoException();
                    reply.writeBoolean(_result51);
                    return true;
                case 63:
                    List<UserInfo> _result52 = getGuestUsers();
                    reply.writeNoException();
                    reply.writeTypedList(_result52, 1);
                    return true;
                case 64:
                    int _arg057 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result53 = isQuietModeEnabled(_arg057);
                    reply.writeNoException();
                    reply.writeBoolean(_result53);
                    return true;
                case 65:
                    String _arg058 = data.readString();
                    String _arg125 = data.readString();
                    int _arg28 = data.readInt();
                    Bitmap _arg33 = (Bitmap) data.readTypedObject(Bitmap.CREATOR);
                    String _arg42 = data.readString();
                    String _arg5 = data.readString();
                    PersistableBundle _arg6 = (PersistableBundle) data.readTypedObject(PersistableBundle.CREATOR);
                    data.enforceNoDataAvail();
                    UserHandle _result54 = createUserWithAttributes(_arg058, _arg125, _arg28, _arg33, _arg42, _arg5, _arg6);
                    reply.writeNoException();
                    reply.writeTypedObject(_result54, 1);
                    return true;
                case 66:
                    int _arg059 = data.readInt();
                    String _arg126 = data.readString();
                    String _arg29 = data.readString();
                    PersistableBundle _arg34 = (PersistableBundle) data.readTypedObject(PersistableBundle.CREATOR);
                    boolean _arg43 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSeedAccountData(_arg059, _arg126, _arg29, _arg34, _arg43);
                    reply.writeNoException();
                    return true;
                case 67:
                    int _arg060 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result55 = getSeedAccountName(_arg060);
                    reply.writeNoException();
                    reply.writeString(_result55);
                    return true;
                case 68:
                    int _arg061 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result56 = getSeedAccountType(_arg061);
                    reply.writeNoException();
                    reply.writeString(_result56);
                    return true;
                case 69:
                    int _arg062 = data.readInt();
                    data.enforceNoDataAvail();
                    PersistableBundle _result57 = getSeedAccountOptions(_arg062);
                    reply.writeNoException();
                    reply.writeTypedObject(_result57, 1);
                    return true;
                case 70:
                    int _arg063 = data.readInt();
                    data.enforceNoDataAvail();
                    clearSeedAccountData(_arg063);
                    reply.writeNoException();
                    return true;
                case 71:
                    String _arg064 = data.readString();
                    String _arg127 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result58 = someUserHasSeedAccount(_arg064, _arg127);
                    reply.writeNoException();
                    reply.writeBoolean(_result58);
                    return true;
                case 72:
                    String _arg065 = data.readString();
                    String _arg128 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result59 = someUserHasAccount(_arg065, _arg128);
                    reply.writeNoException();
                    reply.writeBoolean(_result59);
                    return true;
                case 73:
                    int _arg066 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result60 = getProfileType(_arg066);
                    reply.writeNoException();
                    reply.writeString(_result60);
                    return true;
                case 74:
                    int _arg067 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result61 = isDemoUser(_arg067);
                    reply.writeNoException();
                    reply.writeBoolean(_result61);
                    return true;
                case 75:
                    int _arg068 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result62 = isAdminUser(_arg068);
                    reply.writeNoException();
                    reply.writeBoolean(_result62);
                    return true;
                case 76:
                    int _arg069 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result63 = isPreCreated(_arg069);
                    reply.writeNoException();
                    reply.writeBoolean(_result63);
                    return true;
                case 77:
                    String _arg070 = data.readString();
                    String _arg129 = data.readString();
                    int _arg210 = data.readInt();
                    int _arg35 = data.readInt();
                    String[] _arg44 = data.createStringArray();
                    data.enforceNoDataAvail();
                    UserInfo _result64 = createProfileForUserEvenWhenDisallowedWithThrow(_arg070, _arg129, _arg210, _arg35, _arg44);
                    reply.writeNoException();
                    reply.writeTypedObject(_result64, 1);
                    return true;
                case 78:
                    int _arg071 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result65 = isUserUnlockingOrUnlocked(_arg071);
                    reply.writeNoException();
                    reply.writeBoolean(_result65);
                    return true;
                case 79:
                    int _arg072 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result66 = isUserRemoving(_arg072);
                    reply.writeNoException();
                    reply.writeBoolean(_result66);
                    return true;
                case 80:
                    int _arg073 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result67 = getUserIconBadgeResId(_arg073);
                    reply.writeNoException();
                    reply.writeInt(_result67);
                    return true;
                case 81:
                    int _arg074 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result68 = getUserBadgeResId(_arg074);
                    reply.writeNoException();
                    reply.writeInt(_result68);
                    return true;
                case 82:
                    int _arg075 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result69 = getUserBadgeNoBackgroundResId(_arg075);
                    reply.writeNoException();
                    reply.writeInt(_result69);
                    return true;
                case 83:
                    int _arg076 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result70 = getUserBadgeLabelResId(_arg076);
                    reply.writeNoException();
                    reply.writeInt(_result70);
                    return true;
                case 84:
                    int _arg077 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result71 = getUserBadgeColorResId(_arg077);
                    reply.writeNoException();
                    reply.writeInt(_result71);
                    return true;
                case 85:
                    int _arg078 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result72 = getUserBadgeDarkColorResId(_arg078);
                    reply.writeNoException();
                    reply.writeInt(_result72);
                    return true;
                case 86:
                    int _arg079 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result73 = getUserStatusBarIconResId(_arg079);
                    reply.writeNoException();
                    reply.writeInt(_result73);
                    return true;
                case 87:
                    int _arg080 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result74 = hasBadge(_arg080);
                    reply.writeNoException();
                    reply.writeBoolean(_result74);
                    return true;
                case 88:
                    int _arg081 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result75 = getProfileLabelResId(_arg081);
                    reply.writeNoException();
                    reply.writeInt(_result75);
                    return true;
                case 89:
                    int _arg082 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result76 = getProfileAccessibilityLabelResId(_arg082);
                    reply.writeNoException();
                    reply.writeInt(_result76);
                    return true;
                case 90:
                    int _arg083 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result77 = isUserUnlocked(_arg083);
                    reply.writeNoException();
                    reply.writeBoolean(_result77);
                    return true;
                case 91:
                    int _arg084 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result78 = isUserRunning(_arg084);
                    reply.writeNoException();
                    reply.writeBoolean(_result78);
                    return true;
                case 92:
                    int _arg085 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result79 = isUserForeground(_arg085);
                    reply.writeNoException();
                    reply.writeBoolean(_result79);
                    return true;
                case 93:
                    int _arg086 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result80 = isUserVisible(_arg086);
                    reply.writeNoException();
                    reply.writeBoolean(_result80);
                    return true;
                case 94:
                    int[] _result81 = getVisibleUsers();
                    reply.writeNoException();
                    reply.writeIntArray(_result81);
                    return true;
                case 95:
                    int _result82 = getMainDisplayIdAssignedToUser();
                    reply.writeNoException();
                    reply.writeInt(_result82);
                    return true;
                case 96:
                    boolean _result83 = isForegroundUserAdmin();
                    reply.writeNoException();
                    reply.writeBoolean(_result83);
                    return true;
                case 97:
                    int _arg087 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result84 = isUserNameSet(_arg087);
                    reply.writeNoException();
                    reply.writeBoolean(_result84);
                    return true;
                case 98:
                    boolean _result85 = isDoubleAppUserExist();
                    reply.writeNoException();
                    reply.writeBoolean(_result85);
                    return true;
                case 99:
                    int _result86 = getDoubleAppUserId();
                    reply.writeNoException();
                    reply.writeInt(_result86);
                    return true;
                case 100:
                    int _arg088 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result87 = hasRestrictedProfiles(_arg088);
                    reply.writeNoException();
                    reply.writeBoolean(_result87);
                    return true;
                case 101:
                    String _arg089 = data.readString();
                    boolean _arg130 = data.readBoolean();
                    int _arg211 = data.readInt();
                    IntentSender _arg36 = (IntentSender) data.readTypedObject(IntentSender.CREATOR);
                    int _arg45 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result88 = requestQuietModeEnabled(_arg089, _arg130, _arg211, _arg36, _arg45);
                    reply.writeNoException();
                    reply.writeBoolean(_result88);
                    return true;
                case 102:
                    String _result89 = getUserName();
                    reply.writeNoException();
                    reply.writeString(_result89);
                    return true;
                case 103:
                    long _result90 = getUserStartRealtime();
                    reply.writeNoException();
                    reply.writeLong(_result90);
                    return true;
                case 104:
                    long _result91 = getUserUnlockRealtime();
                    reply.writeNoException();
                    reply.writeLong(_result91);
                    return true;
                case 105:
                    int _arg090 = data.readInt();
                    boolean _arg131 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result92 = setUserEphemeral(_arg090, _arg131);
                    reply.writeNoException();
                    reply.writeBoolean(_result92);
                    return true;
                case 106:
                    int _arg091 = data.readInt();
                    data.enforceNoDataAvail();
                    setBootUser(_arg091);
                    reply.writeNoException();
                    return true;
                case 107:
                    int _result93 = getBootUser();
                    reply.writeNoException();
                    reply.writeInt(_result93);
                    return true;
                case 108:
                    int _arg092 = data.readInt();
                    boolean _arg132 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int[] _result94 = getProfileIdsExcludingHidden(_arg092, _arg132);
                    reply.writeNoException();
                    reply.writeIntArray(_result94);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IUserManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.os.IUserManager
            public int getCredentialOwnerProfile(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getProfileParentId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public UserInfo createUserWithThrow(String name, String userType, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(userType);
                    _data.writeInt(flags);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public UserInfo preCreateUserWithThrow(String userType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(userType);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public UserInfo createProfileForUserWithThrow(String name, String userType, int flags, int userId, String[] disallowedPackages) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(userType);
                    _data.writeInt(flags);
                    _data.writeInt(userId);
                    _data.writeStringArray(disallowedPackages);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public UserInfo createRestrictedProfileWithThrow(String name, int parentUserHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeInt(parentUserHandle);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public String[] getPreInstallableSystemPackages(String userType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(userType);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void setUserEnabled(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void setUserAdmin(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void revokeUserAdmin(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void evictCredentialEncryptionKey(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean removeUser(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean removeUserDelay(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean removeUserEvenWhenDisallowed(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void setUserName(int userId, String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(name);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void setUserIcon(int userId, Bitmap icon) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeTypedObject(icon, 0);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public ParcelFileDescriptor getUserIcon(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _reply.readTypedObject(ParcelFileDescriptor.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public UserInfo getPrimaryUser() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getMainUserId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getCommunalProfileId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getPreviousFullUserToEnterForeground() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public List<UserInfo> getUsers(boolean excludePartial, boolean excludeDying, boolean excludePreCreated) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(excludePartial);
                    _data.writeBoolean(excludeDying);
                    _data.writeBoolean(excludePreCreated);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    List<UserInfo> _result = _reply.createTypedArrayList(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public List<UserInfo> getProfiles(int userId, boolean enabledOnly) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeBoolean(enabledOnly);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    List<UserInfo> _result = _reply.createTypedArrayList(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int[] getProfileIds(int userId, boolean enabledOnly) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeBoolean(enabledOnly);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isUserTypeEnabled(String userType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(userType);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean canAddMoreUsersOfType(String userType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(userType);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getRemainingCreatableUserCount(String userType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(userType);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getRemainingCreatableProfileCount(String userType, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(userType);
                    _data.writeInt(userId);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean canAddMoreProfilesToUser(String userType, int userId, boolean allowedToRemoveOne) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(userType);
                    _data.writeInt(userId);
                    _data.writeBoolean(allowedToRemoveOne);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean canAddMoreManagedProfiles(int userId, boolean allowedToRemoveOne) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeBoolean(allowedToRemoveOne);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public UserInfo getProfileParent(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isSameProfileGroup(int userId, int otherUserHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeInt(otherUserHandle);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isHeadlessSystemUserMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isUserOfType(int userId, String userType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(userType);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public UserInfo getUserInfo(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public UserProperties getUserPropertiesCopy(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    UserProperties _result = (UserProperties) _reply.readTypedObject(UserProperties.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public String getUserAccount(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void setUserAccount(int userId, String accountName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(accountName);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public long getUserCreationTime(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getUserSwitchability(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isUserSwitcherEnabled(boolean showEvenIfNotActionable, int mUserId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(showEvenIfNotActionable);
                    _data.writeInt(mUserId);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isRestricted(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean canHaveRestrictedProfile(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean canAddPrivateProfile(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getUserSerialNumber(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getUserHandle(int userSerialNumber) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userSerialNumber);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getUserRestrictionSource(String restrictionKey, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(restrictionKey);
                    _data.writeInt(userId);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public List<UserManager.EnforcingUser> getUserRestrictionSources(String restrictionKey, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(restrictionKey);
                    _data.writeInt(userId);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    List<UserManager.EnforcingUser> _result = _reply.createTypedArrayList(UserManager.EnforcingUser.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public Bundle getUserRestrictions(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean hasBaseUserRestriction(String restrictionKey, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(restrictionKey);
                    _data.writeInt(userId);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean hasUserRestriction(String restrictionKey, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(restrictionKey);
                    _data.writeInt(userId);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean hasUserRestrictionOnAnyUser(String restrictionKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(restrictionKey);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isSettingRestrictedForUser(String setting, int userId, String value, int callingUid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(setting);
                    _data.writeInt(userId);
                    _data.writeString(value);
                    _data.writeInt(callingUid);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void addUserRestrictionsListener(IUserRestrictionsListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void setUserRestriction(String key, boolean value, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeBoolean(value);
                    _data.writeInt(userId);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void setApplicationRestrictions(String packageName, Bundle restrictions, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeTypedObject(restrictions, 0);
                    _data.writeInt(userId);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public Bundle getApplicationRestrictions(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public Bundle getApplicationRestrictionsForUser(String packageName, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void setDefaultGuestRestrictions(Bundle restrictions) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(restrictions, 0);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public Bundle getDefaultGuestRestrictions() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int removeUserWhenPossible(int userId, boolean overrideDevicePolicy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeBoolean(overrideDevicePolicy);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean markGuestForDeletion(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public List<UserInfo> getGuestUsers() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    List<UserInfo> _result = _reply.createTypedArrayList(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isQuietModeEnabled(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public UserHandle createUserWithAttributes(String userName, String userType, int flags, Bitmap userIcon, String accountName, String accountType, PersistableBundle accountOptions) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(userName);
                    _data.writeString(userType);
                    _data.writeInt(flags);
                    _data.writeTypedObject(userIcon, 0);
                    _data.writeString(accountName);
                    _data.writeString(accountType);
                    _data.writeTypedObject(accountOptions, 0);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                    UserHandle _result = (UserHandle) _reply.readTypedObject(UserHandle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void setSeedAccountData(int userId, String accountName, String accountType, PersistableBundle accountOptions, boolean persist) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(accountName);
                    _data.writeString(accountType);
                    _data.writeTypedObject(accountOptions, 0);
                    _data.writeBoolean(persist);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public String getSeedAccountName(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public String getSeedAccountType(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public PersistableBundle getSeedAccountOptions(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                    PersistableBundle _result = (PersistableBundle) _reply.readTypedObject(PersistableBundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void clearSeedAccountData(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean someUserHasSeedAccount(String accountName, String accountType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(accountName);
                    _data.writeString(accountType);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean someUserHasAccount(String accountName, String accountType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(accountName);
                    _data.writeString(accountType);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public String getProfileType(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isDemoUser(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isAdminUser(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isPreCreated(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public UserInfo createProfileForUserEvenWhenDisallowedWithThrow(String name, String userType, int flags, int userId, String[] disallowedPackages) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(userType);
                    _data.writeInt(flags);
                    _data.writeInt(userId);
                    _data.writeStringArray(disallowedPackages);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isUserUnlockingOrUnlocked(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isUserRemoving(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getUserIconBadgeResId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getUserBadgeResId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getUserBadgeNoBackgroundResId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getUserBadgeLabelResId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getUserBadgeColorResId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getUserBadgeDarkColorResId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getUserStatusBarIconResId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean hasBadge(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getProfileLabelResId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getProfileAccessibilityLabelResId(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isUserUnlocked(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isUserRunning(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isUserForeground(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isUserVisible(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int[] getVisibleUsers() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getMainDisplayIdAssignedToUser() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isForegroundUserAdmin() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isUserNameSet(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean isDoubleAppUserExist() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getDoubleAppUserId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean hasRestrictedProfiles(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean requestQuietModeEnabled(String callingPackage, boolean enableQuietMode, int userId, IntentSender target, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    _data.writeBoolean(enableQuietMode);
                    _data.writeInt(userId);
                    _data.writeTypedObject(target, 0);
                    _data.writeInt(flags);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public String getUserName() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(102, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public long getUserStartRealtime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public long getUserUnlockRealtime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(104, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public boolean setUserEphemeral(int userId, boolean enableEphemeral) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeBoolean(enableEphemeral);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public void setBootUser(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(106, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int getBootUser() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(107, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IUserManager
            public int[] getProfileIdsExcludingHidden(int userId, boolean enabledOnly) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeBoolean(enabledOnly);
                    this.mRemote.transact(108, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 107;
        }
    }
}
