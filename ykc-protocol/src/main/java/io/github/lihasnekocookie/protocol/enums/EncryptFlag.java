package io.github.lihasnekocookie.protocol.enums;

/**
 * 加密标志 (帧头)
 */
public enum EncryptFlag implements CodeEnum {
    NONE(0, "不加密");

    private final int code;
    private final String desc;

    EncryptFlag(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static EncryptFlag fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        return code == 0 ? "不加密" : "AES";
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
