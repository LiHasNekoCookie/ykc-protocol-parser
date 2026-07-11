package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 9.5 计费模型设置 (0x58) 解析器
 */
public class FeeModelSetParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 10) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("桩编号", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("计费模型编号", BcdUtil.bcdToString(body, offset, 2)));
        offset += 2;

        int feeCount = body[offset] & 0xFF;
        items.add(new ParseItem("费率数量", String.valueOf(feeCount)));
        offset++;

        items.add(new ParseItem("--- 费率详情 ---", ""));
        for (int i = 0; i < Math.min(feeCount, 48); i++) {
            if (offset + 8 > body.length) {
                break;
            }
            BigDecimal elecFee = BcdUtil.binToDecimal5(body, offset);
            BigDecimal svcFee = BcdUtil.binToDecimal5(body, offset + 4);
            items.add(new ParseItem("费率[" + (i + 1) + "]",
                    "电费=" + elecFee + "元/kWh, 服务费=" + svcFee + "元/kWh"));
            offset += 8;
        }

        if (offset < body.length) {
            items.add(new ParseItem("计损比例", String.valueOf(body[offset] & 0xFF)));
            offset++;
        }

        int remaining = body.length - offset;
        if (remaining > 0) {
            items.add(new ParseItem("--- 时段费率号 ---", ""));
            int periodCount = Math.min(remaining, 48);
            for (int i = 0; i < periodCount; i++) {
                String timeLabel = String.format("[%02d:%02d~%02d:%02d]",
                        i * 2, 0, (i * 2 + 1) % 24, 0);
                items.add(new ParseItem(timeLabel, "费率#" + (body[offset + i] & 0xFF)));
            }
        }

        return items;
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("0x%02X ", b & 0xFF));
        }
        return sb.toString().trim();
    }

}
