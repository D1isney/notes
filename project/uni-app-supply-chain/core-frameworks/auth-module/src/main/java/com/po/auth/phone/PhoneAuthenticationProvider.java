package com.po.auth.phone;

import com.po.auth.service.SysUserService;
import com.po.context.constant.CharacterConstants;
import jakarta.annotation.Resource;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * 手机号认证提供者，用于实现自定义的手机号认证逻辑。
 * <p>
 * 此类实现了AuthenticationProvider接口，提供了手机号认证的具体实现。
 * 它通过CustomUserDetailsServiceImpl来加载用户详细信息，并创建PhoneAuthenticationToken进行认证。
 * </p>
 */
public class PhoneAuthenticationProvider implements AuthenticationProvider {

    /**
     * 注入自定义的用户详细信息服务，用于加载用户信息。
     */
    @Resource
    private SysUserService customUserDetailsService;

    /**
     * 认证方法，用于验证手机号和验证码。
     * <p>
     * 从传入的Authentication对象中获取手机号，然后调用CustomUserDetailsServiceImpl的loadUserByPhone方法来加载用户详细信息。
     * 如果用户存在且验证成功，则创建一个新的PhoneAuthenticationToken并返回。
     * </p>
     *
     * @param authentication 认证对象，包含手机号和验证码
     * @return 认证成功的PhoneAuthenticationToken
     * @throws AuthenticationException 如果认证失败，则抛出认证异常
     */
    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String principal = (String) authentication.getPrincipal();
        UserDetails userDetails = customUserDetailsService.loadUserByPhone(principal);
        return new PhoneAuthenticationToken(userDetails, CharacterConstants.EMPTY, userDetails.getAuthorities());
    }

    /**
     * 支持的认证类型。
     * <p>
     * 此方法用于确定当前认证提供者是否支持传入的认证类型。
     * 只有当传入的认证类型是PhoneAuthenticationToken的子类或本身时，才返回true。
     * </p>
     *
     * @param authentication 认证类型
     * @return 如果支持传入的认证类型，则返回true；否则返回false
     */
    @Override
    public boolean supports(Class<?> authentication) {
        return PhoneAuthenticationToken.class.isAssignableFrom(authentication);
    }
}