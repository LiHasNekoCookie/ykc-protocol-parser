package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.BalanceResult;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.10 余额更新应答 (0x41) 解析器
 */
public class BalanceUpdateRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 16) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("物理卡号", HexUtil.bytesToHex(body, 7, 8)));

        items.add(new ParseItem("修改结果", HexUtil.bytesToHex(body, 15, 1) + " (" + BalanceResult.describe(body[15]) + ")"));

        return items;
    }

}

