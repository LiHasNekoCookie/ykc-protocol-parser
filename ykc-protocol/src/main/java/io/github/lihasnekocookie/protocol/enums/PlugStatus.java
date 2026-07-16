package io.github.lihasnekocookie.protocol.enums;

/**
 * 是否插枪 (上传实时监测数据 0x13)
 */
public enum PlugStatus implements CodeEnum {
    PLUGGED(1, "是");

    private final int code;
    private final String desc;

    PlugStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static PlugStatus fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        return fromCode(code) != null ? "是" : "否";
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
