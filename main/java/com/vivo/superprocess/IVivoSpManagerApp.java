package com.vivo.superprocess;

/* loaded from: classes5.dex */
public interface IVivoSpManagerApp {
    public static final String SPA_PACKAGE_NAME = "com.vivo.spa";
    public static final String SPA_PROCESS_NAME = "com.vivo.spa";
    public static final String SPS_PACKAGE_NAME = "com.vivo.sps";
    public static final String SPS_PROCESS_NAME = "com.vivo.sps";
    public static final int SPS_UID = 1000;

    default boolean needEnhanceSuperProcessFeature() {
        return false;
    }

    default boolean isCurrentSuperProcess() {
        return false;
    }

    default boolean isSuperProcessEnabled() {
        return false;
    }
}
