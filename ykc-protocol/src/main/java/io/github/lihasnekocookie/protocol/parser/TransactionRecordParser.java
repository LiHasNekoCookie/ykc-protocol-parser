package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.ChargeStopReason;
import io.github.lihasnekocookie.protocol.enums.TradeType;
import io.github.lihasnekocookie.protocol.util.Cp56Time2aUtil;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 8.7 交易记录 (0x3D) 解析器
 */
public class TransactionRecordParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 50) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;

        // 1. 交易流水号 BCD 16字节
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;

        // 2. 桩编号 BCD 7字节
        items.add(new ParseItem("桩编号", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;

        // 3. 枪号 BCD 1字节
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        // 4. 开始时间 CP56Time2a 7字节
        items.add(new ParseItem("开始时间", Cp56Time2aUtil.format(body, offset)));
        offset += 7;

        // 5. 结束时间 CP56Time2a 7字节
        items.add(new ParseItem("结束时间", Cp56Time2aUtil.format(body, offset)));
        offset += 7;

        // 6. 电表表号 BCD 6字节
        items.add(new ParseItem("电表表号", BcdUtil.bcdToString(body, offset, 6)));
        offset += 6;

        // 7. 电表密文 BIN 34字节
        items.add(new ParseItem("电表密文", HexUtil.bytesToHex(body, offset, Math.min(34, body.length - offset))));
        offset += 34;

        // 8. 电表协议版本号 BIN 2
        items.add(new ParseItem("电表协议版本", String.valueOf(BcdUtil.binToInt16(body, offset))));
        offset += 2;

        // 9. 加密方式 BIN 1
        items.add(new ParseItem("加密方式", String.valueOf(body[offset] & 0xFF)));
        offset++;

        // 10. 电表总起值 BIN 5 (精确到小数点后四位)
        BigDecimal meterStart = new BigDecimal(BcdUtil.binToInt40(body, offset)).divide(BigDecimal.valueOf(10000), 4,
                java.math.RoundingMode.HALF_UP);
        items.add(new ParseItem("电表总起值(kWh)", meterStart.toString()));
        offset += 5;

        // 11. 电表总止值 BIN 5 (精确到小数点后四位)
        BigDecimal meterEnd = new BigDecimal(BcdUtil.binToInt40(body, offset)).divide(BigDecimal.valueOf(10000), 4,
                java.math.RoundingMode.HALF_UP);
        items.add(new ParseItem("电表总止值(kWh)", meterEnd.toString()));
        offset += 5;

        // 12. 总电量 BIN 4
        items.add(new ParseItem("总电量(kWh)", BcdUtil.binToDecimal4(body, offset).toString()));
        offset += 4;

        // 13. 计损总电量 BIN 4
        items.add(new ParseItem("计损总电量(kWh)", BcdUtil.binToDecimal4(body, offset).toString()));
        offset += 4;

        // 14. 消费金额 BIN 4
        items.add(new ParseItem("消费金额(元)", BcdUtil.binToDecimal4(body, offset).toString()));
        offset += 4;

        // 15. VIN码 ASCII 17
        items.add(new ParseItem("VIN码", new String(body, offset, 17).trim()));
        offset += 17;

        // 16. 交易标识 BIN 1
        items.add(new ParseItem("交易标识", HexUtil.bytesToHex(body, offset, 1) + " (" + TradeType.describe(body[offset]) + ")"));
        offset++;

        // 17. 交易日期时间 CP56Time2a 7字节
        items.add(new ParseItem("交易时间", Cp56Time2aUtil.format(body, offset)));
        offset += 7;

        // 18. 停止原因 BIN 1
        int stopReasonCode = body[offset] & 0xFF;
        String stopReason = ChargeStopReason.describe(stopReasonCode);
        items.add(new ParseItem("停止原因", HexUtil.bytesToHex(body, offset, 1) + " (" + stopReason + ")"));
        offset++;

        // 19. 物理卡号 BIN 8
        items.add(new ParseItem("物理卡号", HexUtil.bytesToHex(body, offset, 8)));
        offset += 8;

        // 20. 费率时段数量 BIN 1 (最多48)
        int rateCount = body[offset] & 0xFF;
        items.add(new ParseItem("费率时段数量", String.valueOf(rateCount)));
        offset++;

        // 21~4N+20. 费率记录: 每个含 单价4 + 电量4 + 计损电量4 + 金额4 (共16字节)
        // 每个费率合并为一行, 用 | 隔开四个字段, 便于对照
        for (int n = 1; n <= rateCount; n++) {
            BigDecimal price = BcdUtil.binToDecimal5(body, offset);
            offset += 4;
            BigDecimal energy = BcdUtil.binToDecimal4(body, offset);
            offset += 4;
            BigDecimal lossEnergy = BcdUtil.binToDecimal4(body, offset);
            offset += 4;
            BigDecimal amount = BcdUtil.binToDecimal4(body, offset);
            offset += 4;
            String value =
                    "单价 " + price + " 元/kWh | 电量 " + energy + " kWh" + " | 计损 " + lossEnergy + " kWh | 金额 " + amount + " 元";
            items.add(new ParseItem("费率" + n, value));
        }

        // 4N+21~4N+68. 48个时段电量明细: 每段4字节
        items.add(new ParseItem("时段电量明细", ""));
        for (int i = 0; i < 48; i++) {
            BigDecimal energy = BcdUtil.binToDecimal4(body, offset);
            offset += 4;
            int startTotalMin = i * 30;
            int endTotalMin = (i + 1) * 30;
            String label = String.format("[%02d:%02d~%02d:%02d]", startTotalMin / 60, startTotalMin % 60, endTotalMin / 60,
                    endTotalMin % 60);
            items.add(new ParseItem(label, energy + " kWh"));
        }

        return items;
    }

}

