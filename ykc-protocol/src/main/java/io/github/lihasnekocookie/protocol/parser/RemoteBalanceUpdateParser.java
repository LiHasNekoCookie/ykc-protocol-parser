package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.9 远程账户余额更新 (0x42) 解析器
 */
public class RemoteBalanceUpdateParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 20) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));
        items.add(new ParseItem("物理卡号", bytesToHex(body, 8, 8)));

        java.math.BigDecimal amount = BcdUtil.binToDecimal2(body, 16);
        items.add(new ParseItem("修改后账户金额(元)", amount.toString()));

        return items;
    }

    private static String bytesToHex(byte[] bytes, int offset, int len) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len && offset + i < bytes.length; i++) {
            sb.append(String.format("%02X ", bytes[offset + i] & 0xFF));
        }
        return sb.toString().trim();
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("0x%02X ", b & 0xFF));
        }
        return sb.toString().trim();
    }

}
