package io.github.lihasnekocookie.protocol.enums;

/**
 * 二维码码制 (二维码设置 0x5B)
 */
public enum QrcodeType implements CodeEnum {
    QR(0, "QR码"),
    HANXIN(1, "汉信码"),
    PDF417(2, "PDF417"),
    DATA_MATRIX(3, "Data Matrix");

    private final int code;
    private final String desc;

    QrcodeType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static QrcodeType fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        QrcodeType e = fromCode(code);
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
