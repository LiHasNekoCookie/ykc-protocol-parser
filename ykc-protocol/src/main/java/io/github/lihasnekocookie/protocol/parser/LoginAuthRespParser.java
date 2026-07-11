package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 6.2 登录认证应答 (0x02) 解析器
 */
public class LoginAuthRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 8) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        // 1. 桩编码 BCD 7字节
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        // 2. 登陆结果 BIN 1字节
        byte result = body[7];
        String resultDesc = result == 0 ? "登录成功" : "登录失败";
        items.add(new ParseItem("登陆结果", result + " (" + resultDesc + ")"));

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
