package com.android.internal.app;

import com.android.internal.logging.InstanceId;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.nano.MetricsProto;

/* loaded from: classes4.dex */
public interface ChooserActivityLogger {
    InstanceId getInstanceId();

    void log(UiEventLogger.UiEventEnum uiEventEnum, InstanceId instanceId);

    void logShareStarted(int i, String str, String str2, int i2, int i3, boolean z, int i4, String str3);

    void logShareTargetSelected(int i, String str, int i2, boolean z);

    default void logSharesheetTriggered() {
        log(SharesheetStandardEvent.SHARESHEET_TRIGGERED, getInstanceId());
    }

    default void logSharesheetAppLoadComplete() {
        log(SharesheetStandardEvent.SHARESHEET_APP_LOAD_COMPLETE, getInstanceId());
    }

    default void logSharesheetDirectLoadComplete() {
        log(SharesheetStandardEvent.SHARESHEET_DIRECT_LOAD_COMPLETE, getInstanceId());
    }

    default void logSharesheetDirectLoadTimeout() {
        log(SharesheetStandardEvent.SHARESHEET_DIRECT_LOAD_TIMEOUT, getInstanceId());
    }

    default void logShareheetProfileChanged() {
        log(SharesheetStandardEvent.SHARESHEET_PROFILE_CHANGED, getInstanceId());
    }

    default void logSharesheetExpansionChanged(boolean isCollapsed) {
        log(isCollapsed ? SharesheetStandardEvent.SHARESHEET_COLLAPSED : SharesheetStandardEvent.SHARESHEET_EXPANDED, getInstanceId());
    }

    default void logSharesheetAppShareRankingTimeout() {
        log(SharesheetStandardEvent.SHARESHEET_APP_SHARE_RANKING_TIMEOUT, getInstanceId());
    }

    default void logSharesheetEmptyDirectShareRow() {
        log(SharesheetStandardEvent.SHARESHEET_EMPTY_DIRECT_SHARE_ROW, getInstanceId());
    }

    public enum SharesheetStartedEvent implements UiEventLogger.UiEventEnum {
        SHARE_STARTED(228);

        private final int mId;

        SharesheetStartedEvent(int id) {
            this.mId = id;
        }

        @Override // com.android.internal.logging.UiEventLogger.UiEventEnum
        public int getId() {
            return this.mId;
        }
    }

    public enum SharesheetTargetSelectedEvent implements UiEventLogger.UiEventEnum {
        INVALID(0),
        SHARESHEET_SERVICE_TARGET_SELECTED(232),
        SHARESHEET_APP_TARGET_SELECTED(233),
        SHARESHEET_STANDARD_TARGET_SELECTED(234),
        SHARESHEET_COPY_TARGET_SELECTED(235),
        SHARESHEET_NEARBY_TARGET_SELECTED(MetricsProto.MetricsEvent.PROVISIONING_COPY_ACCOUNT_STATUS),
        SHARESHEET_EDIT_TARGET_SELECTED(669);

        private final int mId;

        SharesheetTargetSelectedEvent(int id) {
            this.mId = id;
        }

        @Override // com.android.internal.logging.UiEventLogger.UiEventEnum
        public int getId() {
            return this.mId;
        }

        public static SharesheetTargetSelectedEvent fromTargetType(int targetType) {
            switch (targetType) {
                case 1:
                    return SHARESHEET_SERVICE_TARGET_SELECTED;
                case 2:
                    return SHARESHEET_APP_TARGET_SELECTED;
                case 3:
                    return SHARESHEET_STANDARD_TARGET_SELECTED;
                case 4:
                    return SHARESHEET_COPY_TARGET_SELECTED;
                case 5:
                    return SHARESHEET_NEARBY_TARGET_SELECTED;
                case 6:
                    return SHARESHEET_EDIT_TARGET_SELECTED;
                default:
                    return INVALID;
            }
        }
    }

    public enum SharesheetStandardEvent implements UiEventLogger.UiEventEnum {
        INVALID(0),
        SHARESHEET_TRIGGERED(227),
        SHARESHEET_PROFILE_CHANGED(229),
        SHARESHEET_EXPANDED(230),
        SHARESHEET_COLLAPSED(231),
        SHARESHEET_APP_LOAD_COMPLETE(322),
        SHARESHEET_DIRECT_LOAD_COMPLETE(323),
        SHARESHEET_DIRECT_LOAD_TIMEOUT(324),
        SHARESHEET_APP_SHARE_RANKING_TIMEOUT(831),
        SHARESHEET_EMPTY_DIRECT_SHARE_ROW(MetricsProto.MetricsEvent.CARRIER_DEMO_MODE_PASSWORD);

        private final int mId;

        SharesheetStandardEvent(int id) {
            this.mId = id;
        }

        @Override // com.android.internal.logging.UiEventLogger.UiEventEnum
        public int getId() {
            return this.mId;
        }
    }

    default int typeFromPreviewInt(int previewType) {
        switch (previewType) {
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    default int typeFromIntentString(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L4
            return r0
        L4:
            int r1 = r9.hashCode()
            r2 = 6
            r3 = 5
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            switch(r1) {
                case -1960745709: goto L4e;
                case -1173683121: goto L44;
                case -1173447682: goto L3a;
                case -1173264947: goto L30;
                case -1173171990: goto L26;
                case -58484670: goto L1c;
                case 2068787464: goto L12;
                default: goto L11;
            }
        L11:
            goto L58
        L12:
            java.lang.String r1 = "android.intent.action.SENDTO"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto L11
            r1 = r5
            goto L59
        L1c:
            java.lang.String r1 = "android.intent.action.SEND_MULTIPLE"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto L11
            r1 = r4
            goto L59
        L26:
            java.lang.String r1 = "android.intent.action.VIEW"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto L11
            r1 = r0
            goto L59
        L30:
            java.lang.String r1 = "android.intent.action.SEND"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto L11
            r1 = r6
            goto L59
        L3a:
            java.lang.String r1 = "android.intent.action.MAIN"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto L11
            r1 = r2
            goto L59
        L44:
            java.lang.String r1 = "android.intent.action.EDIT"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto L11
            r1 = r7
            goto L59
        L4e:
            java.lang.String r1 = "android.media.action.IMAGE_CAPTURE"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto L11
            r1 = r3
            goto L59
        L58:
            r1 = -1
        L59:
            switch(r1) {
                case 0: goto L64;
                case 1: goto L63;
                case 2: goto L62;
                case 3: goto L61;
                case 4: goto L60;
                case 5: goto L5f;
                case 6: goto L5d;
                default: goto L5c;
            }
        L5c:
            return r0
        L5d:
            r0 = 7
            return r0
        L5f:
            return r2
        L60:
            return r3
        L61:
            return r4
        L62:
            return r5
        L63:
            return r6
        L64:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.app.ChooserActivityLogger.typeFromIntentString(java.lang.String):int");
    }
}
