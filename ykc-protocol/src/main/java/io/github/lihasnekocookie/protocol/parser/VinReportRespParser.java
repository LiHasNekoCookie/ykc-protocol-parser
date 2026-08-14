package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.18 充电桩上报 vin 码回复 (0xAA) 解析器
 */
public class VinReportRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 30) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));

        byte authResult = body[8];
        String desc = authResult == 0 ? "失败" : "成功";
        items.add(new ParseItem("鉴权结果", HexUtil.bytesToHex(body, 8, 1) + " (" + desc + ")"));

        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, 9, 16)));

        return items;
    }

}

