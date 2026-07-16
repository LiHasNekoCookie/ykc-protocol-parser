package io.github.lihasnekocookie.protocol.enums;

/**
 * 交易记录召唤失败原因 (交易记录召唤确认 0x4C)
 */
public enum TransactionCallFailReason implements CodeEnum {
    RECORD_NOT_EXIST(1, "交易记录不存在"),
    CALL_CHARGING(2, "召唤交易正在充电中");

    private final int code;
    private final String desc;

    TransactionCallFailReason(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static TransactionCallFailReason fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        TransactionCallFailReason e = fromCode(code);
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
