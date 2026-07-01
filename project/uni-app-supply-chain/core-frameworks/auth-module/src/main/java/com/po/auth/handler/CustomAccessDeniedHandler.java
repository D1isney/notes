package com.po.auth.handler;

import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.ResponseUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * Spring Security访问异常处理器，用于处理权限不足的异常情况。
 *
 * <p>当用户访问一个没有权限的资源时，会触发AccessDeniedException异常。
 * 该处理器会捕获该异常，并返回一个统一的错误响应给前端。</p>
 *
 */
public class CustomAccessDeniedHandler implements AccessDeniedHandler {

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {
        // 写入错误信息到响应体中
        ResponseUtil.writeErrMsg(response, ResultEnum.PERMISSION_DENIED_ERROR);
    }
}