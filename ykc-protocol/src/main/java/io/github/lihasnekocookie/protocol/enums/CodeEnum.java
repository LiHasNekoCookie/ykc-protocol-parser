package io.github.lihasnekocookie.protocol.enums;

/**
 * 编码枚举统一接口：每个枚举常量对应一个字节编码与中文描述。
 */
public interface CodeEnum {

    int getCode();

    String getDesc();

}
