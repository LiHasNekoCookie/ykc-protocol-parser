package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 7.4 参数配置 (0x17) 解析器
 */
public class ParamConfigParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 45) {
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

        items.add(new ParseItem("BMS单体最高允许充电电压(V)", String.format("%.2f", BcdUtil.binToInt16(body, offset) * 0.01)));
        offset += 2;
        items.add(new ParseItem("BMS最高允许充电电流(A)", String.valueOf((BcdUtil.binToInt16(body, offset) - 4000) * 0.1)));
        offset += 2;
        items.add(new ParseItem("BMS动力蓄电池标称总能量(kWh)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;
        items.add(new ParseItem("BMS最高允许充电总电压(V)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;
        items.add(new ParseItem("BMS最高允许温度(℃)", String.valueOf((body[offset] & 0xFF) - 50)));
        offset++;
        items.add(new ParseItem("BMS整车荷电状态SOC(%)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;
        items.add(new ParseItem("BMS整车当前电池电压(V)", String.valueOf(BcdUtil.binToInt16(body, offset))));
        offset += 2;
        items.add(new ParseItem("电桩最高输出电压(V)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;
        items.add(new ParseItem("电桩最低输出电压(V)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;
        items.add(new ParseItem("电桩最大输出电流(A)", String.valueOf((BcdUtil.binToInt16(body, offset) - 4000) * 0.1)));
        offset += 2;
        items.add(new ParseItem("电桩最小输出电流(A)", String.valueOf((BcdUtil.binToInt16(body, offset) - 4000) * 0.1)));

        return items;
    }

}
