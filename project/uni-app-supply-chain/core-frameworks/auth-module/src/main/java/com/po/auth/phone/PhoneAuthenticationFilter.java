package com.po.auth.phone;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import java.io.IOException;
import java.util.Map;

/**
 * 手机号验证过滤器，用于处理手机号登录认证。
 * <p>
 * 此类继承自AbstractAuthenticationProcessingFilter，用于处理特定URL的认证请求。
 * 它从请求中解析手机号和验证码，然后创建一个未认证的PhoneAuthenticationToken，并调用AuthenticationManager进行认证。
 * </p>
 */
public class PhoneAuthenticationFilter extends AbstractAuthenticationProcessingFilter {

    private final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 构造函数，初始化过滤器。
     * <p>
     * 设置认证管理器和请求匹配器，指定登录URL为"/login/phone"，请求方法为POST。
     * </p>
     *
     * @param authenticationManager 认证管理器
     */
    public PhoneAuthenticationFilter(AuthenticationManager authenticationManager) {
        super(new AntPathRequestMatcher("/login/phone", "POST"));
        setAuthenticationManager(authenticationManager);
    }

    /**
     * 尝试进行认证。
     * <p>
     * 从请求中解析手机号和验证码，创建PhoneAuthenticationToken，并调用认证管理器进行认证。
     * </p>
     *
     * @param request  HTTP请求
     * @param response HTTP响应
     * @return 认证对象
     * @throws AuthenticationException 认证异常
     * @throws IOException            IO异常
     */
    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response)
            throws AuthenticationException, IOException {
        // 从请求中解析手机号和验证码
        Map<String, String> loginData = objectMapper.readValue(request.getInputStream(), Map.class);
        String phone = loginData.get("phone");
        String code = loginData.get("verifyCode");
        // 创建未认证的Token
        PhoneAuthenticationToken token = new PhoneAuthenticationToken(phone, code);
        return this.getAuthenticationManager().authenticate(token);
    }

    /**
     * 设置认证成功处理器。
     * <p>
     * 需要在配置中设置认证成功处理器，以便在认证成功时进行相应的处理。
     * </p>
     *
     * @param authenticationSuccessHandler 认证成功处理器
     */
    public void setAuthenticationSuccessHandler(AuthenticationSuccessHandler authenticationSuccessHandler) {
        super.setAuthenticationSuccessHandler(authenticationSuccessHandler);
    }

    /**
     * 设置认证失败处理器。
     * <p>
     * 需要在配置中设置认证失败处理器，以便在认证失败时进行相应的处理。
     * </p>
     *
     * @param authenticationFailureHandler 认证失败处理器
     */
    public void setAuthenticationFailureHandler(AuthenticationFailureHandler authenticationFailureHandler) {
        super.setAuthenticationFailureHandler(authenticationFailureHandler);
    }
}