package com.po.context.communication.plc;

import com.po.context.constant.communication.VarianleDataEnum;

/**
 * 用于描述数据节点。
 * 只支持:
 * long double int float short char byte boolean 的基本类型的读取。以及对应数组的读取。
 * 如果需要读取String 类型的字符串,可以读取byte数组，然后根据字符编码自行转换为字符串。
 *
 *
 *
 */
public interface Node {


    int DEFAULT_WRITE_ORDER = 0;

    String plcId();

    /**
     * 地址
     * @return
     */
    String address();
    /**
     * 展示名
     * @return
     */
    String displayName();

    /**
     * 数据类型
     * @return
     */
    VarianleDataEnum type();


    /**
     * 与 length() 搭配使用。
     * @return
     */
    boolean isArray();


    /**
     * 读取数据的数组长度。
     * @return
     */
    int length();


    /**
     * 写入顺序
     * 值越小,越先写入。
     * 有一些值触发值,需要在最后写入。
     *
     * @return
     */
    int writeOrder();


    /**
     * 读取到的值
     * @return
     */
    Object value();


    void setValue(Object value);


    /**
     * 分组
     * @return
     */
    int group();

}
