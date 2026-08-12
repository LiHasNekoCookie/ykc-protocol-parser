package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 7.8 充电阶段充电机中止 (0x21) 解析器
 */
public class ChargerAbortParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 28) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;
        items.add(new ParseItem("桩编号", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        items.add(new ParseItem("充电机中止充电原因", String.format("0x%02X", body[offset] & 0xFF)));
        offset++;
        items.add(new ParseItem("充电机中止充电故障原因", String.format("0x%04X", BcdUtil.binToInt16(body, offset))));
        offset += 2;
        items.add(new ParseItem("充电机中止充电错误原因", String.format("0x%02X", body[offset] & 0xFF)));

        return items;
    }

}
