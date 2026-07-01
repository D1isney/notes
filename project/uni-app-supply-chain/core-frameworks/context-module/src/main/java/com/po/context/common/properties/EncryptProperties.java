package com.po.context.common.properties;

/**
 * 加密配置属性类，用于存储加密相关的配置。
 * <p>
 * 该类通过@ConfigurationProperties注解与application.properties或application.yml文件中的encrypt前缀相关联，
 * 用于自动绑定配置文件中的属性到该类的字段。
 * </p>
 * <p>
 * 该类包含加密启用标志、加密算法类型以及RSA和AES两种加密方式的特定配置。
 * </p>
 */
public class EncryptProperties {
    /**
     * 加密是否启用。
     */
    private boolean enable;

    /**
     * 使用的加密算法类型。
     */
    private String algorithm;

    /**
     * RSA加密配置。
     */
    private RsaConfig rsa;

    /**
     * AES加密配置。
     */
    private AesConfig aes;

    /**
     * AES配置内部类。
     * <p>
     * 包含AES加密所需的密钥和初始化向量。
     * </p>
     */
    public static class AesConfig {
        /**
         * AES密钥。
         */
        private String key;
        /**
         * AES初始化向量。
         */
        private String iv;

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getIv() {
            return iv;
        }

        public void setIv(String iv) {
            this.iv = iv;
        }
    }

    /**
     * RSA配置内部类。
     * <p>
     * 包含RSA加密所需的公钥和私钥。
     * </p>
     */
    public static class RsaConfig {
        /**
         * 请求加密使用的公钥。
         */
        private String requestPublicKey;
        /**
         * 请求加密使用的私钥。
         */
        private String requestPrivateKey;
        /**
         * 响应加密使用的公钥。
         */
        private String responsePublicKey;
        /**
         * 响应加密使用的私钥。
         */
        private String responsePrivateKey;

        public String getRequestPublicKey() {
            return requestPublicKey;
        }

        public void setRequestPublicKey(String requestPublicKey) {
            this.requestPublicKey = requestPublicKey;
        }

        public String getRequestPrivateKey() {
            return requestPrivateKey;
        }

        public void setRequestPrivateKey(String requestPrivateKey) {
            this.requestPrivateKey = requestPrivateKey;
        }

        public String getResponsePublicKey() {
            return responsePublicKey;
        }

        public void setResponsePublicKey(String responsePublicKey) {
            this.responsePublicKey = responsePublicKey;
        }

        public String getResponsePrivateKey() {
            return responsePrivateKey;
        }

        public void setResponsePrivateKey(String responsePrivateKey) {
            this.responsePrivateKey = responsePrivateKey;
        }
    }

    /**
     * 获取加密是否启用。
     *
     * @return 加密是否启用
     */
    public boolean isEnable() {
        return enable;
    }

    /**
     * 设置加密是否启用。
     *
     * @param enable 加密是否启用
     */
    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    /**
     * 获取使用的加密算法类型。
     *
     * @return 加密算法类型
     */
    public String getAlgorithm() {
        return algorithm;
    }

    /**
     * 设置使用的加密算法类型。
     *
     * @param algorithm 加密算法类型
     */
    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    /**
     * 获取RSA加密配置。
     *
     * @return RSA加密配置
     */
    public RsaConfig getRsa() {
        return rsa;
    }

    /**
     * 设置RSA加密配置。
     *
     * @param rsa RSA加密配置
     */
    public void setRsa(RsaConfig rsa) {
        this.rsa = rsa;
    }

    /**
     * 获取AES加密配置。
     *
     * @return AES加密配置
     */
    public AesConfig getAes() {
        return aes;
    }

    /**
     * 设置AES加密配置。
     *
     * @param aes AES加密配置
     */
    public void setAes(AesConfig aes) {
        this.aes = aes;
    }
}