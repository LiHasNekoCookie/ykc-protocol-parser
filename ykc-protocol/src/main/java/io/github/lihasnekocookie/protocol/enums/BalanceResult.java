package io.github.lihasnekocookie.protocol.enums;

/**
 * 余额修改结果 (余额更新应答 0x41)
 */
public enum BalanceResult implements CodeEnum {
    SUCCESS(0, "修改成功"),
    SN_ERROR(1, "设备编号错误"),
    CARD_ERROR(2, "卡号错误");

    private final int code;
    private final String desc;

    BalanceResult(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static BalanceResult fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        BalanceResult e = fromCode(code);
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
