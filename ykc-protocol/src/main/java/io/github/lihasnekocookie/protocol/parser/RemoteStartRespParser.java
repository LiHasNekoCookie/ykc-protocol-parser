package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.RemoteStartFailReason;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.4 远程启动充电命令回复 (0xA7) 解析器
 */
public class RemoteStartRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 26) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        String startDesc = body[offset] == 0 ? "失败" : "成功";
        items.add(new ParseItem("启动结果", HexUtil.bytesToHex(body, offset, 1) + " (" + startDesc + ")"));
        offset++;

        if (body[offset] != 0) {
            items.add(new ParseItem("失败原因",
                    HexUtil.bytesToHex(body, offset, 1) + " (" + RemoteStartFailReason.describe(body[offset]) + ")"));
        }

        return items;
    }

}

