package io.github.lihasnekocookie.protocol.enums;

/**
 * 日志召唤失败原因 (日志召唤应答 0x97)
 */
public enum LogReason implements CodeEnum {
    NONE(0, "无"),
    NO_DATA(1, "无数据"),
    TOO_LARGE(2, "数据过大上传失败");

    private final int code;
    private final String desc;

    LogReason(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static LogReason fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        LogReason e = fromCode(code);
        return e != null ? e.desc : "数据过大上传失败";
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
