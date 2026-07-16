package io.github.lihasnekocookie.protocol.enums;

/**
 * 烟感状态 (上传实时监测数据 0x13)
 */
public enum SmokeStatus implements CodeEnum {
    START(1, "启动"),
    IDLE(2, "空闲"),
    ALARM(3, "报警"),
    FAULT(4, "故障");

    private final int code;
    private final String desc;

    SmokeStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static SmokeStatus fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        SmokeStatus e = fromCode(code);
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
