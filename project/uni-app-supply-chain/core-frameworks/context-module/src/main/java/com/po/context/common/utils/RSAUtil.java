package com.po.context.common.utils;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Map;

/**
 * RSA加密工具类，提供RSA加密解密功能。
 * <p>
 * 此类实现了RSA算法的密钥生成、数据加密和解密功能。支持分段加密和解密，以适应大数据处理。
 * </p>
 */
public class RSAUtil {

    /**
     * 单次加密块大小，2048位密钥时为245字节。
     */
    private static final int MAX_ENCRYPT_BLOCK = 245;

    /**
     * 单次解密块大小，2048位密钥时为256字节。
     */
    private static final int MAX_DECRYPT_BLOCK = 256;

    /**
     * 生成密钥对。
     * <p>
     * 此方法生成一对RSA密钥，包括公钥和私钥。
     * </p>
     *
     * @param keySize 密钥大小，例如2048
     * @return KeyPair对象，包括公钥和私钥
     * @throws NoSuchAlgorithmException 如果没有指定算法的提供者
     */
    public static KeyPair generateKeyPair(int keySize) throws NoSuchAlgorithmException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        keyPairGenerator.initialize(keySize);
        return keyPairGenerator.generateKeyPair();
    }

    /**
     * 生成密钥对并返回Base64编码的字符串形式。
     * <p>
     * 此方法生成一对RSA密钥，并将公钥和私钥转换为Base64编码的字符串形式。
     * </p>
     *
     * @return 包含公钥和私钥的Map对象
     * @throws NoSuchAlgorithmException 如果没有指定算法的提供者
     */
    public static Map<String, String> getKeyPairs() throws NoSuchAlgorithmException {
        KeyPair keyPair = RSAUtil.generateKeyPair(2048);
        String publicKeyString = Base64.getEncoder().encodeToString(keyPair.getPublic().getEncoded());
        String privateKeyString = Base64.getEncoder().encodeToString(keyPair.getPrivate().getEncoded());
        return Map.of("publicKey", publicKeyString, "privateKey", privateKeyString);
    }

    /**
     * 从Base64编码的字符串加载公钥。
     * <p>
     * 此方法将Base64编码的字符串转换为公钥对象。
     * </p>
     *
     * @param base64PublicKey Base64编码的公钥字符串
     * @return 公钥对象
     * @throws Exception 如果加载公钥失败
     */
    public static PublicKey loadPublicKey(String base64PublicKey) throws Exception {
        byte[] keyBytes = Base64.getDecoder().decode(base64PublicKey);
        X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePublic(spec);
    }

    /**
     * 从Base64编码的字符串加载私钥。
     * <p>
     * 此方法将Base64编码的字符串转换为私钥对象。
     * </p>
     *
     * @param base64PrivateKey Base64编码的私钥字符串
     * @return 私钥对象
     * @throws Exception 如果加载私钥失败
     */
    public static PrivateKey loadPrivateKey(String base64PrivateKey) throws Exception {
        byte[] keyBytes = Base64.getDecoder().decode(base64PrivateKey);
        PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePrivate(spec);
    }

    /**
     * 分段加密。
     * <p>
     * 此方法将数据分段加密，每段大小不超过{@link #MAX_ENCRYPT_BLOCK}。
     * </p>
     *
     * @param data 要加密的数据
     * @param publicKey 公钥
     * @return 加密后的数据，Base64编码
     * @throws Exception 如果加密失败
     */
    public static String encrypt(String data, PublicKey publicKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] dataBytes = data.getBytes(StandardCharsets.UTF_8);
        int inputLen = dataBytes.length;
        int offset = 0;
        byte[] encryptedData = new byte[0];

        // 分段加密
        while (inputLen - offset > 0) {
            byte[] cache;
            if (inputLen - offset > MAX_ENCRYPT_BLOCK) {
                cache = cipher.doFinal(dataBytes, offset, MAX_ENCRYPT_BLOCK);
            } else {
                cache = cipher.doFinal(dataBytes, offset, inputLen - offset);
            }
            encryptedData = concat(encryptedData, cache);
            offset += MAX_ENCRYPT_BLOCK;
        }

        return Base64.getEncoder().encodeToString(encryptedData);
    }

    /**
     * 分段解密。
     * <p>
     * 此方法将数据分段解密，每段大小不超过{@link #MAX_DECRYPT_BLOCK}。
     * </p>
     *
     * @param encryptedData 要解密的数据，Base64编码
     * @param privateKey 私钥
     * @return 解密后的明文
     * @throws Exception 如果解密失败
     */
    public static String decrypt(String encryptedData, PrivateKey privateKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] encryptedBytes = Base64.getDecoder().decode(encryptedData);
        int inputLen = encryptedBytes.length;
        int offset = 0;
        byte[] decryptedData = new byte[0];

        // 分段解密
        while (inputLen - offset > 0) {
            byte[] cache;
            if (inputLen - offset > MAX_DECRYPT_BLOCK) {
                cache = cipher.doFinal(encryptedBytes, offset, MAX_DECRYPT_BLOCK);
            } else {
                cache = cipher.doFinal(encryptedBytes, offset, inputLen - offset);
            }
            decryptedData = concat(decryptedData, cache);
            offset += MAX_DECRYPT_BLOCK;
        }

        return new String(decryptedData, StandardCharsets.UTF_8);
    }

    /**
     * 拼接两个字节数组。
     * <p>
     * 此方法将两个字节数组拼接成一个新的字节数组。
     * </p>
     *
     * @param a 字节数组1
     * @param b 字节数组2
     * @return 拼接后的字节数组
     */
    private static byte[] concat(byte[] a, byte[] b) {
        byte[] result = new byte[a.length + b.length];
        System.arraycopy(a, 0, result, 0, a.length);
        System.arraycopy(b, 0, result, a.length, b.length);
        return result;
    }

    /**
     * 主方法，用于测试RSA加密解密功能。
     * <p>
     * 此方法生成一对密钥，然后加密和解密一段数据，打印加密和解密结果。
     * </p>
     */
    public static void main(String[] args) {
        try {
            Map<String, String> keyPairs = getKeyPairs();
            String publicKeyString = keyPairs.get("publicKey");
            String privateKeyString = keyPairs.get("privateKey");
            System.out.println("---------------rsa公钥------------------");
            System.out.println(publicKeyString);
            System.out.println("---------------rsa私钥------------------");
            System.out.println(privateKeyString);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}