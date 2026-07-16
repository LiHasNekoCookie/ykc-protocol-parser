package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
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
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        int cardCount = body[7] & 0xFF;
        items.add(new ParseItem("下发卡个数", String.valueOf(cardCount)));

        int offset = 8;
        for (int i = 0; i < cardCount && offset + 16 <= body.length; i++) {
            items.add(new ParseItem("卡[" + i + "]逻辑卡号", BcdUtil.bcdToString(body, offset, 8)));
            offset += 8;
            items.add(new ParseItem("卡[" + i + "]物理卡号", HexUtil.bytesToHex(body, offset, 8)));
            offset += 8;
        }

        return items;
    }


}

