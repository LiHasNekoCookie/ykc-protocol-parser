package io.github.lihasnekocookie.protocol.enums;

/**
 * 远程启机失败原因 (远程启机命令回复 0xA7 / 远程并充启机命令回复 0xA3)
 */
public enum RemoteStartFailReason implements CodeEnum {
    SN_MISMATCH(1, "设备编号不匹配"),
    GUN_CHARGING(2, "枪已在充电"),
    DEVICE_FAULT(3, "设备故障"),
    DEVICE_OFFLINE(4, "设备离线"),
    NOT_PLUGGED(5, "未插枪");

    private final int code;
    private final String desc;

    RemoteStartFailReason(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static RemoteStartFailReason fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        RemoteStartFailReason e = fromCode(code);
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
