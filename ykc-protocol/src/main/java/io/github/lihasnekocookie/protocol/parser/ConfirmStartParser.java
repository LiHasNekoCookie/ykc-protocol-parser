package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.AuthFailReason;

import java.util.ArrayList;
import java.util.List;

/**
 * 8.2 运营平台确认启动充电 (0xA6) 解析器
 */
public class ConfirmStartParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 37) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;

        // 1. 交易流水号 BCD 16字节
        items.add(new ParseItem("交易流水号", BcdUtil.bcdToString(body, offset, 16)));
        offset += 16;

        // 2. 桩编号 BCD 7字节
        items.add(new ParseItem("桩编码", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;

        // 3. 枪号 BCD 1字节
        items.add(new ParseItem("枪号", BcdUtil.bcdToString(body, offset, 1)));
        offset++;

        // 4. 逻辑卡号 BCD 8字节
        items.add(new ParseItem("逻辑卡号", BcdUtil.bcdToString(body, offset, 8)));
        offset += 8;

        // 5. 账户余额 BIN 4字节 (保留两位小数)
        java.math.BigDecimal balance = BcdUtil.binToDecimal2(body, offset);
        items.add(new ParseItem("账户余额(元)", balance.toString()));
        offset += 4;

        // 6. 最大功率 BIN 2字节 (kW)
        int maxPower = BcdUtil.binToInt16(body, offset);
        String powerStr = maxPower == 0 ? "不限制" : maxPower + " kW";
        items.add(new ParseItem("最大功率(kW)", HexUtil.bytesToHex(body, offset, 2) + " (" + powerStr + ")"));
        offset += 2;

        // 7. SOC限制
        String socStr = body[offset] == 0 ? "不限制" : body[offset] + "%";
        items.add(new ParseItem("SOC限制", HexUtil.bytesToHex(body, offset, 1) + " (" + socStr + ")"));
        offset++;

        // 8. 充电电量限制
        java.math.BigDecimal energyLimit = BcdUtil.binToDecimal4(body, offset);
        String energyStr = energyLimit.equals(java.math.BigDecimal.ZERO) ? "不限制" : energyLimit + " kWh";
        items.add(new ParseItem("电量限制(kWh)", HexUtil.bytesToHex(body, offset, 4) + " (" + energyStr + ")"));
        offset += 4;

        // 9. 鉴权成功标志
        byte authResult = body[offset];
        String authDesc = authResult == 0 ? "失败" : "成功";
        items.add(new ParseItem("鉴权结果", HexUtil.bytesToHex(body, offset, 1) + " (" + authDesc + ")"));
        offset++;

        // 10. 失败原因
        if (authResult == 0) {
            items.add(new ParseItem("失败原因", HexUtil.bytesToHex(body, offset, 1) + " (" + AuthFailReason.describe(body[offset]) + ")"));
        }

        return items;
    }

}

