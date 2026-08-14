package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 10.3 充电桩返回数据 (0x63) 解析器
 */
public class LockReturnParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 11) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", String.valueOf(body[7] & 0xFF)));

        String authResult = body[8] == 1 ? "鉴权成功" : "鉴权失败";
        items.add(new ParseItem("地锁控制返回标志", HexUtil.bytesToHex(body, 8, 1) + " (" + authResult + ")"));

        return items;
    }

}

