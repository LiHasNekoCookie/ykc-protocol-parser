package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;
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
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));

        String faultType = getFaultTypeDesc(body[8]);
        items.add(new ParseItem("故障类型", body[8] + " (" + faultType + ")"));

        int faultCode = BcdUtil.binToInt16(body, 9);
        items.add(new ParseItem("故障编码", "0x" + Integer.toHexString(faultCode)));

        items.add(new ParseItem("故障复位时间", Cp56Time2aUtil.format(body, 11)));

        return items;
    }

    private static String getFaultTypeDesc(byte b) {
        switch (b & 0xFF) {
            case 1:
                return "车故障";
            case 2:
                return "车桩交互故障";
            case 3:
                return "桩/平台故障";
            case 4:
                return "桩故障";
            case 5:
                return "自定义故障";
            default:
                return "未知";
        }
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("0x%02X ", b & 0xFF));
        }
        return sb.toString().trim();
    }

}
