package io.github.lihasnekocookie.protocol.enums;

/**
 * 执行控制 (远程重启/远程更新)
 */
public enum ExecControl implements CodeEnum {
    IMMEDIATE(1, "立即执行"),
    IDLE(2, "空闲执行");

    private final int code;
    private final String desc;

    ExecControl(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static ExecControl fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        ExecControl e = fromCode(code);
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
