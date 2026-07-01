package com.po.auth.filter;

import com.po.auth.strategy.login.LoginFactory;
import com.po.auth.strategy.login.LoginStrategy;
import com.po.context.auth.login.form.LoginFormDTO;
import com.po.context.auth.login.vo.LoginVO;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import com.po.context.common.utils.FastJsonUtils;
import com.po.context.common.utils.ResponseUtil;
import com.po.context.constant.CharacterConstants;
import com.po.context.domain.vo.R;
import com.po.context.web.filter.AbstractAntPathFilter;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class LoginFormFilter extends AbstractAntPathFilter {

    //用户名的参数名
    public static final String DEFAULT_PATH_ATTRIBUTE = "/login";
    public static final String DEFAULT_METHOD_ATTRIBUTE = "POST";

    private final String path;

    private final LoginFactory loginFactory;

    public LoginFormFilter(LoginFactory loginFactory,String path,String method) {
        this(path,method,loginFactory,new AntPathRequestMatcher(path,method));
    }

    public LoginFormFilter(LoginFactory loginFactory) {
        this(DEFAULT_PATH_ATTRIBUTE,DEFAULT_METHOD_ATTRIBUTE,loginFactory,new AntPathRequestMatcher(DEFAULT_PATH_ATTRIBUTE,DEFAULT_METHOD_ATTRIBUTE));
    }

    public LoginFormFilter(String path, String method, LoginFactory loginFactory,RequestMatcher requestMatcher) {
        super(path,method,requestMatcher);
        AssertUtil.isEmpty(path, "path must not be null!");
        AssertUtil.isEmpty(loginFactory, "loginFactory must not be null!");
        String diagonal = CharacterConstants.DIAGONAL;
        if(!path.startsWith(diagonal)) path = diagonal + path;
        this.path = path;
        this.loginFactory = loginFactory;
    }


    @Override
    protected void doService(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        try {
            LoginFormDTO loginFormDTO = obtainLoginForm(request);
            LoginStrategy strategyWithType = loginFactory.getStrategyWithType(loginFormDTO.getLoginMethod());
            LoginVO login = strategyWithType.login(loginFormDTO);//登录成功
            ResponseUtil.writeMsg(response, R.ok(login));
        } catch (Exception e) {
            e.printStackTrace();
            if(e instanceof RRException){
                ResponseUtil.writeErrMsg(response,(RRException) e);
                return;
            }
            ResponseUtil.writeErrMsg(response,ResultEnum.REQUEST_PARAM_ILLEGAL_ERROR);
            return;
        }
    }

    @Override
    protected boolean continueMatch() {
        return false;
    }

    protected LoginFormDTO obtainLoginForm(ServletRequest request)throws Exception  {
        StringBuilder stringBuilder = new StringBuilder();
        try(InputStream inputStream = request.getInputStream(); BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream))){
            char[] charBuffer = new char[128];
            int bytesRead = -1;
            while ((bytesRead = bufferedReader.read(charBuffer)) > 0) {
                stringBuilder.append(charBuffer, 0, bytesRead);
            }
            return FastJsonUtils.toBean(stringBuilder.toString(), LoginFormDTO.class);
        } catch (IOException ex) {
            ex.printStackTrace();
            throw new RRException(ResultEnum.REQUEST_PARAM_ILLEGAL_ERROR);
        }
    }

    public String getPath() {
        return path;
    }
}
