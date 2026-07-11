package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.16 离线卡数据查询应答 (0x47) 解析器
 */
public class CardQueryRespParser {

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

            byte queryResult = body[offset + 9];
            String desc = queryResult == 0 ? "不存在" : "存在";
            items.add(new ParseItem("卡[" + pairIndex + "]查询结果", desc));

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
