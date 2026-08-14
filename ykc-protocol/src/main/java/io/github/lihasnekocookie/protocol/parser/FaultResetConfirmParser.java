package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.22 设备故障复位上送回复确认 (0x4A) 解析器
 */
public class FaultResetConfirmParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 9) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));

        byte result = body[8];
        String desc = result == 0 ? "上传成功" : "非法故障";
        items.add(new ParseItem("确认接收标记", HexUtil.bytesToHex(body, 8, 1) + " (" + desc + ")"));

        return items;
    }

}

