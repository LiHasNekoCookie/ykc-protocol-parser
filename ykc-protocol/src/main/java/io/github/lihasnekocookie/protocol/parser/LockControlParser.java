package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 10.2 遥控地锁升锁与降锁命令 (0x62) 解析器
 */
public class LockControlParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 11) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", String.valueOf(body[7] & 0xFF)));

        String action = body[8] == 0x55 ? "升锁" : (body[8] == 0xFF ? "降锁" : "未知");
        items.add(new ParseItem("升/降地锁", HexUtil.bytesToHex(body, 8, 1) + " (" + action + ")"));

        return items;
    }

}

