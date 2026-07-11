package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 11.3 远程更新 (0x94) 解析器
 */
public class UpgradeParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 10) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;

        String model = body[offset] == 1 ? "直流" : (body[offset] == 2 ? "交流" : "未知");
        items.add(new ParseItem("桩型号", body[offset] + " (" + model + ")"));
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

        String execCtrl = body[offset] == 1 ? "立即执行" : (body[offset] == 2 ? "空闲执行" : "未知");
        items.add(new ParseItem("执行控制", execCtrl));
        offset++;

        items.add(new ParseItem("下载超时时间(min)", String.valueOf(body[offset] & 0xFF)));
        offset++;

        items.add(new ParseItem("文件MD5签名", new String(body, offset, 32).trim()));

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
