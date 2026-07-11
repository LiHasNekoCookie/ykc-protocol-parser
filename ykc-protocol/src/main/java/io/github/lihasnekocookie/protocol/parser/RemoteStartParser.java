package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.3 运营平台远程控制启机 (0xA8) 解析器
 * 这是示例报文对应的帧类型
 */
public class RemoteStartParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 36) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        int offset = 0;

        // 1. 交易流水号 BCD 16字节
        String tradeNo = BcdUtil.bcdToString(body, offset, 16);
        items.add(new ParseItem("交易流水号", tradeNo));
        offset += 16;

        // 2. 桩编号 BCD 7字节
        String stationCode = BcdUtil.bcdToString(body, offset, 7);
        items.add(new ParseItem("桩编码", stationCode));
        offset += 7;

        // 3. 枪号 BCD 1字节
        String gunNo = BcdUtil.bcdToString(body, offset, 1);
        items.add(new ParseItem("枪号", gunNo));
        offset++;

        // 4. 逻辑卡号 BCD 8字节
        String logicCard = BcdUtil.bcdToString(body, offset, 8);
        items.add(new ParseItem("逻辑卡号", logicCard));
        offset += 8;

        // 5. 物理卡号 BIN 8字节
        String physicalCard = bytesToHex(body, offset, 8);
        items.add(new ParseItem("物理卡号", physicalCard));
        offset += 8;

        // 6. 账户余额 BIN 4字节 (保留两位小数)
        java.math.BigDecimal balance = BcdUtil.binToDecimal2(body, offset);
        items.add(new ParseItem("账户余额(元)", balance.toString()));
        offset += 4;

        // 7. 本次充电当前允许的最大功率 BIN 2字节 (单位: kW)
        int maxPower = BcdUtil.binToInt16(body, offset);
        String powerStr = maxPower == 0 ? "不限制" : maxPower + " kW";
        items.add(new ParseItem("最大功率(kW)", bytesToHex(body, offset, 2) + " (" + powerStr + ")"));
        offset += 2;

        // 8. SOC限制 BIN 1字节
        int socRaw = body[offset] & 0xFF;
        String socStr = socRaw == 0 ? "不限制" : socRaw + "%";
        items.add(new ParseItem("SOC限制", bytesToHex(body, offset, 1) + " (" + socStr + ")"));
        offset++;

        // 9. 充电电量限制 BIN 4字节 (精确到小数点后四位)
        java.math.BigDecimal energyLimit = BcdUtil.binToDecimal4(body, offset);
        String energyStr = energyLimit.equals(java.math.BigDecimal.ZERO) ? "不限制" : energyLimit + " kWh";
        items.add(new ParseItem("电量限制(kWh)", energyStr));

        return items;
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
