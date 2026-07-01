package com.po.auth.phone;

import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

/**
 * 手机号认证Token，用于Spring Security认证过程。
 * <p>
 * 此类继承自AbstractAuthenticationToken，用于在认证过程中表示手机号和验证码。
 * 它包含两个构造函数，一个用于未认证的情况，另一个用于已认证的情况。
 * </p>
 */
public class PhoneAuthenticationToken extends AbstractAuthenticationToken {

    /**
     * 手机号，作为身份的主体。
     */
    private final Object principal;

    /**
     * 验证码，作为身份的凭证。
     */
    private final Object credentials;

    /**
     * 未认证时调用的构造函数。
     * <p>
     * 初始化一个未认证的Token，设置主体和凭证，并标记为未认证。
     * </p>
     *
     * @param principal 手机号
     * @param credentials 验证码
     */
    public PhoneAuthenticationToken(Object principal, Object credentials) {
        super(null);
        this.principal = principal;
        this.credentials = credentials;
        setAuthenticated(false);
    }

    /**
     * 已认证时调用的构造函数。
     * <p>
     * 初始化一个已认证的Token，设置主体、凭证和权限，并标记为已认证。
     * </p>
     *
     * @param principal 手机号
     * @param credentials 验证码
     * @param authorities 权限集合
     */
    public PhoneAuthenticationToken(Object principal, Object credentials,
                                    Collection<? extends GrantedAuthority> authorities) {
        super(authorities);
        this.principal = principal;
        this.credentials = credentials;
        setAuthenticated(true);
    }

    /**
     * 获取凭证，即验证码。
     *
     * @return 验证码
     */
    @Override
    public Object getCredentials() {
        return credentials;
    }

    /**
     * 获取主体，即手机号。
     *
     * @return 手机号
     */
    @Override
    public Object getPrincipal() {
        return principal;
    }
}