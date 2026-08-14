package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.BatteryType;
import io.github.lihasnekocookie.protocol.enums.FaultCode;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 8.25 充电机启动完成 (0x4F) 解析器
 */
public class ChargerReadyParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 20) {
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

        String startResult = body[offset] == 0 ? "成功" : "失败";
        items.add(new ParseItem("启动结果", HexUtil.bytesToHex(body, offset, 1) + " (" + startResult + ")"));
        offset++;

        int failReason = BcdUtil.binToInt16(body, offset);
        if (failReason != 0) {
            items.add(new ParseItem("失败原因", HexUtil.bytesToHex(body, offset, 2) + " (" + FaultCode.describe(failReason) + ")"));
        } else {
            items.add(new ParseItem("失败原因", "0000 (成功)"));
        }
        offset += 2;

        items.add(new ParseItem("当前电表总值(kWh)",
                new BigDecimal(BcdUtil.binToInt32(body, offset)).divide(BigDecimal.valueOf(10000), 4, java.math.RoundingMode.HALF_UP)
                        .toString()));
        offset += 4;

        items.add(new ParseItem("最大允许充电总电压(V)", String.format("%.1f", BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        // BMS通信协议版本
        items.add(new ParseItem("BMS通信协议版本",
                String.format("%d.%d.%d", body[offset] & 0xFF, body[offset + 1] & 0xFF, body[offset + 2] & 0xFF)));
        offset += 3;

        items.add(new ParseItem("BMS电池类型", HexUtil.bytesToHex(body, offset, 1) + " (" + BatteryType.describe(body[offset]) + ")"));
        offset++;

        items.add(new ParseItem("额定容量(Ah)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("额定总电压(V)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("电池生产厂商", new String(body, offset, 4).trim()));
        offset += 4;

        items.add(new ParseItem("电池组序号", HexUtil.bytesToHex(body, offset, 4)));
        offset += 4;

        int year = 1985 + (body[offset] & 0xFF);
        int month = body[offset + 1] & 0xFF;
        int day = body[offset + 2] & 0xFF;
        items.add(new ParseItem("电池生产日期", year + "-" + month + "-" + day));
        offset += 3;

        items.add(new ParseItem("电池组充电次数", String.valueOf(BcdUtil.binToInt32(body, offset))));
        offset += 3;

        String ownership = body[offset] == 0 ? "租赁" : "车自有";
        items.add(new ParseItem("产权标识", HexUtil.bytesToHex(body, offset, 1) + " (" + ownership + ")"));
        offset++;

        items.add(new ParseItem("VIN码", new String(body, offset, 17).trim()));
        offset += 17;

        // BMS软件版本号 (8字节)
        items.add(new ParseItem("BMS软件版本", HexUtil.bytesToHex(body, offset, 8)));
        offset += 8;

        items.add(new ParseItem("BMS最高允许充电电压(V)", String.format("%.2f", BcdUtil.binToInt16(body, offset) * 0.01)));
        offset += 2;

        items.add(new ParseItem("BMS最高允许充电电流(A)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("BMS标称总能量(kWh)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("BMS最高允许充电总电压(V)", String.format("%.1f", BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("BMS最高允许温度(℃)", (body[offset] & 0xFF) - 50 + " ℃"));
        offset++;

        items.add(new ParseItem("BMS SOC(%)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("BMS当前电池电压(V)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("电桩最高输出电压(V)", String.format("%.1f", BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("电桩最低输出电压(V)", String.format("%.1f", BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("电桩最大输出电流(A)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("电桩最小输出电流(A)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        byte ready = body[offset];
        String readyDesc = ready == 0x55 ? "未做好充电准备" : (ready == 0xAA ? "完成充电准备" : "无效");
        items.add(new ParseItem("BMS是否充电准备好", HexUtil.bytesToHex(body, offset, 1) + " (" + readyDesc + ")"));
        offset++;

        String chargerReadyDesc = body[offset] == 0x55 ? "未做好充电准备" : (body[offset] == 0xAA ? "完成充电准备" : "无效");
        items.add(new ParseItem("充电机是否充电准备好", HexUtil.bytesToHex(body, offset, 1) + " (" + chargerReadyDesc + ")"));

        return items;
    }

}

