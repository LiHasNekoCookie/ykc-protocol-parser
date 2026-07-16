package io.github.lihasnekocookie.protocol.enums;

/**
 * 枪是否归位 (上传实时监测数据 0x13)
 */
public enum GunResetStatus implements CodeEnum {
    NO(0, "否"),
    YES(1, "是"),
    UNKNOWN(2, "未知");

    private final int code;
    private final String desc;

    GunResetStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static GunResetStatus fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        GunResetStatus e = fromCode(code);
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
