package android.media;

import android.Manifest;
import android.app.ActivityThread;
import android.bluetooth.BluetoothDevice;
import android.content.AttributionSource;
import android.media.IAudioDeviceVolumeDispatcher;
import android.media.IAudioFeatureCallback;
import android.media.IAudioFocusDispatcher;
import android.media.IAudioModeDispatcher;
import android.media.IAudioRoutesObserver;
import android.media.IAudioServerStateDispatcher;
import android.media.ICapturePresetDevicesRoleDispatcher;
import android.media.ICommunicationDeviceDispatcher;
import android.media.IDeviceVolumeBehaviorDispatcher;
import android.media.IDevicesForAttributesCallback;
import android.media.ILoudnessCodecUpdatesDispatcher;
import android.media.IMuteAwaitConnectionCallback;
import android.media.IPlaybackConfigDispatcher;
import android.media.IPreferredMixerAttributesDispatcher;
import android.media.IRecordingConfigDispatcher;
import android.media.IRingtonePlayer;
import android.media.ISpatializerCallback;
import android.media.ISpatializerHeadToSoundStagePoseCallback;
import android.media.ISpatializerHeadTrackerAvailableCallback;
import android.media.ISpatializerHeadTrackingModeCallback;
import android.media.ISpatializerOutputCallback;
import android.media.IStrategyNonDefaultDevicesDispatcher;
import android.media.IStrategyPreferredDevicesDispatcher;
import android.media.IStreamAliasingDispatcher;
import android.media.IVolumeController;
import android.media.PlayerBase;
import android.media.audiopolicy.AudioMixingRule;
import android.media.audiopolicy.IAudioPolicyCallback;
import android.media.projection.IMediaProjection;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.PermissionEnforcer;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.view.KeyEvent;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IAudioService extends IInterface {
    boolean AdjustZenModeUtils(String str) throws RemoteException;

    void PlaybackDetectionCallBack(String str, String str2, String str3, int i, String str4, PlayerBase.PlayerIdCard playerIdCard) throws RemoteException;

    int abandonAudioFocus(IAudioFocusDispatcher iAudioFocusDispatcher, String str, AudioAttributes audioAttributes, String str2) throws RemoteException;

    int abandonAudioFocusForTest(IAudioFocusDispatcher iAudioFocusDispatcher, String str, AudioAttributes audioAttributes, String str2) throws RemoteException;

    void addAssistantServicesUids(int[] iArr) throws RemoteException;

    void addLoudnessCodecInfo(int i, int i2, LoudnessCodecInfo loudnessCodecInfo) throws RemoteException;

    int addMixForPolicy(android.media.audiopolicy.AudioPolicyConfig audioPolicyConfig, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void addOnDevicesForAttributesChangedListener(AudioAttributes audioAttributes, IDevicesForAttributesCallback iDevicesForAttributesCallback) throws RemoteException;

    void addSpatializerCompatibleAudioDevice(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    void adjustStreamVolume(int i, int i2, int i3, String str) throws RemoteException;

    void adjustStreamVolumeForUid(int i, int i2, int i3, String str, int i4, int i5, UserHandle userHandle, int i6) throws RemoteException;

    void adjustStreamVolumeWithAttribution(int i, int i2, int i3, String str, String str2) throws RemoteException;

    void adjustSuggestedStreamVolume(int i, int i2, int i3) throws RemoteException;

    void adjustSuggestedStreamVolumeForUid(int i, int i2, int i3, String str, int i4, int i5, UserHandle userHandle, int i6) throws RemoteException;

    void adjustVolume(int i, int i2) throws RemoteException;

    void adjustVolumeGroupVolume(int i, int i2, int i3, String str) throws RemoteException;

    boolean areNavigationRepeatSoundEffectsEnabled() throws RemoteException;

    void cacheParameters(String str) throws RemoteException;

    boolean canBeSpatialized(AudioAttributes audioAttributes, AudioFormat audioFormat) throws RemoteException;

    void cancelMuteAwaitConnection(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    boolean checkDispatchVolumeKeyEvent(int i, int i2, String str) throws RemoteException;

    int clearFadeManagerConfigurationForFocusLoss() throws RemoteException;

    int clearPreferredDevicesForCapturePreset(int i) throws RemoteException;

    int clearPreferredMixerAttributes(AudioAttributes audioAttributes, int i) throws RemoteException;

    void disableSafeMediaVolume(String str) throws RemoteException;

    int dispatchFocusChange(AudioFocusInfo audioFocusInfo, int i, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    int dispatchFocusChangeWithFade(AudioFocusInfo audioFocusInfo, int i, IAudioPolicyCallback iAudioPolicyCallback, List<AudioFocusInfo> list, FadeManagerConfiguration fadeManagerConfiguration) throws RemoteException;

    void dispatchTouchBriefEvent(int i, long j, long j2, String str) throws RemoteException;

    boolean enterAudioFocusFreezeForTest(IBinder iBinder, int[] iArr) throws RemoteException;

    boolean exitAudioFocusFreezeForTest(IBinder iBinder) throws RemoteException;

    void forceComputeCsdOnAllDevices(boolean z) throws RemoteException;

    void forceRemoteSubmixFullVolume(boolean z, IBinder iBinder) throws RemoteException;

    void forceUseFrameworkMel(boolean z) throws RemoteException;

    void forceVolumeControlStream(int i, IBinder iBinder) throws RemoteException;

    int[] getActiveAssistantServiceUids() throws RemoteException;

    List<AudioPlaybackConfiguration> getActivePlaybackConfigurations() throws RemoteException;

    List<AudioRecordingConfiguration> getActiveRecordingConfigurations() throws RemoteException;

    int getActualHeadTrackingMode() throws RemoteException;

    long getAdditionalOutputDeviceDelay(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    int getAllowedCapturePolicy() throws RemoteException;

    int getAppMediaVolume(String str) throws RemoteException;

    int[] getAssistantServicesUids() throws RemoteException;

    String getAudioFeature(String str) throws RemoteException;

    String getAudioFeatureParamters(String str) throws RemoteException;

    List<android.media.audiopolicy.AudioProductStrategy> getAudioProductStrategies() throws RemoteException;

    List<android.media.audiopolicy.AudioVolumeGroup> getAudioVolumeGroups() throws RemoteException;

    int[] getAvailableCommunicationDeviceIds() throws RemoteException;

    int getBluetoothAudioDeviceCategory(String str) throws RemoteException;

    int getBluetoothAudioDeviceCategory_legacy(String str, boolean z) throws RemoteException;

    String getBtActiveDeviceName() throws RemoteException;

    int getCommunicationDevice() throws RemoteException;

    float getCsd() throws RemoteException;

    int getCurrentAudioFocus() throws RemoteException;

    VolumeInfo getDefaultVolumeInfo() throws RemoteException;

    int getDesiredHeadTrackingMode() throws RemoteException;

    int getDeviceMaskForStream(int i) throws RemoteException;

    VolumeInfo getDeviceVolume(VolumeInfo volumeInfo, AudioDeviceAttributes audioDeviceAttributes, String str) throws RemoteException;

    int getDeviceVolumeBehavior(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    List<AudioDeviceAttributes> getDevicesForAttributes(AudioAttributes audioAttributes) throws RemoteException;

    List<AudioDeviceAttributes> getDevicesForAttributesUnprotected(AudioAttributes audioAttributes) throws RemoteException;

    int getEncodedSurroundMode(int i) throws RemoteException;

    FadeManagerConfiguration getFadeManagerConfigurationForFocusLoss() throws RemoteException;

    long getFadeOutDurationOnFocusLossMillis(AudioAttributes audioAttributes) throws RemoteException;

    List getFocusDuckedUidsForTest() throws RemoteException;

    long getFocusFadeOutDurationForTest() throws RemoteException;

    int getFocusRampTimeMs(int i, AudioAttributes audioAttributes) throws RemoteException;

    List<AudioFocusInfo> getFocusStack() throws RemoteException;

    long getFocusUnmuteDelayAfterFadeOutForTest() throws RemoteException;

    AudioHalVersionInfo getHalVersion() throws RemoteException;

    List getIndependentStreamTypes() throws RemoteException;

    int getLastAudibleStreamVolume(int i) throws RemoteException;

    int getLastAudibleVolumeForVolumeGroup(int i) throws RemoteException;

    int getLastHfpScoVolume() throws RemoteException;

    PersistableBundle getLoudnessParams(LoudnessCodecInfo loudnessCodecInfo) throws RemoteException;

    long getMaxAdditionalOutputDeviceDelay(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    int getMode() throws RemoteException;

    AudioDeviceAttributes getMutingExpectedDevice() throws RemoteException;

    List<AudioDeviceAttributes> getNonDefaultDevicesForStrategy(int i) throws RemoteException;

    float getOutputRs2UpperBound() throws RemoteException;

    List<AudioDeviceAttributes> getPreferredDevicesForCapturePreset(int i) throws RemoteException;

    List<AudioDeviceAttributes> getPreferredDevicesForStrategy(int i) throws RemoteException;

    List<android.media.audiopolicy.AudioMix> getRegisteredPolicyMixes() throws RemoteException;

    List getReportedSurroundFormats() throws RemoteException;

    int getRingerModeExternal() throws RemoteException;

    int getRingerModeInternal() throws RemoteException;

    IRingtonePlayer getRingtonePlayer() throws RemoteException;

    List<AudioDeviceAttributes> getSpatializerCompatibleAudioDevices() throws RemoteException;

    int getSpatializerImmersiveAudioLevel() throws RemoteException;

    int getSpatializerOutput() throws RemoteException;

    void getSpatializerParameter(int i, byte[] bArr) throws RemoteException;

    String getSpkBVMLevel(String str) throws RemoteException;

    int getStreamMaxVolume(int i) throws RemoteException;

    int getStreamMinVolume(int i) throws RemoteException;

    int getStreamMinVolumeForSlientKey(int i) throws RemoteException;

    int getStreamRealVolume(int i) throws RemoteException;

    int getStreamTypeAlias(int i) throws RemoteException;

    int getStreamVolume(int i) throws RemoteException;

    int getStreamVolumeForSlientKey(int i) throws RemoteException;

    int[] getSupportedHeadTrackingModes() throws RemoteException;

    int[] getSupportedSystemUsages() throws RemoteException;

    Map getSurroundFormats() throws RemoteException;

    int getUiSoundsStreamType() throws RemoteException;

    boolean getVcrtRingRunning() throws RemoteException;

    int getVibrateSetting(int i) throws RemoteException;

    boolean getVivoLeActive() throws RemoteException;

    IVolumeController getVolumeController() throws RemoteException;

    int getVolumeGroupMaxVolumeIndex(int i) throws RemoteException;

    int getVolumeGroupMinVolumeIndex(int i) throws RemoteException;

    int getVolumeGroupVolumeIndex(int i) throws RemoteException;

    void handleBluetoothA2dpActiveDeviceChange(BluetoothDevice bluetoothDevice, int i, int i2, boolean z, int i3) throws RemoteException;

    void handleBluetoothActiveDeviceChanged(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2, BluetoothProfileConnectionInfo bluetoothProfileConnectionInfo) throws RemoteException;

    void handleVolumeKey(KeyEvent keyEvent, boolean z, String str, String str2) throws RemoteException;

    boolean hasHapticChannels(Uri uri) throws RemoteException;

    boolean hasHeadTracker(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    boolean hasRegisteredDynamicPolicy() throws RemoteException;

    boolean isA2dpPlaying() throws RemoteException;

    boolean isAudioServerRunning() throws RemoteException;

    boolean isBluetoothA2dpOn() throws RemoteException;

    boolean isBluetoothAudioDeviceCategoryFixed(String str) throws RemoteException;

    boolean isBluetoothHeadsetForMistouchPrevention() throws RemoteException;

    boolean isBluetoothLeCgOn() throws RemoteException;

    boolean isBluetoothScoAvailableOffCall(boolean z, String str) throws RemoteException;

    boolean isBluetoothScoOn() throws RemoteException;

    boolean isBluetoothVariableLatencyEnabled() throws RemoteException;

    boolean isCallScreeningModeSupported() throws RemoteException;

    boolean isCameraSoundForced() throws RemoteException;

    boolean isCsdAsAFeatureAvailable() throws RemoteException;

    boolean isCsdAsAFeatureEnabled() throws RemoteException;

    boolean isCsdEnabled() throws RemoteException;

    boolean isDialingOrInCall(String str) throws RemoteException;

    boolean isHdmiSystemAudioSupported() throws RemoteException;

    boolean isHeadTrackerAvailable() throws RemoteException;

    boolean isHeadTrackerEnabled(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    boolean isHomeSoundEffectEnabled() throws RemoteException;

    boolean isHotwordStreamSupported(boolean z) throws RemoteException;

    boolean isKTVSurpported(String str, String str2) throws RemoteException;

    boolean isMasterMute() throws RemoteException;

    boolean isMicrophoneMuted() throws RemoteException;

    boolean isMotorModeSupportPlayback(String str) throws RemoteException;

    boolean isMusicActive(boolean z) throws RemoteException;

    boolean isPKGSupportFeature(int i, String str, String str2) throws RemoteException;

    boolean isPKGSupportFeatureForeground(int i, String str, String str2) throws RemoteException;

    boolean isPKGSupportParamters(int i, String str) throws RemoteException;

    boolean isPstnCallAudioInterceptable() throws RemoteException;

    boolean isSmartRingModeEnable() throws RemoteException;

    boolean isSpatializerAvailable() throws RemoteException;

    boolean isSpatializerAvailableForDevice(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    boolean isSpatializerEnabled() throws RemoteException;

    boolean isSpeakerphoneOn() throws RemoteException;

    boolean isStreamAffectedByMute(int i) throws RemoteException;

    boolean isStreamAffectedByRingerMode(int i) throws RemoteException;

    boolean isStreamMutableByUi(int i) throws RemoteException;

    boolean isStreamMute(int i) throws RemoteException;

    String isSupportSpkBVMCase(String str) throws RemoteException;

    boolean isSupportleaFeature() throws RemoteException;

    boolean isSurroundFormatEnabled(int i) throws RemoteException;

    boolean isUltrasoundSupported() throws RemoteException;

    boolean isValidRingerMode(int i) throws RemoteException;

    String isVcrtSetModeInCall() throws RemoteException;

    boolean isVolumeControlUsingVolumeGroups() throws RemoteException;

    boolean isVolumeFixed() throws RemoteException;

    boolean isVolumeGroupMuted(int i) throws RemoteException;

    boolean isZenmodSurpported(String str, String str2, String str3, long j) throws RemoteException;

    boolean loadSoundEffects() throws RemoteException;

    void lowerVolumeToRs1(String str) throws RemoteException;

    void muteAwaitConnection(int[] iArr, AudioDeviceAttributes audioDeviceAttributes, long j) throws RemoteException;

    void notifyVolumeControllerVisible(IVolumeController iVolumeController, boolean z) throws RemoteException;

    void playSoundEffect(int i, int i2) throws RemoteException;

    void playSoundEffectVolume(int i, float f) throws RemoteException;

    void playerAttributes(int i, AudioAttributes audioAttributes) throws RemoteException;

    void playerEvent(int i, int i2, int i3) throws RemoteException;

    void playerHasOpPlayAudio(int i, boolean z) throws RemoteException;

    void playerSessionId(int i, int i2) throws RemoteException;

    void portEvent(int i, int i2, PersistableBundle persistableBundle) throws RemoteException;

    void recenterHeadTracker() throws RemoteException;

    void recorderEvent(int i, int i2) throws RemoteException;

    void registerAudioFeatureCallback(IAudioFeatureCallback iAudioFeatureCallback, String str) throws RemoteException;

    String registerAudioPolicy(android.media.audiopolicy.AudioPolicyConfig audioPolicyConfig, IAudioPolicyCallback iAudioPolicyCallback, boolean z, boolean z2, boolean z3, boolean z4, IMediaProjection iMediaProjection, AttributionSource attributionSource) throws RemoteException;

    void registerAudioServerStateDispatcher(IAudioServerStateDispatcher iAudioServerStateDispatcher) throws RemoteException;

    void registerCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher iCapturePresetDevicesRoleDispatcher) throws RemoteException;

    void registerCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher iCommunicationDeviceDispatcher) throws RemoteException;

    void registerDeviceVolumeBehaviorDispatcher(boolean z, IDeviceVolumeBehaviorDispatcher iDeviceVolumeBehaviorDispatcher) throws RemoteException;

    void registerDeviceVolumeDispatcherForAbsoluteVolume(boolean z, IAudioDeviceVolumeDispatcher iAudioDeviceVolumeDispatcher, String str, AudioDeviceAttributes audioDeviceAttributes, List<VolumeInfo> list, boolean z2, int i) throws RemoteException;

    void registerHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback iSpatializerHeadToSoundStagePoseCallback) throws RemoteException;

    void registerLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher iLoudnessCodecUpdatesDispatcher) throws RemoteException;

    void registerModeDispatcher(IAudioModeDispatcher iAudioModeDispatcher) throws RemoteException;

    void registerMuteAwaitConnectionDispatcher(IMuteAwaitConnectionCallback iMuteAwaitConnectionCallback, boolean z) throws RemoteException;

    void registerPlaybackCallback(IPlaybackConfigDispatcher iPlaybackConfigDispatcher, String str) throws RemoteException;

    void registerPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher iPreferredMixerAttributesDispatcher) throws RemoteException;

    void registerRecordingCallback(IRecordingConfigDispatcher iRecordingConfigDispatcher) throws RemoteException;

    void registerSpatializerCallback(ISpatializerCallback iSpatializerCallback) throws RemoteException;

    void registerSpatializerHeadTrackerAvailableCallback(ISpatializerHeadTrackerAvailableCallback iSpatializerHeadTrackerAvailableCallback, boolean z) throws RemoteException;

    void registerSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback iSpatializerHeadTrackingModeCallback) throws RemoteException;

    void registerSpatializerOutputCallback(ISpatializerOutputCallback iSpatializerOutputCallback) throws RemoteException;

    void registerStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher iStrategyNonDefaultDevicesDispatcher) throws RemoteException;

    void registerStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher iStrategyPreferredDevicesDispatcher) throws RemoteException;

    void registerStreamAliasingDispatcher(IStreamAliasingDispatcher iStreamAliasingDispatcher, boolean z) throws RemoteException;

    void releasePlayer(int i) throws RemoteException;

    void releaseRecorder(int i) throws RemoteException;

    void reloadAudioSettings() throws RemoteException;

    void removeAssistantServicesUids(int[] iArr) throws RemoteException;

    int removeDeviceAsNonDefaultForStrategy(int i, AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    void removeLoudnessCodecInfo(int i, LoudnessCodecInfo loudnessCodecInfo) throws RemoteException;

    int removeMixForPolicy(android.media.audiopolicy.AudioPolicyConfig audioPolicyConfig, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void removeOnDevicesForAttributesChangedListener(IDevicesForAttributesCallback iDevicesForAttributesCallback) throws RemoteException;

    int removePreferredDevicesForStrategy(int i) throws RemoteException;

    void removeSpatializerCompatibleAudioDevice(AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    int removeUidDeviceAffinity(IAudioPolicyCallback iAudioPolicyCallback, int i) throws RemoteException;

    int removeUserIdDeviceAffinity(IAudioPolicyCallback iAudioPolicyCallback, int i) throws RemoteException;

    int requestAudioFocus(AudioAttributes audioAttributes, int i, IBinder iBinder, IAudioFocusDispatcher iAudioFocusDispatcher, String str, String str2, String str3, int i2, IAudioPolicyCallback iAudioPolicyCallback, int i3) throws RemoteException;

    int requestAudioFocusForTest(AudioAttributes audioAttributes, int i, IBinder iBinder, IAudioFocusDispatcher iAudioFocusDispatcher, String str, String str2, int i2, int i3, int i4) throws RemoteException;

    boolean sendFocusLoss(AudioFocusInfo audioFocusInfo, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void sendMediaKeyCodePlayForApp(String str) throws RemoteException;

    void sendVolumeKeyEvent_cust(KeyEvent keyEvent) throws RemoteException;

    void setA2dpSuspended(boolean z) throws RemoteException;

    void setActiveAssistantServiceUids(int[] iArr) throws RemoteException;

    boolean setAdditionalOutputDeviceDelay(AudioDeviceAttributes audioDeviceAttributes, long j) throws RemoteException;

    void setAiCaptionGameOnParameters(String str) throws RemoteException;

    int setAllowedCapturePolicy(int i) throws RemoteException;

    String setAudioFeature(String str, IBinder iBinder) throws RemoteException;

    void setBluetoothA2dpOn(boolean z) throws RemoteException;

    boolean setBluetoothAudioDeviceCategory(String str, int i) throws RemoteException;

    void setBluetoothAudioDeviceCategory_legacy(String str, boolean z, int i) throws RemoteException;

    void setBluetoothScoOn(boolean z) throws RemoteException;

    void setBluetoothVariableLatencyEnabled(boolean z) throws RemoteException;

    void setBtAudioSuspend(boolean z) throws RemoteException;

    boolean setCommunicationDevice(IBinder iBinder, int i) throws RemoteException;

    void setCsd(float f) throws RemoteException;

    void setCsdAsAFeatureEnabled(boolean z) throws RemoteException;

    void setDesiredHeadTrackingMode(int i) throws RemoteException;

    int setDeviceAsNonDefaultForStrategy(int i, AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    void setDeviceVolume(VolumeInfo volumeInfo, AudioDeviceAttributes audioDeviceAttributes, String str) throws RemoteException;

    void setDeviceVolumeBehavior(AudioDeviceAttributes audioDeviceAttributes, int i, String str) throws RemoteException;

    boolean setEncodedSurroundMode(int i) throws RemoteException;

    int setFadeManagerConfigurationForFocusLoss(FadeManagerConfiguration fadeManagerConfiguration) throws RemoteException;

    int setFocusPropertiesForPolicy(int i, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void setFocusRequestResultFromExtPolicy(AudioFocusInfo audioFocusInfo, int i, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    int setHdmiSystemAudioSupported(boolean z) throws RemoteException;

    void setHeadTrackerEnabled(boolean z, AudioDeviceAttributes audioDeviceAttributes) throws RemoteException;

    void setHomeSoundEffectEnabled(boolean z) throws RemoteException;

    void setLeAudioSuspended(boolean z) throws RemoteException;

    void setMasterMute(boolean z, int i, String str, int i2, String str2) throws RemoteException;

    void setMicrophoneMute(boolean z, String str, int i, String str2) throws RemoteException;

    void setMicrophoneMuteFromSwitch(boolean z) throws RemoteException;

    void setMode(int i, IBinder iBinder, String str) throws RemoteException;

    void setMultiAudioFocusEnabled(boolean z) throws RemoteException;

    void setNavigationRepeatSoundEffectsEnabled(boolean z) throws RemoteException;

    void setNotifAliasRingForTest(boolean z) throws RemoteException;

    void setOutputRs2UpperBound(float f) throws RemoteException;

    int setPreferredDevicesForCapturePreset(int i, List<AudioDeviceAttributes> list) throws RemoteException;

    int setPreferredDevicesForStrategy(int i, List<AudioDeviceAttributes> list) throws RemoteException;

    int setPreferredMixerAttributes(AudioAttributes audioAttributes, int i, AudioMixerAttributes audioMixerAttributes) throws RemoteException;

    void setRemoteOnParameters(String str) throws RemoteException;

    void setRingerModeExternal(int i, String str) throws RemoteException;

    void setRingerModeInternal(int i, String str) throws RemoteException;

    void setRingtonePlayer(IRingtonePlayer iRingtonePlayer) throws RemoteException;

    void setRttEnabled(boolean z) throws RemoteException;

    void setScoParameters(String str, boolean z, boolean z2) throws RemoteException;

    void setSpatializerEnabled(boolean z) throws RemoteException;

    void setSpatializerGlobalTransform(float[] fArr) throws RemoteException;

    void setSpatializerParameter(int i, byte[] bArr) throws RemoteException;

    void setSpeakerphoneOn(IBinder iBinder, boolean z) throws RemoteException;

    void setStreamVolume(int i, int i2, int i3, String str) throws RemoteException;

    void setStreamVolumeForUid(int i, int i2, int i3, String str, int i4, int i5, UserHandle userHandle, int i6) throws RemoteException;

    void setStreamVolumeWithAttribution(int i, int i2, int i3, String str, String str2) throws RemoteException;

    void setSupportedSystemUsages(int[] iArr) throws RemoteException;

    boolean setSurroundFormatEnabled(int i, boolean z) throws RemoteException;

    void setSwbParameters(String str) throws RemoteException;

    void setTestDeviceConnectionState(AudioDeviceAttributes audioDeviceAttributes, boolean z) throws RemoteException;

    int setUidDeviceAffinity(IAudioPolicyCallback iAudioPolicyCallback, int i, int[] iArr, String[] strArr) throws RemoteException;

    int setUserIdDeviceAffinity(IAudioPolicyCallback iAudioPolicyCallback, int i, int[] iArr, String[] strArr) throws RemoteException;

    void setVibrateSetting(int i, int i2) throws RemoteException;

    void setVolumeController(IVolumeController iVolumeController) throws RemoteException;

    void setVolumeGroupVolumeIndex(int i, int i2, int i3, String str, String str2) throws RemoteException;

    void setVolumePolicy(VolumePolicy volumePolicy) throws RemoteException;

    void setWiredDeviceConnectionState(AudioDeviceAttributes audioDeviceAttributes, int i, String str) throws RemoteException;

    boolean shouldNotificationSoundPlay(AudioAttributes audioAttributes) throws RemoteException;

    void shouldShowOneDialog() throws RemoteException;

    boolean shouldVibrate(int i) throws RemoteException;

    void startBluetoothSco(IBinder iBinder, int i) throws RemoteException;

    void startBluetoothScoVirtualCall(IBinder iBinder) throws RemoteException;

    void startLoudnessCodecUpdates(int i) throws RemoteException;

    AudioRoutesInfo startWatchingRoutes(IAudioRoutesObserver iAudioRoutesObserver) throws RemoteException;

    void stopBluetoothSco(IBinder iBinder) throws RemoteException;

    void stopLoudnessCodecUpdates(int i) throws RemoteException;

    boolean supportsBluetoothVariableLatency() throws RemoteException;

    int trackPlayer(PlayerBase.PlayerIdCard playerIdCard) throws RemoteException;

    int trackRecorder(IBinder iBinder) throws RemoteException;

    void unloadSoundEffects() throws RemoteException;

    void unregisterAudioFeatureCallback(IAudioFeatureCallback iAudioFeatureCallback, String str) throws RemoteException;

    void unregisterAudioFocusClient(String str) throws RemoteException;

    void unregisterAudioPolicy(IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void unregisterAudioPolicyAsync(IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void unregisterAudioServerStateDispatcher(IAudioServerStateDispatcher iAudioServerStateDispatcher) throws RemoteException;

    void unregisterCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher iCapturePresetDevicesRoleDispatcher) throws RemoteException;

    void unregisterCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher iCommunicationDeviceDispatcher) throws RemoteException;

    void unregisterHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback iSpatializerHeadToSoundStagePoseCallback) throws RemoteException;

    void unregisterLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher iLoudnessCodecUpdatesDispatcher) throws RemoteException;

    void unregisterModeDispatcher(IAudioModeDispatcher iAudioModeDispatcher) throws RemoteException;

    void unregisterPlaybackCallback(IPlaybackConfigDispatcher iPlaybackConfigDispatcher, String str) throws RemoteException;

    void unregisterPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher iPreferredMixerAttributesDispatcher) throws RemoteException;

    void unregisterRecordingCallback(IRecordingConfigDispatcher iRecordingConfigDispatcher) throws RemoteException;

    void unregisterSpatializerCallback(ISpatializerCallback iSpatializerCallback) throws RemoteException;

    void unregisterSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback iSpatializerHeadTrackingModeCallback) throws RemoteException;

    void unregisterSpatializerOutputCallback(ISpatializerOutputCallback iSpatializerOutputCallback) throws RemoteException;

    void unregisterStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher iStrategyNonDefaultDevicesDispatcher) throws RemoteException;

    void unregisterStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher iStrategyPreferredDevicesDispatcher) throws RemoteException;

    void updateKeyboardMuteLedState(boolean z) throws RemoteException;

    int updateMixingRulesForPolicy(android.media.audiopolicy.AudioMix[] audioMixArr, AudioMixingRule[] audioMixingRuleArr, IAudioPolicyCallback iAudioPolicyCallback) throws RemoteException;

    void updateParameters(String str, IBinder iBinder) throws RemoteException;

    public static class Default implements IAudioService {
        @Override // android.media.IAudioService
        public int trackPlayer(PlayerBase.PlayerIdCard pic) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void playerAttributes(int piid, AudioAttributes attr) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void playerEvent(int piid, int event, int eventId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void releasePlayer(int piid) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int trackRecorder(IBinder recorder) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void recorderEvent(int riid, int event) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void releaseRecorder(int riid) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void playerSessionId(int piid, int sessionId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void portEvent(int portId, int event, PersistableBundle extras) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustStreamVolume(int streamType, int direction, int flags, String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustStreamVolumeWithAttribution(int streamType, int direction, int flags, String callingPackage, String attributionTag) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setStreamVolume(int streamType, int index, int flags, String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setStreamVolumeWithAttribution(int streamType, int index, int flags, String callingPackage, String attributionTag) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setDeviceVolume(VolumeInfo vi, AudioDeviceAttributes ada, String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public VolumeInfo getDeviceVolume(VolumeInfo vi, AudioDeviceAttributes ada, String callingPackage) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void handleVolumeKey(KeyEvent event, boolean isOnTv, String callingPackage, String caller) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isStreamMute(int streamType) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void forceRemoteSubmixFullVolume(boolean startForcing, IBinder cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isMasterMute() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setMasterMute(boolean mute, int flags, String callingPackage, int userId, String attributionTag) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getStreamVolume(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getLastHfpScoVolume() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getStreamMinVolume(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getStreamMaxVolume(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public List<android.media.audiopolicy.AudioVolumeGroup> getAudioVolumeGroups() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void setVolumeGroupVolumeIndex(int groupId, int index, int flags, String callingPackage, String attributionTag) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getVolumeGroupVolumeIndex(int groupId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getVolumeGroupMaxVolumeIndex(int groupId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getVolumeGroupMinVolumeIndex(int groupId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getLastAudibleVolumeForVolumeGroup(int groupId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isVolumeGroupMuted(int groupId) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void adjustVolumeGroupVolume(int groupId, int direction, int flags, String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getLastAudibleStreamVolume(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void setSupportedSystemUsages(int[] systemUsages) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int[] getSupportedSystemUsages() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public List<android.media.audiopolicy.AudioProductStrategy> getAudioProductStrategies() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean isMicrophoneMuted() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isUltrasoundSupported() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isHotwordStreamSupported(boolean lookbackAudio) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setMicrophoneMute(boolean on, String callingPackage, int userId, String attributionTag) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setMicrophoneMuteFromSwitch(boolean on) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setRingerModeExternal(int ringerMode, String caller) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setRingerModeInternal(int ringerMode, String caller) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getRingerModeExternal() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getRingerModeInternal() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isValidRingerMode(int ringerMode) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setVibrateSetting(int vibrateType, int vibrateSetting) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getVibrateSetting(int vibrateType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean shouldVibrate(int vibrateType) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setMode(int mode, IBinder cb, String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getMode() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void playSoundEffect(int effectType, int userId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void playSoundEffectVolume(int effectType, float volume) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean loadSoundEffects() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void unloadSoundEffects() throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void reloadAudioSettings() throws RemoteException {
        }

        @Override // android.media.IAudioService
        public Map getSurroundFormats() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public List getReportedSurroundFormats() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean setSurroundFormatEnabled(int audioFormat, boolean enabled) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isSurroundFormatEnabled(int audioFormat) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean setEncodedSurroundMode(int mode) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int getEncodedSurroundMode(int targetSdkVersion) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void setSpeakerphoneOn(IBinder cb, boolean on) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isSpeakerphoneOn() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setBluetoothScoOn(boolean on) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setA2dpSuspended(boolean on) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setBtAudioSuspend(boolean on) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setLeAudioSuspended(boolean enable) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothScoOn() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothLeCgOn() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setBluetoothA2dpOn(boolean on) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothA2dpOn() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int requestAudioFocus(AudioAttributes aa, int durationHint, IBinder cb, IAudioFocusDispatcher fd, String clientId, String callingPackageName, String attributionTag, int flags, IAudioPolicyCallback pcb, int sdk) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int abandonAudioFocus(IAudioFocusDispatcher fd, String clientId, AudioAttributes aa, String callingPackageName) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void unregisterAudioFocusClient(String clientId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getCurrentAudioFocus() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void setSwbParameters(String keyValuePairs) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setScoParameters(String name, boolean hasNrecEnabled, boolean hasWbsEnabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void startBluetoothSco(IBinder cb, int targetSdkVersion) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void startBluetoothScoVirtualCall(IBinder cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void stopBluetoothSco(IBinder cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void forceVolumeControlStream(int streamType, IBinder cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setRingtonePlayer(IRingtonePlayer player) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public IRingtonePlayer getRingtonePlayer() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int getUiSoundsStreamType() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public List getIndependentStreamTypes() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int getStreamTypeAlias(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isVolumeControlUsingVolumeGroups() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerStreamAliasingDispatcher(IStreamAliasingDispatcher isad, boolean register) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setNotifAliasRingForTest(boolean alias) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setWiredDeviceConnectionState(AudioDeviceAttributes aa, int state, String caller) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void handleBluetoothA2dpActiveDeviceChange(BluetoothDevice device, int state, int profile, boolean suppressNoisyIntent, int a2dpVolume) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public AudioRoutesInfo startWatchingRoutes(IAudioRoutesObserver observer) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean isCameraSoundForced() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setVolumeController(IVolumeController controller) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public IVolumeController getVolumeController() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void notifyVolumeControllerVisible(IVolumeController controller, boolean visible) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isStreamAffectedByRingerMode(int streamType) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isStreamAffectedByMute(int streamType) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isStreamMutableByUi(int streamType) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void disableSafeMediaVolume(String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void lowerVolumeToRs1(String callingPackage) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public float getOutputRs2UpperBound() throws RemoteException {
            return 0.0f;
        }

        @Override // android.media.IAudioService
        public void setOutputRs2UpperBound(float rs2Value) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public float getCsd() throws RemoteException {
            return 0.0f;
        }

        @Override // android.media.IAudioService
        public void setCsd(float csd) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void forceUseFrameworkMel(boolean useFrameworkMel) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void forceComputeCsdOnAllDevices(boolean computeCsdOnAllDevices) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isCsdEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isCsdAsAFeatureAvailable() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isCsdAsAFeatureEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setCsdAsAFeatureEnabled(boolean csdToggleValue) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setBluetoothAudioDeviceCategory_legacy(String address, boolean isBle, int deviceCategory) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getBluetoothAudioDeviceCategory_legacy(String address, boolean isBle) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean setBluetoothAudioDeviceCategory(String address, int deviceCategory) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int getBluetoothAudioDeviceCategory(String address) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothAudioDeviceCategoryFixed(String address) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int setHdmiSystemAudioSupported(boolean on) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isHdmiSystemAudioSupported() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public String registerAudioPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb, boolean hasFocusListener, boolean isFocusPolicy, boolean isTestFocusPolicy, boolean isVolumeController, IMediaProjection projection, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void unregisterAudioPolicyAsync(IAudioPolicyCallback pcb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public List<android.media.audiopolicy.AudioMix> getRegisteredPolicyMixes() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void unregisterAudioPolicy(IAudioPolicyCallback pcb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int addMixForPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int removeMixForPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int updateMixingRulesForPolicy(android.media.audiopolicy.AudioMix[] mixesToUpdate, AudioMixingRule[] updatedMixingRules, IAudioPolicyCallback pcb) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int setFocusPropertiesForPolicy(int duckingBehavior, IAudioPolicyCallback pcb) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void setVolumePolicy(VolumePolicy policy) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean hasRegisteredDynamicPolicy() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerRecordingCallback(IRecordingConfigDispatcher rcdb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterRecordingCallback(IRecordingConfigDispatcher rcdb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public List<AudioRecordingConfiguration> getActiveRecordingConfigurations() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void registerPlaybackCallback(IPlaybackConfigDispatcher pcdb, String pkgName) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterPlaybackCallback(IPlaybackConfigDispatcher pcdb, String pkgName) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public List<AudioPlaybackConfiguration> getActivePlaybackConfigurations() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int getFocusRampTimeMs(int focusGain, AudioAttributes attr) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int dispatchFocusChange(AudioFocusInfo afi, int focusChange, IAudioPolicyCallback pcb) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int dispatchFocusChangeWithFade(AudioFocusInfo afi, int focusChange, IAudioPolicyCallback pcb, List<AudioFocusInfo> otherActiveAfis, FadeManagerConfiguration transientFadeMgrConfig) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void playerHasOpPlayAudio(int piid, boolean hasOpPlayAudio) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void handleBluetoothActiveDeviceChanged(BluetoothDevice newDevice, BluetoothDevice previousDevice, BluetoothProfileConnectionInfo info) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setFocusRequestResultFromExtPolicy(AudioFocusInfo afi, int requestResult, IAudioPolicyCallback pcb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void registerAudioServerStateDispatcher(IAudioServerStateDispatcher asd) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterAudioServerStateDispatcher(IAudioServerStateDispatcher asd) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isAudioServerRunning() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int setUidDeviceAffinity(IAudioPolicyCallback pcb, int uid, int[] deviceTypes, String[] deviceAddresses) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int removeUidDeviceAffinity(IAudioPolicyCallback pcb, int uid) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int setUserIdDeviceAffinity(IAudioPolicyCallback pcb, int userId, int[] deviceTypes, String[] deviceAddresses) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int removeUserIdDeviceAffinity(IAudioPolicyCallback pcb, int userId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean hasHapticChannels(Uri uri) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isCallScreeningModeSupported() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int setPreferredDevicesForStrategy(int strategy, List<AudioDeviceAttributes> devices) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int removePreferredDevicesForStrategy(int strategy) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getPreferredDevicesForStrategy(int strategy) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int setDeviceAsNonDefaultForStrategy(int strategy, AudioDeviceAttributes device) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int removeDeviceAsNonDefaultForStrategy(int strategy, AudioDeviceAttributes device) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getNonDefaultDevicesForStrategy(int strategy) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getDevicesForAttributes(AudioAttributes attributes) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getDevicesForAttributesUnprotected(AudioAttributes attributes) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void addOnDevicesForAttributesChangedListener(AudioAttributes attributes, IDevicesForAttributesCallback callback) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void removeOnDevicesForAttributesChangedListener(IDevicesForAttributesCallback callback) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int setAllowedCapturePolicy(int capturePolicy) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getAllowedCapturePolicy() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void registerStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void registerStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setRttEnabled(boolean rttEnabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setDeviceVolumeBehavior(AudioDeviceAttributes device, int deviceVolumeBehavior, String pkgName) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getDeviceVolumeBehavior(AudioDeviceAttributes device) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void setMultiAudioFocusEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void cacheParameters(String keyValuePairs) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int setPreferredDevicesForCapturePreset(int capturePreset, List<AudioDeviceAttributes> devices) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int clearPreferredDevicesForCapturePreset(int capturePreset) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getPreferredDevicesForCapturePreset(int capturePreset) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void registerCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustSuggestedStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustVolume(int direction, int flags) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void adjustSuggestedStreamVolume(int direction, int suggestedStreamType, int flags) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isMusicActive(boolean remotely) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int getDeviceMaskForStream(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int[] getAvailableCommunicationDeviceIds() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean setCommunicationDevice(IBinder cb, int portId) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public int getCommunicationDevice() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void registerCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean areNavigationRepeatSoundEffectsEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setNavigationRepeatSoundEffectsEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isHomeSoundEffectEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setHomeSoundEffectEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean setAdditionalOutputDeviceDelay(AudioDeviceAttributes device, long delayMillis) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public long getAdditionalOutputDeviceDelay(AudioDeviceAttributes device) throws RemoteException {
            return 0L;
        }

        @Override // android.media.IAudioService
        public long getMaxAdditionalOutputDeviceDelay(AudioDeviceAttributes device) throws RemoteException {
            return 0L;
        }

        @Override // android.media.IAudioService
        public int requestAudioFocusForTest(AudioAttributes aa, int durationHint, IBinder cb, IAudioFocusDispatcher fd, String clientId, String callingPackageName, int flags, int uid, int sdk) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int abandonAudioFocusForTest(IAudioFocusDispatcher fd, String clientId, AudioAttributes aa, String callingPackageName) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public long getFadeOutDurationOnFocusLossMillis(AudioAttributes aa) throws RemoteException {
            return 0L;
        }

        @Override // android.media.IAudioService
        public List getFocusDuckedUidsForTest() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public long getFocusFadeOutDurationForTest() throws RemoteException {
            return 0L;
        }

        @Override // android.media.IAudioService
        public long getFocusUnmuteDelayAfterFadeOutForTest() throws RemoteException {
            return 0L;
        }

        @Override // android.media.IAudioService
        public boolean enterAudioFocusFreezeForTest(IBinder cb, int[] uids) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean exitAudioFocusFreezeForTest(IBinder cb) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerModeDispatcher(IAudioModeDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterModeDispatcher(IAudioModeDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getSpatializerImmersiveAudioLevel() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public boolean isSpatializerEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isSpatializerAvailable() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isSpatializerAvailableForDevice(AudioDeviceAttributes device) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean hasHeadTracker(AudioDeviceAttributes device) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setHeadTrackerEnabled(boolean enabled, AudioDeviceAttributes device) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isHeadTrackerEnabled(AudioDeviceAttributes device) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isHeadTrackerAvailable() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerSpatializerHeadTrackerAvailableCallback(ISpatializerHeadTrackerAvailableCallback cb, boolean register) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setSpatializerEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean canBeSpatialized(AudioAttributes aa, AudioFormat af) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerSpatializerCallback(ISpatializerCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterSpatializerCallback(ISpatializerCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void registerSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void registerHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public List<AudioDeviceAttributes> getSpatializerCompatibleAudioDevices() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void addSpatializerCompatibleAudioDevice(AudioDeviceAttributes ada) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void removeSpatializerCompatibleAudioDevice(AudioDeviceAttributes ada) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setDesiredHeadTrackingMode(int mode) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getDesiredHeadTrackingMode() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int[] getSupportedHeadTrackingModes() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int getActualHeadTrackingMode() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void setSpatializerGlobalTransform(float[] transform) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void recenterHeadTracker() throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setSpatializerParameter(int key, byte[] value) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void getSpatializerParameter(int key, byte[] value) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getSpatializerOutput() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void registerSpatializerOutputCallback(ISpatializerOutputCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterSpatializerOutputCallback(ISpatializerOutputCallback cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isVolumeFixed() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public VolumeInfo getDefaultVolumeInfo() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean isPstnCallAudioInterceptable() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void muteAwaitConnection(int[] usagesToMute, AudioDeviceAttributes dev, long timeOutMs) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void cancelMuteAwaitConnection(AudioDeviceAttributes dev) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public AudioDeviceAttributes getMutingExpectedDevice() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void registerMuteAwaitConnectionDispatcher(IMuteAwaitConnectionCallback cb, boolean register) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setTestDeviceConnectionState(AudioDeviceAttributes device, boolean connected) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void registerDeviceVolumeBehaviorDispatcher(boolean register, IDeviceVolumeBehaviorDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public List<AudioFocusInfo> getFocusStack() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean sendFocusLoss(AudioFocusInfo focusLoser, IAudioPolicyCallback apcb) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void addAssistantServicesUids(int[] assistantUID) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void removeAssistantServicesUids(int[] assistantUID) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setActiveAssistantServiceUids(int[] activeUids) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int[] getAssistantServicesUids() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int[] getActiveAssistantServiceUids() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void registerDeviceVolumeDispatcherForAbsoluteVolume(boolean register, IAudioDeviceVolumeDispatcher cb, String packageName, AudioDeviceAttributes device, List<VolumeInfo> volumes, boolean handlesvolumeAdjustment, int volumeBehavior) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public AudioHalVersionInfo getHalVersion() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int setPreferredMixerAttributes(AudioAttributes aa, int portId, AudioMixerAttributes mixerAttributes) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int clearPreferredMixerAttributes(AudioAttributes aa, int portId) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void registerPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean supportsBluetoothVariableLatency() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setBluetoothVariableLatencyEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothVariableLatencyEnabled() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void registerLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher dispatcher) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void startLoudnessCodecUpdates(int sessionId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void stopLoudnessCodecUpdates(int sessionId) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void addLoudnessCodecInfo(int sessionId, int mediaCodecHash, LoudnessCodecInfo codecInfo) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void removeLoudnessCodecInfo(int sessionId, LoudnessCodecInfo codecInfo) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public PersistableBundle getLoudnessParams(LoudnessCodecInfo codecInfo) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public int setFadeManagerConfigurationForFocusLoss(FadeManagerConfiguration fmcForFocusLoss) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int clearFadeManagerConfigurationForFocusLoss() throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public FadeManagerConfiguration getFadeManagerConfigurationForFocusLoss() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean shouldNotificationSoundPlay(AudioAttributes aa) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public String setAudioFeature(String feature, IBinder cb) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public String getAudioFeature(String feature) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void registerAudioFeatureCallback(IAudioFeatureCallback callback, String arg0) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void unregisterAudioFeatureCallback(IAudioFeatureCallback callback, String arg0) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getStreamVolumeForSlientKey(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getStreamMinVolumeForSlientKey(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public int getAppMediaVolume(String appName) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void updateParameters(String para, IBinder cb) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isKTVSurpported(String keys, String pkgname) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isPKGSupportFeature(int feature, String keys, String pkgname) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void setAiCaptionGameOnParameters(String keys) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void setRemoteOnParameters(String keys) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isSupportleaFeature() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public String isVcrtSetModeInCall() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean getVcrtRingRunning() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isPKGSupportFeatureForeground(int feature, String keys, String pkgname) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isPKGSupportParamters(int feature, String keys) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public String getAudioFeatureParamters(String keys) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean checkDispatchVolumeKeyEvent(int keyCode, int action, String pkgInfo) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void dispatchTouchBriefEvent(int action, long downTime, long eventTime, String pkgName) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public String getSpkBVMLevel(String keys) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public void sendVolumeKeyEvent_cust(KeyEvent keyEvent) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public String isSupportSpkBVMCase(String keys) throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean isZenmodSurpported(String keys, String pkgname, String FilePath, long length) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean AdjustZenModeUtils(String pkgname) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void PlaybackDetectionCallBack(String tag, String state, String packageName, int usage, String mPlayerAddr, PlayerBase.PlayerIdCard pic) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean isSmartRingModeEnable() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isMotorModeSupportPlayback(String pkgname) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isA2dpPlaying() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public String getBtActiveDeviceName() throws RemoteException {
            return null;
        }

        @Override // android.media.IAudioService
        public boolean isDialingOrInCall(String callingPackage) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothScoAvailableOffCall(boolean support, String callingPackage) throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public boolean isBluetoothHeadsetForMistouchPrevention() throws RemoteException {
            return false;
        }

        @Override // android.media.IAudioService
        public void sendMediaKeyCodePlayForApp(String pkgname) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public void shouldShowOneDialog() throws RemoteException {
        }

        @Override // android.media.IAudioService
        public int getStreamRealVolume(int streamType) throws RemoteException {
            return 0;
        }

        @Override // android.media.IAudioService
        public void updateKeyboardMuteLedState(boolean state) throws RemoteException {
        }

        @Override // android.media.IAudioService
        public boolean getVivoLeActive() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    public static abstract class Stub extends Binder implements IAudioService {
        public static final String DESCRIPTOR = "android.media.IAudioService";
        static final int TRANSACTION_AdjustZenModeUtils = 297;
        static final int TRANSACTION_PlaybackDetectionCallBack = 298;
        static final int TRANSACTION_abandonAudioFocus = 74;
        static final int TRANSACTION_abandonAudioFocusForTest = 197;
        static final int TRANSACTION_addAssistantServicesUids = 248;
        static final int TRANSACTION_addLoudnessCodecInfo = 266;
        static final int TRANSACTION_addMixForPolicy = 124;
        static final int TRANSACTION_addOnDevicesForAttributesChangedListener = 159;
        static final int TRANSACTION_addSpatializerCompatibleAudioDevice = 224;
        static final int TRANSACTION_adjustStreamVolume = 10;
        static final int TRANSACTION_adjustStreamVolumeForUid = 177;
        static final int TRANSACTION_adjustStreamVolumeWithAttribution = 11;
        static final int TRANSACTION_adjustSuggestedStreamVolume = 181;
        static final int TRANSACTION_adjustSuggestedStreamVolumeForUid = 178;
        static final int TRANSACTION_adjustVolume = 180;
        static final int TRANSACTION_adjustVolumeGroupVolume = 32;
        static final int TRANSACTION_areNavigationRepeatSoundEffectsEnabled = 189;
        static final int TRANSACTION_cacheParameters = 171;
        static final int TRANSACTION_canBeSpatialized = 216;
        static final int TRANSACTION_cancelMuteAwaitConnection = 241;
        static final int TRANSACTION_checkDispatchVolumeKeyEvent = 291;
        static final int TRANSACTION_clearFadeManagerConfigurationForFocusLoss = 270;
        static final int TRANSACTION_clearPreferredDevicesForCapturePreset = 173;
        static final int TRANSACTION_clearPreferredMixerAttributes = 256;
        static final int TRANSACTION_disableSafeMediaVolume = 101;
        static final int TRANSACTION_dispatchFocusChange = 137;
        static final int TRANSACTION_dispatchFocusChangeWithFade = 138;
        static final int TRANSACTION_dispatchTouchBriefEvent = 292;
        static final int TRANSACTION_enterAudioFocusFreezeForTest = 202;
        static final int TRANSACTION_exitAudioFocusFreezeForTest = 203;
        static final int TRANSACTION_forceComputeCsdOnAllDevices = 108;
        static final int TRANSACTION_forceRemoteSubmixFullVolume = 18;
        static final int TRANSACTION_forceUseFrameworkMel = 107;
        static final int TRANSACTION_forceVolumeControlStream = 82;
        static final int TRANSACTION_getActiveAssistantServiceUids = 252;
        static final int TRANSACTION_getActivePlaybackConfigurations = 135;
        static final int TRANSACTION_getActiveRecordingConfigurations = 132;
        static final int TRANSACTION_getActualHeadTrackingMode = 229;
        static final int TRANSACTION_getAdditionalOutputDeviceDelay = 194;
        static final int TRANSACTION_getAllowedCapturePolicy = 162;
        static final int TRANSACTION_getAppMediaVolume = 279;
        static final int TRANSACTION_getAssistantServicesUids = 251;
        static final int TRANSACTION_getAudioFeature = 274;
        static final int TRANSACTION_getAudioFeatureParamters = 290;
        static final int TRANSACTION_getAudioProductStrategies = 36;
        static final int TRANSACTION_getAudioVolumeGroups = 25;
        static final int TRANSACTION_getAvailableCommunicationDeviceIds = 184;
        static final int TRANSACTION_getBluetoothAudioDeviceCategory = 116;
        static final int TRANSACTION_getBluetoothAudioDeviceCategory_legacy = 114;
        static final int TRANSACTION_getBtActiveDeviceName = 302;
        static final int TRANSACTION_getCommunicationDevice = 186;
        static final int TRANSACTION_getCsd = 105;
        static final int TRANSACTION_getCurrentAudioFocus = 76;
        static final int TRANSACTION_getDefaultVolumeInfo = 238;
        static final int TRANSACTION_getDesiredHeadTrackingMode = 227;
        static final int TRANSACTION_getDeviceMaskForStream = 183;
        static final int TRANSACTION_getDeviceVolume = 15;
        static final int TRANSACTION_getDeviceVolumeBehavior = 169;
        static final int TRANSACTION_getDevicesForAttributes = 157;
        static final int TRANSACTION_getDevicesForAttributesUnprotected = 158;
        static final int TRANSACTION_getEncodedSurroundMode = 62;
        static final int TRANSACTION_getFadeManagerConfigurationForFocusLoss = 271;
        static final int TRANSACTION_getFadeOutDurationOnFocusLossMillis = 198;
        static final int TRANSACTION_getFocusDuckedUidsForTest = 199;
        static final int TRANSACTION_getFocusFadeOutDurationForTest = 200;
        static final int TRANSACTION_getFocusRampTimeMs = 136;
        static final int TRANSACTION_getFocusStack = 246;
        static final int TRANSACTION_getFocusUnmuteDelayAfterFadeOutForTest = 201;
        static final int TRANSACTION_getHalVersion = 254;
        static final int TRANSACTION_getIndependentStreamTypes = 86;
        static final int TRANSACTION_getLastAudibleStreamVolume = 33;
        static final int TRANSACTION_getLastAudibleVolumeForVolumeGroup = 30;
        static final int TRANSACTION_getLastHfpScoVolume = 22;
        static final int TRANSACTION_getLoudnessParams = 268;
        static final int TRANSACTION_getMaxAdditionalOutputDeviceDelay = 195;
        static final int TRANSACTION_getMode = 51;
        static final int TRANSACTION_getMutingExpectedDevice = 242;
        static final int TRANSACTION_getNonDefaultDevicesForStrategy = 156;
        static final int TRANSACTION_getOutputRs2UpperBound = 103;
        static final int TRANSACTION_getPreferredDevicesForCapturePreset = 174;
        static final int TRANSACTION_getPreferredDevicesForStrategy = 153;
        static final int TRANSACTION_getRegisteredPolicyMixes = 122;
        static final int TRANSACTION_getReportedSurroundFormats = 58;
        static final int TRANSACTION_getRingerModeExternal = 44;
        static final int TRANSACTION_getRingerModeInternal = 45;
        static final int TRANSACTION_getRingtonePlayer = 84;
        static final int TRANSACTION_getSpatializerCompatibleAudioDevices = 223;
        static final int TRANSACTION_getSpatializerImmersiveAudioLevel = 206;
        static final int TRANSACTION_getSpatializerOutput = 234;
        static final int TRANSACTION_getSpatializerParameter = 233;
        static final int TRANSACTION_getSpkBVMLevel = 293;
        static final int TRANSACTION_getStreamMaxVolume = 24;
        static final int TRANSACTION_getStreamMinVolume = 23;
        static final int TRANSACTION_getStreamMinVolumeForSlientKey = 278;
        static final int TRANSACTION_getStreamRealVolume = 308;
        static final int TRANSACTION_getStreamTypeAlias = 87;
        static final int TRANSACTION_getStreamVolume = 21;
        static final int TRANSACTION_getStreamVolumeForSlientKey = 277;
        static final int TRANSACTION_getSupportedHeadTrackingModes = 228;
        static final int TRANSACTION_getSupportedSystemUsages = 35;
        static final int TRANSACTION_getSurroundFormats = 57;
        static final int TRANSACTION_getUiSoundsStreamType = 85;
        static final int TRANSACTION_getVcrtRingRunning = 287;
        static final int TRANSACTION_getVibrateSetting = 48;
        static final int TRANSACTION_getVivoLeActive = 310;
        static final int TRANSACTION_getVolumeController = 96;
        static final int TRANSACTION_getVolumeGroupMaxVolumeIndex = 28;
        static final int TRANSACTION_getVolumeGroupMinVolumeIndex = 29;
        static final int TRANSACTION_getVolumeGroupVolumeIndex = 27;
        static final int TRANSACTION_handleBluetoothA2dpActiveDeviceChange = 92;
        static final int TRANSACTION_handleBluetoothActiveDeviceChanged = 140;
        static final int TRANSACTION_handleVolumeKey = 16;
        static final int TRANSACTION_hasHapticChannels = 149;
        static final int TRANSACTION_hasHeadTracker = 210;
        static final int TRANSACTION_hasRegisteredDynamicPolicy = 129;
        static final int TRANSACTION_isA2dpPlaying = 301;
        static final int TRANSACTION_isAudioServerRunning = 144;
        static final int TRANSACTION_isBluetoothA2dpOn = 72;
        static final int TRANSACTION_isBluetoothAudioDeviceCategoryFixed = 117;
        static final int TRANSACTION_isBluetoothHeadsetForMistouchPrevention = 305;
        static final int TRANSACTION_isBluetoothLeCgOn = 70;
        static final int TRANSACTION_isBluetoothScoAvailableOffCall = 304;
        static final int TRANSACTION_isBluetoothScoOn = 69;
        static final int TRANSACTION_isBluetoothVariableLatencyEnabled = 261;
        static final int TRANSACTION_isCallScreeningModeSupported = 150;
        static final int TRANSACTION_isCameraSoundForced = 94;
        static final int TRANSACTION_isCsdAsAFeatureAvailable = 110;
        static final int TRANSACTION_isCsdAsAFeatureEnabled = 111;
        static final int TRANSACTION_isCsdEnabled = 109;
        static final int TRANSACTION_isDialingOrInCall = 303;
        static final int TRANSACTION_isHdmiSystemAudioSupported = 119;
        static final int TRANSACTION_isHeadTrackerAvailable = 213;
        static final int TRANSACTION_isHeadTrackerEnabled = 212;
        static final int TRANSACTION_isHomeSoundEffectEnabled = 191;
        static final int TRANSACTION_isHotwordStreamSupported = 39;
        static final int TRANSACTION_isKTVSurpported = 281;
        static final int TRANSACTION_isMasterMute = 19;
        static final int TRANSACTION_isMicrophoneMuted = 37;
        static final int TRANSACTION_isMotorModeSupportPlayback = 300;
        static final int TRANSACTION_isMusicActive = 182;
        static final int TRANSACTION_isPKGSupportFeature = 282;
        static final int TRANSACTION_isPKGSupportFeatureForeground = 288;
        static final int TRANSACTION_isPKGSupportParamters = 289;
        static final int TRANSACTION_isPstnCallAudioInterceptable = 239;
        static final int TRANSACTION_isSmartRingModeEnable = 299;
        static final int TRANSACTION_isSpatializerAvailable = 208;
        static final int TRANSACTION_isSpatializerAvailableForDevice = 209;
        static final int TRANSACTION_isSpatializerEnabled = 207;
        static final int TRANSACTION_isSpeakerphoneOn = 64;
        static final int TRANSACTION_isStreamAffectedByMute = 99;
        static final int TRANSACTION_isStreamAffectedByRingerMode = 98;
        static final int TRANSACTION_isStreamMutableByUi = 100;
        static final int TRANSACTION_isStreamMute = 17;
        static final int TRANSACTION_isSupportSpkBVMCase = 295;
        static final int TRANSACTION_isSupportleaFeature = 285;
        static final int TRANSACTION_isSurroundFormatEnabled = 60;
        static final int TRANSACTION_isUltrasoundSupported = 38;
        static final int TRANSACTION_isValidRingerMode = 46;
        static final int TRANSACTION_isVcrtSetModeInCall = 286;
        static final int TRANSACTION_isVolumeControlUsingVolumeGroups = 88;
        static final int TRANSACTION_isVolumeFixed = 237;
        static final int TRANSACTION_isVolumeGroupMuted = 31;
        static final int TRANSACTION_isZenmodSurpported = 296;
        static final int TRANSACTION_loadSoundEffects = 54;
        static final int TRANSACTION_lowerVolumeToRs1 = 102;
        static final int TRANSACTION_muteAwaitConnection = 240;
        static final int TRANSACTION_notifyVolumeControllerVisible = 97;
        static final int TRANSACTION_playSoundEffect = 52;
        static final int TRANSACTION_playSoundEffectVolume = 53;
        static final int TRANSACTION_playerAttributes = 2;
        static final int TRANSACTION_playerEvent = 3;
        static final int TRANSACTION_playerHasOpPlayAudio = 139;
        static final int TRANSACTION_playerSessionId = 8;
        static final int TRANSACTION_portEvent = 9;
        static final int TRANSACTION_recenterHeadTracker = 231;
        static final int TRANSACTION_recorderEvent = 6;
        static final int TRANSACTION_registerAudioFeatureCallback = 275;
        static final int TRANSACTION_registerAudioPolicy = 120;
        static final int TRANSACTION_registerAudioServerStateDispatcher = 142;
        static final int TRANSACTION_registerCapturePresetDevicesRoleDispatcher = 175;
        static final int TRANSACTION_registerCommunicationDeviceDispatcher = 187;
        static final int TRANSACTION_registerDeviceVolumeBehaviorDispatcher = 245;
        static final int TRANSACTION_registerDeviceVolumeDispatcherForAbsoluteVolume = 253;
        static final int TRANSACTION_registerHeadToSoundstagePoseCallback = 221;
        static final int TRANSACTION_registerLoudnessCodecUpdatesDispatcher = 262;
        static final int TRANSACTION_registerModeDispatcher = 204;
        static final int TRANSACTION_registerMuteAwaitConnectionDispatcher = 243;
        static final int TRANSACTION_registerPlaybackCallback = 133;
        static final int TRANSACTION_registerPreferredMixerAttributesDispatcher = 257;
        static final int TRANSACTION_registerRecordingCallback = 130;
        static final int TRANSACTION_registerSpatializerCallback = 217;
        static final int TRANSACTION_registerSpatializerHeadTrackerAvailableCallback = 214;
        static final int TRANSACTION_registerSpatializerHeadTrackingCallback = 219;
        static final int TRANSACTION_registerSpatializerOutputCallback = 235;
        static final int TRANSACTION_registerStrategyNonDefaultDevicesDispatcher = 165;
        static final int TRANSACTION_registerStrategyPreferredDevicesDispatcher = 163;
        static final int TRANSACTION_registerStreamAliasingDispatcher = 89;
        static final int TRANSACTION_releasePlayer = 4;
        static final int TRANSACTION_releaseRecorder = 7;
        static final int TRANSACTION_reloadAudioSettings = 56;
        static final int TRANSACTION_removeAssistantServicesUids = 249;
        static final int TRANSACTION_removeDeviceAsNonDefaultForStrategy = 155;
        static final int TRANSACTION_removeLoudnessCodecInfo = 267;
        static final int TRANSACTION_removeMixForPolicy = 125;
        static final int TRANSACTION_removeOnDevicesForAttributesChangedListener = 160;
        static final int TRANSACTION_removePreferredDevicesForStrategy = 152;
        static final int TRANSACTION_removeSpatializerCompatibleAudioDevice = 225;
        static final int TRANSACTION_removeUidDeviceAffinity = 146;
        static final int TRANSACTION_removeUserIdDeviceAffinity = 148;
        static final int TRANSACTION_requestAudioFocus = 73;
        static final int TRANSACTION_requestAudioFocusForTest = 196;
        static final int TRANSACTION_sendFocusLoss = 247;
        static final int TRANSACTION_sendMediaKeyCodePlayForApp = 306;
        static final int TRANSACTION_sendVolumeKeyEvent_cust = 294;
        static final int TRANSACTION_setA2dpSuspended = 66;
        static final int TRANSACTION_setActiveAssistantServiceUids = 250;
        static final int TRANSACTION_setAdditionalOutputDeviceDelay = 193;
        static final int TRANSACTION_setAiCaptionGameOnParameters = 283;
        static final int TRANSACTION_setAllowedCapturePolicy = 161;
        static final int TRANSACTION_setAudioFeature = 273;
        static final int TRANSACTION_setBluetoothA2dpOn = 71;
        static final int TRANSACTION_setBluetoothAudioDeviceCategory = 115;
        static final int TRANSACTION_setBluetoothAudioDeviceCategory_legacy = 113;
        static final int TRANSACTION_setBluetoothScoOn = 65;
        static final int TRANSACTION_setBluetoothVariableLatencyEnabled = 260;
        static final int TRANSACTION_setBtAudioSuspend = 67;
        static final int TRANSACTION_setCommunicationDevice = 185;
        static final int TRANSACTION_setCsd = 106;
        static final int TRANSACTION_setCsdAsAFeatureEnabled = 112;
        static final int TRANSACTION_setDesiredHeadTrackingMode = 226;
        static final int TRANSACTION_setDeviceAsNonDefaultForStrategy = 154;
        static final int TRANSACTION_setDeviceVolume = 14;
        static final int TRANSACTION_setDeviceVolumeBehavior = 168;
        static final int TRANSACTION_setEncodedSurroundMode = 61;
        static final int TRANSACTION_setFadeManagerConfigurationForFocusLoss = 269;
        static final int TRANSACTION_setFocusPropertiesForPolicy = 127;
        static final int TRANSACTION_setFocusRequestResultFromExtPolicy = 141;
        static final int TRANSACTION_setHdmiSystemAudioSupported = 118;
        static final int TRANSACTION_setHeadTrackerEnabled = 211;
        static final int TRANSACTION_setHomeSoundEffectEnabled = 192;
        static final int TRANSACTION_setLeAudioSuspended = 68;
        static final int TRANSACTION_setMasterMute = 20;
        static final int TRANSACTION_setMicrophoneMute = 40;
        static final int TRANSACTION_setMicrophoneMuteFromSwitch = 41;
        static final int TRANSACTION_setMode = 50;
        static final int TRANSACTION_setMultiAudioFocusEnabled = 170;
        static final int TRANSACTION_setNavigationRepeatSoundEffectsEnabled = 190;
        static final int TRANSACTION_setNotifAliasRingForTest = 90;
        static final int TRANSACTION_setOutputRs2UpperBound = 104;
        static final int TRANSACTION_setPreferredDevicesForCapturePreset = 172;
        static final int TRANSACTION_setPreferredDevicesForStrategy = 151;
        static final int TRANSACTION_setPreferredMixerAttributes = 255;
        static final int TRANSACTION_setRemoteOnParameters = 284;
        static final int TRANSACTION_setRingerModeExternal = 42;
        static final int TRANSACTION_setRingerModeInternal = 43;
        static final int TRANSACTION_setRingtonePlayer = 83;
        static final int TRANSACTION_setRttEnabled = 167;
        static final int TRANSACTION_setScoParameters = 78;
        static final int TRANSACTION_setSpatializerEnabled = 215;
        static final int TRANSACTION_setSpatializerGlobalTransform = 230;
        static final int TRANSACTION_setSpatializerParameter = 232;
        static final int TRANSACTION_setSpeakerphoneOn = 63;
        static final int TRANSACTION_setStreamVolume = 12;
        static final int TRANSACTION_setStreamVolumeForUid = 179;
        static final int TRANSACTION_setStreamVolumeWithAttribution = 13;
        static final int TRANSACTION_setSupportedSystemUsages = 34;
        static final int TRANSACTION_setSurroundFormatEnabled = 59;
        static final int TRANSACTION_setSwbParameters = 77;
        static final int TRANSACTION_setTestDeviceConnectionState = 244;
        static final int TRANSACTION_setUidDeviceAffinity = 145;
        static final int TRANSACTION_setUserIdDeviceAffinity = 147;
        static final int TRANSACTION_setVibrateSetting = 47;
        static final int TRANSACTION_setVolumeController = 95;
        static final int TRANSACTION_setVolumeGroupVolumeIndex = 26;
        static final int TRANSACTION_setVolumePolicy = 128;
        static final int TRANSACTION_setWiredDeviceConnectionState = 91;
        static final int TRANSACTION_shouldNotificationSoundPlay = 272;
        static final int TRANSACTION_shouldShowOneDialog = 307;
        static final int TRANSACTION_shouldVibrate = 49;
        static final int TRANSACTION_startBluetoothSco = 79;
        static final int TRANSACTION_startBluetoothScoVirtualCall = 80;
        static final int TRANSACTION_startLoudnessCodecUpdates = 264;
        static final int TRANSACTION_startWatchingRoutes = 93;
        static final int TRANSACTION_stopBluetoothSco = 81;
        static final int TRANSACTION_stopLoudnessCodecUpdates = 265;
        static final int TRANSACTION_supportsBluetoothVariableLatency = 259;
        static final int TRANSACTION_trackPlayer = 1;
        static final int TRANSACTION_trackRecorder = 5;
        static final int TRANSACTION_unloadSoundEffects = 55;
        static final int TRANSACTION_unregisterAudioFeatureCallback = 276;
        static final int TRANSACTION_unregisterAudioFocusClient = 75;
        static final int TRANSACTION_unregisterAudioPolicy = 123;
        static final int TRANSACTION_unregisterAudioPolicyAsync = 121;
        static final int TRANSACTION_unregisterAudioServerStateDispatcher = 143;
        static final int TRANSACTION_unregisterCapturePresetDevicesRoleDispatcher = 176;
        static final int TRANSACTION_unregisterCommunicationDeviceDispatcher = 188;
        static final int TRANSACTION_unregisterHeadToSoundstagePoseCallback = 222;
        static final int TRANSACTION_unregisterLoudnessCodecUpdatesDispatcher = 263;
        static final int TRANSACTION_unregisterModeDispatcher = 205;
        static final int TRANSACTION_unregisterPlaybackCallback = 134;
        static final int TRANSACTION_unregisterPreferredMixerAttributesDispatcher = 258;
        static final int TRANSACTION_unregisterRecordingCallback = 131;
        static final int TRANSACTION_unregisterSpatializerCallback = 218;
        static final int TRANSACTION_unregisterSpatializerHeadTrackingCallback = 220;
        static final int TRANSACTION_unregisterSpatializerOutputCallback = 236;
        static final int TRANSACTION_unregisterStrategyNonDefaultDevicesDispatcher = 166;
        static final int TRANSACTION_unregisterStrategyPreferredDevicesDispatcher = 164;
        static final int TRANSACTION_updateKeyboardMuteLedState = 309;
        static final int TRANSACTION_updateMixingRulesForPolicy = 126;
        static final int TRANSACTION_updateParameters = 280;
        private final PermissionEnforcer mEnforcer;
        static final String[] PERMISSIONS_setDeviceVolume = {Manifest.permission.MODIFY_AUDIO_ROUTING, Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED};
        static final String[] PERMISSIONS_getDeviceVolume = {Manifest.permission.MODIFY_AUDIO_ROUTING, Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED};
        static final String[] PERMISSIONS_getAudioVolumeGroups = {Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, Manifest.permission.MODIFY_AUDIO_ROUTING};
        static final String[] PERMISSIONS_setVolumeGroupVolumeIndex = {Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, Manifest.permission.MODIFY_AUDIO_ROUTING};
        static final String[] PERMISSIONS_getVolumeGroupVolumeIndex = {Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, Manifest.permission.MODIFY_AUDIO_ROUTING};
        static final String[] PERMISSIONS_getVolumeGroupMaxVolumeIndex = {Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, Manifest.permission.MODIFY_AUDIO_ROUTING};
        static final String[] PERMISSIONS_getVolumeGroupMinVolumeIndex = {Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, Manifest.permission.MODIFY_AUDIO_ROUTING};
        static final String[] PERMISSIONS_setDeviceVolumeBehavior = {Manifest.permission.MODIFY_AUDIO_ROUTING, Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED};
        static final String[] PERMISSIONS_getDeviceVolumeBehavior = {Manifest.permission.MODIFY_AUDIO_ROUTING, Manifest.permission.QUERY_AUDIO_STATE, Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED};

        public Stub(PermissionEnforcer enforcer) {
            attachInterface(this, DESCRIPTOR);
            if (enforcer == null) {
                throw new IllegalArgumentException("enforcer cannot be null");
            }
            this.mEnforcer = enforcer;
        }

        @Deprecated
        public Stub() {
            this(PermissionEnforcer.fromContext(ActivityThread.currentActivityThread().getSystemContext()));
        }

        public static IAudioService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IAudioService)) {
                return (IAudioService) iin;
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
                    return "trackPlayer";
                case 2:
                    return "playerAttributes";
                case 3:
                    return "playerEvent";
                case 4:
                    return "releasePlayer";
                case 5:
                    return "trackRecorder";
                case 6:
                    return "recorderEvent";
                case 7:
                    return "releaseRecorder";
                case 8:
                    return "playerSessionId";
                case 9:
                    return "portEvent";
                case 10:
                    return "adjustStreamVolume";
                case 11:
                    return "adjustStreamVolumeWithAttribution";
                case 12:
                    return "setStreamVolume";
                case 13:
                    return "setStreamVolumeWithAttribution";
                case 14:
                    return "setDeviceVolume";
                case 15:
                    return "getDeviceVolume";
                case 16:
                    return "handleVolumeKey";
                case 17:
                    return "isStreamMute";
                case 18:
                    return "forceRemoteSubmixFullVolume";
                case 19:
                    return "isMasterMute";
                case 20:
                    return "setMasterMute";
                case 21:
                    return "getStreamVolume";
                case 22:
                    return "getLastHfpScoVolume";
                case 23:
                    return "getStreamMinVolume";
                case 24:
                    return "getStreamMaxVolume";
                case 25:
                    return "getAudioVolumeGroups";
                case 26:
                    return "setVolumeGroupVolumeIndex";
                case 27:
                    return "getVolumeGroupVolumeIndex";
                case 28:
                    return "getVolumeGroupMaxVolumeIndex";
                case 29:
                    return "getVolumeGroupMinVolumeIndex";
                case 30:
                    return "getLastAudibleVolumeForVolumeGroup";
                case 31:
                    return "isVolumeGroupMuted";
                case 32:
                    return "adjustVolumeGroupVolume";
                case 33:
                    return "getLastAudibleStreamVolume";
                case 34:
                    return "setSupportedSystemUsages";
                case 35:
                    return "getSupportedSystemUsages";
                case 36:
                    return "getAudioProductStrategies";
                case 37:
                    return "isMicrophoneMuted";
                case 38:
                    return "isUltrasoundSupported";
                case 39:
                    return "isHotwordStreamSupported";
                case 40:
                    return "setMicrophoneMute";
                case 41:
                    return "setMicrophoneMuteFromSwitch";
                case 42:
                    return "setRingerModeExternal";
                case 43:
                    return "setRingerModeInternal";
                case 44:
                    return "getRingerModeExternal";
                case 45:
                    return "getRingerModeInternal";
                case 46:
                    return "isValidRingerMode";
                case 47:
                    return "setVibrateSetting";
                case 48:
                    return "getVibrateSetting";
                case 49:
                    return "shouldVibrate";
                case 50:
                    return "setMode";
                case 51:
                    return "getMode";
                case 52:
                    return "playSoundEffect";
                case 53:
                    return "playSoundEffectVolume";
                case 54:
                    return "loadSoundEffects";
                case 55:
                    return "unloadSoundEffects";
                case 56:
                    return "reloadAudioSettings";
                case 57:
                    return "getSurroundFormats";
                case 58:
                    return "getReportedSurroundFormats";
                case 59:
                    return "setSurroundFormatEnabled";
                case 60:
                    return "isSurroundFormatEnabled";
                case 61:
                    return "setEncodedSurroundMode";
                case 62:
                    return "getEncodedSurroundMode";
                case 63:
                    return "setSpeakerphoneOn";
                case 64:
                    return "isSpeakerphoneOn";
                case 65:
                    return "setBluetoothScoOn";
                case 66:
                    return "setA2dpSuspended";
                case 67:
                    return "setBtAudioSuspend";
                case 68:
                    return "setLeAudioSuspended";
                case 69:
                    return "isBluetoothScoOn";
                case 70:
                    return "isBluetoothLeCgOn";
                case 71:
                    return "setBluetoothA2dpOn";
                case 72:
                    return "isBluetoothA2dpOn";
                case 73:
                    return "requestAudioFocus";
                case 74:
                    return "abandonAudioFocus";
                case 75:
                    return "unregisterAudioFocusClient";
                case 76:
                    return "getCurrentAudioFocus";
                case 77:
                    return "setSwbParameters";
                case 78:
                    return "setScoParameters";
                case 79:
                    return "startBluetoothSco";
                case 80:
                    return "startBluetoothScoVirtualCall";
                case 81:
                    return "stopBluetoothSco";
                case 82:
                    return "forceVolumeControlStream";
                case 83:
                    return "setRingtonePlayer";
                case 84:
                    return "getRingtonePlayer";
                case 85:
                    return "getUiSoundsStreamType";
                case 86:
                    return "getIndependentStreamTypes";
                case 87:
                    return "getStreamTypeAlias";
                case 88:
                    return "isVolumeControlUsingVolumeGroups";
                case 89:
                    return "registerStreamAliasingDispatcher";
                case 90:
                    return "setNotifAliasRingForTest";
                case 91:
                    return "setWiredDeviceConnectionState";
                case 92:
                    return "handleBluetoothA2dpActiveDeviceChange";
                case 93:
                    return "startWatchingRoutes";
                case 94:
                    return "isCameraSoundForced";
                case 95:
                    return "setVolumeController";
                case 96:
                    return "getVolumeController";
                case 97:
                    return "notifyVolumeControllerVisible";
                case 98:
                    return "isStreamAffectedByRingerMode";
                case 99:
                    return "isStreamAffectedByMute";
                case 100:
                    return "isStreamMutableByUi";
                case 101:
                    return "disableSafeMediaVolume";
                case 102:
                    return "lowerVolumeToRs1";
                case 103:
                    return "getOutputRs2UpperBound";
                case 104:
                    return "setOutputRs2UpperBound";
                case 105:
                    return "getCsd";
                case 106:
                    return "setCsd";
                case 107:
                    return "forceUseFrameworkMel";
                case 108:
                    return "forceComputeCsdOnAllDevices";
                case 109:
                    return "isCsdEnabled";
                case 110:
                    return "isCsdAsAFeatureAvailable";
                case 111:
                    return "isCsdAsAFeatureEnabled";
                case 112:
                    return "setCsdAsAFeatureEnabled";
                case 113:
                    return "setBluetoothAudioDeviceCategory_legacy";
                case 114:
                    return "getBluetoothAudioDeviceCategory_legacy";
                case 115:
                    return "setBluetoothAudioDeviceCategory";
                case 116:
                    return "getBluetoothAudioDeviceCategory";
                case 117:
                    return "isBluetoothAudioDeviceCategoryFixed";
                case 118:
                    return "setHdmiSystemAudioSupported";
                case 119:
                    return "isHdmiSystemAudioSupported";
                case 120:
                    return "registerAudioPolicy";
                case 121:
                    return "unregisterAudioPolicyAsync";
                case 122:
                    return "getRegisteredPolicyMixes";
                case 123:
                    return "unregisterAudioPolicy";
                case 124:
                    return "addMixForPolicy";
                case 125:
                    return "removeMixForPolicy";
                case 126:
                    return "updateMixingRulesForPolicy";
                case 127:
                    return "setFocusPropertiesForPolicy";
                case 128:
                    return "setVolumePolicy";
                case 129:
                    return "hasRegisteredDynamicPolicy";
                case 130:
                    return "registerRecordingCallback";
                case 131:
                    return "unregisterRecordingCallback";
                case 132:
                    return "getActiveRecordingConfigurations";
                case 133:
                    return "registerPlaybackCallback";
                case 134:
                    return "unregisterPlaybackCallback";
                case 135:
                    return "getActivePlaybackConfigurations";
                case 136:
                    return "getFocusRampTimeMs";
                case 137:
                    return "dispatchFocusChange";
                case 138:
                    return "dispatchFocusChangeWithFade";
                case 139:
                    return "playerHasOpPlayAudio";
                case 140:
                    return "handleBluetoothActiveDeviceChanged";
                case 141:
                    return "setFocusRequestResultFromExtPolicy";
                case 142:
                    return "registerAudioServerStateDispatcher";
                case 143:
                    return "unregisterAudioServerStateDispatcher";
                case 144:
                    return "isAudioServerRunning";
                case 145:
                    return "setUidDeviceAffinity";
                case 146:
                    return "removeUidDeviceAffinity";
                case 147:
                    return "setUserIdDeviceAffinity";
                case 148:
                    return "removeUserIdDeviceAffinity";
                case 149:
                    return "hasHapticChannels";
                case 150:
                    return "isCallScreeningModeSupported";
                case 151:
                    return "setPreferredDevicesForStrategy";
                case 152:
                    return "removePreferredDevicesForStrategy";
                case 153:
                    return "getPreferredDevicesForStrategy";
                case 154:
                    return "setDeviceAsNonDefaultForStrategy";
                case 155:
                    return "removeDeviceAsNonDefaultForStrategy";
                case 156:
                    return "getNonDefaultDevicesForStrategy";
                case 157:
                    return "getDevicesForAttributes";
                case 158:
                    return "getDevicesForAttributesUnprotected";
                case 159:
                    return "addOnDevicesForAttributesChangedListener";
                case 160:
                    return "removeOnDevicesForAttributesChangedListener";
                case 161:
                    return "setAllowedCapturePolicy";
                case 162:
                    return "getAllowedCapturePolicy";
                case 163:
                    return "registerStrategyPreferredDevicesDispatcher";
                case 164:
                    return "unregisterStrategyPreferredDevicesDispatcher";
                case 165:
                    return "registerStrategyNonDefaultDevicesDispatcher";
                case 166:
                    return "unregisterStrategyNonDefaultDevicesDispatcher";
                case 167:
                    return "setRttEnabled";
                case 168:
                    return "setDeviceVolumeBehavior";
                case 169:
                    return "getDeviceVolumeBehavior";
                case 170:
                    return "setMultiAudioFocusEnabled";
                case 171:
                    return "cacheParameters";
                case 172:
                    return "setPreferredDevicesForCapturePreset";
                case 173:
                    return "clearPreferredDevicesForCapturePreset";
                case 174:
                    return "getPreferredDevicesForCapturePreset";
                case 175:
                    return "registerCapturePresetDevicesRoleDispatcher";
                case 176:
                    return "unregisterCapturePresetDevicesRoleDispatcher";
                case 177:
                    return "adjustStreamVolumeForUid";
                case 178:
                    return "adjustSuggestedStreamVolumeForUid";
                case 179:
                    return "setStreamVolumeForUid";
                case 180:
                    return "adjustVolume";
                case 181:
                    return "adjustSuggestedStreamVolume";
                case 182:
                    return "isMusicActive";
                case 183:
                    return "getDeviceMaskForStream";
                case 184:
                    return "getAvailableCommunicationDeviceIds";
                case 185:
                    return "setCommunicationDevice";
                case 186:
                    return "getCommunicationDevice";
                case 187:
                    return "registerCommunicationDeviceDispatcher";
                case 188:
                    return "unregisterCommunicationDeviceDispatcher";
                case 189:
                    return "areNavigationRepeatSoundEffectsEnabled";
                case 190:
                    return "setNavigationRepeatSoundEffectsEnabled";
                case 191:
                    return "isHomeSoundEffectEnabled";
                case 192:
                    return "setHomeSoundEffectEnabled";
                case 193:
                    return "setAdditionalOutputDeviceDelay";
                case 194:
                    return "getAdditionalOutputDeviceDelay";
                case 195:
                    return "getMaxAdditionalOutputDeviceDelay";
                case 196:
                    return "requestAudioFocusForTest";
                case 197:
                    return "abandonAudioFocusForTest";
                case 198:
                    return "getFadeOutDurationOnFocusLossMillis";
                case 199:
                    return "getFocusDuckedUidsForTest";
                case 200:
                    return "getFocusFadeOutDurationForTest";
                case 201:
                    return "getFocusUnmuteDelayAfterFadeOutForTest";
                case 202:
                    return "enterAudioFocusFreezeForTest";
                case 203:
                    return "exitAudioFocusFreezeForTest";
                case 204:
                    return "registerModeDispatcher";
                case 205:
                    return "unregisterModeDispatcher";
                case 206:
                    return "getSpatializerImmersiveAudioLevel";
                case 207:
                    return "isSpatializerEnabled";
                case 208:
                    return "isSpatializerAvailable";
                case 209:
                    return "isSpatializerAvailableForDevice";
                case 210:
                    return "hasHeadTracker";
                case 211:
                    return "setHeadTrackerEnabled";
                case 212:
                    return "isHeadTrackerEnabled";
                case 213:
                    return "isHeadTrackerAvailable";
                case 214:
                    return "registerSpatializerHeadTrackerAvailableCallback";
                case 215:
                    return "setSpatializerEnabled";
                case 216:
                    return "canBeSpatialized";
                case 217:
                    return "registerSpatializerCallback";
                case 218:
                    return "unregisterSpatializerCallback";
                case 219:
                    return "registerSpatializerHeadTrackingCallback";
                case 220:
                    return "unregisterSpatializerHeadTrackingCallback";
                case 221:
                    return "registerHeadToSoundstagePoseCallback";
                case 222:
                    return "unregisterHeadToSoundstagePoseCallback";
                case 223:
                    return "getSpatializerCompatibleAudioDevices";
                case 224:
                    return "addSpatializerCompatibleAudioDevice";
                case 225:
                    return "removeSpatializerCompatibleAudioDevice";
                case 226:
                    return "setDesiredHeadTrackingMode";
                case 227:
                    return "getDesiredHeadTrackingMode";
                case 228:
                    return "getSupportedHeadTrackingModes";
                case 229:
                    return "getActualHeadTrackingMode";
                case 230:
                    return "setSpatializerGlobalTransform";
                case 231:
                    return "recenterHeadTracker";
                case 232:
                    return "setSpatializerParameter";
                case 233:
                    return "getSpatializerParameter";
                case 234:
                    return "getSpatializerOutput";
                case 235:
                    return "registerSpatializerOutputCallback";
                case 236:
                    return "unregisterSpatializerOutputCallback";
                case 237:
                    return "isVolumeFixed";
                case 238:
                    return "getDefaultVolumeInfo";
                case 239:
                    return "isPstnCallAudioInterceptable";
                case 240:
                    return "muteAwaitConnection";
                case 241:
                    return "cancelMuteAwaitConnection";
                case 242:
                    return "getMutingExpectedDevice";
                case 243:
                    return "registerMuteAwaitConnectionDispatcher";
                case 244:
                    return "setTestDeviceConnectionState";
                case 245:
                    return "registerDeviceVolumeBehaviorDispatcher";
                case 246:
                    return "getFocusStack";
                case 247:
                    return "sendFocusLoss";
                case 248:
                    return "addAssistantServicesUids";
                case 249:
                    return "removeAssistantServicesUids";
                case 250:
                    return "setActiveAssistantServiceUids";
                case 251:
                    return "getAssistantServicesUids";
                case 252:
                    return "getActiveAssistantServiceUids";
                case 253:
                    return "registerDeviceVolumeDispatcherForAbsoluteVolume";
                case 254:
                    return "getHalVersion";
                case 255:
                    return "setPreferredMixerAttributes";
                case 256:
                    return "clearPreferredMixerAttributes";
                case 257:
                    return "registerPreferredMixerAttributesDispatcher";
                case 258:
                    return "unregisterPreferredMixerAttributesDispatcher";
                case 259:
                    return "supportsBluetoothVariableLatency";
                case 260:
                    return "setBluetoothVariableLatencyEnabled";
                case 261:
                    return "isBluetoothVariableLatencyEnabled";
                case 262:
                    return "registerLoudnessCodecUpdatesDispatcher";
                case 263:
                    return "unregisterLoudnessCodecUpdatesDispatcher";
                case 264:
                    return "startLoudnessCodecUpdates";
                case 265:
                    return "stopLoudnessCodecUpdates";
                case 266:
                    return "addLoudnessCodecInfo";
                case 267:
                    return "removeLoudnessCodecInfo";
                case 268:
                    return "getLoudnessParams";
                case 269:
                    return "setFadeManagerConfigurationForFocusLoss";
                case 270:
                    return "clearFadeManagerConfigurationForFocusLoss";
                case 271:
                    return "getFadeManagerConfigurationForFocusLoss";
                case 272:
                    return "shouldNotificationSoundPlay";
                case 273:
                    return "setAudioFeature";
                case 274:
                    return "getAudioFeature";
                case 275:
                    return "registerAudioFeatureCallback";
                case 276:
                    return "unregisterAudioFeatureCallback";
                case 277:
                    return "getStreamVolumeForSlientKey";
                case 278:
                    return "getStreamMinVolumeForSlientKey";
                case 279:
                    return "getAppMediaVolume";
                case 280:
                    return "updateParameters";
                case 281:
                    return "isKTVSurpported";
                case 282:
                    return "isPKGSupportFeature";
                case 283:
                    return "setAiCaptionGameOnParameters";
                case 284:
                    return "setRemoteOnParameters";
                case 285:
                    return "isSupportleaFeature";
                case 286:
                    return "isVcrtSetModeInCall";
                case 287:
                    return "getVcrtRingRunning";
                case 288:
                    return "isPKGSupportFeatureForeground";
                case 289:
                    return "isPKGSupportParamters";
                case 290:
                    return "getAudioFeatureParamters";
                case 291:
                    return "checkDispatchVolumeKeyEvent";
                case 292:
                    return "dispatchTouchBriefEvent";
                case 293:
                    return "getSpkBVMLevel";
                case 294:
                    return "sendVolumeKeyEvent_cust";
                case 295:
                    return "isSupportSpkBVMCase";
                case 296:
                    return "isZenmodSurpported";
                case 297:
                    return "AdjustZenModeUtils";
                case 298:
                    return "PlaybackDetectionCallBack";
                case 299:
                    return "isSmartRingModeEnable";
                case 300:
                    return "isMotorModeSupportPlayback";
                case 301:
                    return "isA2dpPlaying";
                case 302:
                    return "getBtActiveDeviceName";
                case 303:
                    return "isDialingOrInCall";
                case 304:
                    return "isBluetoothScoAvailableOffCall";
                case 305:
                    return "isBluetoothHeadsetForMistouchPrevention";
                case 306:
                    return "sendMediaKeyCodePlayForApp";
                case 307:
                    return "shouldShowOneDialog";
                case 308:
                    return "getStreamRealVolume";
                case 309:
                    return "updateKeyboardMuteLedState";
                case 310:
                    return "getVivoLeActive";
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
                    PlayerBase.PlayerIdCard _arg0 = (PlayerBase.PlayerIdCard) data.readTypedObject(PlayerBase.PlayerIdCard.CREATOR);
                    data.enforceNoDataAvail();
                    int _result = trackPlayer(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    AudioAttributes _arg1 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    playerAttributes(_arg02, _arg1);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg12 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    playerEvent(_arg03, _arg12, _arg2);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    releasePlayer(_arg04);
                    return true;
                case 5:
                    IBinder _arg05 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    int _result2 = trackRecorder(_arg05);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    recorderEvent(_arg06, _arg13);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    data.enforceNoDataAvail();
                    releaseRecorder(_arg07);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    playerSessionId(_arg08, _arg14);
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    int _arg15 = data.readInt();
                    PersistableBundle _arg22 = (PersistableBundle) data.readTypedObject(PersistableBundle.CREATOR);
                    data.enforceNoDataAvail();
                    portEvent(_arg09, _arg15, _arg22);
                    return true;
                case 10:
                    return onTransact$adjustStreamVolume$(data, reply);
                case 11:
                    return onTransact$adjustStreamVolumeWithAttribution$(data, reply);
                case 12:
                    return onTransact$setStreamVolume$(data, reply);
                case 13:
                    return onTransact$setStreamVolumeWithAttribution$(data, reply);
                case 14:
                    VolumeInfo _arg010 = (VolumeInfo) data.readTypedObject(VolumeInfo.CREATOR);
                    AudioDeviceAttributes _arg16 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    String _arg23 = data.readString();
                    data.enforceNoDataAvail();
                    setDeviceVolume(_arg010, _arg16, _arg23);
                    reply.writeNoException();
                    return true;
                case 15:
                    VolumeInfo _arg011 = (VolumeInfo) data.readTypedObject(VolumeInfo.CREATOR);
                    AudioDeviceAttributes _arg17 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    String _arg24 = data.readString();
                    data.enforceNoDataAvail();
                    VolumeInfo _result3 = getDeviceVolume(_arg011, _arg17, _arg24);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 16:
                    return onTransact$handleVolumeKey$(data, reply);
                case 17:
                    int _arg012 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result4 = isStreamMute(_arg012);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 18:
                    boolean _arg013 = data.readBoolean();
                    IBinder _arg18 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    forceRemoteSubmixFullVolume(_arg013, _arg18);
                    reply.writeNoException();
                    return true;
                case 19:
                    boolean _result5 = isMasterMute();
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 20:
                    return onTransact$setMasterMute$(data, reply);
                case 21:
                    int _arg014 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result6 = getStreamVolume(_arg014);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 22:
                    int _result7 = getLastHfpScoVolume();
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 23:
                    int _arg015 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result8 = getStreamMinVolume(_arg015);
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 24:
                    int _arg016 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result9 = getStreamMaxVolume(_arg016);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 25:
                    List<android.media.audiopolicy.AudioVolumeGroup> _result10 = getAudioVolumeGroups();
                    reply.writeNoException();
                    reply.writeTypedList(_result10, 1);
                    return true;
                case 26:
                    return onTransact$setVolumeGroupVolumeIndex$(data, reply);
                case 27:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result11 = getVolumeGroupVolumeIndex(_arg017);
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 28:
                    int _arg018 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result12 = getVolumeGroupMaxVolumeIndex(_arg018);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 29:
                    int _arg019 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result13 = getVolumeGroupMinVolumeIndex(_arg019);
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 30:
                    int _arg020 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result14 = getLastAudibleVolumeForVolumeGroup(_arg020);
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 31:
                    int _arg021 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result15 = isVolumeGroupMuted(_arg021);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 32:
                    return onTransact$adjustVolumeGroupVolume$(data, reply);
                case 33:
                    int _arg022 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result16 = getLastAudibleStreamVolume(_arg022);
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    return true;
                case 34:
                    int[] _arg023 = data.createIntArray();
                    data.enforceNoDataAvail();
                    setSupportedSystemUsages(_arg023);
                    reply.writeNoException();
                    return true;
                case 35:
                    int[] _result17 = getSupportedSystemUsages();
                    reply.writeNoException();
                    reply.writeIntArray(_result17);
                    return true;
                case 36:
                    List<android.media.audiopolicy.AudioProductStrategy> _result18 = getAudioProductStrategies();
                    reply.writeNoException();
                    reply.writeTypedList(_result18, 1);
                    return true;
                case 37:
                    boolean _result19 = isMicrophoneMuted();
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case 38:
                    boolean _result20 = isUltrasoundSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 39:
                    boolean _arg024 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result21 = isHotwordStreamSupported(_arg024);
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 40:
                    return onTransact$setMicrophoneMute$(data, reply);
                case 41:
                    boolean _arg025 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setMicrophoneMuteFromSwitch(_arg025);
                    return true;
                case 42:
                    int _arg026 = data.readInt();
                    String _arg19 = data.readString();
                    data.enforceNoDataAvail();
                    setRingerModeExternal(_arg026, _arg19);
                    reply.writeNoException();
                    return true;
                case 43:
                    int _arg027 = data.readInt();
                    String _arg110 = data.readString();
                    data.enforceNoDataAvail();
                    setRingerModeInternal(_arg027, _arg110);
                    reply.writeNoException();
                    return true;
                case 44:
                    int _result22 = getRingerModeExternal();
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 45:
                    int _result23 = getRingerModeInternal();
                    reply.writeNoException();
                    reply.writeInt(_result23);
                    return true;
                case 46:
                    int _arg028 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result24 = isValidRingerMode(_arg028);
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 47:
                    int _arg029 = data.readInt();
                    int _arg111 = data.readInt();
                    data.enforceNoDataAvail();
                    setVibrateSetting(_arg029, _arg111);
                    reply.writeNoException();
                    return true;
                case 48:
                    int _arg030 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result25 = getVibrateSetting(_arg030);
                    reply.writeNoException();
                    reply.writeInt(_result25);
                    return true;
                case 49:
                    int _arg031 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result26 = shouldVibrate(_arg031);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 50:
                    int _arg032 = data.readInt();
                    IBinder _arg112 = data.readStrongBinder();
                    String _arg25 = data.readString();
                    data.enforceNoDataAvail();
                    setMode(_arg032, _arg112, _arg25);
                    reply.writeNoException();
                    return true;
                case 51:
                    int _result27 = getMode();
                    reply.writeNoException();
                    reply.writeInt(_result27);
                    return true;
                case 52:
                    int _arg033 = data.readInt();
                    int _arg113 = data.readInt();
                    data.enforceNoDataAvail();
                    playSoundEffect(_arg033, _arg113);
                    return true;
                case 53:
                    int _arg034 = data.readInt();
                    float _arg114 = data.readFloat();
                    data.enforceNoDataAvail();
                    playSoundEffectVolume(_arg034, _arg114);
                    return true;
                case 54:
                    boolean _result28 = loadSoundEffects();
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 55:
                    unloadSoundEffects();
                    return true;
                case 56:
                    reloadAudioSettings();
                    return true;
                case 57:
                    Map _result29 = getSurroundFormats();
                    reply.writeNoException();
                    reply.writeMap(_result29);
                    return true;
                case 58:
                    List _result30 = getReportedSurroundFormats();
                    reply.writeNoException();
                    reply.writeList(_result30);
                    return true;
                case 59:
                    int _arg035 = data.readInt();
                    boolean _arg115 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result31 = setSurroundFormatEnabled(_arg035, _arg115);
                    reply.writeNoException();
                    reply.writeBoolean(_result31);
                    return true;
                case 60:
                    int _arg036 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result32 = isSurroundFormatEnabled(_arg036);
                    reply.writeNoException();
                    reply.writeBoolean(_result32);
                    return true;
                case 61:
                    int _arg037 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result33 = setEncodedSurroundMode(_arg037);
                    reply.writeNoException();
                    reply.writeBoolean(_result33);
                    return true;
                case 62:
                    int _arg038 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result34 = getEncodedSurroundMode(_arg038);
                    reply.writeNoException();
                    reply.writeInt(_result34);
                    return true;
                case 63:
                    IBinder _arg039 = data.readStrongBinder();
                    boolean _arg116 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSpeakerphoneOn(_arg039, _arg116);
                    reply.writeNoException();
                    return true;
                case 64:
                    boolean _result35 = isSpeakerphoneOn();
                    reply.writeNoException();
                    reply.writeBoolean(_result35);
                    return true;
                case 65:
                    boolean _arg040 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setBluetoothScoOn(_arg040);
                    reply.writeNoException();
                    return true;
                case 66:
                    boolean _arg041 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setA2dpSuspended(_arg041);
                    reply.writeNoException();
                    return true;
                case 67:
                    boolean _arg042 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setBtAudioSuspend(_arg042);
                    reply.writeNoException();
                    return true;
                case 68:
                    boolean _arg043 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setLeAudioSuspended(_arg043);
                    reply.writeNoException();
                    return true;
                case 69:
                    boolean _result36 = isBluetoothScoOn();
                    reply.writeNoException();
                    reply.writeBoolean(_result36);
                    return true;
                case 70:
                    boolean _result37 = isBluetoothLeCgOn();
                    reply.writeNoException();
                    reply.writeBoolean(_result37);
                    return true;
                case 71:
                    boolean _arg044 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setBluetoothA2dpOn(_arg044);
                    reply.writeNoException();
                    return true;
                case 72:
                    boolean _result38 = isBluetoothA2dpOn();
                    reply.writeNoException();
                    reply.writeBoolean(_result38);
                    return true;
                case 73:
                    return onTransact$requestAudioFocus$(data, reply);
                case 74:
                    return onTransact$abandonAudioFocus$(data, reply);
                case 75:
                    String _arg045 = data.readString();
                    data.enforceNoDataAvail();
                    unregisterAudioFocusClient(_arg045);
                    reply.writeNoException();
                    return true;
                case 76:
                    int _result39 = getCurrentAudioFocus();
                    reply.writeNoException();
                    reply.writeInt(_result39);
                    return true;
                case 77:
                    String _arg046 = data.readString();
                    data.enforceNoDataAvail();
                    setSwbParameters(_arg046);
                    reply.writeNoException();
                    return true;
                case 78:
                    String _arg047 = data.readString();
                    boolean _arg117 = data.readBoolean();
                    boolean _arg26 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setScoParameters(_arg047, _arg117, _arg26);
                    reply.writeNoException();
                    return true;
                case 79:
                    IBinder _arg048 = data.readStrongBinder();
                    int _arg118 = data.readInt();
                    data.enforceNoDataAvail();
                    startBluetoothSco(_arg048, _arg118);
                    reply.writeNoException();
                    return true;
                case 80:
                    IBinder _arg049 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    startBluetoothScoVirtualCall(_arg049);
                    reply.writeNoException();
                    return true;
                case 81:
                    IBinder _arg050 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    stopBluetoothSco(_arg050);
                    reply.writeNoException();
                    return true;
                case 82:
                    int _arg051 = data.readInt();
                    IBinder _arg119 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    forceVolumeControlStream(_arg051, _arg119);
                    reply.writeNoException();
                    return true;
                case 83:
                    IRingtonePlayer _arg052 = IRingtonePlayer.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setRingtonePlayer(_arg052);
                    reply.writeNoException();
                    return true;
                case 84:
                    IRingtonePlayer _result40 = getRingtonePlayer();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result40);
                    return true;
                case 85:
                    int _result41 = getUiSoundsStreamType();
                    reply.writeNoException();
                    reply.writeInt(_result41);
                    return true;
                case 86:
                    List _result42 = getIndependentStreamTypes();
                    reply.writeNoException();
                    reply.writeList(_result42);
                    return true;
                case 87:
                    int _arg053 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result43 = getStreamTypeAlias(_arg053);
                    reply.writeNoException();
                    reply.writeInt(_result43);
                    return true;
                case 88:
                    boolean _result44 = isVolumeControlUsingVolumeGroups();
                    reply.writeNoException();
                    reply.writeBoolean(_result44);
                    return true;
                case 89:
                    IStreamAliasingDispatcher _arg054 = IStreamAliasingDispatcher.Stub.asInterface(data.readStrongBinder());
                    boolean _arg120 = data.readBoolean();
                    data.enforceNoDataAvail();
                    registerStreamAliasingDispatcher(_arg054, _arg120);
                    reply.writeNoException();
                    return true;
                case 90:
                    boolean _arg055 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNotifAliasRingForTest(_arg055);
                    reply.writeNoException();
                    return true;
                case 91:
                    AudioDeviceAttributes _arg056 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    int _arg121 = data.readInt();
                    String _arg27 = data.readString();
                    data.enforceNoDataAvail();
                    setWiredDeviceConnectionState(_arg056, _arg121, _arg27);
                    reply.writeNoException();
                    return true;
                case 92:
                    return onTransact$handleBluetoothA2dpActiveDeviceChange$(data, reply);
                case 93:
                    IAudioRoutesObserver _arg057 = IAudioRoutesObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    AudioRoutesInfo _result45 = startWatchingRoutes(_arg057);
                    reply.writeNoException();
                    reply.writeTypedObject(_result45, 1);
                    return true;
                case 94:
                    boolean _result46 = isCameraSoundForced();
                    reply.writeNoException();
                    reply.writeBoolean(_result46);
                    return true;
                case 95:
                    IVolumeController _arg058 = IVolumeController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setVolumeController(_arg058);
                    reply.writeNoException();
                    return true;
                case 96:
                    IVolumeController _result47 = getVolumeController();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result47);
                    return true;
                case 97:
                    IVolumeController _arg059 = IVolumeController.Stub.asInterface(data.readStrongBinder());
                    boolean _arg122 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyVolumeControllerVisible(_arg059, _arg122);
                    reply.writeNoException();
                    return true;
                case 98:
                    int _arg060 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result48 = isStreamAffectedByRingerMode(_arg060);
                    reply.writeNoException();
                    reply.writeBoolean(_result48);
                    return true;
                case 99:
                    int _arg061 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result49 = isStreamAffectedByMute(_arg061);
                    reply.writeNoException();
                    reply.writeBoolean(_result49);
                    return true;
                case 100:
                    int _arg062 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result50 = isStreamMutableByUi(_arg062);
                    reply.writeNoException();
                    reply.writeBoolean(_result50);
                    return true;
                case 101:
                    String _arg063 = data.readString();
                    data.enforceNoDataAvail();
                    disableSafeMediaVolume(_arg063);
                    reply.writeNoException();
                    return true;
                case 102:
                    String _arg064 = data.readString();
                    data.enforceNoDataAvail();
                    lowerVolumeToRs1(_arg064);
                    return true;
                case 103:
                    float _result51 = getOutputRs2UpperBound();
                    reply.writeNoException();
                    reply.writeFloat(_result51);
                    return true;
                case 104:
                    float _arg065 = data.readFloat();
                    data.enforceNoDataAvail();
                    setOutputRs2UpperBound(_arg065);
                    return true;
                case 105:
                    float _result52 = getCsd();
                    reply.writeNoException();
                    reply.writeFloat(_result52);
                    return true;
                case 106:
                    float _arg066 = data.readFloat();
                    data.enforceNoDataAvail();
                    setCsd(_arg066);
                    return true;
                case 107:
                    boolean _arg067 = data.readBoolean();
                    data.enforceNoDataAvail();
                    forceUseFrameworkMel(_arg067);
                    return true;
                case 108:
                    boolean _arg068 = data.readBoolean();
                    data.enforceNoDataAvail();
                    forceComputeCsdOnAllDevices(_arg068);
                    return true;
                case 109:
                    boolean _result53 = isCsdEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result53);
                    return true;
                case 110:
                    boolean _result54 = isCsdAsAFeatureAvailable();
                    reply.writeNoException();
                    reply.writeBoolean(_result54);
                    return true;
                case 111:
                    boolean _result55 = isCsdAsAFeatureEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result55);
                    return true;
                case 112:
                    boolean _arg069 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setCsdAsAFeatureEnabled(_arg069);
                    return true;
                case 113:
                    String _arg070 = data.readString();
                    boolean _arg123 = data.readBoolean();
                    int _arg28 = data.readInt();
                    data.enforceNoDataAvail();
                    setBluetoothAudioDeviceCategory_legacy(_arg070, _arg123, _arg28);
                    return true;
                case 114:
                    String _arg071 = data.readString();
                    boolean _arg124 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result56 = getBluetoothAudioDeviceCategory_legacy(_arg071, _arg124);
                    reply.writeNoException();
                    reply.writeInt(_result56);
                    return true;
                case 115:
                    String _arg072 = data.readString();
                    int _arg125 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result57 = setBluetoothAudioDeviceCategory(_arg072, _arg125);
                    reply.writeNoException();
                    reply.writeBoolean(_result57);
                    return true;
                case 116:
                    String _arg073 = data.readString();
                    data.enforceNoDataAvail();
                    int _result58 = getBluetoothAudioDeviceCategory(_arg073);
                    reply.writeNoException();
                    reply.writeInt(_result58);
                    return true;
                case 117:
                    String _arg074 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result59 = isBluetoothAudioDeviceCategoryFixed(_arg074);
                    reply.writeNoException();
                    reply.writeBoolean(_result59);
                    return true;
                case 118:
                    boolean _arg075 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result60 = setHdmiSystemAudioSupported(_arg075);
                    reply.writeNoException();
                    reply.writeInt(_result60);
                    return true;
                case 119:
                    boolean _result61 = isHdmiSystemAudioSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result61);
                    return true;
                case 120:
                    return onTransact$registerAudioPolicy$(data, reply);
                case 121:
                    IAudioPolicyCallback _arg076 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterAudioPolicyAsync(_arg076);
                    return true;
                case 122:
                    List<android.media.audiopolicy.AudioMix> _result62 = getRegisteredPolicyMixes();
                    reply.writeNoException();
                    reply.writeTypedList(_result62, 1);
                    return true;
                case 123:
                    IAudioPolicyCallback _arg077 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterAudioPolicy(_arg077);
                    reply.writeNoException();
                    return true;
                case 124:
                    android.media.audiopolicy.AudioPolicyConfig _arg078 = (android.media.audiopolicy.AudioPolicyConfig) data.readTypedObject(android.media.audiopolicy.AudioPolicyConfig.CREATOR);
                    IAudioPolicyCallback _arg126 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result63 = addMixForPolicy(_arg078, _arg126);
                    reply.writeNoException();
                    reply.writeInt(_result63);
                    return true;
                case 125:
                    android.media.audiopolicy.AudioPolicyConfig _arg079 = (android.media.audiopolicy.AudioPolicyConfig) data.readTypedObject(android.media.audiopolicy.AudioPolicyConfig.CREATOR);
                    IAudioPolicyCallback _arg127 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result64 = removeMixForPolicy(_arg079, _arg127);
                    reply.writeNoException();
                    reply.writeInt(_result64);
                    return true;
                case 126:
                    android.media.audiopolicy.AudioMix[] _arg080 = (android.media.audiopolicy.AudioMix[]) data.createTypedArray(android.media.audiopolicy.AudioMix.CREATOR);
                    AudioMixingRule[] _arg128 = (AudioMixingRule[]) data.createTypedArray(AudioMixingRule.CREATOR);
                    IAudioPolicyCallback _arg29 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result65 = updateMixingRulesForPolicy(_arg080, _arg128, _arg29);
                    reply.writeNoException();
                    reply.writeInt(_result65);
                    return true;
                case 127:
                    int _arg081 = data.readInt();
                    IAudioPolicyCallback _arg129 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result66 = setFocusPropertiesForPolicy(_arg081, _arg129);
                    reply.writeNoException();
                    reply.writeInt(_result66);
                    return true;
                case 128:
                    VolumePolicy _arg082 = (VolumePolicy) data.readTypedObject(VolumePolicy.CREATOR);
                    data.enforceNoDataAvail();
                    setVolumePolicy(_arg082);
                    reply.writeNoException();
                    return true;
                case 129:
                    boolean _result67 = hasRegisteredDynamicPolicy();
                    reply.writeNoException();
                    reply.writeBoolean(_result67);
                    return true;
                case 130:
                    IRecordingConfigDispatcher _arg083 = IRecordingConfigDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerRecordingCallback(_arg083);
                    reply.writeNoException();
                    return true;
                case 131:
                    IRecordingConfigDispatcher _arg084 = IRecordingConfigDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterRecordingCallback(_arg084);
                    return true;
                case 132:
                    List<AudioRecordingConfiguration> _result68 = getActiveRecordingConfigurations();
                    reply.writeNoException();
                    reply.writeTypedList(_result68, 1);
                    return true;
                case 133:
                    IPlaybackConfigDispatcher _arg085 = IPlaybackConfigDispatcher.Stub.asInterface(data.readStrongBinder());
                    String _arg130 = data.readString();
                    data.enforceNoDataAvail();
                    registerPlaybackCallback(_arg085, _arg130);
                    reply.writeNoException();
                    return true;
                case 134:
                    IPlaybackConfigDispatcher _arg086 = IPlaybackConfigDispatcher.Stub.asInterface(data.readStrongBinder());
                    String _arg131 = data.readString();
                    data.enforceNoDataAvail();
                    unregisterPlaybackCallback(_arg086, _arg131);
                    return true;
                case 135:
                    List<AudioPlaybackConfiguration> _result69 = getActivePlaybackConfigurations();
                    reply.writeNoException();
                    reply.writeTypedList(_result69, 1);
                    return true;
                case 136:
                    int _arg087 = data.readInt();
                    AudioAttributes _arg132 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result70 = getFocusRampTimeMs(_arg087, _arg132);
                    reply.writeNoException();
                    reply.writeInt(_result70);
                    return true;
                case 137:
                    AudioFocusInfo _arg088 = (AudioFocusInfo) data.readTypedObject(AudioFocusInfo.CREATOR);
                    int _arg133 = data.readInt();
                    IAudioPolicyCallback _arg210 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result71 = dispatchFocusChange(_arg088, _arg133, _arg210);
                    reply.writeNoException();
                    reply.writeInt(_result71);
                    return true;
                case 138:
                    return onTransact$dispatchFocusChangeWithFade$(data, reply);
                case 139:
                    int _arg089 = data.readInt();
                    boolean _arg134 = data.readBoolean();
                    data.enforceNoDataAvail();
                    playerHasOpPlayAudio(_arg089, _arg134);
                    return true;
                case 140:
                    return onTransact$handleBluetoothActiveDeviceChanged$(data, reply);
                case 141:
                    return onTransact$setFocusRequestResultFromExtPolicy$(data, reply);
                case 142:
                    IAudioServerStateDispatcher _arg090 = IAudioServerStateDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerAudioServerStateDispatcher(_arg090);
                    reply.writeNoException();
                    return true;
                case 143:
                    IAudioServerStateDispatcher _arg091 = IAudioServerStateDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterAudioServerStateDispatcher(_arg091);
                    return true;
                case 144:
                    boolean _result72 = isAudioServerRunning();
                    reply.writeNoException();
                    reply.writeBoolean(_result72);
                    return true;
                case 145:
                    return onTransact$setUidDeviceAffinity$(data, reply);
                case 146:
                    IAudioPolicyCallback _arg092 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg135 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result73 = removeUidDeviceAffinity(_arg092, _arg135);
                    reply.writeNoException();
                    reply.writeInt(_result73);
                    return true;
                case 147:
                    return onTransact$setUserIdDeviceAffinity$(data, reply);
                case 148:
                    IAudioPolicyCallback _arg093 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg136 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result74 = removeUserIdDeviceAffinity(_arg093, _arg136);
                    reply.writeNoException();
                    reply.writeInt(_result74);
                    return true;
                case 149:
                    Uri _arg094 = (Uri) data.readTypedObject(Uri.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result75 = hasHapticChannels(_arg094);
                    reply.writeNoException();
                    reply.writeBoolean(_result75);
                    return true;
                case 150:
                    boolean _result76 = isCallScreeningModeSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result76);
                    return true;
                case 151:
                    int _arg095 = data.readInt();
                    List<AudioDeviceAttributes> _arg137 = data.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result77 = setPreferredDevicesForStrategy(_arg095, _arg137);
                    reply.writeNoException();
                    reply.writeInt(_result77);
                    return true;
                case 152:
                    int _arg096 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result78 = removePreferredDevicesForStrategy(_arg096);
                    reply.writeNoException();
                    reply.writeInt(_result78);
                    return true;
                case 153:
                    int _arg097 = data.readInt();
                    data.enforceNoDataAvail();
                    List<AudioDeviceAttributes> _result79 = getPreferredDevicesForStrategy(_arg097);
                    reply.writeNoException();
                    reply.writeTypedList(_result79, 1);
                    return true;
                case 154:
                    int _arg098 = data.readInt();
                    AudioDeviceAttributes _arg138 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result80 = setDeviceAsNonDefaultForStrategy(_arg098, _arg138);
                    reply.writeNoException();
                    reply.writeInt(_result80);
                    return true;
                case 155:
                    int _arg099 = data.readInt();
                    AudioDeviceAttributes _arg139 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result81 = removeDeviceAsNonDefaultForStrategy(_arg099, _arg139);
                    reply.writeNoException();
                    reply.writeInt(_result81);
                    return true;
                case 156:
                    int _arg0100 = data.readInt();
                    data.enforceNoDataAvail();
                    List<AudioDeviceAttributes> _result82 = getNonDefaultDevicesForStrategy(_arg0100);
                    reply.writeNoException();
                    reply.writeTypedList(_result82, 1);
                    return true;
                case 157:
                    AudioAttributes _arg0101 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    List<AudioDeviceAttributes> _result83 = getDevicesForAttributes(_arg0101);
                    reply.writeNoException();
                    reply.writeTypedList(_result83, 1);
                    return true;
                case 158:
                    AudioAttributes _arg0102 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    List<AudioDeviceAttributes> _result84 = getDevicesForAttributesUnprotected(_arg0102);
                    reply.writeNoException();
                    reply.writeTypedList(_result84, 1);
                    return true;
                case 159:
                    AudioAttributes _arg0103 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    IDevicesForAttributesCallback _arg140 = IDevicesForAttributesCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    addOnDevicesForAttributesChangedListener(_arg0103, _arg140);
                    reply.writeNoException();
                    return true;
                case 160:
                    IDevicesForAttributesCallback _arg0104 = IDevicesForAttributesCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    removeOnDevicesForAttributesChangedListener(_arg0104);
                    return true;
                case 161:
                    int _arg0105 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result85 = setAllowedCapturePolicy(_arg0105);
                    reply.writeNoException();
                    reply.writeInt(_result85);
                    return true;
                case 162:
                    int _result86 = getAllowedCapturePolicy();
                    reply.writeNoException();
                    reply.writeInt(_result86);
                    return true;
                case 163:
                    IStrategyPreferredDevicesDispatcher _arg0106 = IStrategyPreferredDevicesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerStrategyPreferredDevicesDispatcher(_arg0106);
                    reply.writeNoException();
                    return true;
                case 164:
                    IStrategyPreferredDevicesDispatcher _arg0107 = IStrategyPreferredDevicesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterStrategyPreferredDevicesDispatcher(_arg0107);
                    return true;
                case 165:
                    IStrategyNonDefaultDevicesDispatcher _arg0108 = IStrategyNonDefaultDevicesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerStrategyNonDefaultDevicesDispatcher(_arg0108);
                    reply.writeNoException();
                    return true;
                case 166:
                    IStrategyNonDefaultDevicesDispatcher _arg0109 = IStrategyNonDefaultDevicesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterStrategyNonDefaultDevicesDispatcher(_arg0109);
                    return true;
                case 167:
                    boolean _arg0110 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setRttEnabled(_arg0110);
                    return true;
                case 168:
                    return onTransact$setDeviceVolumeBehavior$(data, reply);
                case 169:
                    AudioDeviceAttributes _arg0111 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result87 = getDeviceVolumeBehavior(_arg0111);
                    reply.writeNoException();
                    reply.writeInt(_result87);
                    return true;
                case 170:
                    boolean _arg0112 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setMultiAudioFocusEnabled(_arg0112);
                    return true;
                case 171:
                    String _arg0113 = data.readString();
                    data.enforceNoDataAvail();
                    cacheParameters(_arg0113);
                    reply.writeNoException();
                    return true;
                case 172:
                    int _arg0114 = data.readInt();
                    List<AudioDeviceAttributes> _arg141 = data.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    int _result88 = setPreferredDevicesForCapturePreset(_arg0114, _arg141);
                    reply.writeNoException();
                    reply.writeInt(_result88);
                    return true;
                case 173:
                    int _arg0115 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result89 = clearPreferredDevicesForCapturePreset(_arg0115);
                    reply.writeNoException();
                    reply.writeInt(_result89);
                    return true;
                case 174:
                    int _arg0116 = data.readInt();
                    data.enforceNoDataAvail();
                    List<AudioDeviceAttributes> _result90 = getPreferredDevicesForCapturePreset(_arg0116);
                    reply.writeNoException();
                    reply.writeTypedList(_result90, 1);
                    return true;
                case 175:
                    ICapturePresetDevicesRoleDispatcher _arg0117 = ICapturePresetDevicesRoleDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerCapturePresetDevicesRoleDispatcher(_arg0117);
                    reply.writeNoException();
                    return true;
                case 176:
                    ICapturePresetDevicesRoleDispatcher _arg0118 = ICapturePresetDevicesRoleDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterCapturePresetDevicesRoleDispatcher(_arg0118);
                    return true;
                case 177:
                    return onTransact$adjustStreamVolumeForUid$(data, reply);
                case 178:
                    return onTransact$adjustSuggestedStreamVolumeForUid$(data, reply);
                case 179:
                    return onTransact$setStreamVolumeForUid$(data, reply);
                case 180:
                    int _arg0119 = data.readInt();
                    int _arg142 = data.readInt();
                    data.enforceNoDataAvail();
                    adjustVolume(_arg0119, _arg142);
                    return true;
                case 181:
                    return onTransact$adjustSuggestedStreamVolume$(data, reply);
                case 182:
                    boolean _arg0120 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result91 = isMusicActive(_arg0120);
                    reply.writeNoException();
                    reply.writeBoolean(_result91);
                    return true;
                case 183:
                    int _arg0121 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result92 = getDeviceMaskForStream(_arg0121);
                    reply.writeNoException();
                    reply.writeInt(_result92);
                    return true;
                case 184:
                    int[] _result93 = getAvailableCommunicationDeviceIds();
                    reply.writeNoException();
                    reply.writeIntArray(_result93);
                    return true;
                case 185:
                    IBinder _arg0122 = data.readStrongBinder();
                    int _arg143 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result94 = setCommunicationDevice(_arg0122, _arg143);
                    reply.writeNoException();
                    reply.writeBoolean(_result94);
                    return true;
                case 186:
                    int _result95 = getCommunicationDevice();
                    reply.writeNoException();
                    reply.writeInt(_result95);
                    return true;
                case 187:
                    ICommunicationDeviceDispatcher _arg0123 = ICommunicationDeviceDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerCommunicationDeviceDispatcher(_arg0123);
                    reply.writeNoException();
                    return true;
                case 188:
                    ICommunicationDeviceDispatcher _arg0124 = ICommunicationDeviceDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterCommunicationDeviceDispatcher(_arg0124);
                    return true;
                case 189:
                    boolean _result96 = areNavigationRepeatSoundEffectsEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result96);
                    return true;
                case 190:
                    boolean _arg0125 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setNavigationRepeatSoundEffectsEnabled(_arg0125);
                    return true;
                case 191:
                    boolean _result97 = isHomeSoundEffectEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result97);
                    return true;
                case 192:
                    boolean _arg0126 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setHomeSoundEffectEnabled(_arg0126);
                    return true;
                case 193:
                    AudioDeviceAttributes _arg0127 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    long _arg144 = data.readLong();
                    data.enforceNoDataAvail();
                    boolean _result98 = setAdditionalOutputDeviceDelay(_arg0127, _arg144);
                    reply.writeNoException();
                    reply.writeBoolean(_result98);
                    return true;
                case 194:
                    AudioDeviceAttributes _arg0128 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    long _result99 = getAdditionalOutputDeviceDelay(_arg0128);
                    reply.writeNoException();
                    reply.writeLong(_result99);
                    return true;
                case 195:
                    AudioDeviceAttributes _arg0129 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    long _result100 = getMaxAdditionalOutputDeviceDelay(_arg0129);
                    reply.writeNoException();
                    reply.writeLong(_result100);
                    return true;
                case 196:
                    return onTransact$requestAudioFocusForTest$(data, reply);
                case 197:
                    return onTransact$abandonAudioFocusForTest$(data, reply);
                case 198:
                    AudioAttributes _arg0130 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    long _result101 = getFadeOutDurationOnFocusLossMillis(_arg0130);
                    reply.writeNoException();
                    reply.writeLong(_result101);
                    return true;
                case 199:
                    List _result102 = getFocusDuckedUidsForTest();
                    reply.writeNoException();
                    reply.writeList(_result102);
                    return true;
                case 200:
                    long _result103 = getFocusFadeOutDurationForTest();
                    reply.writeNoException();
                    reply.writeLong(_result103);
                    return true;
                case 201:
                    long _result104 = getFocusUnmuteDelayAfterFadeOutForTest();
                    reply.writeNoException();
                    reply.writeLong(_result104);
                    return true;
                case 202:
                    IBinder _arg0131 = data.readStrongBinder();
                    int[] _arg145 = data.createIntArray();
                    data.enforceNoDataAvail();
                    boolean _result105 = enterAudioFocusFreezeForTest(_arg0131, _arg145);
                    reply.writeNoException();
                    reply.writeBoolean(_result105);
                    return true;
                case 203:
                    IBinder _arg0132 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result106 = exitAudioFocusFreezeForTest(_arg0132);
                    reply.writeNoException();
                    reply.writeBoolean(_result106);
                    return true;
                case 204:
                    IAudioModeDispatcher _arg0133 = IAudioModeDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerModeDispatcher(_arg0133);
                    reply.writeNoException();
                    return true;
                case 205:
                    IAudioModeDispatcher _arg0134 = IAudioModeDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterModeDispatcher(_arg0134);
                    return true;
                case 206:
                    int _result107 = getSpatializerImmersiveAudioLevel();
                    reply.writeNoException();
                    reply.writeInt(_result107);
                    return true;
                case 207:
                    boolean _result108 = isSpatializerEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result108);
                    return true;
                case 208:
                    boolean _result109 = isSpatializerAvailable();
                    reply.writeNoException();
                    reply.writeBoolean(_result109);
                    return true;
                case 209:
                    AudioDeviceAttributes _arg0135 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result110 = isSpatializerAvailableForDevice(_arg0135);
                    reply.writeNoException();
                    reply.writeBoolean(_result110);
                    return true;
                case 210:
                    AudioDeviceAttributes _arg0136 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result111 = hasHeadTracker(_arg0136);
                    reply.writeNoException();
                    reply.writeBoolean(_result111);
                    return true;
                case 211:
                    boolean _arg0137 = data.readBoolean();
                    AudioDeviceAttributes _arg146 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    setHeadTrackerEnabled(_arg0137, _arg146);
                    reply.writeNoException();
                    return true;
                case 212:
                    AudioDeviceAttributes _arg0138 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result112 = isHeadTrackerEnabled(_arg0138);
                    reply.writeNoException();
                    reply.writeBoolean(_result112);
                    return true;
                case 213:
                    boolean _result113 = isHeadTrackerAvailable();
                    reply.writeNoException();
                    reply.writeBoolean(_result113);
                    return true;
                case 214:
                    ISpatializerHeadTrackerAvailableCallback _arg0139 = ISpatializerHeadTrackerAvailableCallback.Stub.asInterface(data.readStrongBinder());
                    boolean _arg147 = data.readBoolean();
                    data.enforceNoDataAvail();
                    registerSpatializerHeadTrackerAvailableCallback(_arg0139, _arg147);
                    reply.writeNoException();
                    return true;
                case 215:
                    boolean _arg0140 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSpatializerEnabled(_arg0140);
                    reply.writeNoException();
                    return true;
                case 216:
                    AudioAttributes _arg0141 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    AudioFormat _arg148 = (AudioFormat) data.readTypedObject(AudioFormat.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result114 = canBeSpatialized(_arg0141, _arg148);
                    reply.writeNoException();
                    reply.writeBoolean(_result114);
                    return true;
                case 217:
                    ISpatializerCallback _arg0142 = ISpatializerCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerSpatializerCallback(_arg0142);
                    reply.writeNoException();
                    return true;
                case 218:
                    ISpatializerCallback _arg0143 = ISpatializerCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterSpatializerCallback(_arg0143);
                    reply.writeNoException();
                    return true;
                case 219:
                    ISpatializerHeadTrackingModeCallback _arg0144 = ISpatializerHeadTrackingModeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerSpatializerHeadTrackingCallback(_arg0144);
                    reply.writeNoException();
                    return true;
                case 220:
                    ISpatializerHeadTrackingModeCallback _arg0145 = ISpatializerHeadTrackingModeCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterSpatializerHeadTrackingCallback(_arg0145);
                    reply.writeNoException();
                    return true;
                case 221:
                    ISpatializerHeadToSoundStagePoseCallback _arg0146 = ISpatializerHeadToSoundStagePoseCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerHeadToSoundstagePoseCallback(_arg0146);
                    reply.writeNoException();
                    return true;
                case 222:
                    ISpatializerHeadToSoundStagePoseCallback _arg0147 = ISpatializerHeadToSoundStagePoseCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterHeadToSoundstagePoseCallback(_arg0147);
                    reply.writeNoException();
                    return true;
                case 223:
                    List<AudioDeviceAttributes> _result115 = getSpatializerCompatibleAudioDevices();
                    reply.writeNoException();
                    reply.writeTypedList(_result115, 1);
                    return true;
                case 224:
                    AudioDeviceAttributes _arg0148 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    addSpatializerCompatibleAudioDevice(_arg0148);
                    reply.writeNoException();
                    return true;
                case 225:
                    AudioDeviceAttributes _arg0149 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    removeSpatializerCompatibleAudioDevice(_arg0149);
                    reply.writeNoException();
                    return true;
                case 226:
                    int _arg0150 = data.readInt();
                    data.enforceNoDataAvail();
                    setDesiredHeadTrackingMode(_arg0150);
                    reply.writeNoException();
                    return true;
                case 227:
                    int _result116 = getDesiredHeadTrackingMode();
                    reply.writeNoException();
                    reply.writeInt(_result116);
                    return true;
                case 228:
                    int[] _result117 = getSupportedHeadTrackingModes();
                    reply.writeNoException();
                    reply.writeIntArray(_result117);
                    return true;
                case 229:
                    int _result118 = getActualHeadTrackingMode();
                    reply.writeNoException();
                    reply.writeInt(_result118);
                    return true;
                case 230:
                    float[] _arg0151 = data.createFloatArray();
                    data.enforceNoDataAvail();
                    setSpatializerGlobalTransform(_arg0151);
                    return true;
                case 231:
                    recenterHeadTracker();
                    return true;
                case 232:
                    int _arg0152 = data.readInt();
                    byte[] _arg149 = data.createByteArray();
                    data.enforceNoDataAvail();
                    setSpatializerParameter(_arg0152, _arg149);
                    reply.writeNoException();
                    return true;
                case 233:
                    int _arg0153 = data.readInt();
                    byte[] _arg150 = data.createByteArray();
                    data.enforceNoDataAvail();
                    getSpatializerParameter(_arg0153, _arg150);
                    reply.writeNoException();
                    reply.writeByteArray(_arg150);
                    return true;
                case 234:
                    int _result119 = getSpatializerOutput();
                    reply.writeNoException();
                    reply.writeInt(_result119);
                    return true;
                case 235:
                    ISpatializerOutputCallback _arg0154 = ISpatializerOutputCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerSpatializerOutputCallback(_arg0154);
                    reply.writeNoException();
                    return true;
                case 236:
                    ISpatializerOutputCallback _arg0155 = ISpatializerOutputCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterSpatializerOutputCallback(_arg0155);
                    reply.writeNoException();
                    return true;
                case 237:
                    boolean _result120 = isVolumeFixed();
                    reply.writeNoException();
                    reply.writeBoolean(_result120);
                    return true;
                case 238:
                    VolumeInfo _result121 = getDefaultVolumeInfo();
                    reply.writeNoException();
                    reply.writeTypedObject(_result121, 1);
                    return true;
                case 239:
                    boolean _result122 = isPstnCallAudioInterceptable();
                    reply.writeNoException();
                    reply.writeBoolean(_result122);
                    return true;
                case 240:
                    return onTransact$muteAwaitConnection$(data, reply);
                case 241:
                    AudioDeviceAttributes _arg0156 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    cancelMuteAwaitConnection(_arg0156);
                    return true;
                case 242:
                    AudioDeviceAttributes _result123 = getMutingExpectedDevice();
                    reply.writeNoException();
                    reply.writeTypedObject(_result123, 1);
                    return true;
                case 243:
                    IMuteAwaitConnectionCallback _arg0157 = IMuteAwaitConnectionCallback.Stub.asInterface(data.readStrongBinder());
                    boolean _arg151 = data.readBoolean();
                    data.enforceNoDataAvail();
                    registerMuteAwaitConnectionDispatcher(_arg0157, _arg151);
                    reply.writeNoException();
                    return true;
                case 244:
                    AudioDeviceAttributes _arg0158 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
                    boolean _arg152 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setTestDeviceConnectionState(_arg0158, _arg152);
                    reply.writeNoException();
                    return true;
                case 245:
                    boolean _arg0159 = data.readBoolean();
                    IDeviceVolumeBehaviorDispatcher _arg153 = IDeviceVolumeBehaviorDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerDeviceVolumeBehaviorDispatcher(_arg0159, _arg153);
                    reply.writeNoException();
                    return true;
                case 246:
                    List<AudioFocusInfo> _result124 = getFocusStack();
                    reply.writeNoException();
                    reply.writeTypedList(_result124, 1);
                    return true;
                case 247:
                    AudioFocusInfo _arg0160 = (AudioFocusInfo) data.readTypedObject(AudioFocusInfo.CREATOR);
                    IAudioPolicyCallback _arg154 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result125 = sendFocusLoss(_arg0160, _arg154);
                    reply.writeNoException();
                    reply.writeBoolean(_result125);
                    return true;
                case 248:
                    int[] _arg0161 = data.createIntArray();
                    data.enforceNoDataAvail();
                    addAssistantServicesUids(_arg0161);
                    reply.writeNoException();
                    return true;
                case 249:
                    int[] _arg0162 = data.createIntArray();
                    data.enforceNoDataAvail();
                    removeAssistantServicesUids(_arg0162);
                    reply.writeNoException();
                    return true;
                case 250:
                    int[] _arg0163 = data.createIntArray();
                    data.enforceNoDataAvail();
                    setActiveAssistantServiceUids(_arg0163);
                    reply.writeNoException();
                    return true;
                case 251:
                    int[] _result126 = getAssistantServicesUids();
                    reply.writeNoException();
                    reply.writeIntArray(_result126);
                    return true;
                case 252:
                    int[] _result127 = getActiveAssistantServiceUids();
                    reply.writeNoException();
                    reply.writeIntArray(_result127);
                    return true;
                case 253:
                    return onTransact$registerDeviceVolumeDispatcherForAbsoluteVolume$(data, reply);
                case 254:
                    AudioHalVersionInfo _result128 = getHalVersion();
                    reply.writeNoException();
                    reply.writeTypedObject(_result128, 1);
                    return true;
                case 255:
                    return onTransact$setPreferredMixerAttributes$(data, reply);
                case 256:
                    AudioAttributes _arg0164 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    int _arg155 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result129 = clearPreferredMixerAttributes(_arg0164, _arg155);
                    reply.writeNoException();
                    reply.writeInt(_result129);
                    return true;
                case 257:
                    IPreferredMixerAttributesDispatcher _arg0165 = IPreferredMixerAttributesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerPreferredMixerAttributesDispatcher(_arg0165);
                    reply.writeNoException();
                    return true;
                case 258:
                    IPreferredMixerAttributesDispatcher _arg0166 = IPreferredMixerAttributesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterPreferredMixerAttributesDispatcher(_arg0166);
                    return true;
                case 259:
                    boolean _result130 = supportsBluetoothVariableLatency();
                    reply.writeNoException();
                    reply.writeBoolean(_result130);
                    return true;
                case 260:
                    boolean _arg0167 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setBluetoothVariableLatencyEnabled(_arg0167);
                    reply.writeNoException();
                    return true;
                case 261:
                    boolean _result131 = isBluetoothVariableLatencyEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result131);
                    return true;
                case 262:
                    ILoudnessCodecUpdatesDispatcher _arg0168 = ILoudnessCodecUpdatesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerLoudnessCodecUpdatesDispatcher(_arg0168);
                    reply.writeNoException();
                    return true;
                case 263:
                    ILoudnessCodecUpdatesDispatcher _arg0169 = ILoudnessCodecUpdatesDispatcher.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterLoudnessCodecUpdatesDispatcher(_arg0169);
                    reply.writeNoException();
                    return true;
                case 264:
                    int _arg0170 = data.readInt();
                    data.enforceNoDataAvail();
                    startLoudnessCodecUpdates(_arg0170);
                    return true;
                case 265:
                    int _arg0171 = data.readInt();
                    data.enforceNoDataAvail();
                    stopLoudnessCodecUpdates(_arg0171);
                    return true;
                case 266:
                    return onTransact$addLoudnessCodecInfo$(data, reply);
                case 267:
                    int _arg0172 = data.readInt();
                    LoudnessCodecInfo _arg156 = (LoudnessCodecInfo) data.readTypedObject(LoudnessCodecInfo.CREATOR);
                    data.enforceNoDataAvail();
                    removeLoudnessCodecInfo(_arg0172, _arg156);
                    return true;
                case 268:
                    LoudnessCodecInfo _arg0173 = (LoudnessCodecInfo) data.readTypedObject(LoudnessCodecInfo.CREATOR);
                    data.enforceNoDataAvail();
                    PersistableBundle _result132 = getLoudnessParams(_arg0173);
                    reply.writeNoException();
                    reply.writeTypedObject(_result132, 1);
                    return true;
                case 269:
                    FadeManagerConfiguration _arg0174 = (FadeManagerConfiguration) data.readTypedObject(FadeManagerConfiguration.CREATOR);
                    data.enforceNoDataAvail();
                    int _result133 = setFadeManagerConfigurationForFocusLoss(_arg0174);
                    reply.writeNoException();
                    reply.writeInt(_result133);
                    return true;
                case 270:
                    int _result134 = clearFadeManagerConfigurationForFocusLoss();
                    reply.writeNoException();
                    reply.writeInt(_result134);
                    return true;
                case 271:
                    FadeManagerConfiguration _result135 = getFadeManagerConfigurationForFocusLoss();
                    reply.writeNoException();
                    reply.writeTypedObject(_result135, 1);
                    return true;
                case 272:
                    AudioAttributes _arg0175 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result136 = shouldNotificationSoundPlay(_arg0175);
                    reply.writeNoException();
                    reply.writeBoolean(_result136);
                    return true;
                case 273:
                    String _arg0176 = data.readString();
                    IBinder _arg157 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    String _result137 = setAudioFeature(_arg0176, _arg157);
                    reply.writeNoException();
                    reply.writeString(_result137);
                    return true;
                case 274:
                    String _arg0177 = data.readString();
                    data.enforceNoDataAvail();
                    String _result138 = getAudioFeature(_arg0177);
                    reply.writeNoException();
                    reply.writeString(_result138);
                    return true;
                case 275:
                    IAudioFeatureCallback _arg0178 = IAudioFeatureCallback.Stub.asInterface(data.readStrongBinder());
                    String _arg158 = data.readString();
                    data.enforceNoDataAvail();
                    registerAudioFeatureCallback(_arg0178, _arg158);
                    reply.writeNoException();
                    return true;
                case 276:
                    IAudioFeatureCallback _arg0179 = IAudioFeatureCallback.Stub.asInterface(data.readStrongBinder());
                    String _arg159 = data.readString();
                    data.enforceNoDataAvail();
                    unregisterAudioFeatureCallback(_arg0179, _arg159);
                    return true;
                case 277:
                    int _arg0180 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result139 = getStreamVolumeForSlientKey(_arg0180);
                    reply.writeNoException();
                    reply.writeInt(_result139);
                    return true;
                case 278:
                    int _arg0181 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result140 = getStreamMinVolumeForSlientKey(_arg0181);
                    reply.writeNoException();
                    reply.writeInt(_result140);
                    return true;
                case 279:
                    String _arg0182 = data.readString();
                    data.enforceNoDataAvail();
                    int _result141 = getAppMediaVolume(_arg0182);
                    reply.writeNoException();
                    reply.writeInt(_result141);
                    return true;
                case 280:
                    String _arg0183 = data.readString();
                    IBinder _arg160 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    updateParameters(_arg0183, _arg160);
                    reply.writeNoException();
                    return true;
                case 281:
                    String _arg0184 = data.readString();
                    String _arg161 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result142 = isKTVSurpported(_arg0184, _arg161);
                    reply.writeNoException();
                    reply.writeBoolean(_result142);
                    return true;
                case 282:
                    return onTransact$isPKGSupportFeature$(data, reply);
                case 283:
                    String _arg0185 = data.readString();
                    data.enforceNoDataAvail();
                    setAiCaptionGameOnParameters(_arg0185);
                    reply.writeNoException();
                    return true;
                case 284:
                    String _arg0186 = data.readString();
                    data.enforceNoDataAvail();
                    setRemoteOnParameters(_arg0186);
                    reply.writeNoException();
                    return true;
                case 285:
                    boolean _result143 = isSupportleaFeature();
                    reply.writeNoException();
                    reply.writeBoolean(_result143);
                    return true;
                case 286:
                    String _result144 = isVcrtSetModeInCall();
                    reply.writeNoException();
                    reply.writeString(_result144);
                    return true;
                case 287:
                    boolean _result145 = getVcrtRingRunning();
                    reply.writeNoException();
                    reply.writeBoolean(_result145);
                    return true;
                case 288:
                    return onTransact$isPKGSupportFeatureForeground$(data, reply);
                case 289:
                    int _arg0187 = data.readInt();
                    String _arg162 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result146 = isPKGSupportParamters(_arg0187, _arg162);
                    reply.writeNoException();
                    reply.writeBoolean(_result146);
                    return true;
                case 290:
                    String _arg0188 = data.readString();
                    data.enforceNoDataAvail();
                    String _result147 = getAudioFeatureParamters(_arg0188);
                    reply.writeNoException();
                    reply.writeString(_result147);
                    return true;
                case 291:
                    return onTransact$checkDispatchVolumeKeyEvent$(data, reply);
                case 292:
                    return onTransact$dispatchTouchBriefEvent$(data, reply);
                case 293:
                    String _arg0189 = data.readString();
                    data.enforceNoDataAvail();
                    String _result148 = getSpkBVMLevel(_arg0189);
                    reply.writeNoException();
                    reply.writeString(_result148);
                    return true;
                case 294:
                    KeyEvent _arg0190 = (KeyEvent) data.readTypedObject(KeyEvent.CREATOR);
                    data.enforceNoDataAvail();
                    sendVolumeKeyEvent_cust(_arg0190);
                    reply.writeNoException();
                    return true;
                case 295:
                    String _arg0191 = data.readString();
                    data.enforceNoDataAvail();
                    String _result149 = isSupportSpkBVMCase(_arg0191);
                    reply.writeNoException();
                    reply.writeString(_result149);
                    return true;
                case 296:
                    return onTransact$isZenmodSurpported$(data, reply);
                case 297:
                    String _arg0192 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result150 = AdjustZenModeUtils(_arg0192);
                    reply.writeNoException();
                    reply.writeBoolean(_result150);
                    return true;
                case 298:
                    return onTransact$PlaybackDetectionCallBack$(data, reply);
                case 299:
                    boolean _result151 = isSmartRingModeEnable();
                    reply.writeNoException();
                    reply.writeBoolean(_result151);
                    return true;
                case 300:
                    String _arg0193 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result152 = isMotorModeSupportPlayback(_arg0193);
                    reply.writeNoException();
                    reply.writeBoolean(_result152);
                    return true;
                case 301:
                    boolean _result153 = isA2dpPlaying();
                    reply.writeNoException();
                    reply.writeBoolean(_result153);
                    return true;
                case 302:
                    String _result154 = getBtActiveDeviceName();
                    reply.writeNoException();
                    reply.writeString(_result154);
                    return true;
                case 303:
                    String _arg0194 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result155 = isDialingOrInCall(_arg0194);
                    reply.writeNoException();
                    reply.writeBoolean(_result155);
                    return true;
                case 304:
                    boolean _arg0195 = data.readBoolean();
                    String _arg163 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result156 = isBluetoothScoAvailableOffCall(_arg0195, _arg163);
                    reply.writeNoException();
                    reply.writeBoolean(_result156);
                    return true;
                case 305:
                    boolean _result157 = isBluetoothHeadsetForMistouchPrevention();
                    reply.writeNoException();
                    reply.writeBoolean(_result157);
                    return true;
                case 306:
                    String _arg0196 = data.readString();
                    data.enforceNoDataAvail();
                    sendMediaKeyCodePlayForApp(_arg0196);
                    reply.writeNoException();
                    return true;
                case 307:
                    shouldShowOneDialog();
                    reply.writeNoException();
                    return true;
                case 308:
                    int _arg0197 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result158 = getStreamRealVolume(_arg0197);
                    reply.writeNoException();
                    reply.writeInt(_result158);
                    return true;
                case 309:
                    boolean _arg0198 = data.readBoolean();
                    data.enforceNoDataAvail();
                    updateKeyboardMuteLedState(_arg0198);
                    reply.writeNoException();
                    return true;
                case 310:
                    boolean _result159 = getVivoLeActive();
                    reply.writeNoException();
                    reply.writeBoolean(_result159);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        private static class Proxy implements IAudioService {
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

            @Override // android.media.IAudioService
            public int trackPlayer(PlayerBase.PlayerIdCard pic) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(pic, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playerAttributes(int piid, AudioAttributes attr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(piid);
                    _data.writeTypedObject(attr, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playerEvent(int piid, int event, int eventId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(piid);
                    _data.writeInt(event);
                    _data.writeInt(eventId);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void releasePlayer(int piid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(piid);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int trackRecorder(IBinder recorder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(recorder);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void recorderEvent(int riid, int event) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(riid);
                    _data.writeInt(event);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void releaseRecorder(int riid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(riid);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playerSessionId(int piid, int sessionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(piid);
                    _data.writeInt(sessionId);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void portEvent(int portId, int event, PersistableBundle extras) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(portId);
                    _data.writeInt(event);
                    _data.writeTypedObject(extras, 0);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustStreamVolume(int streamType, int direction, int flags, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustStreamVolumeWithAttribution(int streamType, int direction, int flags, String callingPackage, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setStreamVolume(int streamType, int index, int flags, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(index);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setStreamVolumeWithAttribution(int streamType, int index, int flags, String callingPackage, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(index);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setDeviceVolume(VolumeInfo vi, AudioDeviceAttributes ada, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(vi, 0);
                    _data.writeTypedObject(ada, 0);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public VolumeInfo getDeviceVolume(VolumeInfo vi, AudioDeviceAttributes ada, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(vi, 0);
                    _data.writeTypedObject(ada, 0);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    VolumeInfo _result = (VolumeInfo) _reply.readTypedObject(VolumeInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void handleVolumeKey(KeyEvent event, boolean isOnTv, String callingPackage, String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(event, 0);
                    _data.writeBoolean(isOnTv);
                    _data.writeString(callingPackage);
                    _data.writeString(caller);
                    this.mRemote.transact(16, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isStreamMute(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void forceRemoteSubmixFullVolume(boolean startForcing, IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(startForcing);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isMasterMute() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setMasterMute(boolean mute, int flags, String callingPackage, int userId, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(mute);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    _data.writeInt(userId);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getStreamVolume(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getLastHfpScoVolume() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getStreamMinVolume(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getStreamMaxVolume(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<android.media.audiopolicy.AudioVolumeGroup> getAudioVolumeGroups() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    List<android.media.audiopolicy.AudioVolumeGroup> _result = _reply.createTypedArrayList(android.media.audiopolicy.AudioVolumeGroup.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setVolumeGroupVolumeIndex(int groupId, int index, int flags, String callingPackage, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    _data.writeInt(index);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getVolumeGroupVolumeIndex(int groupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getVolumeGroupMaxVolumeIndex(int groupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getVolumeGroupMinVolumeIndex(int groupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getLastAudibleVolumeForVolumeGroup(int groupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isVolumeGroupMuted(int groupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustVolumeGroupVolume(int groupId, int direction, int flags, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(groupId);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getLastAudibleStreamVolume(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setSupportedSystemUsages(int[] systemUsages) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(systemUsages);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int[] getSupportedSystemUsages() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<android.media.audiopolicy.AudioProductStrategy> getAudioProductStrategies() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    List<android.media.audiopolicy.AudioProductStrategy> _result = _reply.createTypedArrayList(android.media.audiopolicy.AudioProductStrategy.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isMicrophoneMuted() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isUltrasoundSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isHotwordStreamSupported(boolean lookbackAudio) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(lookbackAudio);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setMicrophoneMute(boolean on, String callingPackage, int userId, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    _data.writeString(callingPackage);
                    _data.writeInt(userId);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setMicrophoneMuteFromSwitch(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(41, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setRingerModeExternal(int ringerMode, String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(ringerMode);
                    _data.writeString(caller);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setRingerModeInternal(int ringerMode, String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(ringerMode);
                    _data.writeString(caller);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getRingerModeExternal() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getRingerModeInternal() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isValidRingerMode(int ringerMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(ringerMode);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setVibrateSetting(int vibrateType, int vibrateSetting) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(vibrateType);
                    _data.writeInt(vibrateSetting);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getVibrateSetting(int vibrateType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(vibrateType);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean shouldVibrate(int vibrateType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(vibrateType);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setMode(int mode, IBinder cb, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeStrongBinder(cb);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playSoundEffect(int effectType, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(effectType);
                    _data.writeInt(userId);
                    this.mRemote.transact(52, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playSoundEffectVolume(int effectType, float volume) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(effectType);
                    _data.writeFloat(volume);
                    this.mRemote.transact(53, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean loadSoundEffects() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unloadSoundEffects() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(55, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void reloadAudioSettings() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(56, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public Map getSurroundFormats() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List getReportedSurroundFormats() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean setSurroundFormatEnabled(int audioFormat, boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(audioFormat);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSurroundFormatEnabled(int audioFormat) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(audioFormat);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean setEncodedSurroundMode(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getEncodedSurroundMode(int targetSdkVersion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(targetSdkVersion);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setSpeakerphoneOn(IBinder cb, boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    _data.writeBoolean(on);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSpeakerphoneOn() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setBluetoothScoOn(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setA2dpSuspended(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setBtAudioSuspend(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setLeAudioSuspended(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothScoOn() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothLeCgOn() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setBluetoothA2dpOn(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothA2dpOn() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int requestAudioFocus(AudioAttributes aa, int durationHint, IBinder cb, IAudioFocusDispatcher fd, String clientId, String callingPackageName, String attributionTag, int flags, IAudioPolicyCallback pcb, int sdk) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeInt(durationHint);
                    _data.writeStrongBinder(cb);
                    _data.writeStrongInterface(fd);
                    _data.writeString(clientId);
                    _data.writeString(callingPackageName);
                    _data.writeString(attributionTag);
                    _data.writeInt(flags);
                    _data.writeStrongInterface(pcb);
                    _data.writeInt(sdk);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int abandonAudioFocus(IAudioFocusDispatcher fd, String clientId, AudioAttributes aa, String callingPackageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(fd);
                    _data.writeString(clientId);
                    _data.writeTypedObject(aa, 0);
                    _data.writeString(callingPackageName);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterAudioFocusClient(String clientId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(clientId);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getCurrentAudioFocus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setSwbParameters(String keyValuePairs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keyValuePairs);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setScoParameters(String name, boolean hasNrecEnabled, boolean hasWbsEnabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeBoolean(hasNrecEnabled);
                    _data.writeBoolean(hasWbsEnabled);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void startBluetoothSco(IBinder cb, int targetSdkVersion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    _data.writeInt(targetSdkVersion);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void startBluetoothScoVirtualCall(IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void stopBluetoothSco(IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void forceVolumeControlStream(int streamType, IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setRingtonePlayer(IRingtonePlayer player) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(player);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public IRingtonePlayer getRingtonePlayer() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                    IRingtonePlayer _result = IRingtonePlayer.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getUiSoundsStreamType() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List getIndependentStreamTypes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getStreamTypeAlias(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isVolumeControlUsingVolumeGroups() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerStreamAliasingDispatcher(IStreamAliasingDispatcher isad, boolean register) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(isad);
                    _data.writeBoolean(register);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setNotifAliasRingForTest(boolean alias) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(alias);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setWiredDeviceConnectionState(AudioDeviceAttributes aa, int state, String caller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeInt(state);
                    _data.writeString(caller);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void handleBluetoothA2dpActiveDeviceChange(BluetoothDevice device, int state, int profile, boolean suppressNoisyIntent, int a2dpVolume) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(state);
                    _data.writeInt(profile);
                    _data.writeBoolean(suppressNoisyIntent);
                    _data.writeInt(a2dpVolume);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public AudioRoutesInfo startWatchingRoutes(IAudioRoutesObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                    AudioRoutesInfo _result = (AudioRoutesInfo) _reply.readTypedObject(AudioRoutesInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isCameraSoundForced() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setVolumeController(IVolumeController controller) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(controller);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public IVolumeController getVolumeController() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                    IVolumeController _result = IVolumeController.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void notifyVolumeControllerVisible(IVolumeController controller, boolean visible) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(controller);
                    _data.writeBoolean(visible);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isStreamAffectedByRingerMode(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isStreamAffectedByMute(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isStreamMutableByUi(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void disableSafeMediaVolume(String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void lowerVolumeToRs1(String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(102, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public float getOutputRs2UpperBound() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setOutputRs2UpperBound(float rs2Value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(rs2Value);
                    this.mRemote.transact(104, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public float getCsd() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setCsd(float csd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloat(csd);
                    this.mRemote.transact(106, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void forceUseFrameworkMel(boolean useFrameworkMel) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(useFrameworkMel);
                    this.mRemote.transact(107, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void forceComputeCsdOnAllDevices(boolean computeCsdOnAllDevices) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(computeCsdOnAllDevices);
                    this.mRemote.transact(108, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isCsdEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(109, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isCsdAsAFeatureAvailable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isCsdAsAFeatureEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(111, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setCsdAsAFeatureEnabled(boolean csdToggleValue) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(csdToggleValue);
                    this.mRemote.transact(112, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setBluetoothAudioDeviceCategory_legacy(String address, boolean isBle, int deviceCategory) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeBoolean(isBle);
                    _data.writeInt(deviceCategory);
                    this.mRemote.transact(113, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getBluetoothAudioDeviceCategory_legacy(String address, boolean isBle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeBoolean(isBle);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean setBluetoothAudioDeviceCategory(String address, int deviceCategory) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeInt(deviceCategory);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getBluetoothAudioDeviceCategory(String address) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    this.mRemote.transact(116, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothAudioDeviceCategoryFixed(String address) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setHdmiSystemAudioSupported(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isHdmiSystemAudioSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public String registerAudioPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb, boolean hasFocusListener, boolean isFocusPolicy, boolean isTestFocusPolicy, boolean isVolumeController, IMediaProjection projection, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(policyConfig, 0);
                    _data.writeStrongInterface(pcb);
                    _data.writeBoolean(hasFocusListener);
                    _data.writeBoolean(isFocusPolicy);
                    _data.writeBoolean(isTestFocusPolicy);
                    _data.writeBoolean(isVolumeController);
                    _data.writeStrongInterface(projection);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(120, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterAudioPolicyAsync(IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(121, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<android.media.audiopolicy.AudioMix> getRegisteredPolicyMixes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(122, _data, _reply, 0);
                    _reply.readException();
                    List<android.media.audiopolicy.AudioMix> _result = _reply.createTypedArrayList(android.media.audiopolicy.AudioMix.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterAudioPolicy(IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(123, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int addMixForPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(policyConfig, 0);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(124, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int removeMixForPolicy(android.media.audiopolicy.AudioPolicyConfig policyConfig, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(policyConfig, 0);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(125, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int updateMixingRulesForPolicy(android.media.audiopolicy.AudioMix[] mixesToUpdate, AudioMixingRule[] updatedMixingRules, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedArray(mixesToUpdate, 0);
                    _data.writeTypedArray(updatedMixingRules, 0);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(126, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setFocusPropertiesForPolicy(int duckingBehavior, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(duckingBehavior);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(127, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setVolumePolicy(VolumePolicy policy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(policy, 0);
                    this.mRemote.transact(128, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean hasRegisteredDynamicPolicy() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(129, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerRecordingCallback(IRecordingConfigDispatcher rcdb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(rcdb);
                    this.mRemote.transact(130, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterRecordingCallback(IRecordingConfigDispatcher rcdb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(rcdb);
                    this.mRemote.transact(131, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioRecordingConfiguration> getActiveRecordingConfigurations() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(132, _data, _reply, 0);
                    _reply.readException();
                    List<AudioRecordingConfiguration> _result = _reply.createTypedArrayList(AudioRecordingConfiguration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerPlaybackCallback(IPlaybackConfigDispatcher pcdb, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcdb);
                    _data.writeString(pkgName);
                    this.mRemote.transact(133, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterPlaybackCallback(IPlaybackConfigDispatcher pcdb, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcdb);
                    _data.writeString(pkgName);
                    this.mRemote.transact(134, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioPlaybackConfiguration> getActivePlaybackConfigurations() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(135, _data, _reply, 0);
                    _reply.readException();
                    List<AudioPlaybackConfiguration> _result = _reply.createTypedArrayList(AudioPlaybackConfiguration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getFocusRampTimeMs(int focusGain, AudioAttributes attr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(focusGain);
                    _data.writeTypedObject(attr, 0);
                    this.mRemote.transact(136, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int dispatchFocusChange(AudioFocusInfo afi, int focusChange, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(afi, 0);
                    _data.writeInt(focusChange);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(137, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int dispatchFocusChangeWithFade(AudioFocusInfo afi, int focusChange, IAudioPolicyCallback pcb, List<AudioFocusInfo> otherActiveAfis, FadeManagerConfiguration transientFadeMgrConfig) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(afi, 0);
                    _data.writeInt(focusChange);
                    _data.writeStrongInterface(pcb);
                    _data.writeTypedList(otherActiveAfis, 0);
                    _data.writeTypedObject(transientFadeMgrConfig, 0);
                    this.mRemote.transact(138, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void playerHasOpPlayAudio(int piid, boolean hasOpPlayAudio) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(piid);
                    _data.writeBoolean(hasOpPlayAudio);
                    this.mRemote.transact(139, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void handleBluetoothActiveDeviceChanged(BluetoothDevice newDevice, BluetoothDevice previousDevice, BluetoothProfileConnectionInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(newDevice, 0);
                    _data.writeTypedObject(previousDevice, 0);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(140, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setFocusRequestResultFromExtPolicy(AudioFocusInfo afi, int requestResult, IAudioPolicyCallback pcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(afi, 0);
                    _data.writeInt(requestResult);
                    _data.writeStrongInterface(pcb);
                    this.mRemote.transact(141, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerAudioServerStateDispatcher(IAudioServerStateDispatcher asd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(asd);
                    this.mRemote.transact(142, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterAudioServerStateDispatcher(IAudioServerStateDispatcher asd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(asd);
                    this.mRemote.transact(143, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isAudioServerRunning() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(144, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setUidDeviceAffinity(IAudioPolicyCallback pcb, int uid, int[] deviceTypes, String[] deviceAddresses) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    _data.writeInt(uid);
                    _data.writeIntArray(deviceTypes);
                    _data.writeStringArray(deviceAddresses);
                    this.mRemote.transact(145, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int removeUidDeviceAffinity(IAudioPolicyCallback pcb, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    _data.writeInt(uid);
                    this.mRemote.transact(146, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setUserIdDeviceAffinity(IAudioPolicyCallback pcb, int userId, int[] deviceTypes, String[] deviceAddresses) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    _data.writeInt(userId);
                    _data.writeIntArray(deviceTypes);
                    _data.writeStringArray(deviceAddresses);
                    this.mRemote.transact(147, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int removeUserIdDeviceAffinity(IAudioPolicyCallback pcb, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(pcb);
                    _data.writeInt(userId);
                    this.mRemote.transact(148, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean hasHapticChannels(Uri uri) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uri, 0);
                    this.mRemote.transact(149, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isCallScreeningModeSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(150, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setPreferredDevicesForStrategy(int strategy, List<AudioDeviceAttributes> devices) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    _data.writeTypedList(devices, 0);
                    this.mRemote.transact(151, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int removePreferredDevicesForStrategy(int strategy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    this.mRemote.transact(152, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getPreferredDevicesForStrategy(int strategy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    this.mRemote.transact(153, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setDeviceAsNonDefaultForStrategy(int strategy, AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(154, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int removeDeviceAsNonDefaultForStrategy(int strategy, AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(155, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getNonDefaultDevicesForStrategy(int strategy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(strategy);
                    this.mRemote.transact(156, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getDevicesForAttributes(AudioAttributes attributes) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributes, 0);
                    this.mRemote.transact(157, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getDevicesForAttributesUnprotected(AudioAttributes attributes) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributes, 0);
                    this.mRemote.transact(158, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void addOnDevicesForAttributesChangedListener(AudioAttributes attributes, IDevicesForAttributesCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributes, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(159, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void removeOnDevicesForAttributesChangedListener(IDevicesForAttributesCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(160, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setAllowedCapturePolicy(int capturePolicy) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(capturePolicy);
                    this.mRemote.transact(161, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getAllowedCapturePolicy() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(162, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(163, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterStrategyPreferredDevicesDispatcher(IStrategyPreferredDevicesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(164, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(165, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterStrategyNonDefaultDevicesDispatcher(IStrategyNonDefaultDevicesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(166, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setRttEnabled(boolean rttEnabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(rttEnabled);
                    this.mRemote.transact(167, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setDeviceVolumeBehavior(AudioDeviceAttributes device, int deviceVolumeBehavior, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(deviceVolumeBehavior);
                    _data.writeString(pkgName);
                    this.mRemote.transact(168, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getDeviceVolumeBehavior(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(169, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setMultiAudioFocusEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(170, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void cacheParameters(String keyValuePairs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keyValuePairs);
                    this.mRemote.transact(171, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setPreferredDevicesForCapturePreset(int capturePreset, List<AudioDeviceAttributes> devices) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(capturePreset);
                    _data.writeTypedList(devices, 0);
                    this.mRemote.transact(172, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int clearPreferredDevicesForCapturePreset(int capturePreset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(capturePreset);
                    this.mRemote.transact(173, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getPreferredDevicesForCapturePreset(int capturePreset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(capturePreset);
                    this.mRemote.transact(174, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(175, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterCapturePresetDevicesRoleDispatcher(ICapturePresetDevicesRoleDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(176, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeTypedObject(userHandle, 0);
                    _data.writeInt(targetSdkVersion);
                    this.mRemote.transact(177, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustSuggestedStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeTypedObject(userHandle, 0);
                    _data.writeInt(targetSdkVersion);
                    this.mRemote.transact(178, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setStreamVolumeForUid(int streamType, int direction, int flags, String packageName, int uid, int pid, UserHandle userHandle, int targetSdkVersion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeTypedObject(userHandle, 0);
                    _data.writeInt(targetSdkVersion);
                    this.mRemote.transact(179, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustVolume(int direction, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(direction);
                    _data.writeInt(flags);
                    this.mRemote.transact(180, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void adjustSuggestedStreamVolume(int direction, int suggestedStreamType, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(direction);
                    _data.writeInt(suggestedStreamType);
                    _data.writeInt(flags);
                    this.mRemote.transact(181, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isMusicActive(boolean remotely) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(remotely);
                    this.mRemote.transact(182, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getDeviceMaskForStream(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(183, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int[] getAvailableCommunicationDeviceIds() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(184, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean setCommunicationDevice(IBinder cb, int portId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    _data.writeInt(portId);
                    this.mRemote.transact(185, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getCommunicationDevice() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(186, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(187, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterCommunicationDeviceDispatcher(ICommunicationDeviceDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(188, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean areNavigationRepeatSoundEffectsEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(189, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setNavigationRepeatSoundEffectsEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(190, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isHomeSoundEffectEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(191, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setHomeSoundEffectEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(192, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean setAdditionalOutputDeviceDelay(AudioDeviceAttributes device, long delayMillis) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeLong(delayMillis);
                    this.mRemote.transact(193, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public long getAdditionalOutputDeviceDelay(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(194, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public long getMaxAdditionalOutputDeviceDelay(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(195, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int requestAudioFocusForTest(AudioAttributes aa, int durationHint, IBinder cb, IAudioFocusDispatcher fd, String clientId, String callingPackageName, int flags, int uid, int sdk) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeInt(durationHint);
                    _data.writeStrongBinder(cb);
                    _data.writeStrongInterface(fd);
                    _data.writeString(clientId);
                    _data.writeString(callingPackageName);
                    _data.writeInt(flags);
                    _data.writeInt(uid);
                    _data.writeInt(sdk);
                    this.mRemote.transact(196, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int abandonAudioFocusForTest(IAudioFocusDispatcher fd, String clientId, AudioAttributes aa, String callingPackageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(fd);
                    _data.writeString(clientId);
                    _data.writeTypedObject(aa, 0);
                    _data.writeString(callingPackageName);
                    this.mRemote.transact(197, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public long getFadeOutDurationOnFocusLossMillis(AudioAttributes aa) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    this.mRemote.transact(198, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List getFocusDuckedUidsForTest() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(199, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public long getFocusFadeOutDurationForTest() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(200, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public long getFocusUnmuteDelayAfterFadeOutForTest() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(201, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean enterAudioFocusFreezeForTest(IBinder cb, int[] uids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    _data.writeIntArray(uids);
                    this.mRemote.transact(202, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean exitAudioFocusFreezeForTest(IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(203, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerModeDispatcher(IAudioModeDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(204, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterModeDispatcher(IAudioModeDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(205, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getSpatializerImmersiveAudioLevel() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(206, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSpatializerEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(207, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSpatializerAvailable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(208, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSpatializerAvailableForDevice(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(209, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean hasHeadTracker(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(210, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setHeadTrackerEnabled(boolean enabled, AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(211, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isHeadTrackerEnabled(AudioDeviceAttributes device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(212, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isHeadTrackerAvailable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(213, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerSpatializerHeadTrackerAvailableCallback(ISpatializerHeadTrackerAvailableCallback cb, boolean register) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    _data.writeBoolean(register);
                    this.mRemote.transact(214, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setSpatializerEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(215, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean canBeSpatialized(AudioAttributes aa, AudioFormat af) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeTypedObject(af, 0);
                    this.mRemote.transact(216, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerSpatializerCallback(ISpatializerCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(217, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterSpatializerCallback(ISpatializerCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(218, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(219, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterSpatializerHeadTrackingCallback(ISpatializerHeadTrackingModeCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(220, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(221, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterHeadToSoundstagePoseCallback(ISpatializerHeadToSoundStagePoseCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(222, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioDeviceAttributes> getSpatializerCompatibleAudioDevices() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(223, _data, _reply, 0);
                    _reply.readException();
                    List<AudioDeviceAttributes> _result = _reply.createTypedArrayList(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void addSpatializerCompatibleAudioDevice(AudioDeviceAttributes ada) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(ada, 0);
                    this.mRemote.transact(224, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void removeSpatializerCompatibleAudioDevice(AudioDeviceAttributes ada) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(ada, 0);
                    this.mRemote.transact(225, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setDesiredHeadTrackingMode(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(226, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getDesiredHeadTrackingMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(227, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int[] getSupportedHeadTrackingModes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(228, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getActualHeadTrackingMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(229, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setSpatializerGlobalTransform(float[] transform) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeFloatArray(transform);
                    this.mRemote.transact(230, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void recenterHeadTracker() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(231, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setSpatializerParameter(int key, byte[] value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(key);
                    _data.writeByteArray(value);
                    this.mRemote.transact(232, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void getSpatializerParameter(int key, byte[] value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(key);
                    _data.writeByteArray(value);
                    this.mRemote.transact(233, _data, _reply, 0);
                    _reply.readException();
                    _reply.readByteArray(value);
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getSpatializerOutput() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(234, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerSpatializerOutputCallback(ISpatializerOutputCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(235, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterSpatializerOutputCallback(ISpatializerOutputCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(236, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isVolumeFixed() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(237, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public VolumeInfo getDefaultVolumeInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(238, _data, _reply, 0);
                    _reply.readException();
                    VolumeInfo _result = (VolumeInfo) _reply.readTypedObject(VolumeInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isPstnCallAudioInterceptable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(239, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void muteAwaitConnection(int[] usagesToMute, AudioDeviceAttributes dev, long timeOutMs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(usagesToMute);
                    _data.writeTypedObject(dev, 0);
                    _data.writeLong(timeOutMs);
                    this.mRemote.transact(240, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void cancelMuteAwaitConnection(AudioDeviceAttributes dev) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(dev, 0);
                    this.mRemote.transact(241, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public AudioDeviceAttributes getMutingExpectedDevice() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(242, _data, _reply, 0);
                    _reply.readException();
                    AudioDeviceAttributes _result = (AudioDeviceAttributes) _reply.readTypedObject(AudioDeviceAttributes.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerMuteAwaitConnectionDispatcher(IMuteAwaitConnectionCallback cb, boolean register) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    _data.writeBoolean(register);
                    this.mRemote.transact(243, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setTestDeviceConnectionState(AudioDeviceAttributes device, boolean connected) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeBoolean(connected);
                    this.mRemote.transact(244, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerDeviceVolumeBehaviorDispatcher(boolean register, IDeviceVolumeBehaviorDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(register);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(245, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public List<AudioFocusInfo> getFocusStack() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(246, _data, _reply, 0);
                    _reply.readException();
                    List<AudioFocusInfo> _result = _reply.createTypedArrayList(AudioFocusInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean sendFocusLoss(AudioFocusInfo focusLoser, IAudioPolicyCallback apcb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(focusLoser, 0);
                    _data.writeStrongInterface(apcb);
                    this.mRemote.transact(247, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void addAssistantServicesUids(int[] assistantUID) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(assistantUID);
                    this.mRemote.transact(248, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void removeAssistantServicesUids(int[] assistantUID) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(assistantUID);
                    this.mRemote.transact(249, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setActiveAssistantServiceUids(int[] activeUids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(activeUids);
                    this.mRemote.transact(250, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int[] getAssistantServicesUids() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(251, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int[] getActiveAssistantServiceUids() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(252, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerDeviceVolumeDispatcherForAbsoluteVolume(boolean register, IAudioDeviceVolumeDispatcher cb, String packageName, AudioDeviceAttributes device, List<VolumeInfo> volumes, boolean handlesvolumeAdjustment, int volumeBehavior) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(register);
                    _data.writeStrongInterface(cb);
                    _data.writeString(packageName);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedList(volumes, 0);
                    _data.writeBoolean(handlesvolumeAdjustment);
                    _data.writeInt(volumeBehavior);
                    this.mRemote.transact(253, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public AudioHalVersionInfo getHalVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(254, _data, _reply, 0);
                    _reply.readException();
                    AudioHalVersionInfo _result = (AudioHalVersionInfo) _reply.readTypedObject(AudioHalVersionInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setPreferredMixerAttributes(AudioAttributes aa, int portId, AudioMixerAttributes mixerAttributes) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeInt(portId);
                    _data.writeTypedObject(mixerAttributes, 0);
                    this.mRemote.transact(255, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int clearPreferredMixerAttributes(AudioAttributes aa, int portId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    _data.writeInt(portId);
                    this.mRemote.transact(256, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(257, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterPreferredMixerAttributesDispatcher(IPreferredMixerAttributesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(258, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean supportsBluetoothVariableLatency() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(259, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setBluetoothVariableLatencyEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(260, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothVariableLatencyEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(261, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(262, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterLoudnessCodecUpdatesDispatcher(ILoudnessCodecUpdatesDispatcher dispatcher) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(dispatcher);
                    this.mRemote.transact(263, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void startLoudnessCodecUpdates(int sessionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(sessionId);
                    this.mRemote.transact(264, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void stopLoudnessCodecUpdates(int sessionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(sessionId);
                    this.mRemote.transact(265, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void addLoudnessCodecInfo(int sessionId, int mediaCodecHash, LoudnessCodecInfo codecInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(sessionId);
                    _data.writeInt(mediaCodecHash);
                    _data.writeTypedObject(codecInfo, 0);
                    this.mRemote.transact(266, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void removeLoudnessCodecInfo(int sessionId, LoudnessCodecInfo codecInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(sessionId);
                    _data.writeTypedObject(codecInfo, 0);
                    this.mRemote.transact(267, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public PersistableBundle getLoudnessParams(LoudnessCodecInfo codecInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(codecInfo, 0);
                    this.mRemote.transact(268, _data, _reply, 0);
                    _reply.readException();
                    PersistableBundle _result = (PersistableBundle) _reply.readTypedObject(PersistableBundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int setFadeManagerConfigurationForFocusLoss(FadeManagerConfiguration fmcForFocusLoss) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(fmcForFocusLoss, 0);
                    this.mRemote.transact(269, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int clearFadeManagerConfigurationForFocusLoss() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(270, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public FadeManagerConfiguration getFadeManagerConfigurationForFocusLoss() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(271, _data, _reply, 0);
                    _reply.readException();
                    FadeManagerConfiguration _result = (FadeManagerConfiguration) _reply.readTypedObject(FadeManagerConfiguration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean shouldNotificationSoundPlay(AudioAttributes aa) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(aa, 0);
                    this.mRemote.transact(272, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public String setAudioFeature(String feature, IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(feature);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(273, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public String getAudioFeature(String feature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(feature);
                    this.mRemote.transact(274, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void registerAudioFeatureCallback(IAudioFeatureCallback callback, String arg0) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeString(arg0);
                    this.mRemote.transact(275, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void unregisterAudioFeatureCallback(IAudioFeatureCallback callback, String arg0) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeString(arg0);
                    this.mRemote.transact(276, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getStreamVolumeForSlientKey(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(277, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getStreamMinVolumeForSlientKey(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(278, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getAppMediaVolume(String appName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(appName);
                    this.mRemote.transact(279, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void updateParameters(String para, IBinder cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(para);
                    _data.writeStrongBinder(cb);
                    this.mRemote.transact(280, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isKTVSurpported(String keys, String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keys);
                    _data.writeString(pkgname);
                    this.mRemote.transact(281, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isPKGSupportFeature(int feature, String keys, String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(feature);
                    _data.writeString(keys);
                    _data.writeString(pkgname);
                    this.mRemote.transact(282, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setAiCaptionGameOnParameters(String keys) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keys);
                    this.mRemote.transact(283, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void setRemoteOnParameters(String keys) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keys);
                    this.mRemote.transact(284, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSupportleaFeature() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(285, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public String isVcrtSetModeInCall() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(286, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean getVcrtRingRunning() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(287, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isPKGSupportFeatureForeground(int feature, String keys, String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(feature);
                    _data.writeString(keys);
                    _data.writeString(pkgname);
                    this.mRemote.transact(288, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isPKGSupportParamters(int feature, String keys) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(feature);
                    _data.writeString(keys);
                    this.mRemote.transact(289, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public String getAudioFeatureParamters(String keys) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keys);
                    this.mRemote.transact(290, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean checkDispatchVolumeKeyEvent(int keyCode, int action, String pkgInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(keyCode);
                    _data.writeInt(action);
                    _data.writeString(pkgInfo);
                    this.mRemote.transact(291, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void dispatchTouchBriefEvent(int action, long downTime, long eventTime, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(action);
                    _data.writeLong(downTime);
                    _data.writeLong(eventTime);
                    _data.writeString(pkgName);
                    this.mRemote.transact(292, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public String getSpkBVMLevel(String keys) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keys);
                    this.mRemote.transact(293, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void sendVolumeKeyEvent_cust(KeyEvent keyEvent) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(keyEvent, 0);
                    this.mRemote.transact(294, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public String isSupportSpkBVMCase(String keys) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keys);
                    this.mRemote.transact(295, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isZenmodSurpported(String keys, String pkgname, String FilePath, long length) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(keys);
                    _data.writeString(pkgname);
                    _data.writeString(FilePath);
                    _data.writeLong(length);
                    this.mRemote.transact(296, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean AdjustZenModeUtils(String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkgname);
                    this.mRemote.transact(297, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void PlaybackDetectionCallBack(String tag, String state, String packageName, int usage, String mPlayerAddr, PlayerBase.PlayerIdCard pic) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(tag);
                    _data.writeString(state);
                    _data.writeString(packageName);
                    _data.writeInt(usage);
                    _data.writeString(mPlayerAddr);
                    _data.writeTypedObject(pic, 0);
                    this.mRemote.transact(298, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isSmartRingModeEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(299, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isMotorModeSupportPlayback(String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkgname);
                    this.mRemote.transact(300, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isA2dpPlaying() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(301, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public String getBtActiveDeviceName() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(302, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isDialingOrInCall(String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(303, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothScoAvailableOffCall(boolean support, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(support);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(304, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean isBluetoothHeadsetForMistouchPrevention() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(305, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void sendMediaKeyCodePlayForApp(String pkgname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(pkgname);
                    this.mRemote.transact(306, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void shouldShowOneDialog() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(307, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public int getStreamRealVolume(int streamType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(streamType);
                    this.mRemote.transact(308, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public void updateKeyboardMuteLedState(boolean state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(state);
                    this.mRemote.transact(309, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.media.IAudioService
            public boolean getVivoLeActive() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(310, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        private boolean onTransact$adjustStreamVolume$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            adjustStreamVolume(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$adjustStreamVolumeWithAttribution$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            String _arg4 = data.readString();
            data.enforceNoDataAvail();
            adjustStreamVolumeWithAttribution(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setStreamVolume$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            setStreamVolume(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setStreamVolumeWithAttribution$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            String _arg4 = data.readString();
            data.enforceNoDataAvail();
            setStreamVolumeWithAttribution(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            return true;
        }

        protected void setDeviceVolume_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_setDeviceVolume, getCallingPid(), getCallingUid());
        }

        protected void getDeviceVolume_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getDeviceVolume, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$handleVolumeKey$(Parcel data, Parcel reply) throws RemoteException {
            KeyEvent _arg0 = (KeyEvent) data.readTypedObject(KeyEvent.CREATOR);
            boolean _arg1 = data.readBoolean();
            String _arg2 = data.readString();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            handleVolumeKey(_arg0, _arg1, _arg2, _arg3);
            return true;
        }

        private boolean onTransact$setMasterMute$(Parcel data, Parcel reply) throws RemoteException {
            boolean _arg0 = data.readBoolean();
            int _arg1 = data.readInt();
            String _arg2 = data.readString();
            int _arg3 = data.readInt();
            String _arg4 = data.readString();
            data.enforceNoDataAvail();
            setMasterMute(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            return true;
        }

        protected void setMasterMute_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void getAudioVolumeGroups_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getAudioVolumeGroups, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$setVolumeGroupVolumeIndex$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            String _arg4 = data.readString();
            data.enforceNoDataAvail();
            setVolumeGroupVolumeIndex(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            return true;
        }

        protected void setVolumeGroupVolumeIndex_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_setVolumeGroupVolumeIndex, getCallingPid(), getCallingUid());
        }

        protected void getVolumeGroupVolumeIndex_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getVolumeGroupVolumeIndex, getCallingPid(), getCallingUid());
        }

        protected void getVolumeGroupMaxVolumeIndex_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getVolumeGroupMaxVolumeIndex, getCallingPid(), getCallingUid());
        }

        protected void getVolumeGroupMinVolumeIndex_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getVolumeGroupMinVolumeIndex, getCallingPid(), getCallingUid());
        }

        protected void getLastAudibleVolumeForVolumeGroup_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.QUERY_AUDIO_STATE, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$adjustVolumeGroupVolume$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            adjustVolumeGroupVolume(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        protected void getLastAudibleStreamVolume_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.QUERY_AUDIO_STATE, getCallingPid(), getCallingUid());
        }

        protected void setSupportedSystemUsages_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void getSupportedSystemUsages_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void getAudioProductStrategies_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void isUltrasoundSupported_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.ACCESS_ULTRASOUND, getCallingPid(), getCallingUid());
        }

        protected void isHotwordStreamSupported_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CAPTURE_AUDIO_HOTWORD, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$setMicrophoneMute$(Parcel data, Parcel reply) throws RemoteException {
            boolean _arg0 = data.readBoolean();
            String _arg1 = data.readString();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            setMicrophoneMute(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            return true;
        }

        protected void setEncodedSurroundMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.WRITE_SETTINGS, getCallingPid(), getCallingUid());
        }

        protected void setA2dpSuspended_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.BLUETOOTH_STACK, getCallingPid(), getCallingUid());
        }

        protected void setLeAudioSuspended_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.BLUETOOTH_STACK, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$requestAudioFocus$(Parcel data, Parcel reply) throws RemoteException {
            AudioAttributes _arg0 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
            int _arg1 = data.readInt();
            IBinder _arg2 = data.readStrongBinder();
            IAudioFocusDispatcher _arg3 = IAudioFocusDispatcher.Stub.asInterface(data.readStrongBinder());
            String _arg4 = data.readString();
            String _arg5 = data.readString();
            String _arg6 = data.readString();
            int _arg7 = data.readInt();
            IAudioPolicyCallback _arg8 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
            int _arg9 = data.readInt();
            data.enforceNoDataAvail();
            int _result = requestAudioFocus(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$abandonAudioFocus$(Parcel data, Parcel reply) throws RemoteException {
            IAudioFocusDispatcher _arg0 = IAudioFocusDispatcher.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            AudioAttributes _arg2 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            int _result = abandonAudioFocus(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        protected void setRingtonePlayer_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.REMOTE_AUDIO_PLAYBACK, getCallingPid(), getCallingUid());
        }

        protected void getIndependentStreamTypes_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void getStreamTypeAlias_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void isVolumeControlUsingVolumeGroups_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void registerStreamAliasingDispatcher_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void setNotifAliasRingForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void setWiredDeviceConnectionState_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$handleBluetoothA2dpActiveDeviceChange$(Parcel data, Parcel reply) throws RemoteException {
            BluetoothDevice _arg0 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            boolean _arg3 = data.readBoolean();
            int _arg4 = data.readInt();
            data.enforceNoDataAvail();
            handleBluetoothA2dpActiveDeviceChange(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            return true;
        }

        protected void getOutputRs2UpperBound_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void setOutputRs2UpperBound_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void getCsd_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void setCsd_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void forceUseFrameworkMel_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void forceComputeCsdOnAllDevices_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void isCsdEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void isCsdAsAFeatureAvailable_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void isCsdAsAFeatureEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void setCsdAsAFeatureEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void setBluetoothAudioDeviceCategory_legacy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void getBluetoothAudioDeviceCategory_legacy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void setBluetoothAudioDeviceCategory_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void getBluetoothAudioDeviceCategory_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void isBluetoothAudioDeviceCategoryFixed_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$registerAudioPolicy$(Parcel data, Parcel reply) throws RemoteException {
            android.media.audiopolicy.AudioPolicyConfig _arg0 = (android.media.audiopolicy.AudioPolicyConfig) data.readTypedObject(android.media.audiopolicy.AudioPolicyConfig.CREATOR);
            IAudioPolicyCallback _arg1 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
            boolean _arg2 = data.readBoolean();
            boolean _arg3 = data.readBoolean();
            boolean _arg4 = data.readBoolean();
            boolean _arg5 = data.readBoolean();
            IMediaProjection _arg6 = IMediaProjection.Stub.asInterface(data.readStrongBinder());
            AttributionSource _arg7 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
            data.enforceNoDataAvail();
            String _result = registerAudioPolicy(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7);
            reply.writeNoException();
            reply.writeString(_result);
            return true;
        }

        protected void updateMixingRulesForPolicy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$dispatchFocusChangeWithFade$(Parcel data, Parcel reply) throws RemoteException {
            AudioFocusInfo _arg0 = (AudioFocusInfo) data.readTypedObject(AudioFocusInfo.CREATOR);
            int _arg1 = data.readInt();
            IAudioPolicyCallback _arg2 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
            List<AudioFocusInfo> _arg3 = data.createTypedArrayList(AudioFocusInfo.CREATOR);
            FadeManagerConfiguration _arg4 = (FadeManagerConfiguration) data.readTypedObject(FadeManagerConfiguration.CREATOR);
            data.enforceNoDataAvail();
            int _result = dispatchFocusChangeWithFade(_arg0, _arg1, _arg2, _arg3, _arg4);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        protected void dispatchFocusChangeWithFade_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$handleBluetoothActiveDeviceChanged$(Parcel data, Parcel reply) throws RemoteException {
            BluetoothDevice _arg0 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
            BluetoothDevice _arg1 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
            BluetoothProfileConnectionInfo _arg2 = (BluetoothProfileConnectionInfo) data.readTypedObject(BluetoothProfileConnectionInfo.CREATOR);
            data.enforceNoDataAvail();
            handleBluetoothActiveDeviceChanged(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        protected void handleBluetoothActiveDeviceChanged_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.BLUETOOTH_STACK, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$setFocusRequestResultFromExtPolicy$(Parcel data, Parcel reply) throws RemoteException {
            AudioFocusInfo _arg0 = (AudioFocusInfo) data.readTypedObject(AudioFocusInfo.CREATOR);
            int _arg1 = data.readInt();
            IAudioPolicyCallback _arg2 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
            data.enforceNoDataAvail();
            setFocusRequestResultFromExtPolicy(_arg0, _arg1, _arg2);
            return true;
        }

        private boolean onTransact$setUidDeviceAffinity$(Parcel data, Parcel reply) throws RemoteException {
            IAudioPolicyCallback _arg0 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
            int _arg1 = data.readInt();
            int[] _arg2 = data.createIntArray();
            String[] _arg3 = data.createStringArray();
            data.enforceNoDataAvail();
            int _result = setUidDeviceAffinity(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$setUserIdDeviceAffinity$(Parcel data, Parcel reply) throws RemoteException {
            IAudioPolicyCallback _arg0 = IAudioPolicyCallback.Stub.asInterface(data.readStrongBinder());
            int _arg1 = data.readInt();
            int[] _arg2 = data.createIntArray();
            String[] _arg3 = data.createStringArray();
            data.enforceNoDataAvail();
            int _result = setUserIdDeviceAffinity(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        protected void setPreferredDevicesForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void removePreferredDevicesForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void getPreferredDevicesForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void setDeviceAsNonDefaultForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void removeDeviceAsNonDefaultForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void getNonDefaultDevicesForStrategy_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$setDeviceVolumeBehavior$(Parcel data, Parcel reply) throws RemoteException {
            AudioDeviceAttributes _arg0 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
            int _arg1 = data.readInt();
            String _arg2 = data.readString();
            data.enforceNoDataAvail();
            setDeviceVolumeBehavior(_arg0, _arg1, _arg2);
            reply.writeNoException();
            return true;
        }

        protected void setDeviceVolumeBehavior_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_setDeviceVolumeBehavior, getCallingPid(), getCallingUid());
        }

        protected void getDeviceVolumeBehavior_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermissionAnyOf(PERMISSIONS_getDeviceVolumeBehavior, getCallingPid(), getCallingUid());
        }

        protected void setMultiAudioFocusEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void clearPreferredDevicesForCapturePreset_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void getPreferredDevicesForCapturePreset_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$adjustStreamVolumeForUid$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            int _arg4 = data.readInt();
            int _arg5 = data.readInt();
            UserHandle _arg6 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
            int _arg7 = data.readInt();
            data.enforceNoDataAvail();
            adjustStreamVolumeForUid(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7);
            return true;
        }

        private boolean onTransact$adjustSuggestedStreamVolumeForUid$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            int _arg4 = data.readInt();
            int _arg5 = data.readInt();
            UserHandle _arg6 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
            int _arg7 = data.readInt();
            data.enforceNoDataAvail();
            adjustSuggestedStreamVolumeForUid(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7);
            return true;
        }

        private boolean onTransact$setStreamVolumeForUid$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            String _arg3 = data.readString();
            int _arg4 = data.readInt();
            int _arg5 = data.readInt();
            UserHandle _arg6 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
            int _arg7 = data.readInt();
            data.enforceNoDataAvail();
            setStreamVolumeForUid(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7);
            return true;
        }

        private boolean onTransact$adjustSuggestedStreamVolume$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            int _arg2 = data.readInt();
            data.enforceNoDataAvail();
            adjustSuggestedStreamVolume(_arg0, _arg1, _arg2);
            return true;
        }

        private boolean onTransact$requestAudioFocusForTest$(Parcel data, Parcel reply) throws RemoteException {
            AudioAttributes _arg0 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
            int _arg1 = data.readInt();
            IBinder _arg2 = data.readStrongBinder();
            IAudioFocusDispatcher _arg3 = IAudioFocusDispatcher.Stub.asInterface(data.readStrongBinder());
            String _arg4 = data.readString();
            String _arg5 = data.readString();
            int _arg6 = data.readInt();
            int _arg7 = data.readInt();
            int _arg8 = data.readInt();
            data.enforceNoDataAvail();
            int _result = requestAudioFocusForTest(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        private boolean onTransact$abandonAudioFocusForTest$(Parcel data, Parcel reply) throws RemoteException {
            IAudioFocusDispatcher _arg0 = IAudioFocusDispatcher.Stub.asInterface(data.readStrongBinder());
            String _arg1 = data.readString();
            AudioAttributes _arg2 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            int _result = abandonAudioFocusForTest(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        protected void getFocusDuckedUidsForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.QUERY_AUDIO_STATE, getCallingPid(), getCallingUid());
        }

        protected void getFocusFadeOutDurationForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.QUERY_AUDIO_STATE, getCallingPid(), getCallingUid());
        }

        protected void getFocusUnmuteDelayAfterFadeOutForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.QUERY_AUDIO_STATE, getCallingPid(), getCallingUid());
        }

        protected void enterAudioFocusFreezeForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void exitAudioFocusFreezeForTest_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void isSpatializerAvailableForDevice_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void hasHeadTracker_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void setHeadTrackerEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void isHeadTrackerEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void setSpatializerEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void registerSpatializerHeadTrackingCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void unregisterSpatializerHeadTrackingCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void registerHeadToSoundstagePoseCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void unregisterHeadToSoundstagePoseCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void getSpatializerCompatibleAudioDevices_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void addSpatializerCompatibleAudioDevice_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void removeSpatializerCompatibleAudioDevice_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void setDesiredHeadTrackingMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void getDesiredHeadTrackingMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void getSupportedHeadTrackingModes_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void getActualHeadTrackingMode_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void setSpatializerGlobalTransform_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void recenterHeadTracker_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void setSpatializerParameter_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void getSpatializerParameter_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void getSpatializerOutput_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void registerSpatializerOutputCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void unregisterSpatializerOutputCallback_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_DEFAULT_AUDIO_EFFECTS, getCallingPid(), getCallingUid());
        }

        protected void isPstnCallAudioInterceptable_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.CALL_AUDIO_INTERCEPTION, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$muteAwaitConnection$(Parcel data, Parcel reply) throws RemoteException {
            int[] _arg0 = data.createIntArray();
            AudioDeviceAttributes _arg1 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
            long _arg2 = data.readLong();
            data.enforceNoDataAvail();
            muteAwaitConnection(_arg0, _arg1, _arg2);
            return true;
        }

        protected void getMutingExpectedDevice_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void registerMuteAwaitConnectionDispatcher_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void getFocusStack_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void addAssistantServicesUids_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void removeAssistantServicesUids_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void setActiveAssistantServiceUids_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void getAssistantServicesUids_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void getActiveAssistantServiceUids_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$registerDeviceVolumeDispatcherForAbsoluteVolume$(Parcel data, Parcel reply) throws RemoteException {
            boolean _arg0 = data.readBoolean();
            IAudioDeviceVolumeDispatcher _arg1 = IAudioDeviceVolumeDispatcher.Stub.asInterface(data.readStrongBinder());
            String _arg2 = data.readString();
            AudioDeviceAttributes _arg3 = (AudioDeviceAttributes) data.readTypedObject(AudioDeviceAttributes.CREATOR);
            List<VolumeInfo> _arg4 = data.createTypedArrayList(VolumeInfo.CREATOR);
            boolean _arg5 = data.readBoolean();
            int _arg6 = data.readInt();
            data.enforceNoDataAvail();
            registerDeviceVolumeDispatcherForAbsoluteVolume(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6);
            reply.writeNoException();
            return true;
        }

        private boolean onTransact$setPreferredMixerAttributes$(Parcel data, Parcel reply) throws RemoteException {
            AudioAttributes _arg0 = (AudioAttributes) data.readTypedObject(AudioAttributes.CREATOR);
            int _arg1 = data.readInt();
            AudioMixerAttributes _arg2 = (AudioMixerAttributes) data.readTypedObject(AudioMixerAttributes.CREATOR);
            data.enforceNoDataAvail();
            int _result = setPreferredMixerAttributes(_arg0, _arg1, _arg2);
            reply.writeNoException();
            reply.writeInt(_result);
            return true;
        }

        protected void supportsBluetoothVariableLatency_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void setBluetoothVariableLatencyEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        protected void isBluetoothVariableLatencyEnabled_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_ROUTING, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$addLoudnessCodecInfo$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            LoudnessCodecInfo _arg2 = (LoudnessCodecInfo) data.readTypedObject(LoudnessCodecInfo.CREATOR);
            data.enforceNoDataAvail();
            addLoudnessCodecInfo(_arg0, _arg1, _arg2);
            return true;
        }

        protected void setFadeManagerConfigurationForFocusLoss_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void clearFadeManagerConfigurationForFocusLoss_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void getFadeManagerConfigurationForFocusLoss_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.MODIFY_AUDIO_SETTINGS_PRIVILEGED, getCallingPid(), getCallingUid());
        }

        protected void shouldNotificationSoundPlay_enforcePermission() throws SecurityException {
            this.mEnforcer.enforcePermission(Manifest.permission.QUERY_AUDIO_STATE, getCallingPid(), getCallingUid());
        }

        private boolean onTransact$isPKGSupportFeature$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            String _arg1 = data.readString();
            String _arg2 = data.readString();
            data.enforceNoDataAvail();
            boolean _result = isPKGSupportFeature(_arg0, _arg1, _arg2);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$isPKGSupportFeatureForeground$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            String _arg1 = data.readString();
            String _arg2 = data.readString();
            data.enforceNoDataAvail();
            boolean _result = isPKGSupportFeatureForeground(_arg0, _arg1, _arg2);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$checkDispatchVolumeKeyEvent$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            int _arg1 = data.readInt();
            String _arg2 = data.readString();
            data.enforceNoDataAvail();
            boolean _result = checkDispatchVolumeKeyEvent(_arg0, _arg1, _arg2);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$dispatchTouchBriefEvent$(Parcel data, Parcel reply) throws RemoteException {
            int _arg0 = data.readInt();
            long _arg1 = data.readLong();
            long _arg2 = data.readLong();
            String _arg3 = data.readString();
            data.enforceNoDataAvail();
            dispatchTouchBriefEvent(_arg0, _arg1, _arg2, _arg3);
            return true;
        }

        private boolean onTransact$isZenmodSurpported$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            String _arg1 = data.readString();
            String _arg2 = data.readString();
            long _arg3 = data.readLong();
            data.enforceNoDataAvail();
            boolean _result = isZenmodSurpported(_arg0, _arg1, _arg2, _arg3);
            reply.writeNoException();
            reply.writeBoolean(_result);
            return true;
        }

        private boolean onTransact$PlaybackDetectionCallBack$(Parcel data, Parcel reply) throws RemoteException {
            String _arg0 = data.readString();
            String _arg1 = data.readString();
            String _arg2 = data.readString();
            int _arg3 = data.readInt();
            String _arg4 = data.readString();
            PlayerBase.PlayerIdCard _arg5 = (PlayerBase.PlayerIdCard) data.readTypedObject(PlayerBase.PlayerIdCard.CREATOR);
            data.enforceNoDataAvail();
            PlaybackDetectionCallBack(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5);
            reply.writeNoException();
            return true;
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 309;
        }
    }
}
