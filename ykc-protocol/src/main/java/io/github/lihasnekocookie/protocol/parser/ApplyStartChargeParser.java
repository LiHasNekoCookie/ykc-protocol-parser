package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.StartMethod;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.1 充电桩主动申请启动充电 (0xA5) 解析器
 */
public class ApplyStartChargeParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 51) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;

        // 1. 桩编号 BCD 7字节
        items.add(new ParseItem("桩编号", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;

        // 2. 枪号 BCD 1字节
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        // 3. 启动方式 BIN 1字节
        int startMethod = body[offset] & 0xFF;
        items.add(new ParseItem("启动方式", HexUtil.bytesToHex(body, offset, 1) + " (" + StartMethod.describe(startMethod) + ")"));
        offset++;

        // 4. 是否需要密码 BIN 1字节
        int needPwd = body[offset] & 0xFF;
        String needPwdDesc = needPwd == 0 ? "不需要" : "需要";
        items.add(new ParseItem("是否需要密码", HexUtil.bytesToHex(body, offset, 1) + " (" + needPwdDesc + ")"));
        offset++;

        // 5. 账号或者物理卡号 BIN 8字节
        items.add(new ParseItem("账号/物理卡号", HexUtil.bytesToHex(body, offset, 8)));
        offset += 8;

        // 6. 输入密码 BIN 16字节 (MD5)
        String md5Pwd = HexUtil.bytesToHex(body, offset, 16).replace(" ", "");
        items.add(new ParseItem("输入密码(MD5)", md5Pwd.length() > 0 ? md5Pwd : "(空)"));
        offset += 16;

        // 7. VIN码 ASCII 17字节 (文档规定反序上送，解析时反转还原为正序)
        String vin = new String(body, offset, 17).trim();
        items.add(new ParseItem("VIN码", new StringBuilder(vin).reverse().toString()));

        return items;
    }

}
