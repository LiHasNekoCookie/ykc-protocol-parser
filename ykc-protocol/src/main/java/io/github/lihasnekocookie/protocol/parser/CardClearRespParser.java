package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.14 离线卡数据清除应答 (0x45) 解析器
 */
public class CardClearRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 8) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        int offset = 7;
        int pairIndex = 0;
        while (offset + 9 <= body.length) {
            items.add(new ParseItem("卡[" + pairIndex + "]物理卡号", HexUtil.bytesToHex(body, offset + 1, 8)));

            byte clearMark = body[offset + 9];
            String desc = clearMark == 0 ? "清除失败" : "清除成功";
            items.add(new ParseItem("卡[" + pairIndex + "]清除标记", HexUtil.bytesToHex(body, offset + 9, 1) + " (" + desc + ")"));

            if (clearMark == 0 && offset + 10 <= body.length) {
                byte failReason = body[offset + 10];
                String reason = failReason == 0 ? "清除成功" : "卡号格式错误";
                items.add(new ParseItem("卡[" + pairIndex + "]失败原因", HexUtil.bytesToHex(body, offset + 10, 1) + " (" + reason + ")"));
            }

            offset += 16;
            pairIndex++;
        }

        return items;
    }

}

