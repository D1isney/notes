package com.po.context.common.enums;

/**
 * 通用枚举接口
 *
 */
public interface CommonEnum {

    /**
     * 获取枚举code
     *
     * @return {@link Integer }
     */
    Integer getCode();

    /**
     * 获取枚举信息
     *
     * @return {@link String }
     */
    String getMsg();


    String getI18nKey();


}
