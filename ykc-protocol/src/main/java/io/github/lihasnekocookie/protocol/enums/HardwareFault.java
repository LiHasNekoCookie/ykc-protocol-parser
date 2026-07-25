package io.github.lihasnekocookie.protocol.enums;

/**
 * 硬件故障位域（上传实时监测数据 0x13 第 18 字段：硬件故障，BIN 2 字节）
 * <p>
 * 每一位代表一类故障，置 1 表示故障发生。位编号从 1 开始，与协议文档的 Bit1~Bit13 对应。
 */
public enum HardwareFault implements CodeEnum {

    ESTOP(1, "急停按钮动作故障"),
    NO_RECTIFIER(2, "无可用整流模块"),
    OUTLET_OVERTEMP(3, "出风口温度过高"),
    AC_SURGE(4, "交流防雷故障"),
    DC20_COMM(5, "交直流模块DC20通信中断"),
    FC08_COMM(6, "绝缘检测模块FC08通信中断"),
    METER_COMM(7, "电度表通信中断"),
    CARD_READER_COMM(8, "读卡器通信中断"),
    RC10_COMM(9, "RC10通信中断"),
    FAN_BOARD(10, "风扇调速板故障"),
    DC_FUSE(11, "直流熔断器故障"),
    HV_CONTACTOR(12, "高压接触器故障"),
    DOOR_OPEN(13, "门打开");

    private final int bit;
    private final String desc;

    HardwareFault(int bit, String desc) {
        this.bit = bit;
        this.desc = desc;
    }

    public static HardwareFault fromBit(int bit) {
        for (HardwareFault f : values()) {
            if (f.bit == bit) {
                return f;
            }
        }
        return null;
    }

    /**
     * 根据 16 位故障位域生成描述，多个故障以逗号分隔；无故障时返回“无故障”。
     */
    public static String describe(int bits) {
        StringBuilder sb = new StringBuilder();
        for (HardwareFault f : values()) {
            if ((bits & f.getMask()) != 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(f.desc);
            }
        }
        String desc = sb.length() > 0 ? sb.toString() : "无故障";
        return (bits & 0xFFFF) + " (" + desc + ")";
    }

    /**
     * 位编号（1 表示 Bit1）
     */
    public int getBit() {
        return bit;
    }

    /**
     * 该故障对应的位掩码
     */
    public int getMask() {
        return 1 << (bit - 1);
    }

    @Override
    public int getCode() {
        return bit;
    }

    @Override
    public String getDesc() {
        return desc;
    }
}
