package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.UpgradeResult;

import java.util.ArrayList;
import java.util.List;

/**
 * 11.4 远程更新应答 (0x93) 解析器
 */
public class UpgradeRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 8) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        items.add(new ParseItem("升级状态", HexUtil.bytesToHex(body, 7, 1) + " (" + UpgradeResult.describe(body[7]) + ")"));

        return items;
    }

}

