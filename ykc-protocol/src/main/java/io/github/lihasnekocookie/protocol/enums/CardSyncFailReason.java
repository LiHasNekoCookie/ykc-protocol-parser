package io.github.lihasnekocookie.protocol.enums;

/**
 * 离线卡数据同步失败原因 (离线卡数据同步应答 0x43)
 */
public enum CardSyncFailReason implements CodeEnum {
    CARD_FORMAT_ERR(1, "卡号格式错误"),
    STORAGE_FULL(2, "储存空间不足");

    private final int code;
    private final String desc;

    CardSyncFailReason(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static CardSyncFailReason fromCode(int code) {
        return CodeEnums.fromCode(values(), code);
    }

    public static String describe(int code) {
        CardSyncFailReason e = fromCode(code);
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
