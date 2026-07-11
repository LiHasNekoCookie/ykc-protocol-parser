package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.2 运营平台确认启动充电 (0xA6) 解析器
 */
public class ConfirmStartParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 37) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        int offset = 0;

        // 1. 交易流水号 BCD 16字节
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;

        // 2. 桩编号 BCD 7字节
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;

        // 3. 枪号 BCD 1字节
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        // 4. 逻辑卡号 BCD 8字节
        items.add(new ParseItem("逻辑卡号", BcdUtil.bcdToString(body, offset, 8)));
        offset += 8;

        // 5. 账户余额 BIN 4字节 (保留两位小数)
        java.math.BigDecimal balance = BcdUtil.binToDecimal2(body, offset);
        items.add(new ParseItem("账户余额(元)", balance.toString()));
        offset += 4;

        // 6. 最大功率 BIN 2字节 (kW)
        int maxPower = BcdUtil.binToInt16(body, offset);
        String powerStr = maxPower == 0 ? "不限制" : maxPower + " kW";
        items.add(new ParseItem("最大功率(kW)", powerStr));
        offset += 2;

        // 7. SOC限制
        String socStr = body[offset] == 0 ? "不限制" : body[offset] + "%";
        items.add(new ParseItem("SOC限制", socStr));
        offset++;

        // 8. 充电电量限制
        java.math.BigDecimal energyLimit = BcdUtil.binToDecimal4(body, offset);
        String energyStr = energyLimit.equals(java.math.BigDecimal.ZERO) ? "不限制" : energyLimit + " kWh";
        items.add(new ParseItem("电量限制(kWh)", energyStr));
        offset += 4;

        // 9. 鉴权成功标志
        byte authResult = body[offset];
        String authDesc = authResult == 0 ? "失败" : "成功";
        items.add(new ParseItem("鉴权结果", authDesc));
        offset++;

        // 10. 失败原因
        if (authResult == 0) {
            String failReason = getFailReason(body[offset]);
            items.add(new ParseItem("失败原因", failReason));
        }

        return items;
    }

    private static String getFailReason(byte b) {
        switch (b & 0xFF) {
            case 1:
                return "账户不存在";
            case 2:
                return "账户冻结";
            case 3:
                return "账户余额不足";
            case 4:
                return "该卡存在未结账记录";
            case 5:
                return "桩停用";
            case 6:
                return "该账户不能在此桩上充电";
            case 7:
                return "密码错误";
            case 8:
                return "电站电容不足";
            case 9:
                return "系统中vin码不存在";
            case 10:
                return "该桩存在未结账记录";
            case 11:
                return "该桩不支持刷卡";
            default:
                return "未知原因(0x" + Integer.toHexString(b & 0xFF) + ")";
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
