package io.github.lihasnekocookie.common;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * BCD 码工具类
 * BCD码: 每个字节用2位十进制数表示
 */
public class BcdUtil {

    /**
     * BCD码转字符串
     *
     * @param bcdBytes BCD码字节数组
     * @return 十进制字符串
     */
    public static String bcdToString(byte[] bcdBytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bcdBytes) {
            sb.append((b >> 4) & 0x0F).append(b & 0x0F);
        }
        return sb.toString();
    }

    /**
     * BCD码转字符串
     */
    public static String bcdToString(byte[] bcdBytes, int offset, int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            int b = bcdBytes[offset + i] & 0xFF;
            sb.append((b >> 4) & 0x0F).append(b & 0x0F);
        }
        return sb.toString();
    }

    /**
     * 字符串转BCD码
     */
    public static byte[] stringToBcd(String str) {
        if (str.length() % 2 != 0) {
            str = "0" + str;
        }
        byte[] bytes = new byte[str.length() / 2];
        for (int i = 0; i < bytes.length; i++) {
            int hi = Character.digit(str.charAt(i * 2), 10);
            int lo = Character.digit(str.charAt(i * 2 + 1), 10);
            bytes[i] = (byte) ((hi << 4) | lo);
        }
        return bytes;
    }

    /**
     * BIN码(小端序)转int (1字节)
     */
    public static int binToInt8(byte b) {
        return b & 0xFF;
    }

    /**
     * BIN码(小端序)转short (2字节)
     */
    public static int binToInt16(byte[] bytes, int offset) {
        return (bytes[offset + 1] & 0xFF) << 8 | (bytes[offset] & 0xFF);
    }

    /**
     * BIN码(小端序)转int (4字节)
     */
    public static long binToInt32(byte[] bytes, int offset) {
        return (long) (bytes[offset + 3] & 0xFF) << 24 | (long) (bytes[offset + 2] & 0xFF) << 16 | (bytes[offset + 1] & 0xFF) << 8 | (
                bytes[offset] & 0xFF);
    }

    /**
     * BIN码(小端序)转long (5字节)
     */
    public static long binToInt40(byte[] bytes, int offset) {
        return (long) (bytes[offset + 4] & 0xFFL) << 32 | (long) (bytes[offset + 3] & 0xFFL) << 24
                | (long) (bytes[offset + 2] & 0xFFL) << 16 | (bytes[offset + 1] & 0xFFL) << 8 | (bytes[offset] & 0xFFL);
    }

    /**
     * BIN码(小端序)转long (8字节)
     */
    public static long binToInt64(byte[] bytes, int offset) {
        return (long) (bytes[offset + 7] & 0xFFL) << 56 | (long) (bytes[offset + 6] & 0xFFL) << 48
                | (long) (bytes[offset + 5] & 0xFFL) << 40 | (long) (bytes[offset + 4] & 0xFFL) << 32
                | (long) (bytes[offset + 3] & 0xFFL) << 24 | (bytes[offset + 2] & 0xFFL) << 16 | (bytes[offset + 1] & 0xFFL) << 8 | (
                bytes[offset] & 0xFFL);
    }

    /**
     * BIN码转BigDecimal (保留两位小数)
     */
    public static BigDecimal binToDecimal2(byte[] bytes, int offset) {
        long val = binToInt32(bytes, offset);
        return new BigDecimal(val).divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    /**
     * BIN码转BigDecimal (保留四位小数)
     */
    public static BigDecimal binToDecimal4(byte[] bytes, int offset) {
        long val = binToInt32(bytes, offset);
        return new BigDecimal(val).divide(new BigDecimal("10000"), 4, RoundingMode.HALF_UP);
    }

    /**
     * BIN码转BigDecimal (保留一位小数)
     */
    public static BigDecimal binToDecimal1(byte[] bytes, int offset) {
        int val = binToInt16(bytes, offset);
        return new BigDecimal(val).divide(new BigDecimal("10"), 1, RoundingMode.HALF_UP);
    }

    /**
     * BIN码转BigDecimal (保留五位小数)
     */
    public static BigDecimal binToDecimal5(byte[] bytes, int offset) {
        long val = binToInt32(bytes, offset);
        return new BigDecimal(val).divide(new BigDecimal("100000"), 5, RoundingMode.HALF_UP);
    }

    /**
     * 2字节BIN码转BigDecimal (保留四位小数)
     */
    public static BigDecimal binToDecimal4_16(byte[] bytes, int offset) {
        int val = binToInt16(bytes, offset);
        return new BigDecimal(val).divide(new BigDecimal("10000"), 4, RoundingMode.HALF_UP);
    }

    /**
     * 5字节BIN码转BigDecimal (保留四位小数)
     */
    public static BigDecimal binToDecimal4_32(byte[] bytes, int offset) {
        long val = binToInt32(bytes, offset);
        return new BigDecimal(val).divide(new BigDecimal("10000"), 4, RoundingMode.HALF_UP);
    }

    /**
     * 带偏移量的BIN码 (短整型)
     */
    public static int binWithOffset16(byte[] bytes, int offset, int defaultVal) {
        int val = binToInt16(bytes, offset);
        return val == 0 ? defaultVal : val;
    }

    /**
     * 带偏移量的BIN码 (整型)
     */
    public static int binWithOffset32(byte[] bytes, int offset, int defaultVal) {
        long val = binToInt32(bytes, offset);
        return val == 0 ? defaultVal : (int) val;
    }

    /**
     * 填充BCD字符串
     */
    public static String fillBcd(byte[] bcdBytes, int offset, int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            if (offset + i < bcdBytes.length) {
                int b = bcdBytes[offset + i] & 0xFF;
                sb.append((b >> 4) & 0x0F).append(b & 0x0F);
            } else {
                sb.append("00");
            }
        }
        return sb.toString();
    }

}
