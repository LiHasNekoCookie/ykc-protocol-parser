package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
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
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));
        items.add(new ParseItem("物理卡号", HexUtil.bytesToHex(body, 8, 8)));

        java.math.BigDecimal amount = BcdUtil.binToDecimal2(body, 16);
        items.add(new ParseItem("修改后账户金额(元)", amount.toString()));

        return items;
    }


}

