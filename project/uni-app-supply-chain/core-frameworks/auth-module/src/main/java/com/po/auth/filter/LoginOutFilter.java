package com.po.auth.filter;

import cn.hutool.core.util.StrUtil;
import com.po.auth.cache.LoginDeviceCache;
import com.po.auth.cache.SysUserCache;
import com.po.auth.cache.TokenCache;
import com.po.auth.constant.JWTConstant;
import com.po.context.constant.auth.LoginDeviceEnum;
import com.po.context.constant.auth.LoginErrorEnum;
import com.po.auth.strategy.login.LoginFactory;
import com.po.auth.strategy.login.LoginStrategy;
import com.po.auth.utils.SecurityUtil;
import com.po.context.auth.constant.LoginMethodEnum;
import com.po.context.auth.login.form.LoginOutFormDTO;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.FastJsonUtils;
import com.po.context.common.utils.ResponseUtil;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.context.domain.vo.R;
import com.po.context.web.filter.AbstractAntPathFilter;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Objects;

public class LoginOutFilter extends AbstractAntPathFilter {

    private static final String LOGIN_OUT = "/loginOut";

    private final SysUserCache sysUserCache;

    private final TokenCache tokenCache;

    private final JWTProperties jwtProperties;

    private final LoginDeviceCache loginDeviceCache;

    private final LoginFactory loginFactory;

 /*   public LoginOutFilter(JWTProperties jwtProperties) {
        this(LOGIN_OUT,AbstractAntPathFilter.POST_METHOD,null,null,null,null,jwtProperties);
    }*/

    public LoginOutFilter(SysUserCache sysUserCache,TokenCache tokenCache,LoginDeviceCache loginDeviceCache,LoginFactory loginFactory,JWTProperties jwtProperties) {
        this(LOGIN_OUT,AbstractAntPathFilter.POST_METHOD,sysUserCache,tokenCache,loginDeviceCache,loginFactory,jwtProperties);
    }




    public LoginOutFilter(String path, String method,SysUserCache sysUserCache,TokenCache tokenCache,LoginDeviceCache loginDeviceCache,LoginFactory loginFactory,JWTProperties jwtProperties) {
        super(path, method);
        this.sysUserCache = sysUserCache;
        this.tokenCache = tokenCache;
        this.jwtProperties = jwtProperties;
        this.loginDeviceCache = loginDeviceCache;
        this.loginFactory = loginFactory;
    }

    @Override
    protected void doService(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        if(Objects.nonNull(jwtProperties) && Objects.nonNull(tokenCache)) {
            String token = request.getHeader(jwtProperties.getHeader());
            if(Objects.nonNull(token) && StrUtil.isNotEmpty(jwtProperties.getPrefix())) {
                token = token.substring(jwtProperties.getPrefix().length() + JWTConstant.TOKEN_CONNECTOR_CHAT.length());
            }
            LoginOutFormDTO loginOutFormDTO = null;
            try {
                loginOutFormDTO = obtainLoginForm(request);
                loginOutFormDTO.setToken(token);
            }catch (Exception e){
                ResponseUtil.writeErrMsg(response, LoginErrorEnum.USER_LOGIN_OUT_ERROR);
                return;
            }
            LoginStrategy strategyWithType = loginFactory.getStrategyWithType(Objects.isNull(loginOutFormDTO.getLoginMethod()) ? LoginMethodEnum.ACCOUNT.getType() : loginOutFormDTO.getLoginMethod());
            strategyWithType.logout(loginOutFormDTO);
        }
        ResponseUtil.writeMsg(response, R.ok());
    }

    @Override
    protected boolean continueMatch() {
        return false;
    }

    protected LoginOutFormDTO obtainLoginForm(ServletRequest request)throws Exception  {
        StringBuilder stringBuilder = new StringBuilder();
        try(InputStream inputStream = request.getInputStream(); BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream))){
            char[] charBuffer = new char[128];
            int bytesRead = -1;
            while ((bytesRead = bufferedReader.read(charBuffer)) > 0) {
                stringBuilder.append(charBuffer, 0, bytesRead);
            }
            if(stringBuilder.isEmpty()){
                LoginOutFormDTO loginOutFormDTO = new LoginOutFormDTO();
                loginOutFormDTO.setDevice(LoginDeviceEnum.DEFAULT.getType());
                return loginOutFormDTO;
            }
            return FastJsonUtils.toBean(stringBuilder.toString(), LoginOutFormDTO.class);
        } catch (IOException ex) {
            ex.printStackTrace();
            throw new RRException(ResultEnum.REQUEST_PARAM_ILLEGAL_ERROR);
        }
    }
}
