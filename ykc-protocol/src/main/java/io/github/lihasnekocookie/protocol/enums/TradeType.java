package io.github.lihasnekocookie.protocol.enums;

/**
 * 交易标识 (交易记录 0x3D)
 */
public enum TradeType implements CodeEnum {
    APP(1, "app启动"),
    CARD(2, "卡启动"),
    OFFLINE_CARD(4, "离线卡启动"),
    VIN(5, "vin码启动");

    private final int code;
    private final String desc;

    TradeType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static TradeType fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        TradeType e = fromCode(code);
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
