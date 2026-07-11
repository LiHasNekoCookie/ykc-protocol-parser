package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.util.Cp56Time2aUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * 9.7 默认最大功率下发 (0x60) 解析器
 */
public class MaxPowerSetParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 19) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));
        items.add(new ParseItem("默认最大功率(kW)", String.valueOf(BcdUtil.binToInt16(body, 8))));
        items.add(new ParseItem("开始时间", Cp56Time2aUtil.format(body, 10)));
        items.add(new ParseItem("结束时间", Cp56Time2aUtil.format(body, 17)));

        return items;
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("0x%02X ", b & 0xFF));
        }
        return sb.toString().trim();
    }

}
