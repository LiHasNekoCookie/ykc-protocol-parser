package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.26 充电机启动完成应答 (0x4E) 解析器
 */
public class ChargerReadyRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 24) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, 0, 16)));
        items.add(new ParseItem("桩编号", BcdUtil.bcdToString(body, 16, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 23, 1)));

        String startResult = body[24] == 0 ? "成功" : "失败";
        items.add(new ParseItem("启动结果", HexUtil.bytesToHex(body, 24, 1) + " (" + startResult + ")"));

        return items;
    }

}

