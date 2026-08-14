package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.8 交易记录确认 (0x40) 解析器
 */
public class TransactionConfirmParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 17) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, 0, 16)));

        byte result = body[16];
        String desc = result == 0 ? "上传成功" : "非法账单";
        items.add(new ParseItem("确认结果", HexUtil.bytesToHex(body, 16, 1) + " (" + desc + ")"));

        return items;
    }

}

