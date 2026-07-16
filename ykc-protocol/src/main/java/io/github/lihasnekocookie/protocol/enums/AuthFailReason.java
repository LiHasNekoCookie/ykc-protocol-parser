package io.github.lihasnekocookie.protocol.enums;

/**
 * 鉴权失败原因 (确认启动充电 0xA6 / 确认并充启动 0xA2)
 */
public enum AuthFailReason implements CodeEnum {
    ACCOUNT_NOT_EXIST(1, "账户不存在"),
    ACCOUNT_FROZEN(2, "账户冻结"),
    INSUFFICIENT_BALANCE(3, "账户余额不足"),
    UNSETTLED_RECORD(4, "该卡存在未结账记录"),
    CHARGER_STOPPED(5, "桩停用"),
    ACCOUNT_NOT_ALLOWED(6, "该账户不能在此桩上充电"),
    WRONG_PASSWORD(7, "密码错误"),
    STATION_CAPACITY_LACK(8, "电站电容不足"),
    VIN_NOT_EXIST(9, "系统中vin码不存在"),
    CHARGER_UNSETTLED(10, "该桩存在未结账记录"),
    CARD_SWIPE_UNSUPPORTED(11, "该桩不支持刷卡");

    private final int code;
    private final String desc;

    AuthFailReason(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static AuthFailReason fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        AuthFailReason e = fromCode(code);
        return e != null ? e.desc : "未知原因(0x" + Integer.toHexString(code) + ")";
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
