package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.LogReason;

import java.util.ArrayList;
import java.util.List;

/**
 * 11.6 日志召唤应答 (0x97) 解析器
 */
public class LogRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 10) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        String result = body[7] == 0 ? "失败" : "成功";
        items.add(new ParseItem("召唤结果", HexUtil.bytesToHex(body, 7, 1) + " (" + result + ")"));

        if (body[7] == 0) {
            items.add(new ParseItem("失败原因", HexUtil.bytesToHex(body, 8, 1) + " (" + LogReason.describe(body[8]) + ")"));
        }

        return items;
    }

}

