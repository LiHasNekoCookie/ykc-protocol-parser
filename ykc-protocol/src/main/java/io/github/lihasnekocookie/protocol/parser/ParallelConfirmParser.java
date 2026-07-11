package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 12.2 运营平台确认并充启动充电 (0xA2) 解析器
 */
public class ParallelConfirmParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 33) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;
        items.add(new ParseItem("逻辑卡号", BcdUtil.bcdToString(body, offset, 8)));
        offset += 8;
        java.math.BigDecimal balance = BcdUtil.binToDecimal2(body, offset);
        items.add(new ParseItem("账户余额(元)", balance.toString()));
        offset += 4;

        byte authResult = body[offset];
        String authDesc = authResult == 0 ? "失败" : "成功";
        items.add(new ParseItem("鉴权结果", authDesc));
        offset++;

        if (authResult == 0) {
            String failReason = getFailReason(body[offset]);
            items.add(new ParseItem("失败原因", failReason));
            offset++;
        }

        items.add(new ParseItem("并充序号", BcdUtil.bcdToString(body, offset, 6)));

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
