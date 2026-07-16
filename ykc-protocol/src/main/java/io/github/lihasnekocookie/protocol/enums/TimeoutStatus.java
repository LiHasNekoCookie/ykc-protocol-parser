package io.github.lihasnekocookie.protocol.enums;

/**
 * 报文超时状态 (错误报文 0x1B)
 */
public enum TimeoutStatus implements CodeEnum {
    NORMAL(0, "正常"),
    TIMEOUT(1, "超时"),
    UNTRUSTED(2, "不可信状态");

    private final int code;
    private final String desc;

    TimeoutStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static TimeoutStatus fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        TimeoutStatus e = fromCode(code);
        return e != null ? e.desc : "未知(0x" + Integer.toHexString(code) + ")";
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
