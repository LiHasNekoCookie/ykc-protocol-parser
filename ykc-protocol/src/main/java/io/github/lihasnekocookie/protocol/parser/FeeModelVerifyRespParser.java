package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 6.6 计费模型验证请求应答 (0x06) 解析器
 */
public class FeeModelVerifyRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 10) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编号", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("计费模型编号", BcdUtil.bcdToString(body, 7, 2)));

        byte result = body[9];
        String desc = result == 0 ? "一致" : "不一致";
        items.add(new ParseItem("验证结果", HexUtil.bytesToHex(body, 9, 1) + " (" + desc + ")"));

        return items;
    }

}
