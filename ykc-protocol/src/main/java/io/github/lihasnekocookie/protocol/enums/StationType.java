package io.github.lihasnekocookie.protocol.enums;

/**
 * 桩类型 (登录认证: 0=直流桩, 1=交流桩)
 */
public enum StationType implements CodeEnum {
    DC(0, "直流桩"),
    AC(1, "交流桩");

    private final int code;
    private final String desc;

    StationType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static StationType fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        StationType e = fromCode(code);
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
