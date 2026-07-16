package io.github.lihasnekocookie.protocol.enums;

/**
 * 车位状态 (地锁数据上送 0x61)
 */
public enum CarStatus implements CodeEnum {
    EMPTY(0x00, "无车辆"),
    PARKED(0xFF, "停放车辆");

    private final int code;
    private final String desc;

    CarStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static CarStatus fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        CarStatus e = fromCode(code);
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
