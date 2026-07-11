package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 7.5 充电结束 (0x19) 解析器
 */
public class ChargeEndParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 19) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;
        items.add(new ParseItem("桩编号", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        // SOC
        items.add(new ParseItem("BMS中止SOC(%)", body[offset] + " %"));
        offset++;

        // 单体最低电压 0.01V/位
        items.add(new ParseItem("单体最低电压(V)", String.format("%.2f", BcdUtil.binToInt16(body, offset) * 0.01)));
        offset += 2;

        // 单体最高电压 0.01V/位
        items.add(new ParseItem("单体最高电压(V)", String.format("%.2f", BcdUtil.binToInt16(body, offset) * 0.01)));
        offset += 2;

        // 最低温度 -50偏移
        items.add(new ParseItem("最低温度(℃)", (body[offset] & 0xFF) - 50 + " ℃"));
        offset++;

        // 最高温度 -50偏移
        items.add(new ParseItem("最高温度(℃)", (body[offset] & 0xFF) - 50 + " ℃"));
        offset++;

        // 累计充电时间 min
        items.add(new ParseItem("累计充电时间(min)", String.valueOf(BcdUtil.binToInt16(body, offset))));
        offset += 2;

        // 输出能量 0.1kWh/位
        items.add(new ParseItem("输出能量(kWh)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        // 充电机编号
        items.add(new ParseItem("充电机编号", String.valueOf(BcdUtil.binToInt32(body, offset))));

        return items;
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("0x%02X ", b & 0xFF));
        }
        return sb.toString().trim();
    }

}
