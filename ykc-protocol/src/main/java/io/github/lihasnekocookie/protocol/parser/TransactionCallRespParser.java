package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.TransactionCallFailReason;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.24 交易记录召唤确认 (0x4C) 解析器
 */
public class TransactionCallRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 25) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, 0, 16)));
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 16, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 23, 1)));

        String callResult = body[24] == 0 ? "成功" : "失败";
        items.add(new ParseItem("召唤结果", HexUtil.bytesToHex(body, 24, 1) + " (" + callResult + ")"));

        if (body[24] != 0 && body.length > 25) {
            items.add(
                    new ParseItem("失败原因", HexUtil.bytesToHex(body, 25, 1) + " (" + TransactionCallFailReason.describe(body[25]) + ")"));
        }

        return items;
    }

}

