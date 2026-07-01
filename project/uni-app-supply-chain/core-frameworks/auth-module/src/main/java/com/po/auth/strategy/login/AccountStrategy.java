package com.po.auth.strategy.login;

import com.po.auth.build.BuildLoginVO;
import com.po.auth.cache.AuthCache;
import com.po.auth.cache.LoginDeviceCache;
import com.po.auth.cache.SysUserCache;
import com.po.auth.cache.TokenCache;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.domain.vo.CaptchaVO;
import com.po.context.constant.auth.CaptchaErrorEnum;
import com.po.context.constant.auth.LoginErrorEnum;
import com.po.auth.repository.SysUserRepository;
import com.po.context.auth.constant.CaptchaStrategyEnum;
import com.po.context.auth.constant.LoginMethodEnum;
import com.po.context.auth.login.form.LoginFormDTO;
import com.po.context.auth.login.vo.LoginVO;
import com.po.context.auth.valid.VerificationCodeMatch;
import com.po.context.common.exception.RRException;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.context.config.properties.auth.SecurityProperties;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Objects;

/**
 * 账号密码登录策略实现类。
 *
 * <p>该类继承了LoginAbstractStrategy抽象类，实现了具体的账号密码登录逻辑。</p>
 *
 * <p>通过Spring Security的AuthenticationManager进行用户认证，并创建JWT令牌。</p>
 */
public class AccountStrategy extends LoginAbstractStrategy {

    /**
     * Spring Security认证管理器。
     */
    private final AuthenticationManager authenticationManager;

    private final VerificationCodeMatch verificationCodeMatch;

    private final SecurityProperties securityProperties;

    private final JWTProperties jwtProperties;

    public AccountStrategy(AuthenticationManager authenticationManager, VerificationCodeMatch verificationCodeMatch, SecurityProperties securityProperties, TokenCache tokenCache, JWTProperties jwtProperties, LoginDeviceCache loginDeviceCache, SysUserCache sysUserCache, AuthCache authCache, SysUserRepository sysUserRepository) {
        super(tokenCache,jwtProperties,loginDeviceCache,sysUserCache,authCache,sysUserRepository);
        this.authenticationManager = authenticationManager;
        this.verificationCodeMatch = verificationCodeMatch;
        this.securityProperties = securityProperties;
        this.jwtProperties = jwtProperties;
    }

    /**
     * 执行登录操作。
     *
     * <p>该方法实现了LoginStrategy接口的login方法，用于账号密码登录。</p>
     *
     * <p>登录流程包括参数校验、验证码校验、用户认证、令牌创建和登录信息更新。</p>
     *
     * @param dto 登录参数数据传输对象。
     * @return 登录视图对象，包含登录结果和用户信息。
     */
    @Override
    public LoginVO login(LoginFormDTO dto) {
        // 校验登录参数
        checkParam(dto);
        // 校验验证码
        CaptchaVO captchaVO = new CaptchaVO();
        captchaVO.setVerifyKey(dto.getVerifyCodeKey());
        captchaVO.setVerifyCode(dto.getVerifyCode());
        if(LoginMethodEnum.ACCOUNT.getType().equals(dto.getLoginMethod())){
            captchaVO.setCaptchaStrategy(CaptchaStrategyEnum.IMAGE);
        }else {
            captchaVO.setCaptchaStrategy(CaptchaStrategyEnum.SMS);
        }
        //校验验证码
        if(!securityProperties.getWhiteUser().contains(dto.getUsername()) && Objects.nonNull(verificationCodeMatch) && !verificationCodeMatch.isMatch(captchaVO)){
            throw new RRException(CaptchaErrorEnum.CAPTCHA_INCORRECT);
        }
        // 创建认证令牌
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword());
        // 进行用户认证
        Authentication authenticate = null;
        try {
            authenticate = authenticationManager.authenticate(authentication);
        }catch (Exception e){
            e.printStackTrace();
            throw new RRException(LoginErrorEnum.USER_NAME_OR_PASSWORD_ERROR);
        }
        // 设置认证上下文
        SecurityContextHolder.getContext().setAuthentication(authenticate);
        // 获取认证通过的用户信息
        SysUser sysUserDetails = (SysUser) authenticate.getPrincipal();
        boolean b = haveOldToken(sysUserDetails.getId(), dto.getDevice());
        if(b && !jwtProperties.getOpenConcurrent() && !dto.isForce()){ //提示是否强制登录
            LoginVO loginVO = new LoginVO();
            loginVO.setOnline(true);
            return loginVO;
        }
        // 创建JWT令牌
        String token = createToken(sysUserDetails, dto);
        // 更新登录用户的地址信息
        updateLoginUserAddressInfo(sysUserDetails);
        // 构建登录视图对象
        return BuildLoginVO.buildDefaultLoginVO(sysUserDetails, token, dto);
    }
}