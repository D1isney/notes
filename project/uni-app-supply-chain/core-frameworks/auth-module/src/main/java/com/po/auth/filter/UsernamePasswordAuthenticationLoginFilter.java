package com.po.auth.filter;

import cn.hutool.core.lang.Assert;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.ResponseUtil;
import com.po.context.constant.CharacterConstants;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import java.util.Objects;

public class UsernamePasswordAuthenticationLoginFilter extends UsernamePasswordAuthenticationFilter {

    //用户名的参数名
    public static final String DEFAULT_USERNAME_ATTRIBUTE = "username";
    public static final String DEFAULT_PASSWORD_ATTRIBUTE = "password";
    public static final String DEFAULT_PATH_ATTRIBUTE = "/login";
    public static final String DEFAULT_METHOD_ATTRIBUTE = "POST";

    private String path = DEFAULT_PATH_ATTRIBUTE;
    private String method = DEFAULT_METHOD_ATTRIBUTE;

    public UsernamePasswordAuthenticationLoginFilter() {
        setRequiresAuthenticationRequestMatcher(new AntPathRequestMatcher(path, method));
        setUsernameParameter(DEFAULT_USERNAME_ATTRIBUTE);
        setPasswordParameter(DEFAULT_PASSWORD_ATTRIBUTE);
    }

    public UsernamePasswordAuthenticationLoginFilter(String path, String method, String usernameAttribute, String passwordAttribute) {
        Assert.notNull(path, "path must not be null!");
        String diagonal = CharacterConstants.DIAGONAL;
        if(!path.startsWith(diagonal)) path = diagonal + path;
        this.path = path;
        setRequiresAuthenticationRequestMatcher(new AntPathRequestMatcher(this.path, method));
        setUsernameParameter(usernameAttribute);
        setPasswordParameter(passwordAttribute);
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        String password = obtainPassword(request);
        String username = obtainUsername(request);
        UsernamePasswordAuthenticationToken authRequest = new UsernamePasswordAuthenticationToken(username, password);
        setDetails(request, authRequest);
        return getAuthenticationManager().authenticate(authRequest);
    }


    @Override
    protected boolean requiresAuthentication(HttpServletRequest request, HttpServletResponse response) {
        if(super.requiresAuthentication(request,response) && !Objects.equals(DEFAULT_METHOD_ATTRIBUTE,request.getMethod())){
          /*  AuthenticationServiceException authenticationServiceException = new AuthenticationServiceException(
                    "Authentication method not supported: " + request.getMethod());*/
            try {
                ResponseUtil.writeErrMsg(response, ResultEnum.REQUEST_METHOD_ERROR_POST);
            }catch (Exception e){
                e.printStackTrace();
//                throw authenticationServiceException;
            }
            return false;
        }
        return true;
    }
}
