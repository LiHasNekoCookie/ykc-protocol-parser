package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.CardSyncFailReason;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.12 离线卡数据同步应答 (0x43) 解析器
 */
public class CardSyncRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 9) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        byte saveResult = body[7];
        String desc = saveResult == 0 ? "失败" : "成功";
        items.add(new ParseItem("保存结果", HexUtil.bytesToHex(body, 7, 1) + " (" + desc + ")"));

        if (saveResult == 0) {
            items.add(new ParseItem("失败原因", HexUtil.bytesToHex(body, 8, 1) + " (" + CardSyncFailReason.describe(body[8]) + ")"));
        }

        return items;
    }

}

