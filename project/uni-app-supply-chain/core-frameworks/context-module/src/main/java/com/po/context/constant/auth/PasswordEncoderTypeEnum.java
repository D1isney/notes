package com.po.context.constant.auth;

import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password.Pbkdf2PasswordEncoder;
import org.springframework.security.crypto.scrypt.SCryptPasswordEncoder;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 密码编码器类型枚举类，用于定义不同的密码编码器及其对应的实现。
 *
 * <p>该枚举类提供了四种密码编码器：BCrypt、PBKDF2、SCrypt和Argon2。
 * 每种编码器都有对应的编码器键和实现，方便在系统中进行密码的加密和验证。</p>
 *
 * <p>此外，该枚举类还提供了一个静态的缓存映射，用于快速查找密码编码器的枚举值。</p>
 *
 */
public enum PasswordEncoderTypeEnum {
    /**
     * BCrypt密码编码器。
     *
     * <p>使用BCrypt算法进行密码加密，适用于需要高安全性的场景。</p>
     */
    BCRYPT("bcrypt", new BCryptPasswordEncoder()),
    /**
     * PBKDF2密码编码器。
     *
     * <p>使用PBKDF2算法进行密码加密，适用于需要一定安全性的场景。</p>
     */
    PBKDF2("pbkdf2", Pbkdf2PasswordEncoder.defaultsForSpringSecurity_v5_8()),
    /**
     * SCrypt密码编码器。
     *
     * <p>使用SCrypt算法进行密码加密，适用于需要高安全性的场景。</p>
     */
    SCRYPT("scrypt", SCryptPasswordEncoder.defaultsForSpringSecurity_v5_8()),
    /**
     * Argon2密码编码器。
     *
     * <p>使用Argon2算法进行密码加密，适用于需要高安全性的场景。</p>
     */
    ARGON2("argon2", Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8()),

    NOOP("noOp", NoOpPasswordEncoder.getInstance());

    /**
     * 密码编码器的编码器键。
     */
    private final String encoderKey;
    /**
     * 密码编码器的实现。
     */
    private final PasswordEncoder encoder;

    /**
     * 枚举值的缓存映射。
     *
     * <p>用于存储编码器键到枚举值的映射，提高查找效率。</p>
     */
    private static final Map<String, PasswordEncoderTypeEnum> CACHE;

    static {
        // 构建编码器键到枚举值的映射缓存
        CACHE = Arrays.stream(PasswordEncoderTypeEnum.values()).collect(Collectors.toMap(PasswordEncoderTypeEnum::getEncoderKey, Function.identity()));
    }

    /**
     * 根据编码器键获取对应的枚举值。
     *
     * @param encoderKey 编码器键。
     * @return 返回对应的枚举值，如果未找到则返回null。
     */
    public static PasswordEncoderTypeEnum get(String encoderKey) {
        return CACHE.get(encoderKey);
    }

    /**
     * 构造方法，初始化密码编码器的编码器键和实现。
     *
     * @param encoderKey 密码编码器的编码器键。
     * @param encoder 密码编码器的实现。
     */
    PasswordEncoderTypeEnum(String encoderKey, PasswordEncoder encoder) {
        this.encoderKey = encoderKey;
        this.encoder = encoder;
    }

    /**
     * 获取密码编码器的编码器键。
     *
     * @return 返回密码编码器的编码器键。
     */
    public String getEncoderKey() {
        return encoderKey;
    }

    /**
     * 获取密码编码器的实现。
     *
     * @return 返回密码编码器的实现。
     */
    public PasswordEncoder getEncoder() {
        return encoder;
    }
}