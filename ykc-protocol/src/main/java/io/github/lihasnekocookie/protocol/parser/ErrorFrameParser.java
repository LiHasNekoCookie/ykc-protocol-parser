package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.TimeoutStatus;

import java.util.ArrayList;
import java.util.List;

/**
 * 7.6 错误报文 (0x1B) 解析器
 */
public class ErrorFrameParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 24) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;
        items.add(new ParseItem("桩编号", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        String timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("BHM报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("BRM报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        offset += 4; // 预留

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("时间同步和最大输出报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("充电准备报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        offset += 4; // 预留

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("充电状态报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("中止充电报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        offset += 4; // 预留

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("充电统计报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        items.add(new ParseItem("BMS其他", HexUtil.bytesToHex(body, offset, 6)));
        offset += 6;

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("车辆辨识报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        offset += 6; // 预留

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("电池充电参数报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("BMS充电准备报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        offset += 4; // 预留

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("电池充电总状态报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("电池充电要求报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("BMS中止充电报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        offset += 2; // 预留

        timeoutDesc = TimeoutStatus.describe(BcdUtil.binToInt16(body, offset));
        items.add(new ParseItem("BMS充电统计报文超时", HexUtil.bytesToHex(body, offset, 2) + " (" + timeoutDesc + ")"));
        offset += 2;

        items.add(new ParseItem("充电机其他", HexUtil.bytesToHex(body, offset, 6)));

        return items;
    }

}

