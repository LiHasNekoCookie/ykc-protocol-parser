package io.github.lihasnekocookie.protocol.enums;

/**
 * BMS 电池类型 (充电握手/充电机启动完成)
 */
public enum BatteryType implements CodeEnum {
    LEAD_ACID(1, "铅酸电池"),
    NICKEL_HYDROGEN(2, "氢电池"),
    LFP(3, "磷酸铁锂电池"),
    LMO(4, "锰酸锂电池"),
    LCO(5, "钴酸锂电池"),
    NCM(6, "三元材料电池"),
    LIP(7, "聚合物锂离子电池"),
    LTO(8, "钛酸锂电池"),
    OTHER(0xFF, "其他");

    private final int code;
    private final String desc;

    BatteryType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static BatteryType fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        BatteryType e = fromCode(code);
        return e != null ? e.desc : "未知";
    }

    @Override
    public int getCode() {
        return code;
    }

    @Override
    public String getDesc() {
        return desc;
    }
}
