package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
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
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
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


}

