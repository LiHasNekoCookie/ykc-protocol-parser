package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 9.13 参数设置 (0x5F) 解析器
 */
public class ParamSetParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 11) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));

        String plugCharge = body[8] == 0 ? "支持即插即充" : "不支持即插即充";
        items.add(new ParseItem("即插即充开关", HexUtil.bytesToHex(body, 8, 1) + " (" + plugCharge + ")"));

        items.add(new ParseItem("鉴权超时时间(s)", String.valueOf(body[9] & 0xFF)));
        items.add(new ParseItem("离线充电时间(s)", body[10] == 0 ? "不限制" : String.valueOf(body[10] & 0xFF)));

        return items;
    }

}

