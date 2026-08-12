package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 7.9 充电过程 BMS需求与充电机输出 (0x23) 解析器
 */
public class BmsChargerOutputParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 44) {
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

        items.add(new ParseItem("BMS电压需求(V)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;
        items.add(new ParseItem("BMS电流需求(A)", String.valueOf((BcdUtil.binToInt16(body, offset) - 4000) * 0.1)));
        offset += 2;

        int chargeMode = body[offset] & 0xFF;
        String modeDesc = chargeMode == 1 ? "恒压充电" : (chargeMode == 2 ? "恒流充电" : "未知");
        items.add(new ParseItem("BMS充电模式", HexUtil.bytesToHex(body, offset, 1) + " (" + modeDesc + ")"));
        offset++;

        items.add(new ParseItem("BMS充电电压测量值(V)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;
        items.add(new ParseItem("BMS充电电流测量值(A)", String.valueOf((BcdUtil.binToInt16(body, offset) - 4000) * 0.1)));
        offset += 2;

        int voltCell = BcdUtil.binToInt16(body, offset);
        items.add(new ParseItem("BMS最高单体电压及组号",
                String.format("电压=%.2fV, 组号=%d", (voltCell & 0x0FFF) * 0.01, (voltCell >> 12) & 0x0F)));
        offset += 2;

        items.add(new ParseItem("BMS当前SOC(%)", String.valueOf(body[offset] & 0xFF)));
        offset++;
        items.add(new ParseItem("BMS估算剩余充电时间(min)", String.valueOf(BcdUtil.binToInt16(body, offset))));
        offset += 2;
        items.add(new ParseItem("电桩电压输出值(V)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;
        items.add(new ParseItem("电桩电流输出值(A)", String.valueOf((BcdUtil.binToInt16(body, offset) - 4000) * 0.1)));
        offset += 2;
        items.add(new ParseItem("累计充电时间(min)", String.valueOf(BcdUtil.binToInt16(body, offset))));

        return items;
    }

}
