package io.github.lihasnekocookie.protocol.enums;

/**
 * 远程停机失败原因 (远程停机命令回复 0x35)
 */
public enum RemoteStopFailReason implements CodeEnum {
    SN_MISMATCH(1, "设备编号不匹配"),
    GUN_NOT_CHARGING(2, "枪未处于充电状态"),
    OTHER(3, "其他");

    private final int code;
    private final String desc;

    RemoteStopFailReason(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static RemoteStopFailReason fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        RemoteStopFailReason e = fromCode(code);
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
