package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.14 离线卡数据清除应答 (0x45) 解析器
 */
public class CardClearRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 8) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        int offset = 7;
        int pairIndex = 0;
        while (offset + 9 <= body.length) {
            items.add(new ParseItem("卡[" + pairIndex + "]物理卡号", bytesToHex(body, offset + 1, 8)));

            byte clearMark = body[offset + 9];
            String desc = clearMark == 0 ? "清除失败" : "清除成功";
            items.add(new ParseItem("卡[" + pairIndex + "]清除标记", desc));

            if (clearMark == 0 && offset + 10 <= body.length) {
                byte failReason = body[offset + 10];
                String reason = failReason == 0 ? "清除成功" : "卡号格式错误";
                items.add(new ParseItem("卡[" + pairIndex + "]失败原因", reason));
            }

            offset += 16;
            pairIndex++;
        }

        return items;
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
        for (int i = 0; i < len && offset + i < bytes.length; i++) {
            sb.append(String.format("%02X ", bytes[offset + i] & 0xFF));
        }
        return sb.toString().trim();
    }

}
