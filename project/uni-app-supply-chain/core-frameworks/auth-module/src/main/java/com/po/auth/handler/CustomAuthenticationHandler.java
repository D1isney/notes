package com.po.auth.handler;

import com.po.context.common.enums.CommonEnum;
import com.po.context.constant.auth.LoginErrorEnum;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

/**
 * 认证异常处理类，用于处理认证过程中出现的异常情况。
 *
 * <p>当认证过程中出现异常时，该处理类会根据不同的异常类型返回相应的错误信息。</p>
 *
 */
public class CustomAuthenticationHandler implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException e) {
        // 获取响应状态码
        int status = response.getStatus();
        // 默认错误枚举
        CommonEnum commonEnum = ResultEnum.REQUEST_ERROR;
        // 根据响应状态码和异常类型设置相应的错误枚举
        if (status == HttpServletResponse.SC_NOT_FOUND) {
            // 访问路径不存在
            commonEnum = ResultEnum.PATH_NOT_EXIST_ERROR;
        } else {
            if (e instanceof AccountExpiredException) {
                commonEnum = LoginErrorEnum.ACCOUNT_EXPIRED_ERROR;
            } else if (e instanceof BadCredentialsException) {
                commonEnum = LoginErrorEnum.USER_NAME_OR_PASSWORD_ERROR;
            } else if (e instanceof CredentialsExpiredException) {
                commonEnum = LoginErrorEnum.PASSWORD_EXPIRED_ERROR;
            } else if (e instanceof DisabledException) {
                commonEnum = LoginErrorEnum.ACCOUNT_DISABLED_ERROR;
            } else if (e instanceof LockedException) {
                commonEnum = LoginErrorEnum.ACCOUNT_LOCKED_ERROR;
            } else if (e instanceof InternalAuthenticationServiceException) {
                commonEnum = LoginErrorEnum.ACCOUNT_NOT_EXIST_ERROR;
            } else if (e instanceof InsufficientAuthenticationException) {
                commonEnum = ResultEnum.PERMISSION_DENIED_ERROR;
            }
        }
        // 写入错误信息到响应体中
        ResponseUtil.writeErrMsg(response, commonEnum);
    }
}