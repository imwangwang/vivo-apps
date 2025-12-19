package android.app.time;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* loaded from: classes.dex */
public final class DetectorStatusTypes {
    public static final int DETECTION_ALGORITHM_STATUS_NOT_RUNNING = 2;
    public static final int DETECTION_ALGORITHM_STATUS_NOT_SUPPORTED = 1;
    public static final int DETECTION_ALGORITHM_STATUS_RUNNING = 3;
    public static final int DETECTION_ALGORITHM_STATUS_UNKNOWN = 0;
    public static final int DETECTOR_STATUS_NOT_RUNNING = 2;
    public static final int DETECTOR_STATUS_NOT_SUPPORTED = 1;
    public static final int DETECTOR_STATUS_RUNNING = 3;
    public static final int DETECTOR_STATUS_UNKNOWN = 0;

    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface DetectionAlgorithmStatus {
    }

    @Target({ElementType.TYPE_USE})
    @Retention(RetentionPolicy.SOURCE)
    public @interface DetectorStatus {
    }

    private DetectorStatusTypes() {
    }

    public static int requireValidDetectorStatus(int detectorStatus) {
        if (detectorStatus < 0 || detectorStatus > 3) {
            throw new IllegalArgumentException("Invalid detector status: " + detectorStatus);
        }
        return detectorStatus;
    }

    public static String detectorStatusToString(int detectorStatus) {
        switch (detectorStatus) {
            case 0:
                return "UNKNOWN";
            case 1:
                return "NOT_SUPPORTED";
            case 2:
                return "NOT_RUNNING";
            case 3:
                return "RUNNING";
            default:
                throw new IllegalArgumentException("Unknown status: " + detectorStatus);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int detectorStatusFromString(java.lang.String r5) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L5b
            int r0 = r5.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            switch(r0) {
                case -2026200673: goto L30;
                case 433141802: goto L26;
                case 854821378: goto L1c;
                case 2056721427: goto L12;
                default: goto L11;
            }
        L11:
            goto L3a
        L12:
            java.lang.String r0 = "NOT_RUNNING"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r2
            goto L3b
        L1c:
            java.lang.String r0 = "NOT_SUPPORTED"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r3
            goto L3b
        L26:
            java.lang.String r0 = "UNKNOWN"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r4
            goto L3b
        L30:
            java.lang.String r0 = "RUNNING"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r1
            goto L3b
        L3a:
            r0 = -1
        L3b:
            switch(r0) {
                case 0: goto L5a;
                case 1: goto L59;
                case 2: goto L58;
                case 3: goto L57;
                default: goto L3e;
            }
        L3e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unknown status: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L57:
            return r1
        L58:
            return r2
        L59:
            return r3
        L5a:
            return r4
        L5b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Empty status: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.time.DetectorStatusTypes.detectorStatusFromString(java.lang.String):int");
    }

    public static int requireValidDetectionAlgorithmStatus(int detectionAlgorithmStatus) {
        if (detectionAlgorithmStatus < 0 || detectionAlgorithmStatus > 3) {
            throw new IllegalArgumentException("Invalid detection algorithm: " + detectionAlgorithmStatus);
        }
        return detectionAlgorithmStatus;
    }

    public static String detectionAlgorithmStatusToString(int detectorAlgorithmStatus) {
        switch (detectorAlgorithmStatus) {
            case 0:
                return "UNKNOWN";
            case 1:
                return "NOT_SUPPORTED";
            case 2:
                return "NOT_RUNNING";
            case 3:
                return "RUNNING";
            default:
                throw new IllegalArgumentException("Unknown status: " + detectorAlgorithmStatus);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int detectionAlgorithmStatusFromString(java.lang.String r5) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L5b
            int r0 = r5.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            r4 = 0
            switch(r0) {
                case -2026200673: goto L30;
                case 433141802: goto L26;
                case 854821378: goto L1c;
                case 2056721427: goto L12;
                default: goto L11;
            }
        L11:
            goto L3a
        L12:
            java.lang.String r0 = "NOT_RUNNING"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r2
            goto L3b
        L1c:
            java.lang.String r0 = "NOT_SUPPORTED"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r3
            goto L3b
        L26:
            java.lang.String r0 = "UNKNOWN"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r4
            goto L3b
        L30:
            java.lang.String r0 = "RUNNING"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L11
            r0 = r1
            goto L3b
        L3a:
            r0 = -1
        L3b:
            switch(r0) {
                case 0: goto L5a;
                case 1: goto L59;
                case 2: goto L58;
                case 3: goto L57;
                default: goto L3e;
            }
        L3e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unknown status: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L57:
            return r1
        L58:
            return r2
        L59:
            return r3
        L5a:
            return r4
        L5b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Empty status: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.app.time.DetectorStatusTypes.detectionAlgorithmStatusFromString(java.lang.String):int");
    }
}
