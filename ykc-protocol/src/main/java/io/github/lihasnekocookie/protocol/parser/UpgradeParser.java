package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.ExecControl;
import io.github.lihasnekocookie.protocol.enums.StationModel;

import java.util.ArrayList;
import java.util.List;

/**
 * 11.3 远程更新 (0x94) 解析器
 */
public class UpgradeParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 10) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;

        items.add(new ParseItem("桩型号", HexUtil.bytesToHex(body, offset, 1) + " (" + StationModel.describe(body[offset]) + ")"));
        offset++;

        items.add(new ParseItem("桩功率", String.valueOf(BcdUtil.binToInt16(body, offset))));
        offset += 2;

        items.add(new ParseItem("升级服务器地址", new String(body, offset, 16).trim()));
        offset += 16;

        items.add(new ParseItem("升级服务器端口", String.valueOf(BcdUtil.binToInt16(body, offset))));
        offset += 2;

        items.add(new ParseItem("用户名", new String(body, offset, 16).trim()));
        offset += 16;

        items.add(new ParseItem("密码", new String(body, offset, 16).trim()));
        offset += 16;

        items.add(new ParseItem("文件路径", new String(body, offset, 32).trim()));
        offset += 32;

        items.add(new ParseItem("文件名称", new String(body, offset, 32).trim()));
        offset += 32;

        items.add(new ParseItem("执行控制", HexUtil.bytesToHex(body, offset, 1) + " (" + ExecControl.describe(body[offset]) + ")"));
        offset++;

        items.add(new ParseItem("下载超时时间(min)", String.valueOf(body[offset] & 0xFF)));
        offset++;

        items.add(new ParseItem("文件MD5签名", new String(body, offset, 32).trim()));

        return items;
    }

}

