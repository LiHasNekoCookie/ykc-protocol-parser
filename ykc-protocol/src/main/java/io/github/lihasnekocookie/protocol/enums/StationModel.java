package io.github.lihasnekocookie.protocol.enums;

/**
 * 桩型号 (远程更新: 1=直流, 2=交流)
 */
public enum StationModel implements CodeEnum {
    DC(1, "直流"),
    AC(2, "交流");

    private final int code;
    private final String desc;

    StationModel(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static StationModel fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        StationModel e = fromCode(code);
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
