package vendor.vivo.hardware.sectee.V1_0;

import java.util.ArrayList;

/* loaded from: classes5.dex */
public final class SeckeyErrorCode {
    public static final int VIVO_KM_ERROR_AES_DECRYPT_FAIL = -10;
    public static final int VIVO_KM_ERROR_AES_ENCRYPT_FAIL = -9;
    public static final int VIVO_KM_ERROR_APP_COUNT_FULL = -31;
    public static final int VIVO_KM_ERROR_CACULATE_HASH_FAIL = -28;
    public static final int VIVO_KM_ERROR_CHECK_PLAIN_KEY = -32;
    public static final int VIVO_KM_ERROR_CMD_ID_NOT_EXIST = -7;
    public static final int VIVO_KM_ERROR_CREATE_LINK_FAIL = -24;
    public static final int VIVO_KM_ERROR_DATA_SIZE_OVER_2K = -30;
    public static final int VIVO_KM_ERROR_DEVICE_CONTEXT_NULL = -20;
    public static final int VIVO_KM_ERROR_END = -999;
    public static final int VIVO_KM_ERROR_FIND_KEY_FAIL = -25;
    public static final int VIVO_KM_ERROR_FREE_MEMORY_FAIL = -6;
    public static final int VIVO_KM_ERROR_HASH_NOT_MATCH = -17;
    public static final int VIVO_KM_ERROR_INPUT_PARAMETER_LEN = -2;
    public static final int VIVO_KM_ERROR_INPUT_PARAMETER_NULL = -1;
    public static final int VIVO_KM_ERROR_KEY_VERSION_NOT_MATCH = -29;
    public static final int VIVO_KM_ERROR_MELLOC_MEMORY_FAIL = -5;
    public static final int VIVO_KM_ERROR_OK = 0;
    public static final int VIVO_KM_ERROR_OPEN_SFS_FILE_FAIL = -26;
    public static final int VIVO_KM_ERROR_OUTPUT_PARAMETER_LEN = -4;
    public static final int VIVO_KM_ERROR_OUTPUT_PARAMETER_NULL = -3;
    public static final int VIVO_KM_ERROR_RAED_ROOT_KEY = -19;
    public static final int VIVO_KM_ERROR_RAED_UNIQUE_ID = -18;
    public static final int VIVO_KM_ERROR_READ_RPMB_FAIL = -27;
    public static final int VIVO_KM_ERROR_READ_SFS_FAIL = -16;
    public static final int VIVO_KM_ERROR_REGISTER_SHARE_BUFFER = -23;
    public static final int VIVO_KM_ERROR_RSA_DECRYPT_FAIL = -12;
    public static final int VIVO_KM_ERROR_RSA_ENCRYPT_FAIL = -11;
    public static final int VIVO_KM_ERROR_RSA_SIGN_FAIL = -13;
    public static final int VIVO_KM_ERROR_RSA_VERIFY_FAIL = -14;
    public static final int VIVO_KM_ERROR_SET_BANDWIDTH_FAIL = -8;
    public static final int VIVO_KM_ERROR_UNKNOWN_ENCRYPT_TYPE = -21;
    public static final int VIVO_KM_ERROR_UNKNOWN_ERROR = -1000;
    public static final int VIVO_KM_ERROR_UNKNOWN_OPERATE_TYPE = -22;
    public static final int VIVO_KM_ERROR_VIVO_KM_NOT_EXIST = -100;
    public static final int VIVO_KM_ERROR_VIVO_KM_OPERATE_FUNC_NULL = -101;
    public static final int VIVO_KM_ERROR_WRITE_SFS_FAIL = -15;

