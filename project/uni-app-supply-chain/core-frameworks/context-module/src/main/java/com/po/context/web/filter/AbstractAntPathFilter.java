package com.po.context.web.filter;

import cn.hutool.core.lang.Assert;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.ResponseUtil;
import com.po.context.constant.CharacterConstants;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.web.filter.GenericFilterBean;

import java.io.IOException;

public abstract class AbstractAntPathFilter extends GenericFilterBean {

    public static final String POST_METHOD = "POST";

    public static final String GET_METHOD = "GET";

    private final String path;

    private final RequestMatcher requestMatcher;

    public AbstractAntPathFilter(String path, String method) {
        this(path, method, new AntPathRequestMatcher(path,method));
    }

    public AbstractAntPathFilter(String path, String method, RequestMatcher requestMatcher) {
        Assert.notNull(path, "path must not be null!");
        String diagonal = CharacterConstants.DIAGONAL;
        if(!path.startsWith(diagonal)) path = diagonal + path;
        this.path = path;
        this.requestMatcher = requestMatcher;
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        boolean b = match(httpRequest);
        if(!b && !httpRequest.getRequestURI().equals(path)) {
            chain.doFilter(request, response);
            return;
        }
        if(!requestMatcher.matches(httpRequest) && path.equals(httpRequest.getRequestURI())) {
            ResponseUtil.writeErrMsg(httpResponse, ResultEnum.REQUEST_METHOD_ERROR_POST);
            return;
        }
        try {
            doService(httpRequest, httpResponse);
        }catch (Exception e) {
            e.printStackTrace();
            if(e instanceof RRException) {
                ResponseUtil.writeErrMsg(httpResponse,(RRException) e);
            }else {
                ResponseUtil.writeErrMsg(httpResponse, ResultEnum.SERVER_INTERN_ERROR);
            }
            return;
        }
        if(continueMatch()){
            chain.doFilter(request, response);
        }
    }

    protected abstract void doService(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException;


    protected boolean match(HttpServletRequest request) {
        return requestMatcher.matches(request);
    }

    /**
     * 当访问路径被并且处理完成后是否继续向下传递
     * @return
     */
    protected abstract boolean continueMatch();

}
