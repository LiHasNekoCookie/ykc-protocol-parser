package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 12.1 充电桩主动申请并充充电 (0xA1) 解析器
 */
public class ParallelApplyParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 46) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        String startMethod = getStartMethod(body[offset]);
        items.add(new ParseItem("启动方式", body[offset] + " (" + startMethod + ")"));
        offset++;

        String pwdNeed = body[offset] == 0 ? "不需要" : "需要";
        items.add(new ParseItem("是否需要密码", pwdNeed));
        offset++;

        items.add(new ParseItem("账号/物理卡号", bytesToHex(body, offset, 8)));
        offset += 8;

        // 密码(16字节MD5)
        items.add(new ParseItem("输入密码(MD5)", bytesToHex(body, offset, 16)));
        offset += 16;

        // VIN码(17字节ASCII)
        String vin = new String(body, offset, 17).trim();
        if (!vin.isEmpty()) {
            String reversedVin = new StringBuilder(vin).reverse().toString();
            items.add(new ParseItem("VIN码(反序)", vin));
            items.add(new ParseItem("VIN码(正序)", reversedVin));
        }
        offset += 17;

        String masterSlave = body[offset] == 0 ? "主枪" : "辅枪";
        items.add(new ParseItem("主辅枪标记", masterSlave));
        offset++;

        items.add(new ParseItem("并充序号", BcdUtil.bcdToString(body, offset, 6)));

        return items;
    }

    private static String getStartMethod(byte b) {
        switch (b & 0xFF) {
            case 1:
                return "刷卡启动";
            case 2:
                return "帐号启动";
            case 3:
                return "VIN码启动";
            default:
                return "未知";
        }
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
