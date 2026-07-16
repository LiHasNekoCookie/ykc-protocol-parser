package io.github.lihasnekocookie.common;

/**
 * 十六进制工具类
 */
public final class HexUtil {

    private HexUtil() {
    }

    /**
     * 将整个字节数组格式化为 "0xXX 0xXX ..." 形式
     */
    public static String bytesToHex(byte[] bytes) {
        if (bytes == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("0x%02X ", b & 0xFF));
        }
        return sb.toString().trim();
    }

    /**
     * 将字节数组中指定区间格式化为 "XX XX ..." 形式（不带 0x 前缀）
     */
    public static String bytesToHex(byte[] bytes, int offset, int len) {
        if (bytes == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len && offset + i < bytes.length; i++) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(String.format("%02X", bytes[offset + i] & 0xFF));
        }
        return sb.toString().trim();
    }

}
