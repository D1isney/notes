package com.po.context.strategy.encrypt;

/**
 * 加密策略接口，定义了加密和解密的方法。
 * <p>
 * 该接口规定了所有加密策略类必须实现的加密和解密方法。
 * 实现该接口的类需要提供具体的加密算法实现。
 * </p>
 * <p>
 * 该接口的目的是将加密算法的实现与业务逻辑分离，提高代码的可维护性和可扩展性。
 * </p>
 */
public interface EncryptStrategy {

    /**
     * 对数据进行加密。
     *
     * @param data 需要加密的数据
     * @return 加密后的数据
     */
    String encrypt(String data);

    /**
     * 对数据进行解密。
     *
     * @param data 需要解密的数据
     * @return 解密后的数据
     */
    String decrypt(String data);

}