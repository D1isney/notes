package com.po.context.common.strategy;

import com.po.context.common.enums.AlgorithmErrorEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.properties.EncryptProperties;
import com.po.context.common.utils.AESUtil;
import com.po.context.strategy.encrypt.EncryptStrategy;
import jakarta.annotation.Resource;

/**
 * AES加密策略实现类，用于提供AES算法的加密和解密功能。
 * <p>
 * 该类实现了AlgorithmStrategy接口，使用AES算法对数据进行加密和解密。
 * 它依赖于AlgorithmProperties中的AES配置，从中获取密钥和初始化向量。
 * </p>
 * <p>
 * 加密和解密过程中使用的AESUtil工具类提供了加密和解密的具体实现。
 * 如果在加解密过程中遇到异常，将抛出RRException异常。
 * </p>
 *
 * @see EncryptStrategy
 * @see EncryptProperties
 * @see AESUtil
 * @see RRException
 * @see AlgorithmErrorEnum
 */
public class AesAlgorithmStrategy implements EncryptStrategy {

    @Resource
    private EncryptProperties algorithmProperties;

    @Override
    public String encrypt(String data) {
        try {
            // 使用AESUtil工具类和配置中的密钥及初始化向量加密数据
            return AESUtil.encrypt(data, algorithmProperties.getAes().getIv(), algorithmProperties.getAes().getKey());
        } catch (Exception e) {
            // 加密过程中遇到异常，抛出RRException
            throw new RRException(AlgorithmErrorEnum.ENCRYPTION_ERROR);
        }
    }

    @Override
    public String decrypt(String data) {
        try {
            // 使用AESUtil工具类和配置中的密钥及初始化向量解密数据
            return AESUtil.decrypt(data, algorithmProperties.getAes().getIv(), algorithmProperties.getAes().getKey());
        } catch (Exception e) {
            // 解密过程中遇到异常，抛出RRException
            throw new RRException(AlgorithmErrorEnum.DECRYPTION_ERROR);
        }
    }
}