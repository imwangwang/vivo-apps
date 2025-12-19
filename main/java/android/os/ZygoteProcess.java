package android.os;

import android.app.ActivityThread;
import android.content.pm.ApplicationInfo;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.os.Process;
import android.provider.DeviceConfig;
import android.telephony.ModemStatusTracker;
import android.util.Log;
import android.util.Pair;
import android.util.Slog;
import com.android.internal.os.Zygote;
import com.android.internal.os.ZygoteConfig;
import com.vivo.adapter.FrameworkAdapterFactory;
import com.vivo.adapter.internal.os.AbsZygoteConfigAdapter;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import vivo.app.VivoFrameworkFactory;

/* loaded from: classes3.dex */
public class ZygoteProcess {
    private static final String LOG_TAG = "ZygoteProcess";
    private static final int ZYGOTE_CONNECT_RETRY_DELAY_MS = 50;
    private static final int ZYGOTE_CONNECT_TIMEOUT_MS = 60000;
    static final int ZYGOTE_RETRY_MILLIS = 500;
    private List<String> mApiDenylistExemptions;
    private int mHiddenApiAccessLogSampleRate;
    private int mHiddenApiAccessStatslogSampleRate;
    private boolean mIsFirstPropCheck;
    private long mLastPropCheckTimestamp;
    private final Object mLock;
    private DeviceConfig.OnPropertiesChangedListener mOnZygoteSecondarySocketChangeListener;
    private boolean mUsapPoolEnabled;
    private final LocalSocketAddress mUsapPoolSecondarySocketAddress;
    private final LocalSocketAddress mUsapPoolSocketAddress;
    private final boolean mUsapPoolSupported;
    private final LocalSocketAddress mUsapPoolTertiarySocketAddress;
    private final LocalSocketAddress mUsapPoolThirdSocketAddress;
    private final int mUseZygoteThird;
    private AbsZygoteConfigAdapter mZygoteConfigAdapter;
    private final LocalSocketAddress mZygoteSecondarySocketAddress;
    private final LocalSocketAddress mZygoteSocketAddress;
    private final LocalSocketAddress mZygoteTertiarySocketAddress;
    private final LocalSocketAddress mZygoteThirdSocketAddress;
    private LocalSocketAddress mZygoteV64SocketAddress;
    private ZygoteState primaryZygoteState;
    private ZygoteState secondaryZygoteState;
    private ZygoteState tertiaryZygoteState;
    private final String[] thirdZygoteAppList;
    private ZygoteState thirdZygoteState;
    private ZygoteState zygoteV64State;
    static String mNiceName = null;
    private static final String[] INVALID_USAP_FLAGS = {"--query-abi-list", "--get-pid", "--preload-default", "--preload-package", "--preload-app", "--start-child-zygote", "--set-api-denylist-exemptions", "--hidden-api-log-sampling-rate", "--hidden-api-statslog-sampling-rate", "--invoke-with"};
    public static final HashSet<String> VIVO_USE_ART2_APP_LIST = new HashSet<String>() { // from class: android.os.ZygoteProcess.1
        {
            add("cn.gov.tax.its");
            add("com.cdb.sla");
            add("com.neusoft.tax");
            add("com.wondertek.ahPalm10000");
            add("com.hanweb.android.hebeijishiban.activity");
            add("com.neusoft.smartcity.henan");
            add("com.shinemo.qoffice.zjcc");
            add("com.forms");
            add("com.sxnxs.mbank");
            add("com.qhrc.mbank");
            add("com.csii.newfd");
            add("com.sxnxs.mctBank");
            add("cn.wzbank.mobilebank");
            add("com.djbx.app");
            add("cn.com.csshop");
        }
    };

    public ZygoteProcess() {
        this.mUseZygoteThird = Zygote.getConfigurationPropertyInt("ro.vivo.support.thp_pool", 0);
        this.thirdZygoteAppList = new String[]{"com.antutu", "com.primatelabs.geekbench", "com.sy.hdqy.vivo", "com.wmcj.zsyj.vivo", "com.shenghe.wzzs.vivo", "com.jf.sgzdz.cc", "com.blackwings.sgzdz.vivo", "com.tencent.tmgp.wuxia", "com.shenghe.wzcq.vivo", "com.weiqi99.www", "com.k9.game1060", "com.nasanx.jiojs.twlyx"};
        this.mLock = new Object();
        this.mApiDenylistExemptions = Collections.emptyList();
        this.mUsapPoolEnabled = false;
        this.mIsFirstPropCheck = true;
        this.mLastPropCheckTimestamp = 0L;
        this.mZygoteSocketAddress = new LocalSocketAddress(Zygote.PRIMARY_SOCKET_NAME, LocalSocketAddress.Namespace.RESERVED);
        this.mZygoteSecondarySocketAddress = new LocalSocketAddress(Zygote.SECONDARY_SOCKET_NAME, LocalSocketAddress.Namespace.RESERVED);
        this.mZygoteThirdSocketAddress = new LocalSocketAddress(Zygote.THIRD_SOCKET_NAME, LocalSocketAddress.Namespace.RESERVED);
        this.mUsapPoolSocketAddress = new LocalSocketAddress(Zygote.USAP_POOL_PRIMARY_SOCKET_NAME, LocalSocketAddress.Namespace.RESERVED);
        this.mUsapPoolSecondarySocketAddress = new LocalSocketAddress(Zygote.USAP_POOL_SECONDARY_SOCKET_NAME, LocalSocketAddress.Namespace.RESERVED);
        if (FrameworkAdapterFactory.getFrameworkAdapterFactory() != null) {
            this.mZygoteConfigAdapter = FrameworkAdapterFactory.getFrameworkAdapterFactory().getZygoteConfigAdapter();
        }
        if (this.mZygoteConfigAdapter != null && this.mZygoteConfigAdapter.isApp32BoostEnabled()) {
            this.mZygoteTertiarySocketAddress = new LocalSocketAddress(Zygote.TERTIARY_SOCKET_NAME, LocalSocketAddress.Namespace.RESERVED);
            this.mUsapPoolTertiarySocketAddress = new LocalSocketAddress(Zygote.USAP_POOL_TERTIARY_SOCKET_NAME, LocalSocketAddress.Namespace.RESERVED);
        } else {
            this.mZygoteTertiarySocketAddress = null;
            this.mUsapPoolTertiarySocketAddress = null;
        }
        this.mUsapPoolThirdSocketAddress = new LocalSocketAddress(Zygote.USAP_POOL_THIRD_SOCKET_NAME, LocalSocketAddress.Namespace.RESERVED);
        this.mUsapPoolSupported = true;
    }

