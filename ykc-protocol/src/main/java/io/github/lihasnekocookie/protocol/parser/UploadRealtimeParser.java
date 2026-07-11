package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 7.2 上传实时监测数据 (0x13) 解析器
 */
public class UploadRealtimeParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 39) {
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

        // 4. 状态 BIN 1字节
        String stateDesc = getStateDesc(body[offset]);
        items.add(new ParseItem("状态", body[offset] + " (" + stateDesc + ")"));
        offset++;

        // 5. 枪是否归位 BIN 1字节
        String resetDesc = getResetDesc(body[offset]);
        items.add(new ParseItem("枪是否归位", body[offset] + " (" + resetDesc + ")"));
        offset++;

        // 6. 是否插枪 BIN 1字节
        String plugDesc = getPlugDesc(body[offset]);
        items.add(new ParseItem("是否插枪", body[offset] + " (" + plugDesc + ")"));
        offset++;

        // 7. 输出电压 BIN 2字节 (精确到小数点后一位)
        BigDecimal voltage = BcdUtil.binToDecimal1(body, offset);
        items.add(new ParseItem("输出电压(V)", voltage.toString()));
        offset += 2;

        // 8. 输出电流 BIN 2字节 (精确到小数点后一位)
        BigDecimal current = BcdUtil.binToDecimal1(body, offset);
        items.add(new ParseItem("输出电流(A)", current.toString()));
        offset += 2;

        // 9. 枪线温度 BIN 1字节 (整形，偏移量-50)
        int temp = (body[offset] & 0xFF) - 50;
        items.add(new ParseItem("枪线温度(℃)", temp + " ℃"));
        offset++;

        // 10. 枪线编码 BIN 8字节
        items.add(new ParseItem("枪线编码", BcdUtil.bcdToString(body, offset, 8)));
        offset += 8;

        // 11. SOC BIN 1字节
        items.add(new ParseItem("SOC(%)", body[offset] + " %"));
        offset++;

        // 12. 电池组最高温度 BIN 1字节 (整形，偏移量-50)
        int maxTemp = (body[offset] & 0xFF) - 50;
        items.add(new ParseItem("电池最高温度(℃)", maxTemp + " ℃"));
        offset++;

        // 13. 累计充电时间 BIN 2字节 (单位: min)
        items.add(new ParseItem("累计充电时间(min)", String.valueOf(BcdUtil.binToInt16(body, offset))));
        offset += 2;

        // 14. 剩余时间 BIN 2字节 (单位: min)
        items.add(new ParseItem("剩余时间(min)", String.valueOf(BcdUtil.binToInt16(body, offset))));
        offset += 2;

        // 15. 充电度数 BIN 4字节 (精确到小数点后四位)
        items.add(new ParseItem("充电度数(kWh)", BcdUtil.binToDecimal4(body, offset).toString()));
        offset += 4;

        // 16. 计损充电度数 BIN 4字节
        items.add(new ParseItem("计损充电度数(kWh)", BcdUtil.binToDecimal4(body, offset).toString()));
        offset += 4;

        // 17. 已充金额 BIN 4字节
        items.add(new ParseItem("已充金额(元)", BcdUtil.binToDecimal4(body, offset).toString()));
        offset += 4;

        // 18. 硬件故障 BIN 2字节
        short faultBits = (short) BcdUtil.binToInt16(body, offset);
        items.add(new ParseItem("硬件故障", formatFaultBits(faultBits)));
        offset += 2;

        // 19. 桩体温度 BIN 1字节
        int stationTemp = (body[offset] & 0xFF) - 50;
        items.add(new ParseItem("桩体温度(℃)", stationTemp + " ℃"));
        offset++;

        // 20. 烟感状态 BIN 1字节
        String smokeDesc = getSmokeDesc(body[offset]);
        items.add(new ParseItem("烟感状态", body[offset] + " (" + smokeDesc + ")"));
        offset++;

        // 21. 电表示值 BIN 5字节
        items.add(new ParseItem("电表示值(kWh)", BcdUtil.binToDecimal4_32(body, offset).toString()));
        offset += 4; //

        return items;
    }

    private static String getStateDesc(byte b) {
        switch (b & 0xFF) {
            case 0:
                return "离线";
            case 1:
                return "故障";
            case 2:
                return "空闲";
            case 3:
                return "充电";
            default:
                return "未知";
        }
    }

    private static String getResetDesc(byte b) {
        switch (b & 0xFF) {
            case 0:
                return "否";
            case 1:
                return "是";
            case 2:
                return "未知";
            default:
                return "未知";
        }
    }

    private static String getPlugDesc(byte b) {
        return (b & 0xFF) == 1 ? "是" : "否";
    }

    private static String formatFaultBits(short bits) {
        String[] faults = {"急停按钮动作", "无可用整流模块", "出风口温度过高", "交流防雷故障", "交直流模块DC20通信中断",
                "绝缘检测模块FC08通信中断", "电度表通信中断", "读卡器通信中断", "RC10通信中断", "风扇调速板故障", "直流熔断器故障",
                "高压接触器故障", "门打开"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < faults.length && i < 16; i++) {
            if ((bits & (1 << i)) != 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(faults[i]);
            }
        }
        String desc = sb.length() > 0 ? sb.toString() : "无故障";
        return (bits & 0xFFFF) + " (" + desc + ")";
    }

    private static String getSmokeDesc(byte b) {
        switch (b & 0xFF) {
            case 1:
                return "启动";
            case 2:
                return "空闲";
            case 3:
                return "报警";
            case 4:
                return "故障";
            default:
                return "未知";
        }
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("0x%02X ", b & 0xFF));
        }
        return sb.toString().trim();
    }

}
