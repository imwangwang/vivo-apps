package vivo.util;

import android.util.Slog;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes5.dex */
public class AESUtils {
    private static final String HEX = "0123456789ABCDEF";
    public static final String KEY_ALGORITHM = "AES";
    private static final String TAG = "AESUtils";
    private static final String TEXT = getText();

    private static String getText() {
        return "yyKyeaGqD+iHxz3Vq+Of/Q==";
    }

    public static String encrypt(String seed, String cleartext) throws Exception {
        byte[] rawKey = getRawKey(seed.getBytes());
        byte[] result = encrypt(rawKey, cleartext.getBytes());
        return toHex(result);
    }

    public static String decrypt(String seed, String encrypted) throws Exception {
        byte[] rawKey = getRawKey(seed.getBytes());
        byte[] enc = toByte(encrypted);
        byte[] result = decrypt(rawKey, enc);
        return new String(result);
    }

    private static byte[] getRawKey(byte[] seed) throws Exception {
        KeyGenerator kgen = KeyGenerator.getInstance("AES");
        SecureRandom sr = SecureRandom.getInstance("SHA1PRNG", "Crypto");
        sr.setSeed(seed);
        kgen.init(128, sr);
        SecretKey skey = kgen.generateKey();
        byte[] raw = skey.getEncoded();
        return raw;
    }

    private static byte[] encrypt(byte[] raw, byte[] clear) throws Exception {
        SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(1, skeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
        byte[] encrypted = cipher.doFinal(clear);
        return encrypted;
    }

    private static byte[] decrypt(byte[] raw, byte[] encrypted) throws Exception {
        SecretKeySpec skeySpec = new SecretKeySpec(raw, "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(2, skeySpec, new IvParameterSpec(new byte[cipher.getBlockSize()]));
        byte[] decrypted = cipher.doFinal(encrypted);
        return decrypted;
    }

    private static String toHex(String txt) {
        return toHex(txt.getBytes());
    }

    private static String fromHex(String hex) {
        return new String(toByte(hex));
    }

    private static byte[] toByte(String hexString) {
        int len = hexString.length() / 2;
        byte[] result = new byte[len];
        for (int i = 0; i < len; i++) {
            result[i] = Integer.valueOf(hexString.substring(i * 2, (i * 2) + 2), 16).byteValue();
        }
        return result;
    }

    private static String toHex(byte[] buf) {
        if (buf == null) {
            return "";
        }
        StringBuffer result = new StringBuffer(buf.length * 2);
        for (byte b : buf) {
            appendHex(result, b);
        }
        return result.toString();
    }

    private static void appendHex(StringBuffer sb, byte b) {
        sb.append(HEX.charAt((b >> 4) & 15)).append(HEX.charAt(b & 15));
    }

    public static String aesEncrypt(String content) {
        if (content != null) {
            try {
                return encrypt(TEXT, content);
            } catch (Exception e) {
                print(e.toString());
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public static String aesDecrypt(String content) {
        if (content != null) {
            try {
                return decrypt(TEXT, content);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public static String aesEncryptForP(String content) {
        if (content != null) {
            try {
                return encryptForP(TEXT, content);
            } catch (Exception e) {
                print(e.toString());
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public static String aesDecryptForP(String content) {
        if (content != null) {
            try {
                return decryptForP(TEXT, content);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    public static String aesDecryptFromO2P(String content) {
        if (content != null) {
            try {
                return decryptFromO2P(TEXT, content);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }

    private static String encryptForP(String seed, String cleartext) throws Exception {
        byte[] rawKey = build3Deskey(seed);
        byte[] result = encrypt(rawKey, cleartext.getBytes());
        return toHex(result);
    }

    private static String decryptForP(String seed, String encrypted) throws Exception {
        byte[] rawKey = build3Deskey(seed);
        byte[] enc = toByte(encrypted);
        byte[] result = decrypt(rawKey, enc);
        return new String(result);
    }

    private static String decryptFromO2P(String seed, String encrypted) throws Exception {
        byte[] rawKey = {-7, -79, -27, 88, -7, -113, -71, -23, -29, 78, -56, -44, -124, -49, 40, 90};
        byte[] enc = toByte(encrypted);
        byte[] result = decrypt(rawKey, enc);
        return new String(result);
    }

    private static byte[] build3Deskey(String keyStr) throws Exception {
        byte[] key = new byte[24];
        byte[] temp = keyStr.getBytes();
        if (key.length > temp.length) {
            System.arraycopy(temp, 0, key, 0, temp.length);
        } else {
            System.arraycopy(temp, 0, key, 0, key.length);
        }
        return key;
    }

    private static void print(String s) {
        Slog.d(TAG, " " + s);
    }
}
