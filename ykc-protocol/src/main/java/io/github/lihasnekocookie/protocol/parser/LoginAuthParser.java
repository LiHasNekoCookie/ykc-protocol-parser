package io.github.lihasnekocookie.protocol.parser;

import io.github.lihasnekocookie.common.BcdUtil;
import io.github.lihasnekocookie.common.HexUtil;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.enums.Carrier;
import io.github.lihasnekocookie.protocol.enums.NetType;
import io.github.lihasnekocookie.protocol.enums.StationType;

import java.util.ArrayList;
import java.util.List;

/**
 * 6.1 充电桩登录认证 (0x01) 解析器
 */
public class LoginAuthParser {

    public static List<ParseItem> parse(byte[] body) {
        List<ParseItem> items = new ArrayList<>();
        if (body.length < 60) {
            items.add(new ParseItem("消息体(原始)", HexUtil.bytesToHex(body)));
            return items;
        }

        int offset = 0;

        // 1. 桩编码 BCD 7字节
        String stationCode = BcdUtil.bcdToString(body, offset, 7);
        items.add(new ParseItem("桩编码", stationCode));
        offset += 7;

        // 2. 桩类型 BIN 1字节
        items.add(new ParseItem("桩类型", HexUtil.bytesToHex(body, offset, 1) + " (" + StationType.describe(body[offset]) + ")"));
        offset++;

        // 3. 充电枪数量 BIN 1字节
        items.add(new ParseItem("充电枪数量", String.valueOf(body[offset] & 0xFF)));
        offset++;

        // 4. 通信协议版本 BIN 3字节
        items.add(new ParseItem("通信协议版本",
                String.format("%d.%d.%d", body[offset] & 0xFF, body[offset + 1] & 0xFF, body[offset + 2] & 0xFF)));
        offset += 3;

        // 5. 程序版本 ASCII 8字节
        items.add(new ParseItem("程序版本", new String(body, offset, 8).trim()));
        offset += 8;

        // 6. 网络链接类型 BIN 1字节
        items.add(new ParseItem("网络链接类型", HexUtil.bytesToHex(body, offset, 1) + " (" + NetType.describe(body[offset]) + ")"));
        offset++;

        // 7. Sim卡 BCD 10字节
        items.add(new ParseItem("Sim卡号", BcdUtil.bcdToString(body, offset, 10)));
        offset += 10;

        // 8. 运营商 BIN 1字节
        items.add(new ParseItem("运营商", HexUtil.bytesToHex(body, offset, 1) + " (" + Carrier.describe(body[offset]) + ")"));
        offset++;

        // 9. Token BCD 7字节
        items.add(new ParseItem("Token", BcdUtil.bcdToString(body, offset, 7)));
        offset += 7;

        // 10. 手机号码 ASCII 11字节
        items.add(new ParseItem("手机号码", new String(body, offset, 11).trim()));
        offset += 11;

        // 11. 支持网络制式 BIN 1字节
        items.add(new ParseItem("支持网络制式", formatBitMask(body[offset], new String[]{"2G", "3G", "4G", "5G"})));
        offset++;

        // 12. 当前网络制式 BIN 1字节
        items.add(new ParseItem("当前网络制式", formatBitMask(body[offset], new String[]{"2G", "3G", "4G", "5G"})));
        offset++;

        // 13. 经度 BIN 4字节
        long longitudeRaw = BcdUtil.binToInt32(body, offset);
        double longitude = (longitudeRaw - 180000000) / 1000000.0;
        items.add(new ParseItem("经度", String.format("%.6f°", longitude)));
        offset += 4;

        // 14. 纬度 BIN 4字节
        long latitudeRaw = BcdUtil.binToInt32(body, offset);
        double latitude = (latitudeRaw - 90000000) / 1000000.0;
        items.add(new ParseItem("纬度", String.format("%.6f°", latitude)));
        offset += 4;

        return items;
    }

    private static String formatBitMask(byte b, String[] labels) {
        int val = b & 0xFF;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < labels.length; i++) {
            if ((val & (1 << i)) != 0) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(labels[i]);
            }
        }
        return sb.length() > 0 ? sb.toString() : "无";
    }

}

