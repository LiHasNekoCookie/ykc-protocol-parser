package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.util.Cp56Time2aUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.17 充电桩上报 vin 码 (0xA9) 解析器
 */
public class VinReportParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 31) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));

        String rawVin = new String(body, 8, 17).trim();
        String reversedVin = new StringBuilder(rawVin).reverse().toString();
        items.add(new ParseItem("VIN码(反序上送)", rawVin));
        items.add(new ParseItem("VIN码(正序)", reversedVin));

        items.add(new ParseItem("当前时间", Cp56Time2aUtil.format(body, 25)));

        return items;
    }


}

