package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.util.Cp56Time2aUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.19 设备故障上送 (0x50) 解析器
 */
public class FaultReportParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 17) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));

        String faultType = getFaultTypeDesc(body[8]);
        items.add(new ParseItem("故障类型", body[8] + " (" + faultType + ")"));

        int faultCode = BcdUtil.binToInt16(body, 9);
        String faultCodeDesc = getFaultCodeDesc(faultCode);
        items.add(new ParseItem("故障编码", "0x" + Integer.toHexString(faultCode) + " (" + faultCodeDesc + ")"));

        items.add(new ParseItem("故障发生时间", Cp56Time2aUtil.format(body, 11)));

        return items;
    }

    private static String getFaultTypeDesc(byte b) {
        switch (b & 0xFF) {
            case 1:
                return "车故障";
            case 2:
                return "车桩交互故障";
            case 3:
                return "桩/平台故障";
            case 4:
                return "桩故障";
            case 5:
                return "自定义故障";
            default:
                return "未知";
        }
    }

    private static String getFaultCodeDesc(int code) {
        String[][] faults = {
                {"0x0001", "BMS通讯异常"}, {"0x0002", "BCP充电参数配置报文超时"},
                {"0x0003", "BRO充电准备就绪报文超时"}, {"0x0004", "BCS电池充电状态报文超时"},
                {"0x0005", "BCL电池充电需求报文超时"}, {"0x0006", "BST中止充电报文超时"},
                {"0x0007", "BSD充电统计数据报文超时"}, {"0x0008", "BSM动力蓄电池状态报文超时"},
                {"0x0009", "BRO重大故障停止充电"}, {"0x000A", "BHM桩的输出能力不匹配"},
                {"0x000B", "BRM车辆辨识报文超时"}, {"0x000E", "BMS绝缘故障"},
                {"0x0010", "BMS元件过温"}, {"0x0014", "动力蓄电池充电过流"},
                {"0x0015", "动力蓄电池温度过高"}, {"0x0016", "动力蓄电池绝缘故障"},
                {"0x0017", "动力蓄电池连接器故障"}, {"0x0018", "电池反接"},
                {"0x0019", "电池欠压"}, {"0x001A", "电池电压异常"},
                {"0x009E", "电池极性反接故障"}, {"0x00A3", "动力蓄电池SOC过高"},
                {"0x00A4", "动力蓄电池SOC过低"}, {"0x00A5", "动力蓄电池过电流"},
                {"0x01B0", "账单上送失败"}, {"0x01B1", "账单上送超时"},
                {"0x02C0", "设备自检超时故障"}, {"0x02C1", "离线故障"},
                {"0x02C3", "急停按键被按下故障"}, {"0x02C4", "充电枪未归位告警"},
                {"0x02C5", "读卡器异常故障"}, {"0x02C6", "电表通讯故障"},
                {"0x02CA", "充电接口过温告警"}, {"0x02CB", "充电接口电子锁故障"},
                {"0x02DC", "烟雾故障"}, {"0x02DD", "交易记录已满告警"},
        };
        for (String[] f : faults) {
            if (Integer.parseInt(f[0], 16) == code) {
                return f[1];
            }
        }
        return "";
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("0x%02X ", b & 0xFF));
        }
        return sb.toString().trim();
    }

}
