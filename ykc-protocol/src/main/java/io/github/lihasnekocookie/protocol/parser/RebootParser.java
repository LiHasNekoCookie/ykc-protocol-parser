package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.ExecControl;

import java.util.ArrayList;
import java.util.List;

/**
 * 11.1 远程重启 (0x92) 解析器
 */
public class RebootParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 8) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        items.add(new ParseItem("执行控制", HexUtil.bytesToHex(body, 7, 1) + " (" + ExecControl.describe(body[7]) + ")"));

        return items;
    }

}

