package io.github.lihasnekocookie.protocol.util;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * CP56Time2a 时间解析工具
 * 格式为7字节:
 * Byte0: Miliseconds(D7-D0)
 * Byte1: Miliseconds(D15-D8)
 * Byte2: IV(D7) RES1 Minutes(D5-D0)
 * Byte3: SU(D7) RES2 Hours(D4-D0)
 * Byte4: DAY of WEEK(6-5) DAY of MONTH(4-0)
 * Byte5: RES3 Month(3-0)
 * Byte6: RES4 Years(6-0)
 */
public class Cp56Time2aUtil {

    /**
     * 解析 CP56Time2a (7字节)
     *
     * @return Date 对象
     */
    public static Date parse(byte[] bytes, int offset) {
        if (bytes == null || bytes.length < offset + 7) {
            return null;
        }

        // 毫秒字段为"分钟内的毫秒数"(0~59999)，需拆出秒与毫秒
        int ms = (bytes[offset + 1] & 0xFF) << 8 | (bytes[offset] & 0xFF);
        int seconds = ms / 1000;
        int millis = ms % 1000;
        int minutes = bytes[offset + 2] & 0x3F;
        int hours = bytes[offset + 3] & 0x1F;
        int dayOfMonth = (bytes[offset + 4] & 0x1F);
        int month = (bytes[offset + 5] & 0x0F);
        int year = (bytes[offset + 6] & 0x7F) + 2000;

        int dayOfWeek = (bytes[offset + 4] >> 5) & 0x07;

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
            String dateStr = String.format("%04d-%02d-%02d %02d:%02d:%02d.%03d", year, month, dayOfMonth, hours, minutes, seconds, millis);
            return sdf.parse(dateStr);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 格式化为可读字符串
     */
    public static String format(byte[] bytes, int offset) {
        if (bytes == null || bytes.length < offset + 7) {
            return "N/A";
        }

        // 毫秒字段为"分钟内的毫秒数"(0~59999)，需拆出秒与毫秒
        int ms = (bytes[offset + 1] & 0xFF) << 8 | (bytes[offset] & 0xFF);
        int seconds = ms / 1000;
        int millis = ms % 1000;
        int minutes = bytes[offset + 2] & 0x3F;
        int hours = bytes[offset + 3] & 0x1F;
        int dayOfMonth = bytes[offset + 4] & 0x1F;
        int month = bytes[offset + 5] & 0x0F;
        int year = (bytes[offset + 6] & 0x7F) + 2000;

        String[] days = {"周一", "周二", "周三", "周四", "周五", "周六", "周日"};
        int dayOfWeek = (bytes[offset + 4] >> 5) & 0x07;
        String dayName = (dayOfWeek >= 1 && dayOfWeek <= 7) ? days[dayOfWeek - 1] : "";

        return String.format("%04d-%02d-%02d(%s) %02d:%02d:%02d.%03d", year, month, dayOfMonth, dayName, hours, minutes, seconds, millis);
    }

    /**
     * 只格式化日期时间部分
     */
    public static String formatDateTime(byte[] bytes, int offset) {
        if (bytes == null || bytes.length < offset + 7) {
            return "N/A";
        }
        int minutes = bytes[offset + 2] & 0x3F;
        int hours = bytes[offset + 3] & 0x1F;
        int dayOfMonth = bytes[offset + 4] & 0x1F;
        int month = bytes[offset + 5] & 0x0F;
        int year = (bytes[offset + 6] & 0x7F) + 2000;

        return String.format("%04d-%02d-%02d %02d:%02d", year, month, dayOfMonth, hours, minutes);
    }

}
