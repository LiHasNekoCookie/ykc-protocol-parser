package io.github.lihasnekocookie.protocol.enums;

/**
 * 编码枚举查找辅助类
 */
public final class CodeEnums {

    private CodeEnums() {
    }

    /**
     * 根据编码从枚举数组中查找对应常量
     */
    public static <T extends CodeEnum> T fromCode(T[] values, int code) {
        for (T t : values) {
            if (t.getCode() == code) {
                return t;
            }
        }
        return null;
    }

}
