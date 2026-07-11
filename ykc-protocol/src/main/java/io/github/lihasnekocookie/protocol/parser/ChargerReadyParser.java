package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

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

        String startResult = body[offset] == 0 ? "成功" : "失败";
        items.add(new ParseItem("启动结果", startResult));
        offset++;

        int failReason = BcdUtil.binToInt16(body, offset);
        if (failReason != 0) {
            String desc = getFailReasonDesc(failReason);
            items.add(new ParseItem("失败原因", "0x" + Integer.toHexString(failReason) + " (" + desc + ")"));
        } else {
            items.add(new ParseItem("失败原因", "0x0000 (成功)"));
        }
        offset += 2;

        items.add(new ParseItem("当前电表总值(kWh)", new BigDecimal(BcdUtil.binToInt32(body, offset))
                .divide(BigDecimal.valueOf(10000), 4, java.math.RoundingMode.HALF_UP).toString()));
        offset += 4;

        items.add(new ParseItem("最大允许充电总电压(V)", String.format("%.1f", BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        // BMS通信协议版本
        items.add(new ParseItem("BMS通信协议版本",
                String.format("%d.%d.%d", body[offset] & 0xFF, body[offset + 1] & 0xFF, body[offset + 2] & 0xFF)));
        offset += 3;

        String batteryType = getBatteryType(body[offset]);
        items.add(new ParseItem("BMS电池类型", body[offset] + " (" + batteryType + ")"));
        offset++;

        items.add(new ParseItem("额定容量(Ah)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("额定总电压(V)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        items.add(new ParseItem("电池生产厂商", new String(body, offset, 4).trim()));
        offset += 4;

        items.add(new ParseItem("电池组序号", bytesToHex(body, offset, 4)));
        offset += 4;

        int year = 1985 + (body[offset] & 0xFF);
        int month = body[offset + 1] & 0xFF;
        int day = body[offset + 2] & 0xFF;
        items.add(new ParseItem("电池生产日期", year + "-" + month + "-" + day));
        offset += 3;

        items.add(new ParseItem("电池组充电次数", String.valueOf(BcdUtil.binToInt32(body, offset))));
        offset += 3;

        String ownership = body[offset] == 0 ? "租赁" : "车自有";
        items.add(new ParseItem("产权标识", ownership));
        offset++;

        items.add(new ParseItem("VIN码", new String(body, offset, 17).trim()));
        offset += 17;

        // BMS软件版本号 (8字节)
        items.add(new ParseItem("BMS软件版本", bytesToHex(body, offset, 8)));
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
        items.add(new ParseItem("BMS是否充电准备好", readyDesc));
        offset++;

        String chargerReadyDesc = body[offset] == 0x55 ? "未做好充电准备" : (body[offset] == 0xAA ? "完成充电准备" : "无效");
        items.add(new ParseItem("充电机是否充电准备好", chargerReadyDesc));

        return items;
    }

    private static String getFailReasonDesc(int code) {
        // 参考附录13.2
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
        };
        for (String[] f : faults) {
            if (Integer.parseInt(f[0], 16) == code) {
                return f[1];
            }
        }
        return "";
    }

    private static String getBatteryType(byte b) {
        switch (b & 0xFF) {
            case 1:
                return "铅酸电池";
            case 2:
                return "氢电池";
            case 3:
                return "磷酸铁锂电池";
            case 4:
                return "锰酸锂电池";
            case 5:
                return "钴酸锂电池";
            case 6:
                return "三元材料电池";
            case 7:
                return "聚合物锂离子电池";
            case 8:
                return "钛酸锂电池";
            case 0xFF:
                return "其他";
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

    private static String bytesToHex(byte[] bytes, int offset, int len) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len && offset + i < bytes.length; i++) {
            sb.append(String.format("%02X ", bytes[offset + i] & 0xFF));
        }
        return sb.toString().trim();
    }

}
