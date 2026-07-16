package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.13 离线卡数据清除 (0x46) 解析器
 */
public class OfflineCardClearParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 8) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        int count = body[7] & 0xFF;
        items.add(new ParseItem("清除个数", String.valueOf(count)));

        int offset = 8;
        for (int i = 0; i < count && offset + 8 <= body.length; i++) {
            items.add(new ParseItem("卡[" + i + "]物理卡号", HexUtil.bytesToHex(body, offset, 8)));
            offset += 8;
        }

        return items;
    }


}

