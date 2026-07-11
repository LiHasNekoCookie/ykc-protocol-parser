package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.24 交易记录召唤确认 (0x4C) 解析器
 */
public class TransactionCallRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 25) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, 0, 16)));
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 16, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 23, 1)));

        String callResult = body[24] == 0 ? "成功" : "失败";
        items.add(new ParseItem("召唤结果", callResult));

        if (body[24] != 0 && body.length > 25) {
            String reason = getFailReason(body[25]);
            items.add(new ParseItem("失败原因", reason));
        }

        return items;
    }

    private static String getFailReason(byte b) {
        switch (b & 0xFF) {
            case 1:
                return "交易记录不存在";
            case 2:
                return "召唤交易正在充电中";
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
