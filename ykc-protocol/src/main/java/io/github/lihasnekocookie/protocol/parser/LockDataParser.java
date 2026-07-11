package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 10.1 地锁数据上送 (0x61) 解析器
 */
public class LockDataParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 15) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", String.valueOf(body[7] & 0xFF)));

        String lockStatus = getLockStatus(body[8]);
        items.add(new ParseItem("车位锁状态", body[8] + " (" + lockStatus + ")"));

        String carStatus = getCarStatus(body[9]);
        items.add(new ParseItem("车位状态", body[9] + " (" + carStatus + ")"));

        items.add(new ParseItem("地锁电量(%)", String.valueOf(body[10] & 0xFF)));

        String alarmStatus = getAlarmStatus(body[11]);
        items.add(new ParseItem("报警状态", body[11] + " (" + alarmStatus + ")"));

        return items;
    }

    private static String getLockStatus(byte b) {
        switch (b & 0xFF) {
            case 0x00:
                return "未到位";
            case 0x55:
                return "升锁到位";
            case 0xFF:
                return "降锁到位";
            default:
                return "未知";
        }
    }

    private static String getCarStatus(byte b) {
        switch (b & 0xFF) {
            case 0x00:
                return "无车辆";
            case 0xFF:
                return "停放车辆";
            default:
                return "未知";
        }
    }

    private static String getAlarmStatus(byte b) {
        switch (b & 0xFF) {
            case 0x00:
                return "正常无报警";
            case 0xFF:
                return "待机状态摇臂破坏";
            case 0x55:
                return "摇臂升降异常";
            default:
                return "未知";
        }
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("0x%02X ", b & 0xFF));
        }
        return sb.toString().trim();
    }

}
