package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 9.11 平台连接设置 (0x5D) 解析器
 */
public class PlatformConnParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 9) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        if (body.length > 7) {
            items.add(new ParseItem("平台域名", new String(body, 8, 64).trim()));
        }
        if (body.length > 71) {
            items.add(new ParseItem("平台地址", new String(body, 72, 15).trim()));
        }
        if (body.length > 86) {
            items.add(new ParseItem("平台端口", String.valueOf(BcdUtil.binToInt16(body, 87))));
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

}
