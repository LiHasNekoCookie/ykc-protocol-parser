package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.RemoteStopFailReason;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.6 远程停机命令回复 (0x35) 解析器
 */
public class RemoteStopRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 10) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        String stopDesc = body[offset] == 0 ? "失败" : "成功";
        items.add(new ParseItem("停止结果", HexUtil.bytesToHex(body, offset, 1) + " (" + stopDesc + ")"));
        offset++;

        if (body[offset] != 0) {
            items.add(new ParseItem("失败原因",
                    HexUtil.bytesToHex(body, offset, 1) + " (" + RemoteStopFailReason.describe(body[offset]) + ")"));
        }

        return items;
    }

}

