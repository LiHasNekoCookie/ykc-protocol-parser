package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.AlarmStatus;
import io.github.lihasnekocookie.protocol.enums.CarStatus;
import io.github.lihasnekocookie.protocol.enums.LockStatus;

import java.util.ArrayList;
import java.util.List;

/**
 * 10.1 地锁数据上送 (0x61) 解析器
 */
public class LockDataParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 15) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", String.valueOf(body[7] & 0xFF)));

        items.add(new ParseItem("车位锁状态", HexUtil.bytesToHex(body, 8, 1) + " (" + LockStatus.describe(body[8]) + ")"));

        items.add(new ParseItem("车位状态", HexUtil.bytesToHex(body, 9, 1) + " (" + CarStatus.describe(body[9]) + ")"));

        items.add(new ParseItem("地锁电量(%)", String.valueOf(body[10] & 0xFF)));

        items.add(new ParseItem("报警状态", HexUtil.bytesToHex(body, 11, 1) + " (" + AlarmStatus.describe(body[11]) + ")"));

        return items;
    }

}

