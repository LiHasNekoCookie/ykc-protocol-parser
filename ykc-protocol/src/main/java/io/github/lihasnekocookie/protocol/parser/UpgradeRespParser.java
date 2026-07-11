package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 11.4 远程更新应答 (0x93) 解析器
 */
public class UpgradeRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 8) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, 0, 7)));

        byte status = body[7];
        String desc = getStatusDesc(status);
        items.add(new ParseItem("升级状态", status + " (" + desc + ")"));

        return items;
    }

    private static String getStatusDesc(byte b) {
        switch (b & 0xFF) {
            case 0:
                return "成功";
            case 1:
                return "编号错误";
            case 2:
                return "程序与桩型号不符";
            case 3:
                return "下载更新文件超时";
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
