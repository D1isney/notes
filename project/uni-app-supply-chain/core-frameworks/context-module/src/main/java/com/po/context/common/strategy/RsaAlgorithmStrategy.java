package com.po.context.common.strategy;

import com.po.context.common.enums.AlgorithmErrorEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.properties.EncryptProperties;
import com.po.context.common.utils.RSAUtil;
import com.po.context.strategy.encrypt.EncryptStrategy;
import jakarta.annotation.Resource;

import java.security.PrivateKey;
import java.security.PublicKey;

/**
 * RSA加密策略实现类，用于提供RSA算法的加密和解密功能。
 * <p>
 * 该类实现了AlgorithmStrategy接口，使用RSA算法对数据进行加密和解密。
 * 它依赖于AlgorithmProperties中的RSA配置，从中获取公钥和私钥。
 * </p>
 * <p>
 * 加密和解密过程中使用的RSAUtil工具类提供了加载密钥和加解密的具体实现。
 * 如果在加解密过程中遇到无效的密钥，将抛出RRException异常。
 * </p>
 *
 * @see EncryptStrategy
 * @see EncryptProperties
 * @see RSAUtil
 * @see RRException
 * @see AlgorithmErrorEnum
 */
public class RsaAlgorithmStrategy implements EncryptStrategy {

    @Resource
    private EncryptProperties algorithmProperties;

    @Override
    public String encrypt(String data) {
        try {
            // 从配置中获取响应公钥
            PublicKey publicKey = RSAUtil.loadPublicKey(algorithmProperties.getRsa().getResponsePublicKey());
            // 使用公钥加密数据
            return RSAUtil.encrypt(data, publicKey);
        } catch (Exception e) {
            // 加密过程中遇到异常，抛出RRException
            throw new RRException(AlgorithmErrorEnum.INVALID_KEY);
        }
    }

    @Override
    public String decrypt(String data) {
        try {
            // 从配置中获取请求私钥
            PrivateKey privateKey = RSAUtil.loadPrivateKey(algorithmProperties.getRsa().getRequestPrivateKey());
            // 使用私钥解密数据
            return RSAUtil.decrypt(data, privateKey);
        } catch (Exception e) {
            // 解密过程中遇到异常，抛出RRException
            throw new RRException(AlgorithmErrorEnum.INVALID_KEY);
        }
    }
}