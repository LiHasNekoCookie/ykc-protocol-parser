package io.github.lihasnekocookie.common;

/**
 * CRC16 校验工具类
 * 云快充 V2.0 协议 CRC 校验。
 */
public class CrcUtil {

    private static final int POLYNOMIAL = 0xA001;

    public static short crc16(byte[] data) {
        return crc16(data, 0, data.length);
    }

    /**
     * 计算 CRC16
     *
     * @param data   待计算的数据
     * @param offset 起始偏移
     * @param len    数据长度
     * @return CRC16 值
     */
    public static short crc16(byte[] data, int offset, int len) {
        int crc = 0xFFFF;
        for (int i = 0; i < len; i++) {
            crc ^= (data[offset + i] & 0xFF);
            for (int bit = 0; bit < 8; bit++) {
                if ((crc & 0x0001) != 0) {
                    crc = (crc >> 1) ^ POLYNOMIAL;
                } else {
                    crc >>= 1;
                }
            }
        }
        return (short) (crc & 0xFFFF);
    }

    /**
     * 验证 CRC16
     * CRC 位于帧末尾 2 字节，低字节在前、高字节在后
     * 计算范围: 从序列号域(offset 3)到数据域(CRC 之前)。
     */
    public static boolean verifyCrc(byte[] frame) {
        if (frame.length < 5) {
            return false;
        }
        int crcStart = frame.length - 2;
        // 报文低字节在前: frame[crcStart] 为低字节, frame[crcStart+1] 为高字节
        short expected = (short) (((frame[crcStart + 1] & 0xFF) << 8) | (frame[crcStart] & 0xFF));
        // 协议规定 CRC 范围: 从序列号域(offset 3)到数据域(CRC前)
        short actual = crc16(frame, 3, crcStart - 3);
        return expected == actual;
    }

}
