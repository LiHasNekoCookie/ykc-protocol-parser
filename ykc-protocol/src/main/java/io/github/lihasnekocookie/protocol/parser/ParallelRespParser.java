package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 12.4 远程并充启机命令回复 (0xA3) 解析器
 */
public class ParallelRespParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 26) {
            items.add(new ParseItem("消息体(原始)", bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        String startResult = body[offset] == 0 ? "失败" : "成功";
        items.add(new ParseItem("启动结果", startResult));
        offset++;

        if (body[offset] != 0) {
            String reason = getFailReason(body[offset]);
            items.add(new ParseItem("失败原因", reason));
        }
        offset++;

        String masterSlave = body[offset] == 0 ? "主枪" : "辅枪";
        items.add(new ParseItem("主辅枪标记", masterSlave));
        offset++;

        items.add(new ParseItem("并充序号", BcdUtil.bcdToString(body, offset, 6)));

        return items;
    }

    private static String getFailReason(byte b) {
        switch (b & 0xFF) {
            case 1:
                return "设备编号不匹配";
            case 2:
                return "枪已在充电";
            case 3:
                return "设备故障";
            case 4:
                return "设备离线";
            case 5:
                return "未插枪";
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
