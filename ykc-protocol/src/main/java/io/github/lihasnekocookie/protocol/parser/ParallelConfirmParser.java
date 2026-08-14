package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.AuthFailReason;

import java.util.ArrayList;
import java.util.List;

/**
 * 12.2 运营平台确认并充启动充电 (0xA2) 解析器
 */
public class ParallelConfirmParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 33) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;
        items.add(new ParseItem("逻辑卡号", BcdUtil.bcdToString(body, offset, 8)));
        offset += 8;
        java.math.BigDecimal balance = BcdUtil.binToDecimal2(body, offset);
        items.add(new ParseItem("账户余额(元)", balance.toString()));
        offset += 4;

        byte authResult = body[offset];
        String authDesc = authResult == 0 ? "失败" : "成功";
        items.add(new ParseItem("鉴权结果", HexUtil.bytesToHex(body, offset, 1) + " (" + authDesc + ")"));
        offset++;

        if (authResult == 0) {
            items.add(new ParseItem("失败原因", HexUtil.bytesToHex(body, offset, 1) + " (" + AuthFailReason.describe(body[offset]) + ")"));
            offset++;
        }

        items.add(new ParseItem("并充序号", BcdUtil.bcdToString(body, offset, 6)));

        return items;
    }

}

