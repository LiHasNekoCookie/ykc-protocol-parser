package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.FaultCode;
import io.github.lihasnekocookie.protocol.enums.FaultType;
import io.github.lihasnekocookie.protocol.util.Cp56Time2aUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.21 设备故障复位上送 (0x4B) 解析器
 */
public class FaultResetParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 17) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));

        items.add(new ParseItem("故障类型", HexUtil.bytesToHex(body, 8, 1) + " (" + FaultType.describe(body[8]) + ")"));

        int faultCode = BcdUtil.binToInt16(body, 9);
        items.add(new ParseItem("故障编码", HexUtil.bytesToHex(body, 9, 2) + " (" + FaultCode.describe(faultCode) + ")"));

        items.add(new ParseItem("故障复位时间", Cp56Time2aUtil.format(body, 11)));

        return items;
    }

}

