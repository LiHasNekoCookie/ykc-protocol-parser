package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 7.3 充电握手 (0x15) 解析器
 */
public class ChargeHandshakeParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 24) {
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

        // BMS通信协议版本号 BIN 3
        items.add(new ParseItem("BMS通信协议版本",
                String.format("%d.%d", (body[offset + 1] & 0xFF) >> 4, body[offset] & 0xFF)));
        offset += 3;

        // BMS电池类型
        String batteryType = getBatteryType(body[offset]);
        items.add(new ParseItem("BMS电池类型", body[offset] + " (" + batteryType + ")"));
        offset++;

        // 额定容量 0.1Ah/位
        items.add(new ParseItem("额定容量(Ah)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        // 额定总电压 0.1V/位
        items.add(new ParseItem("额定总电压(V)", String.valueOf(BcdUtil.binToInt16(body, offset) * 0.1)));
        offset += 2;

        // 电池生产厂商名称 ASCII 4
        items.add(new ParseItem("电池厂商", new String(body, offset, 4).trim()));
        offset += 4;

        // 电池组序号 BIN 4
        items.add(new ParseItem("电池组序号", bytesToHex(body, offset, 4)));
        offset += 4;

        // 生产日期
        int year = 1985 + (body[offset] & 0xFF);
        int month = body[offset + 1] & 0xFF;
        int day = body[offset + 2] & 0xFF;
        items.add(new ParseItem("电池生产日期", year + "-" + month + "-" + day));
        offset += 3;

        // 充电次数
        items.add(new ParseItem("充电次数", String.valueOf(BcdUtil.binToInt32(body, offset))));
        offset += 3;

        // 产权标识
        String ownership = body[offset] == 0 ? "租赁" : "车自有";
        items.add(new ParseItem("产权标识", ownership));
        offset++;

        // 预留位
        offset++;

        // VIN码
        items.add(new ParseItem("VIN码", new String(body, offset, 17).trim()));

        return items;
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

    private static String bytesToHex(byte[] bytes, int offset, int len) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) {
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
