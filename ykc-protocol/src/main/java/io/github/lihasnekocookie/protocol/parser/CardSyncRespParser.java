package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.12 离线卡数据同步应答 (0x43) 解析器
 */
public class CardSyncRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 9) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        byte saveResult = body[7];
        String desc = saveResult == 0 ? "失败" : "成功";
        items.add(new ParseItem("保存结果", desc));

        if (saveResult == 0) {
            String reason = getFailReason(body[8]);
            items.add(new ParseItem("失败原因", reason));
        }

        return items;
    }

    private static String getFailReason(byte b) {
        switch (b & 0xFF) {
            case 1:
                return "卡号格式错误";
            case 2:
                return "储存空间不足";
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
