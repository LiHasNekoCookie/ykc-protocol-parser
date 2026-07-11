package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 9.9 二维码设置 (0x5B) 解析器
 */
public class QrcodeSetParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 4) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));

        String qrcodeType = getQrcodeTypeDesc(body[8]);
        items.add(new ParseItem("码制", body[8] + " (" + qrcodeType + ")"));

        int length = body[9] & 0xFF;
        items.add(new ParseItem("二维码长度", String.valueOf(length)));

        if (body.length > 10) {
            items.add(new ParseItem("二维码内容", new String(body, 10, Math.min(length, body.length - 10)).trim()));
        }

        return items;
    }

    private static String getQrcodeTypeDesc(byte b) {
        switch (b & 0xFF) {
            case 0:
                return "QR码";
            case 1:
                return "汉信码";
            case 2:
                return "PDF417";
            case 3:
                return "Data Matrix";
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
