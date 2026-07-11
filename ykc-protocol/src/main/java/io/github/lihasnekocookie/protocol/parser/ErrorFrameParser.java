package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 7.6 错误报文 (0x1B) 解析器
 */
public class ErrorFrameParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 24) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;
        items.add(new ParseItem("桩编号", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        String timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("BHM报文超时", timeoutDesc));
        offset += 2;

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("BRM报文超时", timeoutDesc));
        offset += 2;

        offset += 4; // 预留

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("时间同步和最大输出报文超时", timeoutDesc));
        offset += 2;

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("充电准备报文超时", timeoutDesc));
        offset += 2;

        offset += 4; // 预留

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("充电状态报文超时", timeoutDesc));
        offset += 2;

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("中止充电报文超时", timeoutDesc));
        offset += 2;

        offset += 4; // 预留

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("充电统计报文超时", timeoutDesc));
        offset += 2;

        items.add(new ParseItem("BMS其他", bytesToHex(body, offset, 6)));
        offset += 6;

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("车辆辨识报文超时", timeoutDesc));
        offset += 2;

        offset += 6; // 预留

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("电池充电参数报文超时", timeoutDesc));
        offset += 2;

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("BMS充电准备报文超时", timeoutDesc));
        offset += 2;

        offset += 4; // 预留

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("电池充电总状态报文超时", timeoutDesc));
        offset += 2;

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("电池充电要求报文超时", timeoutDesc));
        offset += 2;

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("BMS中止充电报文超时", timeoutDesc));
        offset += 2;

        offset += 2; // 预留

        timeoutDesc = getTimeoutDesc(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("BMS充电统计报文超时", timeoutDesc));
        offset += 2;

        items.add(new ParseItem("充电机其他", bytesToHex(body, offset, 6)));

        return items;
    }

    private static String getTimeoutDesc(int val) {
        switch (val) {
            case 0:
                return "正常";
            case 1:
                return "超时";
            case 2:
                return "不可信状态";
            default:
                return "未知(0x" + Integer.toHexString(val) + ")";
        }
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("0x%02X ", b & 0xFF));
        }
        return sb.toString().trim();
    }

    private static String bytesToHex(byte[] bytes, int offset, int len) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
            sb.append(String.format("%02X ", bytes[offset + i] & 0xFF));
        }
        return sb.toString().trim();
    }

}
