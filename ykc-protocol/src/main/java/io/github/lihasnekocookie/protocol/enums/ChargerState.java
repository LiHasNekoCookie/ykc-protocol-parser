package io.github.lihasnekocookie.protocol.enums;

/**
 * 充电桩状态 (上传实时监测数据 0x13)
 */
public enum ChargerState implements CodeEnum {
    OFFLINE(0, "离线"),
    FAULT(1, "故障"),
    IDLE(2, "空闲"),
    CHARGING(3, "充电");

    private final int code;
    private final String desc;

    ChargerState(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static ChargerState fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        ChargerState e = fromCode(code);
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
