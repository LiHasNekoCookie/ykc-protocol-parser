package io.github.lihasnekocookie.protocol.enums;

/**
 * 启动方式 (充电桩主动申请并充充电 0xA1)
 */
public enum StartMethod implements CodeEnum {
    CARD(1, "刷卡启动"),
    ACCOUNT(2, "帐号启动"),
    VIN(3, "VIN码启动");

    private final int code;
    private final String desc;

    StartMethod(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static StartMethod fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        StartMethod e = fromCode(code);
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
