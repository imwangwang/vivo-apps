package android.hardware.camera2;

import android.util.AndroidException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes2.dex */
public class CameraAccessException extends AndroidException {
    public static final int CAMERA_DEPRECATED_HAL = 1000;
    public static final int CAMERA_DEVICE_POLICY_DISABLED = 99;
    public static final int CAMERA_DISABLED = 1;
    public static final int CAMERA_DISCONNECTED = 2;
    public static final int CAMERA_ERROR = 3;
    public static final int CAMERA_IN_USE = 4;
    public static final int MAX_CAMERAS_IN_USE = 5;
    private static final long serialVersionUID = 5630338637471475675L;
    private final int mReason;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AccessError {
    }

    public final int getReason() {
        return this.mReason;
    }

    public CameraAccessException(int problem) {
        super(getDefaultMessage(problem));
        this.mReason = problem;
    }

    public CameraAccessException(int problem, String message) {
        super(getCombinedMessage(problem, message));
        this.mReason = problem;
    }

    public CameraAccessException(int problem, String message, Throwable cause) {
        super(getCombinedMessage(problem, message), cause);
        this.mReason = problem;
    }

    public CameraAccessException(int problem, Throwable cause) {
        super(getDefaultMessage(problem), cause);
        this.mReason = problem;
    }

    public static String getDefaultMessage(int problem) {
        switch (problem) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 99:
                break;
        }
        return "The camera is disabled due to a device policy, and cannot be opened.";
    }

    private static String getCombinedMessage(int problem, String message) {
        String problemString = getProblemString(problem);
        return String.format("%s (%d): %s", problemString, Integer.valueOf(problem), message);
    }

    private static String getProblemString(int problem) {
        switch (problem) {
            case 1:
                return "CAMERA_DISABLED";
            case 2:
                return "CAMERA_DISCONNECTED";
            case 3:
                return "CAMERA_ERROR";
            case 4:
                return "CAMERA_IN_USE";
            case 5:
                return "MAX_CAMERAS_IN_USE";
            case 99:
                return "CAMERA_DEVICE_POLICY_DISABLED";
            case 1000:
                return "CAMERA_DEPRECATED_HAL";
            default:
                return "<UNKNOWN ERROR>";
        }
    }
}