    public ZygoteProcess(LocalSocketAddress primarySocketAddress, LocalSocketAddress secondarySocketAddress, LocalSocketAddress thirdSocketAddress) {
        this.mUseZygoteThird = Zygote.getConfigurationPropertyInt("ro.vivo.support.thp_pool", 0);
        this.thirdZygoteAppList = new String[]{"com.antutu", "com.primatelabs.geekbench", "com.sy.hdqy.vivo", "com.wmcj.zsyj.vivo", "com.shenghe.wzzs.vivo", "com.jf.sgzdz.cc", "com.blackwings.sgzdz.vivo", "com.tencent.tmgp.wuxia", "com.shenghe.wzcq.vivo", "com.weiqi99.www", "com.k9.game1060", "com.nasanx.jiojs.twlyx"};
        this.mLock = new Object();
        this.mApiDenylistExemptions = Collections.emptyList();
        this.mUsapPoolEnabled = false;
        this.mIsFirstPropCheck = true;
        this.mLastPropCheckTimestamp = 0L;
        this.mZygoteSocketAddress = primarySocketAddress;
        this.mZygoteSecondarySocketAddress = secondarySocketAddress;
        this.mZygoteThirdSocketAddress = thirdSocketAddress;
        this.mUsapPoolSocketAddress = null;
        this.mUsapPoolSecondarySocketAddress = null;
        this.mUsapPoolThirdSocketAddress = null;
        this.mUsapPoolSupported = false;
        this.mZygoteTertiarySocketAddress = null;
        this.mUsapPoolTertiarySocketAddress = null;
    }

    public LocalSocketAddress getPrimarySocketAddress() {
        return this.mZygoteSocketAddress;
    }

    private static class ZygoteState implements AutoCloseable {
        private final List<String> mAbiList;
        private boolean mClosed;
        final LocalSocketAddress mUsapSocketAddress;
        final DataInputStream mZygoteInputStream;
        final BufferedWriter mZygoteOutputWriter;
        private final LocalSocket mZygoteSessionSocket;
        final LocalSocketAddress mZygoteSocketAddress;

        private ZygoteState(LocalSocketAddress zygoteSocketAddress, LocalSocketAddress usapSocketAddress, LocalSocket zygoteSessionSocket, DataInputStream zygoteInputStream, BufferedWriter zygoteOutputWriter, List<String> abiList) {
            this.mZygoteSocketAddress = zygoteSocketAddress;
            this.mUsapSocketAddress = usapSocketAddress;
            this.mZygoteSessionSocket = zygoteSessionSocket;
            this.mZygoteInputStream = zygoteInputStream;
            this.mZygoteOutputWriter = zygoteOutputWriter;
            this.mAbiList = abiList;
        }

        static ZygoteState connect(LocalSocketAddress zygoteSocketAddress, LocalSocketAddress usapSocketAddress) throws IOException {
            LocalSocket zygoteSessionSocket = new LocalSocket();
            if (zygoteSocketAddress == null) {
                throw new IllegalArgumentException("zygoteSocketAddress can't be null");
            }
            try {
                zygoteSessionSocket.connect(zygoteSocketAddress);
                DataInputStream zygoteInputStream = new DataInputStream(zygoteSessionSocket.getInputStream());
                BufferedWriter zygoteOutputWriter = new BufferedWriter(new OutputStreamWriter(zygoteSessionSocket.getOutputStream()), 256);
                return new ZygoteState(zygoteSocketAddress, usapSocketAddress, zygoteSessionSocket, zygoteInputStream, zygoteOutputWriter, ZygoteProcess.getAbiList(zygoteOutputWriter, zygoteInputStream));
            } catch (IOException ex) {
                try {
                    zygoteSessionSocket.close();
                } catch (IOException e) {
                }
                throw ex;
            }
        }

        LocalSocket getUsapSessionSocket() throws IOException {
            LocalSocket usapSessionSocket = new LocalSocket();
            usapSessionSocket.connect(this.mUsapSocketAddress);
            return usapSessionSocket;
        }

        boolean matches(String abi) {
            return this.mAbiList.contains(abi);
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            try {
                this.mZygoteSessionSocket.close();
            } catch (IOException ex) {
                Log.e(ZygoteProcess.LOG_TAG, "I/O exception on routine close", ex);
            }
            this.mClosed = true;
        }

        boolean isClosed() {
            return this.mClosed;
        }
    }

