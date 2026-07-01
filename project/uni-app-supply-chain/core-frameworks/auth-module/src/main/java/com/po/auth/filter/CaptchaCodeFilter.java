package com.po.auth.filter;

import cn.hutool.core.util.StrUtil;
import com.po.auth.strategy.sms.SmsFactory;
import com.po.auth.strategy.sms.SmsStrategy;
import com.po.context.auth.valid.Captcha;
import com.po.context.auth.valid.VerificationCodeMatch;
import com.po.context.common.utils.ResponseUtil;
import com.po.context.config.properties.auth.SecurityProperties;
import com.po.context.domain.vo.R;
import com.po.context.web.filter.AbstractAntPathFilter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

/**
 * 验证码过滤器
 */
public class CaptchaCodeFilter extends AbstractAntPathFilter {

    private final static Logger log = LoggerFactory.getLogger(CaptchaCodeFilter.class);
    private static final String CAPTCHA_KEY = "phoneNumber";

    private static final String CAPTCHA_PATH = "/captcha";

    private final SecurityProperties securityProperties;

    private final String captchaKey;

    private final VerificationCodeMatch verificationCodeMatch;

    private final SmsFactory smsFactory;



    public CaptchaCodeFilter(String path, String method,String captchaKey, SecurityProperties securityProperties,VerificationCodeMatch verificationCodeMatch,SmsFactory smsFactory) {
        super(path, method);
        this.captchaKey = captchaKey;
        this.securityProperties = securityProperties;
        this.verificationCodeMatch = verificationCodeMatch;
        this.smsFactory = smsFactory;
    }

    public CaptchaCodeFilter(SecurityProperties securityProperties,VerificationCodeMatch verificationCodeMatch,SmsFactory smsFactory) {
        this(CAPTCHA_PATH,GET_METHOD,CAPTCHA_KEY,securityProperties,verificationCodeMatch,smsFactory);
    }

    @Override
    protected void doService(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        if(!securityProperties.isEnabledVerifyCode()){
            ResponseUtil.writeMsg(response, R.error("未启动验证码验证!"));
            return;
        }
        String phoneNumber = request.getParameter(captchaKey);
        if(!StrUtil.isEmpty(phoneNumber) && StrUtil.isNotBlank(phoneNumber)) {//验证码登录
            SmsStrategy strategyWithType = smsFactory.getStrategyWithType();
            strategyWithType.sendCode(phoneNumber);
        }else { //普通登录
            Captcha captcha = verificationCodeMatch.getCaptcha();
            ResponseUtil.writeMsg(response, R.ok(captcha));
        }
    }


    @Override
    protected boolean continueMatch() {
        return false;
    }
}