    public static final String toString(int o) {
        if (o == 0) {
            return "VIVO_KM_ERROR_OK";
        }
        if (o == -1) {
            return "VIVO_KM_ERROR_INPUT_PARAMETER_NULL";
        }
        if (o == -2) {
            return "VIVO_KM_ERROR_INPUT_PARAMETER_LEN";
        }
        if (o == -3) {
            return "VIVO_KM_ERROR_OUTPUT_PARAMETER_NULL";
        }
        if (o == -4) {
            return "VIVO_KM_ERROR_OUTPUT_PARAMETER_LEN";
        }
        if (o == -5) {
            return "VIVO_KM_ERROR_MELLOC_MEMORY_FAIL";
        }
        if (o == -6) {
            return "VIVO_KM_ERROR_FREE_MEMORY_FAIL";
        }
        if (o == -7) {
            return "VIVO_KM_ERROR_CMD_ID_NOT_EXIST";
        }
        if (o == -8) {
            return "VIVO_KM_ERROR_SET_BANDWIDTH_FAIL";
        }
        if (o == -9) {
            return "VIVO_KM_ERROR_AES_ENCRYPT_FAIL";
        }
        if (o == -10) {
            return "VIVO_KM_ERROR_AES_DECRYPT_FAIL";
        }
        if (o == -11) {
            return "VIVO_KM_ERROR_RSA_ENCRYPT_FAIL";
        }
        if (o == -12) {
            return "VIVO_KM_ERROR_RSA_DECRYPT_FAIL";
        }
        if (o == -13) {
            return "VIVO_KM_ERROR_RSA_SIGN_FAIL";
        }
        if (o == -14) {
            return "VIVO_KM_ERROR_RSA_VERIFY_FAIL";
        }
        if (o == -15) {
            return "VIVO_KM_ERROR_WRITE_SFS_FAIL";
        }
        if (o == -16) {
            return "VIVO_KM_ERROR_READ_SFS_FAIL";
        }
        if (o == -17) {
            return "VIVO_KM_ERROR_HASH_NOT_MATCH";
        }
        if (o == -18) {
            return "VIVO_KM_ERROR_RAED_UNIQUE_ID";
        }
        if (o == -19) {
            return "VIVO_KM_ERROR_RAED_ROOT_KEY";
        }
        if (o == -20) {
            return "VIVO_KM_ERROR_DEVICE_CONTEXT_NULL";
        }
        if (o == -21) {
            return "VIVO_KM_ERROR_UNKNOWN_ENCRYPT_TYPE";
        }
        if (o == -22) {
            return "VIVO_KM_ERROR_UNKNOWN_OPERATE_TYPE";
        }
        if (o == -23) {
            return "VIVO_KM_ERROR_REGISTER_SHARE_BUFFER";
        }
        if (o == -24) {
            return "VIVO_KM_ERROR_CREATE_LINK_FAIL";
        }
        if (o == -25) {
            return "VIVO_KM_ERROR_FIND_KEY_FAIL";
        }
        if (o == -26) {
            return "VIVO_KM_ERROR_OPEN_SFS_FILE_FAIL";
        }
        if (o == -27) {
            return "VIVO_KM_ERROR_READ_RPMB_FAIL";
        }
        if (o == -28) {
            return "VIVO_KM_ERROR_CACULATE_HASH_FAIL";
        }
        if (o == -29) {
            return "VIVO_KM_ERROR_KEY_VERSION_NOT_MATCH";
        }
        if (o == -30) {
            return "VIVO_KM_ERROR_DATA_SIZE_OVER_2K";
        }
        if (o == -31) {
            return "VIVO_KM_ERROR_APP_COUNT_FULL";
        }
        if (o == -32) {
            return "VIVO_KM_ERROR_CHECK_PLAIN_KEY";
        }
        if (o == -100) {
            return "VIVO_KM_ERROR_VIVO_KM_NOT_EXIST";
        }
        if (o == -101) {
            return "VIVO_KM_ERROR_VIVO_KM_OPERATE_FUNC_NULL";
        }
        if (o == -1000) {
            return "VIVO_KM_ERROR_UNKNOWN_ERROR";
        }
        if (o == -999) {
            return "VIVO_KM_ERROR_END";
        }
        return "0x" + Integer.toHexString(o);
    }

