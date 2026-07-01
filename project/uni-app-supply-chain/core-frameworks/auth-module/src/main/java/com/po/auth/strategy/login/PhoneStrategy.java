package com.po.auth.strategy.login;

import com.po.auth.build.BuildLoginVO;
import com.po.auth.cache.AuthCache;
import com.po.auth.cache.LoginDeviceCache;
import com.po.auth.cache.SysUserCache;
import com.po.auth.cache.TokenCache;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.domain.vo.CaptchaVO;
import com.po.auth.phone.PhoneAuthenticationToken;
import com.po.auth.repository.SysUserRepository;
import com.po.context.auth.constant.CaptchaStrategyEnum;
import com.po.context.auth.login.form.LoginFormDTO;
import com.po.context.auth.login.vo.LoginVO;
import com.po.context.auth.valid.VerificationCodeMatch;
import com.po.context.config.properties.auth.JWTProperties;
import jakarta.annotation.Resource;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * 手机号登录策略实现类。
 *
 * 该类继承了LoginAbstractStrategy抽象类，实现了具体的手机号登录逻辑。
 * 通过Spring Security的AuthenticationManager进行用户认证，并创建JWT令牌。
 */
public class PhoneStrategy extends LoginAbstractStrategy {

    /**
     * Spring Security认证管理器。
     */
    @Resource
    private AuthenticationManager authenticationManager;
    @Resource
    private VerificationCodeMatch verificationCodeMatch;

    private final JWTProperties jwtProperties;

    public PhoneStrategy(TokenCache tokenCache, JWTProperties jwtProperties, LoginDeviceCache loginDeviceCache, SysUserCache sysUserCache, AuthCache authCache, SysUserRepository sysUserRepository) {
        super(tokenCache, jwtProperties, loginDeviceCache, sysUserCache, authCache,sysUserRepository);
        this.jwtProperties = jwtProperties;
    }

    /**
     * 执行登录操作。
     *
     * 该方法实现了LoginStrategy接口的login方法，用于手机号登录。
     * 登录流程包括参数校验、用户认证、令牌创建和登录信息更新。
     *
     * @param dto 登录参数数据传输对象。
     * @return 登录视图对象，包含登录结果和用户信息。
     */
    @Override
    public LoginVO login(LoginFormDTO dto) {
        // 校验登录参数
        checkParam(dto);
        // 校验验证码
        //checkCaptcha(dto);
        CaptchaVO captchaVO = new CaptchaVO();
        captchaVO.setCaptchaStrategy(CaptchaStrategyEnum.SMS);
        captchaVO.setVerifyKey(dto.getVerifyCode());
        captchaVO.setVerifyCode(dto.getVerifyCode());
        verificationCodeMatch.isMatch(captchaVO);
        // 创建手机号认证令牌
        PhoneAuthenticationToken authentication = new PhoneAuthenticationToken(dto.getPhone(), dto.getVerifyCode());
        // 进行用户认证
        Authentication authenticate = authenticationManager.authenticate(authentication);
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
        // 更新登录信息
        updateLoginUserAddressInfo(sysUserDetails);
        // 构建登录视图对象
        return BuildLoginVO.buildDefaultLoginVO(sysUserDetails, token, dto);
    }
}
