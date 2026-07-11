package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 9.1 功率修改 (0x52) 解析器
 */
public class PowerModifyParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 11) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));
        items.add(new ParseItem("允许最大功率(kW)", String.valueOf(BcdUtil.binToInt16(body, 8))));
        items.add(new ParseItem("指令响应优先级", String.valueOf(body[10] & 0xFF)));
        items.add(new ParseItem("限制时间(分钟)", String.valueOf(BcdUtil.binToInt16(body, 11))));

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