    public static final String dumpBitfield(int o) {
        ArrayList<String> list = new ArrayList<>();
        int flipped = 0;
        list.add("VIVO_KM_ERROR_OK");
        if ((o & (-1)) == -1) {
            list.add("VIVO_KM_ERROR_INPUT_PARAMETER_NULL");
            flipped = 0 | (-1);
        }
        if ((o & (-2)) == -2) {
            list.add("VIVO_KM_ERROR_INPUT_PARAMETER_LEN");
            flipped |= -2;
        }
        if ((o & (-3)) == -3) {
            list.add("VIVO_KM_ERROR_OUTPUT_PARAMETER_NULL");
            flipped |= -3;
        }
        if ((o & (-4)) == -4) {
            list.add("VIVO_KM_ERROR_OUTPUT_PARAMETER_LEN");
            flipped |= -4;
        }
        if ((o & (-5)) == -5) {
            list.add("VIVO_KM_ERROR_MELLOC_MEMORY_FAIL");
            flipped |= -5;
        }
        if ((o & (-6)) == -6) {
            list.add("VIVO_KM_ERROR_FREE_MEMORY_FAIL");
            flipped |= -6;
        }
        if ((o & (-7)) == -7) {
            list.add("VIVO_KM_ERROR_CMD_ID_NOT_EXIST");
            flipped |= -7;
        }
        if ((o & (-8)) == -8) {
            list.add("VIVO_KM_ERROR_SET_BANDWIDTH_FAIL");
            flipped |= -8;
        }
        if ((o & (-9)) == -9) {
            list.add("VIVO_KM_ERROR_AES_ENCRYPT_FAIL");
            flipped |= -9;
        }
        if ((o & (-10)) == -10) {
            list.add("VIVO_KM_ERROR_AES_DECRYPT_FAIL");
            flipped |= -10;
        }
        if ((o & (-11)) == -11) {
            list.add("VIVO_KM_ERROR_RSA_ENCRYPT_FAIL");
            flipped |= -11;
        }
        if ((o & (-12)) == -12) {
            list.add("VIVO_KM_ERROR_RSA_DECRYPT_FAIL");
            flipped |= -12;
        }
        if ((o & (-13)) == -13) {
            list.add("VIVO_KM_ERROR_RSA_SIGN_FAIL");
            flipped |= -13;
        }
        if ((o & (-14)) == -14) {
            list.add("VIVO_KM_ERROR_RSA_VERIFY_FAIL");
            flipped |= -14;
        }
        if ((o & (-15)) == -15) {
            list.add("VIVO_KM_ERROR_WRITE_SFS_FAIL");
            flipped |= -15;
        }
        if ((o & (-16)) == -16) {
            list.add("VIVO_KM_ERROR_READ_SFS_FAIL");
            flipped |= -16;
        }
        if ((o & (-17)) == -17) {
            list.add("VIVO_KM_ERROR_HASH_NOT_MATCH");
            flipped |= -17;
        }
        if ((o & (-18)) == -18) {
            list.add("VIVO_KM_ERROR_RAED_UNIQUE_ID");
            flipped |= -18;
        }
        if ((o & (-19)) == -19) {
            list.add("VIVO_KM_ERROR_RAED_ROOT_KEY");
            flipped |= -19;
        }
        if ((o & (-20)) == -20) {
            list.add("VIVO_KM_ERROR_DEVICE_CONTEXT_NULL");
            flipped |= -20;
        }
        if ((o & (-21)) == -21) {
            list.add("VIVO_KM_ERROR_UNKNOWN_ENCRYPT_TYPE");
            flipped |= -21;
        }
        if ((o & (-22)) == -22) {
            list.add("VIVO_KM_ERROR_UNKNOWN_OPERATE_TYPE");
            flipped |= -22;
        }
        if ((o & (-23)) == -23) {
            list.add("VIVO_KM_ERROR_REGISTER_SHARE_BUFFER");
            flipped |= -23;
        }
        if ((o & (-24)) == -24) {
            list.add("VIVO_KM_ERROR_CREATE_LINK_FAIL");
            flipped |= -24;
        }
        if ((o & (-25)) == -25) {
            list.add("VIVO_KM_ERROR_FIND_KEY_FAIL");
            flipped |= -25;
        }
        if ((o & (-26)) == -26) {
            list.add("VIVO_KM_ERROR_OPEN_SFS_FILE_FAIL");
            flipped |= -26;
        }
        if ((o & (-27)) == -27) {
            list.add("VIVO_KM_ERROR_READ_RPMB_FAIL");
            flipped |= -27;
        }
        if ((o & (-28)) == -28) {
            list.add("VIVO_KM_ERROR_CACULATE_HASH_FAIL");
            flipped |= -28;
        }
        if ((o & (-29)) == -29) {
            list.add("VIVO_KM_ERROR_KEY_VERSION_NOT_MATCH");
            flipped |= -29;
        }
        if ((o & (-30)) == -30) {
            list.add("VIVO_KM_ERROR_DATA_SIZE_OVER_2K");
            flipped |= -30;
        }
        if ((o & (-31)) == -31) {
            list.add("VIVO_KM_ERROR_APP_COUNT_FULL");
            flipped |= -31;
        }
        if ((o & (-32)) == -32) {
            list.add("VIVO_KM_ERROR_CHECK_PLAIN_KEY");
            flipped |= -32;
        }
        if ((o & (-100)) == -100) {
            list.add("VIVO_KM_ERROR_VIVO_KM_NOT_EXIST");
            flipped |= -100;
        }
        if ((o & (-101)) == -101) {
            list.add("VIVO_KM_ERROR_VIVO_KM_OPERATE_FUNC_NULL");
            flipped |= -101;
        }
        if ((o & (-1000)) == -1000) {
            list.add("VIVO_KM_ERROR_UNKNOWN_ERROR");
            flipped |= -1000;
        }
        if ((o & (-999)) == -999) {
            list.add("VIVO_KM_ERROR_END");
            flipped |= -999;
        }
        if (o != flipped) {
            list.add("0x" + Integer.toHexString((~flipped) & o));
        }
        return String.join(" | ", list);
    }
}
