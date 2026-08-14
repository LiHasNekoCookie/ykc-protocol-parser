package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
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
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        int offset = 7;
        int pairIndex = 0;
        while (offset + 9 <= body.length) {
            items.add(new ParseItem("卡[" + pairIndex + "]物理卡号", HexUtil.bytesToHex(body, offset + 1, 8)));

            byte queryResult = body[offset + 9];
            String desc = queryResult == 0 ? "不存在" : "存在";
            items.add(new ParseItem("卡[" + pairIndex + "]查询结果", HexUtil.bytesToHex(body, offset + 9, 1) + " (" + desc + ")"));

            offset += 16;
            pairIndex++;
        }

        return items;
    }

}

