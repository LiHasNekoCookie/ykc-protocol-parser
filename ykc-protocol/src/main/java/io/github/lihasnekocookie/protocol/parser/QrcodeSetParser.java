package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.QrcodeType;

import java.util.ArrayList;
import java.util.List;

/**
 * 9.9 二维码设置 (0x5B) 解析器
 */
public class QrcodeSetParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 4) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, 7, 1)));

        items.add(new ParseItem("码制", HexUtil.bytesToHex(body, 8, 1) + " (" + QrcodeType.describe(body[8]) + ")"));

        int length = body[9] & 0xFF;
        items.add(new ParseItem("二维码长度", String.valueOf(length)));

        if (body.length > 10) {
            items.add(new ParseItem("二维码内容", new String(body, 10, Math.min(length, body.length - 10)).trim()));
        }

        return items;
    }

}

