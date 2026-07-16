package io.github.lihasnekocookie.protocol.enums;

/**
 * 运营商 (登录认证)
 */
public enum Carrier implements CodeEnum {
    MOBILE(0, "移动"),
    TELECOM(2, "电信"),
    UNICOM(3, "联通"),
    OTHER(4, "其他");

    private final int code;
    private final String desc;

    Carrier(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static Carrier fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        Carrier e = fromCode(code);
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
