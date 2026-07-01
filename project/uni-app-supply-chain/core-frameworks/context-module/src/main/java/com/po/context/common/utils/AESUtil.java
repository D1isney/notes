package com.po.context.common.utils;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * AES工具类，提供AES加密和解密的方法。
 * <p>
 * 该类提供了一系列AES加密和解密的静态方法，包括生成随机密钥和初始化向量、
 * 从Base64字符串中获取密钥和初始化向量、将密钥和初始化向量转换为Base64字符串、
 * 以及加密和解密方法。
 * </p>
 * <p>
 * 所有加密和解密操作都使用AES/CBC/PKCS5Padding算法。
 * </p>
 *
 * @see SecretKey
 * @see Cipher
 * @see IvParameterSpec
 */
public class AESUtil {

    /**
     * AES密钥大小。
     */
    private static final int KEY_SIZE = 256;
    /**
     * AES算法。
     */
    private static final String ALGORITHM = "AES/CBC/PKCS5Padding";

    /**
     * 生成随机AES密钥。
     *
     * @return 生成的密钥
     */
    public static SecretKey generateRandomKey(){
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(KEY_SIZE, new SecureRandom());
            return keyGenerator.generateKey();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * 生成随机IV（初始化向量）。
     *
     * @return 生成的IV
     */
    public static byte[] generateRandomIv() {
        byte[] iv = new byte[16]; // AES块大小为16字节
        new SecureRandom().nextBytes(iv);
        return iv;
    }

    /**
     * 从Base64字符串中获取SecretKey。
     *
     * @param base64Key Base64编码的密钥字符串
     * @return 解码后的密钥
     */
    public static SecretKey getKeyFromBase64(String base64Key) {
        byte[] decodedKey = Base64.getDecoder().decode(base64Key);
        return new SecretKeySpec(decodedKey, 0, decodedKey.length, "AES");
    }

    /**
     * 从Base64字符串中获取IV。
     *
     * @param base64Iv Base64编码的IV字符串
     * @return 解码后的IV
     */
    public static byte[] getIvFromBase64(String base64Iv) {
        return Base64.getDecoder().decode(base64Iv);
    }

    /**
     * 将SecretKey转换为Base64字符串。
     *
     * @return Base64编码的密钥字符串
     */
    public static String getKeyStr() {
        SecretKey secretKey = generateRandomKey();
        return Base64.getEncoder().encodeToString(secretKey.getEncoded());
    }

    /**
     * 将IV转换为Base64字符串。
     *
     * @return Base64编码的IV字符串
     */
    public static String getIvStr() {
        return Base64.getEncoder().encodeToString(generateRandomIv());
    }

    /**
     * 加密方法。
     *
     * @param plaintext 明文
     * @param iv IV
     * @param key 密钥
     * @return 加密后的字符串
     * @throws Exception 加密过程中的异常
     */
    public static String encrypt(String plaintext, String iv, String key) throws Exception {
        SecretKey secretKey = getKeyFromBase64(key);
        byte[] bytes = getIvFromBase64(iv);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        IvParameterSpec ivSpec = new IvParameterSpec(bytes);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, ivSpec);
        byte[] encrypted = cipher.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encrypted);
    }

    /**
     * 解密方法。
     *
     * @param ciphertext 密文
     * @param iv IV
     * @param key 密钥
     * @return 解密后的字符串
     * @throws Exception 解密过程中的异常
     */
    public static String decrypt(String ciphertext, String iv, String key) throws Exception {
        SecretKey secretKey = getKeyFromBase64(key);
        byte[] bytes = getIvFromBase64(iv);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        IvParameterSpec ivSpec = new IvParameterSpec(bytes);
        cipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec);
        byte[] decoded = Base64.getDecoder().decode(ciphertext);
        byte[] decrypted = cipher.doFinal(decoded);
        return new String(decrypted, StandardCharsets.UTF_8);
    }

    public static void main(String[] args) {
        try {
            String keyStr = getKeyStr();
            String ivStr = getIvStr();
            System.out.println("---------aes的密钥----------");
            System.out.println(keyStr);
            System.out.println("-------------------");
            System.out.println(ivStr);
            System.out.println("---------aes的iv向量----------");


            String key = "8GbPOrzektmJWMFUtcdRGDQsC2kGtQ8wQigAnvhgeAs=";
            String iv = "bxDloSlWIJjs2YuBP1VrzA==";
            // 原始文本
            String originalText = "这是一个需要加密的长文本示例，可以是任意长的字符串。";

            // 加密
            String encryptedText = encrypt(originalText,iv,key);
            System.out.println("Encrypted Text: " + encryptedText);

            // 解密
            String decryptedText = decrypt(encryptedText,iv,key);
            System.out.println("Decrypted Text: " + decryptedText);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}