    public final Process.ProcessStartResult start(String processClass, String niceName, int uid, int gid, int[] gids, int runtimeFlags, int mountExternal, int targetSdkVersion, String seInfo, String abi, String instructionSet, String appDataDir, String invokeWith, String packageName, int zygotePolicyFlags, boolean isTopApp, long[] disabledCompatChanges, Map<String, Pair<String, Long>> pkgDataInfoMap, Map<String, Pair<String, Long>> allowlistedDataInfoList, boolean bindMountAppsData, boolean bindMountAppStorageDirs, boolean bindOverrideSysprops, String[] zygoteArgs) throws IOException {
        if (fetchUsapPoolEnabledPropWithMinInterval()) {
            informZygotesOfUsapPoolStatus();
        }
        try {
            return startViaZygote(processClass, niceName, uid, gid, gids, runtimeFlags, mountExternal, targetSdkVersion, seInfo, abi, instructionSet, appDataDir, invokeWith, false, packageName, zygotePolicyFlags, isTopApp, disabledCompatChanges, pkgDataInfoMap, allowlistedDataInfoList, bindMountAppsData, bindMountAppStorageDirs, bindOverrideSysprops, zygoteArgs);
        } catch (ZygoteStartFailedEx ex) {
            Log.e(LOG_TAG, "Starting VM process through Zygote failed");
            throw new RuntimeException("Starting VM process through Zygote failed", ex);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<String> getAbiList(BufferedWriter writer, DataInputStream inputStream) throws IOException {
        writer.write(ModemStatusTracker.MODEM_RESET_ENABLE);
        writer.newLine();
        writer.write("--query-abi-list");
        writer.newLine();
        writer.flush();
        int numBytes = inputStream.readInt();
        byte[] bytes = new byte[numBytes];
        inputStream.readFully(bytes);
        String rawList = new String(bytes, StandardCharsets.US_ASCII);
        return Arrays.asList(rawList.split(","));
    }

    private Process.ProcessStartResult zygoteSendArgsAndGetResult(ZygoteState zygoteState, int zygotePolicyFlags, ArrayList<String> args) throws ZygoteStartFailedEx {
        Iterator<String> it = args.iterator();
        while (it.hasNext()) {
            String arg = it.next();
            if (arg.indexOf(10) >= 0) {
                throw new ZygoteStartFailedEx("Embedded newlines not allowed");
            }
            if (arg.indexOf(13) >= 0) {
                throw new ZygoteStartFailedEx("Embedded carriage returns not allowed");
            }
            if (arg.indexOf(0) >= 0) {
                throw new ZygoteStartFailedEx("Embedded nulls not allowed");
            }
        }
        String msgStr = args.size() + "\n" + String.join("\n", args) + "\n";
        if (zygoteState.mZygoteSocketAddress != this.mZygoteTertiarySocketAddress && zygoteState.mZygoteSocketAddress != this.mZygoteThirdSocketAddress && zygoteState.mZygoteSocketAddress != this.mZygoteV64SocketAddress && zygoteState.mZygoteSocketAddress != this.mZygoteSecondarySocketAddress && shouldAttemptUsapLaunch(zygotePolicyFlags, args)) {
            try {
                return attemptUsapSendArgsAndGetResult(zygoteState, msgStr);
            } catch (IOException ex) {
                Log.e(LOG_TAG, "IO Exception while communicating with USAP pool - " + ex.getMessage());
            }
        }
        return attemptZygoteSendArgsAndGetResult(zygoteState, msgStr);
    }

    private Process.ProcessStartResult attemptZygoteSendArgsAndGetResult(ZygoteState zygoteState, String msgStr) throws ZygoteStartFailedEx, IOException {
        try {
            BufferedWriter zygoteWriter = zygoteState.mZygoteOutputWriter;
            DataInputStream zygoteInputStream = zygoteState.mZygoteInputStream;
            zygoteWriter.write(msgStr);
            zygoteWriter.flush();
            Process.ProcessStartResult result = new Process.ProcessStartResult();
            result.pid = zygoteInputStream.readInt();
            result.usingWrapper = zygoteInputStream.readBoolean();
            if (result.pid < 0) {
                throw new ZygoteStartFailedEx("fork() failed");
            }
            return result;
        } catch (IOException ex) {
            zygoteState.close();
            Log.e(LOG_TAG, "IO Exception while communicating with Zygote - " + ex.toString());
            throw new ZygoteStartFailedEx(ex);
        }
    }

    private Process.ProcessStartResult attemptUsapSendArgsAndGetResult(ZygoteState zygoteState, String msgStr) throws ZygoteStartFailedEx, IOException {
        LocalSocket usapSessionSocket = zygoteState.getUsapSessionSocket();
        try {
            BufferedWriter usapWriter = new BufferedWriter(new OutputStreamWriter(usapSessionSocket.getOutputStream()), 256);
            DataInputStream usapReader = new DataInputStream(usapSessionSocket.getInputStream());
            usapWriter.write(msgStr);
            usapWriter.flush();
            Process.ProcessStartResult result = new Process.ProcessStartResult();
            result.pid = usapReader.readInt();
            result.usingWrapper = false;
            if (result.pid < 0) {
                throw new ZygoteStartFailedEx("USAP specialization failed");
            }
            if (usapSessionSocket != null) {
                usapSessionSocket.close();
            }
            return result;
        } catch (Throwable th) {
            if (usapSessionSocket != null) {
                try {
                    usapSessionSocket.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private boolean isUseArt2(String packageName) {
        boolean isTheAppUseArt2 = false;
        try {
            if (VivoFrameworkFactory.getFrameworkFactoryImpl() == null) {
                return false;
            }
            isTheAppUseArt2 = VivoFrameworkFactory.getFrameworkFactoryImpl().getSystemDefenceManager().isUseArt2(packageName);
            Log.d(LOG_TAG, "isTheAppUseArt2=" + isTheAppUseArt2 + " packageName=" + packageName);
            return isTheAppUseArt2;
        } catch (Exception e) {
            return isTheAppUseArt2;
        }
    }

    private boolean shouldAttemptUsapLaunch(int zygotePolicyFlags, ArrayList<String> args) {
        return this.mUsapPoolSupported && this.mUsapPoolEnabled && policySpecifiesUsapPoolLaunch(zygotePolicyFlags) && commandSupportedByUsap(args);
    }

    private static boolean policySpecifiesUsapPoolLaunch(int zygotePolicyFlags) {
        return (zygotePolicyFlags & 5) == 1;
    }

    private static boolean commandSupportedByUsap(ArrayList<String> args) {
        Iterator<String> it = args.iterator();
        while (it.hasNext()) {
            String flag = it.next();
            for (String badFlag : INVALID_USAP_FLAGS) {
                if (flag.startsWith(badFlag)) {
                    return false;
                }
            }
            if (flag.startsWith("--nice-name=") && Zygote.getWrapProperty(flag.substring(12)) != null) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x02c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.os.Process.ProcessStartResult startViaZygote(java.lang.String r20, java.lang.String r21, int r22, int r23, int[] r24, int r25, int r26, int r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, boolean r33, java.lang.String r34, int r35, boolean r36, long[] r37, java.util.Map<java.lang.String, android.util.Pair<java.lang.String, java.lang.Long>> r38, java.util.Map<java.lang.String, android.util.Pair<java.lang.String, java.lang.Long>> r39, boolean r40, boolean r41, boolean r42, java.lang.String[] r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 904
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.os.ZygoteProcess.startViaZygote(java.lang.String, java.lang.String, int, int, int[], int, int, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, int, boolean, long[], java.util.Map, java.util.Map, boolean, boolean, boolean, java.lang.String[]):android.os.Process$ProcessStartResult");
    }

    private boolean fetchUsapPoolEnabledProp() {
        boolean origVal = this.mUsapPoolEnabled;
        this.mUsapPoolEnabled = ZygoteConfig.getBool(ZygoteConfig.USAP_POOL_ENABLED, false);
        boolean valueChanged = origVal != this.mUsapPoolEnabled;
        if (valueChanged) {
            Log.i(LOG_TAG, "usapPoolEnabled = " + this.mUsapPoolEnabled);
        }
        return valueChanged;
    }

    private boolean fetchUsapPoolEnabledPropWithMinInterval() {
        if (!this.mUsapPoolSupported) {
            return false;
        }
        long currentTimestamp = SystemClock.elapsedRealtime();
        if (!this.mIsFirstPropCheck && currentTimestamp - this.mLastPropCheckTimestamp < 60000) {
            return false;
        }
        this.mIsFirstPropCheck = false;
        this.mLastPropCheckTimestamp = currentTimestamp;
        return fetchUsapPoolEnabledProp();
    }

    public void close() {
        if (this.primaryZygoteState != null) {
            this.primaryZygoteState.close();
        }
        if (this.secondaryZygoteState != null) {
            this.secondaryZygoteState.close();
        }
        if (this.thirdZygoteState != null) {
            this.thirdZygoteState.close();
        }
        if (this.zygoteV64State != null) {
            this.zygoteV64State.close();
        }
        if (this.tertiaryZygoteState != null) {
            this.tertiaryZygoteState.close();
        }
    }

    public void establishZygoteConnectionForAbi(String abi) {
        try {
            synchronized (this.mLock) {
                openZygoteSocketIfNeeded(abi);
            }
        } catch (ZygoteStartFailedEx ex) {
            throw new RuntimeException("Unable to connect to zygote for abi: " + abi, ex);
        }
    }

    public int getZygotePid(String abi) {
        int i;
        try {
            synchronized (this.mLock) {
                ZygoteState state = openZygoteSocketIfNeeded(abi);
                state.mZygoteOutputWriter.write(ModemStatusTracker.MODEM_RESET_ENABLE);
                state.mZygoteOutputWriter.newLine();
                state.mZygoteOutputWriter.write("--get-pid");
                state.mZygoteOutputWriter.newLine();
                state.mZygoteOutputWriter.flush();
                int numBytes = state.mZygoteInputStream.readInt();
                byte[] bytes = new byte[numBytes];
                state.mZygoteInputStream.readFully(bytes);
                i = Integer.parseInt(new String(bytes, StandardCharsets.US_ASCII));
            }
            return i;
        } catch (Exception ex) {
            throw new RuntimeException("Failure retrieving pid", ex);
        }
    }

    public void bootCompleted() {
        if (this.mZygoteConfigAdapter != null && this.mZygoteConfigAdapter.isApp32BoostEnabled()) {
            bootCompletedForTertiaryZygote();
        }
        if (Build.SUPPORTED_32_BIT_ABIS.length > 0 && !Build.MTK_HBT_ON_64BIT_ONLY_CHIP) {
            bootCompleted(Build.SUPPORTED_32_BIT_ABIS[0]);
            registerZygoteSecondarySocketChangeObserver();
        }
        if (Build.SUPPORTED_64_BIT_ABIS.length > 0) {
            bootCompleted(Build.SUPPORTED_64_BIT_ABIS[0]);
        }
    }

    private void bootCompleted(String abi) {
        try {
            synchronized (this.mLock) {
                ZygoteState state = openZygoteSocketIfNeeded(abi);
                state.mZygoteOutputWriter.write("1\n--boot-completed\n");
                state.mZygoteOutputWriter.flush();
                state.mZygoteInputStream.readInt();
            }
        } catch (Exception ex) {
            throw new RuntimeException("Failed to inform zygote of boot_completed", ex);
        }
    }

    private void bootCompletedForTertiaryZygote() {
        try {
            synchronized (this.mLock) {
                attemptConnectionToTertiaryZygote();
                this.tertiaryZygoteState.mZygoteOutputWriter.write("1\n--boot-completed\n");
                this.tertiaryZygoteState.mZygoteOutputWriter.flush();
                this.tertiaryZygoteState.mZygoteInputStream.readInt();
            }
        } catch (Exception e) {
            Log.w(LOG_TAG, "Failed to inform zygote_tertiary of boot_completed");
        }
    }

    private void registerZygoteSecondarySocketChangeObserver() {
        this.mOnZygoteSecondarySocketChangeListener = new DeviceConfig.OnPropertiesChangedListener() { // from class: android.os.ZygoteProcess$$ExternalSyntheticLambda0
            public final void onPropertiesChanged(DeviceConfig.Properties properties) {
                this.f$0.lambda$registerZygoteSecondarySocketChangeObserver$0(properties);
            }
        };
        DeviceConfig.addOnPropertiesChangedListener("vendor_system_native", ActivityThread.currentApplication().getMainExecutor(), this.mOnZygoteSecondarySocketChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerZygoteSecondarySocketChangeObserver$0(DeviceConfig.Properties properties) {
        if ("vendor_system_native".equals(properties.getNamespace()) && properties.getKeyset().contains(Zygote.SECONDARY_SOCKET_NAME)) {
            synchronized (this.mLock) {
                updateSecondaryZygoteState(properties.getInt(Zygote.SECONDARY_SOCKET_NAME, -1));
            }
        }
    }

    private void updateSecondaryZygoteState(int value) throws InterruptedException {
        if (value == 1 && this.mZygoteSecondarySocketAddress != null) {
            Log.i(LOG_TAG, "[BEGIN] updateSecondaryZygoteState Connecting zygote_secondary");
            waitForConnectionToOdsZygote(this.mZygoteSecondarySocketAddress, 10000);
            Log.i(LOG_TAG, "[END] updateSecondaryZygoteState Connected to zygote_secondary");
            try {
                this.secondaryZygoteState = ZygoteState.connect(this.mZygoteSecondarySocketAddress, this.mUsapPoolSecondarySocketAddress);
                maybeSetApiDenylistExemptions(this.secondaryZygoteState, false);
                maybeSetHiddenApiAccessLogSampleRate(this.secondaryZygoteState);
                Log.i(LOG_TAG, "[BEGIN] preload zygote_secondary default resources");
                if (!preloadDefault(Build.SUPPORTED_32_BIT_ABIS[0])) {
                    Log.e(LOG_TAG, "Unable to preload zygote_secondary default resources");
                }
                bootCompleted(Build.SUPPORTED_32_BIT_ABIS[0]);
                Log.i(LOG_TAG, "[END] preload zygote_secondary default resources");
                return;
            } catch (Exception ex) {
                this.secondaryZygoteState.close();
                Log.e(LOG_TAG, "Failed to update secondaryZygoteState", ex);
                return;
            }
        }
        if (value == 0 && this.secondaryZygoteState != null && !this.secondaryZygoteState.isClosed()) {
            Log.i(LOG_TAG, "Closing the zygote requires closing the secondaryZygoteState");
            this.secondaryZygoteState.close();
        }
    }

    public boolean setApiDenylistExemptions(List<String> exemptions) {
        boolean ok;
        synchronized (this.mLock) {
            this.mApiDenylistExemptions = exemptions;
            ok = maybeSetApiDenylistExemptions(this.primaryZygoteState, true);
            if (ok) {
                ok = maybeSetApiDenylistExemptions(this.secondaryZygoteState, true);
            }
            if (ok) {
                ok = maybeSetApiDenylistExemptions(this.thirdZygoteState, true);
            }
        }
        return ok;
    }

    public void setHiddenApiAccessLogSampleRate(int rate) {
        synchronized (this.mLock) {
            this.mHiddenApiAccessLogSampleRate = rate;
            maybeSetHiddenApiAccessLogSampleRate(this.primaryZygoteState);
            maybeSetHiddenApiAccessLogSampleRate(this.secondaryZygoteState);
            maybeSetHiddenApiAccessLogSampleRate(this.thirdZygoteState);
        }
    }

    public void setHiddenApiAccessStatslogSampleRate(int rate) {
        synchronized (this.mLock) {
            this.mHiddenApiAccessStatslogSampleRate = rate;
            maybeSetHiddenApiAccessStatslogSampleRate(this.primaryZygoteState);
            maybeSetHiddenApiAccessStatslogSampleRate(this.secondaryZygoteState);
            maybeSetHiddenApiAccessStatslogSampleRate(this.thirdZygoteState);
        }
    }

    private boolean maybeSetApiDenylistExemptions(ZygoteState state, boolean sendIfEmpty) throws IOException {
        if (state == null || state.isClosed()) {
            Slog.e(LOG_TAG, "Can't set API denylist exemptions: no zygote connection");
            return false;
        }
        if (!sendIfEmpty && this.mApiDenylistExemptions.isEmpty()) {
            return true;
        }
        for (String s : this.mApiDenylistExemptions) {
            if (s.indexOf(10) >= 0 || s.indexOf(13) >= 0 || s.indexOf(0) >= 0) {
                Slog.e(LOG_TAG, "Failed to set API denylist exemptions: Bad character");
                this.mApiDenylistExemptions = Collections.emptyList();
                return false;
            }
        }
        try {
            state.mZygoteOutputWriter.write(Integer.toString(this.mApiDenylistExemptions.size() + 1));
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write("--set-api-denylist-exemptions");
            state.mZygoteOutputWriter.newLine();
            for (int i = 0; i < this.mApiDenylistExemptions.size(); i++) {
                state.mZygoteOutputWriter.write(this.mApiDenylistExemptions.get(i));
                state.mZygoteOutputWriter.newLine();
            }
            state.mZygoteOutputWriter.flush();
            int status = state.mZygoteInputStream.readInt();
            if (status != 0) {
                Slog.e(LOG_TAG, "Failed to set API denylist exemptions; status " + status);
            }
            return true;
        } catch (IOException ioe) {
            Slog.e(LOG_TAG, "Failed to set API denylist exemptions", ioe);
            this.mApiDenylistExemptions = Collections.emptyList();
            return false;
        }
    }

    private void maybeSetHiddenApiAccessLogSampleRate(ZygoteState state) throws IOException {
        if (state == null || state.isClosed() || this.mHiddenApiAccessLogSampleRate == -1) {
            return;
        }
        try {
            state.mZygoteOutputWriter.write(Integer.toString(1));
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write("--hidden-api-log-sampling-rate=" + this.mHiddenApiAccessLogSampleRate);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.flush();
            int status = state.mZygoteInputStream.readInt();
            if (status != 0) {
                Slog.e(LOG_TAG, "Failed to set hidden API log sampling rate; status " + status);
            }
        } catch (IOException ioe) {
            Slog.e(LOG_TAG, "Failed to set hidden API log sampling rate", ioe);
        }
    }

    private void maybeSetHiddenApiAccessStatslogSampleRate(ZygoteState state) throws IOException {
        if (state == null || state.isClosed() || this.mHiddenApiAccessStatslogSampleRate == -1) {
            return;
        }
        try {
            state.mZygoteOutputWriter.write(Integer.toString(1));
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write("--hidden-api-statslog-sampling-rate=" + this.mHiddenApiAccessStatslogSampleRate);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.flush();
            int status = state.mZygoteInputStream.readInt();
            if (status != 0) {
                Slog.e(LOG_TAG, "Failed to set hidden API statslog sampling rate; status " + status);
            }
        } catch (IOException ioe) {
            Slog.e(LOG_TAG, "Failed to set hidden API statslog sampling rate", ioe);
        }
    }

    private void attemptConnectionToPrimaryZygote() throws IOException {
        if (this.primaryZygoteState == null || this.primaryZygoteState.isClosed()) {
            this.primaryZygoteState = ZygoteState.connect(this.mZygoteSocketAddress, this.mUsapPoolSocketAddress);
            maybeSetApiDenylistExemptions(this.primaryZygoteState, false);
            maybeSetHiddenApiAccessLogSampleRate(this.primaryZygoteState);
        }
    }

    private void attemptConnectionToThirdZygote() throws IOException {
        if (this.thirdZygoteState == null || this.thirdZygoteState.isClosed()) {
            this.thirdZygoteState = ZygoteState.connect(this.mZygoteThirdSocketAddress, this.mUsapPoolThirdSocketAddress);
            maybeSetApiDenylistExemptions(this.thirdZygoteState, false);
            maybeSetHiddenApiAccessLogSampleRate(this.thirdZygoteState);
        }
    }

    private void attemptConnectionToSecondaryZygote() throws IOException {
        if (this.secondaryZygoteState == null || this.secondaryZygoteState.isClosed()) {
            this.secondaryZygoteState = ZygoteState.connect(this.mZygoteSecondarySocketAddress, this.mUsapPoolSecondarySocketAddress);
            maybeSetApiDenylistExemptions(this.secondaryZygoteState, false);
            maybeSetHiddenApiAccessLogSampleRate(this.secondaryZygoteState);
        }
    }

    private void attemptConnectionToTertiaryZygote() throws IOException {
        if (this.tertiaryZygoteState == null || this.tertiaryZygoteState.isClosed()) {
            this.tertiaryZygoteState = ZygoteState.connect(this.mZygoteTertiarySocketAddress, this.mUsapPoolTertiarySocketAddress);
            maybeSetApiDenylistExemptions(this.tertiaryZygoteState, false);
            maybeSetHiddenApiAccessLogSampleRate(this.tertiaryZygoteState);
        }
    }

    boolean checkIfUseThirdZygote(String niceName, String strAbi) {
        if (strAbi == null || !strAbi.equals("arm64-v8a") || niceName == null) {
            return false;
        }
        for (String pkg : this.thirdZygoteAppList) {
            if (niceName.contains(pkg)) {
                return true;
            }
        }
        return false;
    }

    private ZygoteState openZygoteSocketIfNeeded(String abi) throws ZygoteStartFailedEx {
        try {
            if (this.mUseZygoteThird == 1 && checkIfUseThirdZygote(mNiceName, abi)) {
                try {
                    attemptConnectionToThirdZygote();
                    if (this.thirdZygoteState.matches(abi)) {
                        return this.thirdZygoteState;
                    }
                } catch (Exception e) {
                    Log.e(LOG_TAG, "attemptConnectionToThirdZygote fail");
                }
            }
            attemptConnectionToPrimaryZygote();
            if (this.primaryZygoteState.matches(abi)) {
                return this.primaryZygoteState;
            }
            if (this.mZygoteSecondarySocketAddress != null) {
                attemptConnectionToSecondaryZygote();
                if (this.secondaryZygoteState.matches(abi)) {
                    return this.secondaryZygoteState;
                }
            }
            throw new ZygoteStartFailedEx("Unsupported zygote ABI: " + abi);
        } catch (IOException ioe) {
            throw new ZygoteStartFailedEx("Error connecting to zygote", ioe);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.os.ZygoteProcess$ZygoteState] */
    private ZygoteState openZygoteSocketIfNeeded(String abi, String packageName) throws ZygoteStartFailedEx, InterruptedException {
        String str = "Error connecting to zygote";
        try {
        } catch (IOException ioe) {
            throw new ZygoteStartFailedEx(str, ioe);
        }
        if (this.mUseZygoteThird == 1 && checkIfUseThirdZygote(mNiceName, abi)) {
            try {
                attemptConnectionToThirdZygote();
                if (this.thirdZygoteState.matches(abi)) {
                    return this.thirdZygoteState;
                }
            } catch (Exception e) {
                Log.e(LOG_TAG, "attemptConnectionToThirdZygote fail");
            }
            throw new ZygoteStartFailedEx(str, ioe);
        }
        attemptConnectionToPrimaryZygote();
        if (this.primaryZygoteState.matches(abi)) {
            return this.primaryZygoteState;
        }
        try {
            if (this.mZygoteConfigAdapter != null && this.mZygoteConfigAdapter.checkPolicy(packageName)) {
                attemptConnectionToTertiaryZygote();
                if (this.tertiaryZygoteState.matches(abi)) {
                    str = this.tertiaryZygoteState;
                    return str;
                }
            }
        } catch (IOException e2) {
            if (Build.MTK_HBT_ON_64BIT_ONLY_CHIP) {
                if (DeviceConfig.getBoolean("vendor_system_native", "zygote_HBT_dyn", false)) {
                    DeviceConfig.setProperty("vendor_system_native", "zygote_HBT_dyn", "0", false);
                }
                DeviceConfig.setProperty("vendor_system_native", "zygote_HBT_dyn", ModemStatusTracker.MODEM_RESET_ENABLE, false);
                waitForConnectionToZygoteHBT(4000);
                try {
                    try {
                        attemptConnectionToTertiaryZygote();
                        DeviceConfig.deleteProperty("vendor_system_native", "zygote_HBT_dyn");
                        if (this.tertiaryZygoteState.matches(abi)) {
                            return this.tertiaryZygoteState;
                        }
                        Log.w(LOG_TAG, "Error connecting to zygote_tertiary");
                    } catch (Throwable th) {
                        DeviceConfig.deleteProperty("vendor_system_native", "zygote_HBT_dyn");
                        throw th;
                    }
                } catch (IOException ioex) {
                    throw new ZygoteStartFailedEx("Error connecting to zygote", ioex);
                }
            }
        }
        attemptConnectionToSecondaryZygote();
        if (this.secondaryZygoteState.matches(abi)) {
            return this.secondaryZygoteState;
        }
        throw new ZygoteStartFailedEx("Unsupported zygote ABI: " + abi);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.os.ZygoteProcess$ZygoteState] */
    private ZygoteState openOdsZygoteSocketIfNeeded(String abi) throws ZygoteStartFailedEx, InterruptedException {
        String str = "Error connecting to zygote";
        try {
            attemptConnectionToPrimaryZygote();
            if (this.primaryZygoteState.matches(abi)) {
                return this.primaryZygoteState;
            }
            try {
                if (this.mZygoteSecondarySocketAddress != null) {
                    attemptConnectionToSecondaryZygote();
                    if (this.secondaryZygoteState.matches(abi)) {
                        str = this.secondaryZygoteState;
                        return str;
                    }
                }
            } catch (IOException e) {
                DeviceConfig.setProperty("vendor_system_native", "zygote_secondary_dyn", ModemStatusTracker.MODEM_RESET_ENABLE, false);
                Log.i(LOG_TAG, "[BEGIN] Connecting zygote_secondary");
                waitForConnectionToOdsZygote(this.mZygoteSecondarySocketAddress, 10000);
                Log.i(LOG_TAG, "[END] Connected to zygote_secondary");
                try {
                    try {
                        attemptConnectionToSecondaryZygote();
                        Log.i(LOG_TAG, "[BEGIN] preload zygote_secondary default resources");
                        if (!preloadDefault(Build.SUPPORTED_32_BIT_ABIS[0])) {
                            Log.e(LOG_TAG, "Unable to preload zygote_secondary default resources");
                        }
                        bootCompleted(Build.SUPPORTED_32_BIT_ABIS[0]);
                        Log.i(LOG_TAG, "[END] preload zygote_secondary default resources");
                        DeviceConfig.deleteProperty("vendor_system_native", "zygote_secondary_dyn");
                        if (this.secondaryZygoteState.matches(abi)) {
                            return this.secondaryZygoteState;
                        }
                        Log.w(LOG_TAG, "Error connecting to zygote_secondary");
                    } catch (IOException ioex) {
                        throw new ZygoteStartFailedEx("Error connecting to zygote", ioex);
                    }
                } catch (Throwable th) {
                    DeviceConfig.deleteProperty("vendor_system_native", "zygote_secondary_dyn");
                    throw th;
                }
            }
            throw new ZygoteStartFailedEx("Unsupported zygote ABI: " + abi);
        } catch (IOException ioe) {
            throw new ZygoteStartFailedEx(str, ioe);
        }
    }

    public boolean preloadApp(ApplicationInfo appInfo, String abi) throws ZygoteStartFailedEx, IOException {
        boolean z;
        synchronized (this.mLock) {
            ZygoteState state = openZygoteSocketIfNeeded(abi);
            state.mZygoteOutputWriter.write("2");
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write("--preload-app");
            state.mZygoteOutputWriter.newLine();
            Parcel parcel = Parcel.obtain();
            appInfo.writeToParcel(parcel, 0);
            String encodedParcelData = Base64.getEncoder().encodeToString(parcel.marshall());
            parcel.recycle();
            state.mZygoteOutputWriter.write(encodedParcelData);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.flush();
            z = state.mZygoteInputStream.readInt() == 0;
        }
        return z;
    }

    public boolean preloadPackageForAbi(String packagePath, String libsPath, String libFileName, String cacheKey, String abi) throws ZygoteStartFailedEx, IOException {
        boolean z;
        synchronized (this.mLock) {
            ZygoteState state = openZygoteSocketIfNeeded(abi);
            state.mZygoteOutputWriter.write("5");
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write("--preload-package");
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write(packagePath);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write(libsPath);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write(libFileName);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write(cacheKey);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.flush();
            z = state.mZygoteInputStream.readInt() == 0;
        }
        return z;
    }

    public boolean preloadDefault(String abi) throws ZygoteStartFailedEx, IOException {
        boolean z;
        synchronized (this.mLock) {
            ZygoteState state = openZygoteSocketIfNeeded(abi);
            state.mZygoteOutputWriter.write(ModemStatusTracker.MODEM_RESET_ENABLE);
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.write("--preload-default");
            state.mZygoteOutputWriter.newLine();
            state.mZygoteOutputWriter.flush();
            z = state.mZygoteInputStream.readInt() == 0;
        }
        return z;
    }

    public static void waitForConnectionToZygote(String zygoteSocketName) throws InterruptedException {
        LocalSocketAddress zygoteSocketAddress = new LocalSocketAddress(zygoteSocketName, LocalSocketAddress.Namespace.RESERVED);
        waitForConnectionToZygote(zygoteSocketAddress);
    }

    public static void waitForConnectionToZygote(LocalSocketAddress zygoteSocketAddress) throws InterruptedException {
        for (int n = 1200; n >= 0; n--) {
            try {
                ZygoteState zs = ZygoteState.connect(zygoteSocketAddress, null);
                zs.close();
                return;
            } catch (IOException ioe) {
                Log.w(LOG_TAG, "Got error connecting to zygote, retrying. msg= " + ioe.getMessage());
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e) {
                }
            }
        }
        Slog.wtf(LOG_TAG, "Failed to connect to Zygote through socket " + zygoteSocketAddress.getName());
    }

    private void waitForConnectionToZygoteHBT(int timeoutMs) throws InterruptedException {
        Log.i(LOG_TAG, "[BEGIN] Connecting zygote_HBT zygote_tertiary");
        int numRetries = timeoutMs / 50;
        for (int n = numRetries; n >= 0; n--) {
            try {
                ZygoteState zs = ZygoteState.connect(this.mZygoteTertiarySocketAddress, null);
                zs.close();
                Log.i(LOG_TAG, "[ END ] Connecting zygote_HBT zygote_tertiary");
                return;
            } catch (IOException ioe) {
                Log.v(LOG_TAG, "Got error connecting to zygote, retrying. msg= " + ioe.getMessage());
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e) {
                }
            }
        }
        Slog.wtf(LOG_TAG, "[Timeout] Failed to connect to Zygote through socket " + this.mZygoteTertiarySocketAddress.getName());
    }

    private void waitForConnectionToOdsZygote(LocalSocketAddress zygoteSocketAddress, int timeoutMs) throws InterruptedException {
        int numRetries = timeoutMs / 50;
        for (int n = numRetries; n >= 0; n--) {
            try {
                ZygoteState zs = ZygoteState.connect(zygoteSocketAddress, null);
                zs.close();
                return;
            } catch (IOException ioe) {
                Log.w(LOG_TAG, "Got error connecting to zygote, retrying. msg= " + ioe.getMessage());
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e) {
                }
            }
        }
        Slog.wtf(LOG_TAG, "Failed to connect to Zygote through socket " + zygoteSocketAddress.getName());
    }

    private void informZygotesOfUsapPoolStatus() throws IOException {
        String command = "1\n--usap-pool-enabled=" + this.mUsapPoolEnabled + "\n";
        synchronized (this.mLock) {
            try {
                try {
                    attemptConnectionToPrimaryZygote();
                    this.primaryZygoteState.mZygoteOutputWriter.write(command);
                    this.primaryZygoteState.mZygoteOutputWriter.flush();
                    if (this.mZygoteSecondarySocketAddress != null) {
                        try {
                            attemptConnectionToSecondaryZygote();
                            try {
                                this.secondaryZygoteState.mZygoteOutputWriter.write("1\n--usap-pool-enabled=false\n");
                                this.secondaryZygoteState.mZygoteOutputWriter.flush();
                                this.secondaryZygoteState.mZygoteInputStream.readInt();
                            } catch (IOException ioe) {
                                throw new IllegalStateException("USAP pool state change cause an irrecoverable error", ioe);
                            }
                        } catch (IOException e) {
                        }
                    }
                    try {
                        this.primaryZygoteState.mZygoteInputStream.readInt();
                    } catch (IOException ioe2) {
                        throw new IllegalStateException("USAP pool state change cause an irrecoverable error", ioe2);
                    }
                } catch (Throwable ioe3) {
                    throw ioe3;
                }
            } catch (IOException ioe4) {
                this.mUsapPoolEnabled = !this.mUsapPoolEnabled;
                Log.w(LOG_TAG, "Failed to inform zygotes of USAP pool status: " + ioe4.getMessage());
            }
        }
    }

    public ChildZygoteProcess startChildZygote(String processClass, String niceName, int uid, int gid, int[] gids, int runtimeFlags, String seInfo, String abi, String acceptedAbiList, String instructionSet, int uidRangeStart, int uidRangeEnd) throws Throwable {
        LocalSocketAddress serverAddress = new LocalSocketAddress(processClass + "/" + UUID.randomUUID().toString());
        String[] extraArgs = {Zygote.CHILD_ZYGOTE_SOCKET_NAME_ARG + serverAddress.getName(), Zygote.CHILD_ZYGOTE_ABI_LIST_ARG + acceptedAbiList, Zygote.CHILD_ZYGOTE_UID_RANGE_START + uidRangeStart, Zygote.CHILD_ZYGOTE_UID_RANGE_END + uidRangeEnd};
        try {
            Process.ProcessStartResult result = startViaZygote(processClass, niceName, uid, gid, gids, runtimeFlags, 0, 0, seInfo, abi, instructionSet, null, null, true, null, 4, false, null, null, null, true, false, false, extraArgs);
            return new ChildZygoteProcess(serverAddress, result.pid);
        } catch (ZygoteStartFailedEx ex) {
            throw new RuntimeException("Starting child-zygote through Zygote failed", ex);
        }
    }
}
