package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;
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
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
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
        items.add(new ParseItem("电表密文", bytesToHex(body, offset, Math.min(34, body.length - offset))));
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
        String tradeType = getTradeTypeDesc(body[offset]);
        items.add(new ParseItem("交易标识", body[offset] + " (" + tradeType + ")"));
        offset++;

        // 17. 交易日期时间 CP56Time2a 7字节
        items.add(new ParseItem("交易时间", Cp56Time2aUtil.format(body, offset)));
        offset += 7;

        // 18. 停止原因 BIN 1
        String stopReason = getStopReason(body[offset]);
        items.add(new ParseItem("停止原因", "0x" + Integer.toHexString(body[offset] & 0xFF) + " (" + stopReason + ")"));
        offset++;

        // 19. 物理卡号 BIN 8
        items.add(new ParseItem("物理卡号", bytesToHex(body, offset, 8)));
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

    private static String getTradeTypeDesc(byte b) {
        switch (b & 0xFF) {
            case 1:
                return "app启动";
            case 2:
                return "卡启动";
            case 4:
                return "离线卡启动";
            case 5:
                return "vin码启动";
            default:
                return "未知";
        }
    }

    private static String getStopReason(byte b) {
        int val = b & 0xFF;
        if (val >= 0x40 && val <= 0x45) {
            String[] reasons = {"APP远程停止", "SOC达到100%", "充电电量满足设定条件", "充电金额满足设定条件", "充电时间满足设定条件",
                    "手动停止"};
            return reasons[val - 0x40] != null ? reasons[val - 0x40] : "充电完成";
        }
        if (val >= 0x4A && val <= 0x64) {
            String[] reasons = {"充电桩控制系统故障", "控制导引断开", "断路器跳位", "电表通信中断", "余额不足", "充电模块故障", "急停开入",
                    "防雷器异常", "BMS未就绪", "温度异常", "电池反接", "电子锁异常", "合闸失败", "绝缘异常", "预留", "BHM超时", "BRM超时",
                    "BCP超时", "BRO_AA超时", "BCS超时", "BCL超时", "BSM超时", "GB2015电池在BHM阶段有电压不允许充电",
                    "BRO_AA时电池电压差距大于5%", "预充电BRO_00变成BRO_00", "主机配置报文超时", "充电机未准备就绪"};
            int idx = val - 0x4A;
            return idx < reasons.length ? reasons[idx] : "充电启动失败";
        }
        if (val >= 0x6A && val <= 0x8B) {
            String[] reasons = {"系统闭锁", "导引断开", "断路器跳位", "电表通信中断", "余额不足", "交流保护动作", "直流保护动作",
                    "充电模块故障", "急停开入", "防雷器异常", "温度异常", "输出异常", "充电无流", "电子锁异常", "预留", "总充电电压异常",
                    "总充电电流异常", "单体充电电压异常", "电池组过温", "最高单体充电电压异常", "最高电池组过温", "BMV单体充电电压异常",
                    "BMT电池组过温", "电池状态异常停止", "车辆发报文禁止充电", "充电桩断电", "接收电池充电总状态报文超时",
                    "接收电池充电要求报文超时", "接收电池状态信息报文超时", "接收BMS中止充电报文超时", "接收BMS充电统计报文超时",
                    "接收对侧CCS报文超时", "可充电量余额不足", "达到设定SOC"};
            int idx = val - 0x6A;
            return idx < reasons.length ? "充电异常中止: " + reasons[idx] : "充电异常中止";
        }
        if (val == 0x90) {
            return "未知原因停止";
        }
        return "未知(0x" + Integer.toHexString(val) + ")";
    }

    private static String bytesToHex(byte[] bytes, int offset, int len) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len && offset + i < bytes.length; i++) {
            sb.append(String.format("%02X ", bytes[offset + i] & 0xFF));
        }
        return sb.toString().trim();
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("0x%02X ", b & 0xFF));
        }
        return sb.toString().trim();
    }

}
