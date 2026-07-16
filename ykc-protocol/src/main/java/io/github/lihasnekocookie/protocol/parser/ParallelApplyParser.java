package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.StartMethod;

import java.util.ArrayList;
import java.util.List;

/**
 * 12.1 充电桩主动申请并充充电 (0xA1) 解析器
 */
public class ParallelApplyParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 46) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        items.add(new ParseItem("启动方式", body[offset] + " (" + StartMethod.describe(body[offset]) + ")"));
        offset++;

        String pwdNeed = body[offset] == 0 ? "不需要" : "需要";
        items.add(new ParseItem("是否需要密码", pwdNeed));
        offset++;

        items.add(new ParseItem("账号/物理卡号", HexUtil.bytesToHex(body, offset, 8)));
        offset += 8;

        // 密码(16字节MD5)
        items.add(new ParseItem("输入密码(MD5)", HexUtil.bytesToHex(body, offset, 16)));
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


}

