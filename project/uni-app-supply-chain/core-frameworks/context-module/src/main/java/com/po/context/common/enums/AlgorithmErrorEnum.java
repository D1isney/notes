package com.po.context.common.enums;

/**
 * 枚举类，表示加密算法中可能遇到的错误类型。
 */
public enum AlgorithmErrorEnum implements CommonEnum{
    /**
     * 加密算法不支持。
     */
    UNSUPPORTED_ALGORITHM(3001, "不支持的加密算法","the.encryption.algorithm.is.not.supported"),

    /**
     * 加密密钥无效。
     */
    INVALID_KEY(3002, "无效的加密密钥","invalid.encryption.key"),

    /**
     * 加密参数错误。
     */
    INVALID_PARAMETER(3003, "加密参数错误","encryption.parameter.error"),

    /**
     * 加密过程中发生错误。
     */
    ENCRYPTION_ERROR(3004, "加密过程中发生错误","an.error.occurred.during.encryption"),

    /**
     * 解密过程中发生错误。
     */
    DECRYPTION_ERROR(3005, "解密过程中发生错误","an.error.occurred.during.decryption"),

    /**
     * 加密数据损坏。
     */
    CORRUPTED_DATA(3006, "加密数据损坏","encrypted.data.corruption"),

    ;

    /**
     * 错误代码。
     */
    private final Integer code;

    /**
     * 错误消息。
     */
    private final String msg;


    private final String i18nKey;


    /**
     * 构造函数。
     *
     * @param code 错误代码
     * @param msg 错误消息
     */
    AlgorithmErrorEnum(Integer code, String msg, String i18nKey) {
        this.code = code;
        this.msg = msg;
        this.i18nKey = i18nKey;
    }

    /**
     * 获取错误代码。
     *
     * @return 错误代码
     */
    @Override
    public Integer getCode() {
        return code;
    }

    /**
     * 获取错误消息。
     *
     * @return 错误消息
     */
    @Override
    public String getMsg() {
        return msg;
    }

    @Override
    public String getI18nKey() {
        return i18nKey;
    }
}