package io.github.lihasnekocookie.protocol.enums;

/**
 * 地锁报警状态 (地锁数据上送 0x61)
 */
public enum AlarmStatus implements CodeEnum {
    NORMAL(0x00, "正常无报警"),
    ARM_BROKEN(0xFF, "待机状态摇臂破坏"),
    LIFT_ERR(0x55, "摇臂升降异常");

    private final int code;
    private final String desc;

    AlarmStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static AlarmStatus fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        AlarmStatus e = fromCode(code);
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
