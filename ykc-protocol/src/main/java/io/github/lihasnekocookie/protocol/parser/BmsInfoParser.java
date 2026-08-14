package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 7.10 充电过程 BMS 信息 (0x25) 解析器
 */
public class BmsInfoParser {

    private static String twoBitDesc(int v) {
        if (v == 0) {
            return "正常/禁止";
        }
        if (v == 1) {
            return "过高/允许";
        }
        if (v == 2) {
            return "过低";
        }
        return "不可信";
    }

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 35) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;
        items.add(new ParseItem("桩编号", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        items.add(new ParseItem("BMS最高单体电压所在编号", String.valueOf(body[offset] & 0xFF)));
        offset++;
        items.add(new ParseItem("BMS最高动力蓄电池温度(℃)", String.valueOf((body[offset] & 0xFF) - 50)));
        offset++;
        items.add(new ParseItem("最高温度检测点编号", String.valueOf(body[offset] & 0xFF)));
        offset++;
        items.add(new ParseItem("最低动力蓄电池温度(℃)", String.valueOf((body[offset] & 0xFF) - 50)));
        offset++;
        items.add(new ParseItem("最低温度检测点编号", String.valueOf(body[offset] & 0xFF)));
        offset++;

        // 6 个 2 位状态标志（每字节含多个 2 位字段）
        items.add(new ParseItem("单体电压过高/过低",
                HexUtil.bytesToHex(body, offset, 1) + " (" + twoBitDesc(body[offset] & 0x03) + "/" + twoBitDesc((body[offset] >> 2) & 0x03)
                        + "/" + twoBitDesc((body[offset] >> 4) & 0x03) + ")"));
        offset++;
        items.add(new ParseItem("SOC过高/过低",
                HexUtil.bytesToHex(body, offset, 1) + " (" + twoBitDesc(body[offset] & 0x03) + "/" + twoBitDesc((body[offset] >> 2) & 0x03)
                        + "/" + twoBitDesc((body[offset] >> 4) & 0x03) + ")"));
        offset++;
        items.add(new ParseItem("充电过电流",
                HexUtil.bytesToHex(body, offset, 1) + " (" + twoBitDesc(body[offset] & 0x03) + "/" + twoBitDesc((body[offset] >> 2) & 0x03)
                        + ")"));
        offset++;
        items.add(new ParseItem("温度过高", HexUtil.bytesToHex(body, offset, 1) + " (" + twoBitDesc(body[offset] & 0x03) + ")"));
        offset++;
        items.add(new ParseItem("绝缘状态", HexUtil.bytesToHex(body, offset, 1) + " (" + twoBitDesc(body[offset] & 0x03) + ")"));
        offset++;
        items.add(new ParseItem("连接器状态",
                HexUtil.bytesToHex(body, offset, 1) + " (" + twoBitDesc(body[offset] & 0x03) + "/" + twoBitDesc((body[offset] >> 2) & 0x03)
                        + "/" + twoBitDesc((body[offset] >> 4) & 0x03) + ")"));

        return items;
    }

}
