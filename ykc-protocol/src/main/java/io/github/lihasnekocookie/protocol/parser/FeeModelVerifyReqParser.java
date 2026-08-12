package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 6.5 计费模型验证请求 (0x05) 解析器
 */
public class FeeModelVerifyReqParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 9) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编号", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("计费模型编号", BcdUtil.bcdToString(body, 7, 2)));

        return items;
    }

}
