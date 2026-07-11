package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.11 离线卡数据同步 (0x44) 解析器
 */
public class OfflineCardSyncParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 8) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        int cardCount = body[7] & 0xFF;
        items.add(new ParseItem("下发卡个数", String.valueOf(cardCount)));

        int offset = 8;
        for (int i = 0; i < cardCount && offset + 16 <= body.length; i++) {
            items.add(new ParseItem("卡[" + i + "]逻辑卡号", BcdUtil.bcdToString(body, offset, 8)));
            offset += 8;
            items.add(new ParseItem("卡[" + i + "]物理卡号", bytesToHex(body, offset, 8)));
            offset += 8;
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
