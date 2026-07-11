package io.github.lihasnekocookie.protocol;

import io.github.lihasnekocookie.common.ParseItem;

import java.util.ArrayList;
import java.util.List;

/**
 * 主入口 - 报文解析器
 * <p>
 * 使用方式:
 * 十六进制字符串解析: ProtocolParser.parse("0x68,0x01,0x95" | "0x680x010x95" | "680195")
 */
public class ProtocolParser {

    /**
     * 从十六进制字符串解析报文，支持多种书写格式
     */
    public static ApduFrame parse(String hexString) {
        byte[] data = hexToBytes(hexString);
        return new ApduFrame(data);
    }

    /**
     * 从字节数组解析报文
     */
    public static ApduFrame parse(byte[] data) {
        return new ApduFrame(data);
    }

    /**
     * 从十六进制字符串解析
     */
    public static ApduFrame parseHex(String hex) {
        String cleaned = normalizeHex(hex);
        if (cleaned.isEmpty()) {
            throw new IllegalArgumentException("报文为空");
        }
        if (cleaned.length() % 2 != 0) {
            throw new IllegalArgumentException("十六进制字符串长度必须为偶数，当前长度: " + cleaned.length());
        }
        byte[] data = new byte[cleaned.length() / 2];
        for (int i = 0; i < data.length; i++) {
            data[i] = (byte) Integer.parseInt(cleaned.substring(i * 2, i * 2 + 2), 16);
        }
        return new ApduFrame(data);
    }

    /**
     * 将十六进制字符串转为字节数组
     */
    public static byte[] hexToBytes(String hexString) {
        String cleaned = normalizeHex(hexString);
        if (cleaned.isEmpty()) {
            throw new IllegalArgumentException("报文为空");
        }
        if (cleaned.length() % 2 != 0) {
            throw new IllegalArgumentException("十六进制字符串长度必须为偶数，当前长度: " + cleaned.length());
        }
        byte[] data = new byte[cleaned.length() / 2];
        for (int i = 0; i < data.length; i++) {
            data[i] = (byte) Integer.parseInt(cleaned.substring(i * 2, i * 2 + 2), 16);
        }
        return data;
    }

    /**
     * 归一化十六进制输入：去除 0x 前缀以及所有非十六进制字符
     */
    private static String normalizeHex(String input) {
        if (input == null) {
            throw new IllegalArgumentException("报文为空");
        }
        String s = input.replaceAll("0[xX]", "");
        s = s.replaceAll("[^0-9a-fA-F]", "");
        return s;
    }

    /**
     * 打印完整的报文解析结果
     */
    public static void printParse(String hexString) {
        try {
            ApduFrame frame = parse(hexString);
            List<ParseItem> headerItems = new ArrayList<>();
            headerItems.add(frame.getHeaderSummary());
            headerItems.add(frame.getCrcSummary());

            ParseItem.print("帧头摘要", headerItems);

            List<ParseItem> bodyItems = frame.parseBody();
            ParseItem.print(frame.getFrameType().getName() + " - " + (frame.getFrameType().isUpstream() ? "(上行)" : "(下行)"), bodyItems);

        } catch (Exception e) {
            System.err.println("解析失败: " + e.getMessage());
        }
    }

    /**
     * 打印完整的报文解析结果 (字节数组)
     */
    public static void printParse(byte[] data) {
        try {
            ApduFrame frame = parse(data);
            List<ParseItem> headerItems = new ArrayList<>();
            headerItems.add(frame.getHeaderSummary());
            headerItems.add(frame.getCrcSummary());

            ParseItem.print("帧头摘要", headerItems);
            System.out.println();

            List<ParseItem> bodyItems = frame.parseBody();
            ParseItem.print(frame.getFrameType().getName() + " - " + (frame.getFrameType().isUpstream() ? "(上行)" : "(下行)"), bodyItems);

        } catch (Exception e) {
            System.err.println("解析失败: " + e.getMessage());
        }
    }

    /**
     * 获取原始报文的十六进制表示
     */
    public static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bytes.length; i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(String.format("0x%02X", bytes[i] & 0xFF));
        }
        return sb.toString();
    }

}
