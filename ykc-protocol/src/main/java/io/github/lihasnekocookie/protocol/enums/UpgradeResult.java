package io.github.lihasnekocookie.protocol.enums;

/**
 * 远程更新状态 (远程更新应答 0x93)
 */
public enum UpgradeResult implements CodeEnum {
    SUCCESS(0, "成功"),
    SN_ERROR(1, "编号错误"),
    MODEL_MISMATCH(2, "程序与桩型号不符"),
    DOWNLOAD_TIMEOUT(3, "下载更新文件超时");

    private final int code;
    private final String desc;

    UpgradeResult(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static UpgradeResult fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        UpgradeResult e = fromCode(code);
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
