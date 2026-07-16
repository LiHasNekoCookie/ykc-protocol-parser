package io.github.lihasnekocookie.protocol.enums;

/**
 * 故障类型 (设备故障上送/设备故障复位上送)
 */
public enum FaultType implements CodeEnum {
    VEHICLE(1, "车故障"),
    VEHICLE_CHARGER(2, "车桩交互故障"),
    CHARGER_PLATFORM(3, "桩/平台故障"),
    CHARGER(4, "桩故障"),
    CUSTOM(5, "自定义故障");

    private final int code;
    private final String desc;

    FaultType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static FaultType fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        FaultType e = fromCode(code);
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
