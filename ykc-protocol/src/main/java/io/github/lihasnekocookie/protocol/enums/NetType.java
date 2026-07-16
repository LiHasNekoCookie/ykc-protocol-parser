package io.github.lihasnekocookie.protocol.enums;

/**
 * 网络链接类型 (登录认证)
 */
public enum NetType implements CodeEnum {
    SIM(0, "SIM卡"),
    LAN(1, "LAN"),
    WAN(2, "WAN"),
    OTHER(3, "其他");

    private final int code;
    private final String desc;

    NetType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static NetType fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        NetType e = fromCode(code);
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
