package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 9.12 平台连接设置应答 (0x5C) 解析器
 */
public class PlatformConnRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 8) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        String result = body[7] == 0 ? "失败" : "成功";
        items.add(new ParseItem("设置结果", HexUtil.bytesToHex(body, 7, 1) + " (" + result + ")"));

        return items;
    }

}

