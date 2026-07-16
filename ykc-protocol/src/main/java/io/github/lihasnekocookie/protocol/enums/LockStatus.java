package io.github.lihasnekocookie.protocol.enums;

/**
 * 车位锁状态 (地锁数据上送 0x61)
 */
public enum LockStatus implements CodeEnum {
    NOT_IN_PLACE(0x00, "未到位"),
    LOCKED(0x55, "升锁到位"),
    UNLOCKED(0xFF, "降锁到位");

    private final int code;
    private final String desc;

    LockStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static LockStatus fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        LockStatus e = fromCode(code);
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
