package com.po.dev.config.auth;

import com.google.code.kaptcha.Producer;
import com.po.auth.cache.*;
import com.po.auth.controller.AuthController;
import com.po.auth.controller.SysMenuController;
import com.po.auth.controller.SysRoleController;
import com.po.auth.controller.SysUserController;
import com.po.auth.filter.CaptchaCodeFilter;
import com.po.auth.listen.TokenAuthListenerImpl;
import com.po.auth.repository.*;
import com.po.auth.service.*;
import com.po.auth.service.impl.*;
import com.po.auth.strategy.login.AccountStrategy;
import com.po.auth.strategy.login.LoginFactory;
import com.po.auth.strategy.login.LoginStrategy;
import com.po.auth.strategy.login.PhoneStrategy;
import com.po.auth.strategy.sms.SmsFactory;
import com.po.auth.strategy.sms.SmsStrategy;
import com.po.auth.strategy.sms.TestStrategy;
import com.po.auth.verify.AuthElPermission;
import com.po.auth.verify.CommonVerificationCodeMatch;
import com.po.context.auth.IdentifyRepository;
import com.po.context.auth.constant.LoginMethodEnum;
import com.po.context.auth.valid.VerificationCodeMatch;
import com.po.context.common.listen.TokenEventCenter;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.context.config.properties.auth.SecurityProperties;
import com.po.context.config.properties.auth.SmsProperties;
import com.po.context.config.properties.cache.CacheProperties;
import com.po.context.constant.cache.CacheStrategyEnum;
import com.po.dev.config.cache.CacheConfigEnable;
import jakarta.annotation.PostConstruct;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ComponentScans;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashMap;

@Configuration
@ConditionalOnBean(AuthConfigEnable.class)
@ComponentScans({
        @ComponentScan(value = "com.po.auth.handler.*")
})
@MapperScan("com.po.auth.repository.*")
@Order(Ordered.HIGHEST_PRECEDENCE)
public class AuthConfig {

    @PostConstruct
    public void registerListener(){
        TokenEventCenter.registerListener(new TokenAuthListenerImpl());
    }

    @Bean
    @ConfigurationProperties(prefix = "com.po.jwt")
    public JWTProperties jwtProperties() {
        return new JWTProperties();
    }

    @Bean
    @ConfigurationProperties(prefix = "com.po.security")
    @ConditionalOnMissingBean(SecurityProperties.class)
    public SecurityProperties securityProperties(){
        return new SecurityProperties();
    }


    @Bean
    @ConfigurationProperties(prefix = "com.po.sms")
    @ConditionalOnMissingBean(SmsProperties.class)
    public SmsProperties smsProperties() {
        return new SmsProperties();
    }

    @Bean
    public AccountStrategy accountStrategy(AuthenticationManager authenticationManager,@Autowired(required = false) VerificationCodeMatch verificationCodeMatch,
                                           SecurityProperties securityProperties,@Autowired(required = false) TokenCache tokenCache, JWTProperties jwtProperties,@Autowired(required = false) LoginDeviceCache loginDeviceCache,
                                            @Autowired(required = false) SysUserCache sysUserCache,@Autowired(required = false) AuthCache authCache,SysUserRepository sysUserRepository) {
        return new AccountStrategy(authenticationManager,verificationCodeMatch,securityProperties,tokenCache,jwtProperties,loginDeviceCache,sysUserCache,authCache,sysUserRepository);
    }

    @Bean
    public PhoneStrategy phoneStrategy(@Autowired(required = false) TokenCache tokenCache, JWTProperties jwtProperties,
                                       @Autowired(required = false) LoginDeviceCache loginDeviceCache,@Autowired(required = false) CaptchaCache captchaCache,
                                       @Autowired(required = false) SysUserCache sysUserCache,@Autowired(required = false) AuthCache authCache,SysUserRepository sysUserRepository) {
        return new PhoneStrategy(tokenCache,jwtProperties,loginDeviceCache,sysUserCache,authCache,sysUserRepository);
    }

    @Bean
    public IdentityMemberRepository identityMemberRepository(@Autowired SysOrganizationRepository organizationRepository,@Autowired SysUserRepository sysUserRepository) {
        return new IdentityMemberRepository(organizationRepository,sysUserRepository);
    }

    @Bean
    public AuthService authService(@Autowired(required = false) SmsFactory smsFactory) {
        return new AuthServiceImpl(smsFactory);
    }


    @Bean
    public SmsFactory smsFactory(SmsProperties smsProperties,TestStrategy testStrategy) {
        HashMap<String, SmsStrategy> smsStrategyMap = new HashMap<>();
        smsStrategyMap.put("test", testStrategy);
        return new SmsFactory(smsProperties,smsStrategyMap);
    }

    @Bean
    public TestStrategy testStrategy(@Autowired(required = false) CaptchaCache captchaCache){
        return new TestStrategy(captchaCache);
    }


//    @Bean
//    public UserDetailsService userDetails(SysUserRepository sysUserRepository, SecurityProperties securityProperties,
//                                          @Autowired(required = false) SysUserRoleCache sysUserRoleCache,@Autowired(required = false) SysUserMenuCache sysUserMenuCache,
//                                          SysRoleRepository sysRoleRepository, SysMenuRepository sysMenuRepository) {
//        return new CustomUserDetailsServiceImpl(sysUserRepository,securityProperties,sysUserRoleCache,sysUserMenuCache,sysRoleRepository,sysMenuRepository);
//    }

    @Bean
    public SysMenuService sysMenuService(SysMenuRepository sysMenuRepository,
                                         @Autowired(required = false) SysUserMenuCache sysUserMenuCache,
                                         SysRoleMenuRepository sysRoleMenuRepository, SysUserRepository sysUserRepository,SecurityProperties securityProperties) {
        return new SysMenuServiceImpl(sysMenuRepository,sysUserMenuCache,sysRoleMenuRepository,sysUserRepository,securityProperties);
    }

    @Bean
    public SysRoleService sysRoleService(SysRoleRepository sysRoleRepository, SysUserRoleRepository sysUserRoleRepository,
                                         SysRoleMenuRepository sysRoleMenuRepository, @Autowired(required = false) SysUserRoleCache sysUserRoleCache,
                                         SecurityProperties securityProperties, SysMenuRepository sysMenuRepository,SysMenuService sysMenuService) {
        return new SysRoleServiceImpl(sysRoleRepository,sysUserRoleRepository,sysRoleMenuRepository,sysUserRoleCache,securityProperties,sysMenuRepository,sysMenuService);
    }


    @Bean
    public UserDetailsService userDetails(SysUserRepository sysUserRepository,@Autowired(required = false) SysUserCache sysUserCache,
                                         SysUserRoleRepository sysUserRoleRepository,@Autowired(required = false) SysUserRoleCache sysUserRoleCache,
                                            PasswordEncoder passwordEncoder,SecurityProperties securityProperties,
                                         IdentifyRepository identifyRepository,SysRoleRepository sysRoleRepository,
                                         SysOrganizationRepository sysOrganizationRepository,SysUserMenuCache sysUserMenuCache,SysMenuRepository sysMenuRepository) {
        return new SysUserServiceImpl(sysUserRepository,sysUserCache,sysUserRoleRepository,
                sysUserRoleCache,passwordEncoder,securityProperties,identifyRepository,sysRoleRepository,sysOrganizationRepository,sysUserMenuCache,sysMenuRepository);
    }

    @Bean
    public SysOrganizationService sysOrganizationService(SysOrganizationRepository sysOrganizationRepository){
        return new SysOrganizationServiceImpl(sysOrganizationRepository);
    }

    @Bean
    public SysMenuRepository sysMenuRepository() {
        return new SysMenuRepository();
    }

    @Bean
    public SysRoleRepository sysRoleRepository() {
        return new SysRoleRepository();
    }

    @Bean
    public SysRoleMenuRepository sysRoleMenuRepository(){
        return new SysRoleMenuRepository();
    }

    @Bean
    public SysUserRepository sysUserRepository() {
        return new SysUserRepository();
    }

    @Bean
    public SysUserRoleRepository sysUserRoleRepository(){
        return new SysUserRoleRepository();
    }

    @Bean
    public AuthController  authController(AuthService authService,VerificationCodeMatch verificationCodeMatch) {
        return new AuthController(authService,verificationCodeMatch);
    }

    @Bean
    @ConditionalOnMissingBean(VerificationCodeMatch.class)
    public VerificationCodeMatch verificationCodeMatch(SecurityProperties securityProperties, Producer captchaProducer, Producer captchaProducerMath,@Autowired(required = false) CaptchaCache captchaCache) {
        return new CommonVerificationCodeMatch(securityProperties,captchaProducer,captchaProducerMath,captchaCache);
    }

//    @Bean
    public SysMenuController sysMenuController(SysMenuService sysMenuService) {
        return new SysMenuController(sysMenuService);
    }

    @Bean
    public SysRoleController sysRoleController(SysRoleService sysRoleService) {
        return new SysRoleController(sysRoleService);
    }

    @Bean
    public SysUserController sysUserController(SysUserService sysUserService,IdentifyRepository identifyRepository) {
        return new SysUserController(sysUserService,identifyRepository);
    }


    @Bean
    public LoginFactory loginFactory(AuthenticationManager authenticationManager,@Autowired(required = false) VerificationCodeMatch verificationCodeMatch,
                                     SecurityProperties securityProperties,@Autowired(required = false) TokenCache tokenCache, JWTProperties jwtProperties,@Autowired(required = false) LoginDeviceCache loginDeviceCache,
                                     @Autowired(required = false) CaptchaCache captchaCache, @Autowired(required = false) SysUserCache sysUserCache,@Autowired(required = false) AuthCache authCache,SysUserRepository sysUserRepository) {
        HashMap<String, LoginStrategy> loginStrategyMap = new HashMap<>();
        PhoneStrategy phoneStrategy = phoneStrategy(tokenCache, jwtProperties, loginDeviceCache, captchaCache, sysUserCache, authCache, sysUserRepository);
        AccountStrategy accountStrategy = accountStrategy(authenticationManager, verificationCodeMatch, securityProperties, tokenCache, jwtProperties, loginDeviceCache, sysUserCache, authCache, sysUserRepository);
        loginStrategyMap.put(LoginMethodEnum.PHONE.getValue(), phoneStrategy);
        loginStrategyMap.put(LoginMethodEnum.ACCOUNT.getValue(), accountStrategy);
        return new LoginFactory(loginStrategyMap);
    }


    @Bean
    @ConditionalOnMissingBean(value = {CaptchaCache.class, CacheConfigEnable.class})
    public CaptchaCache captchaCache(CacheProperties cacheProperties){
        return new CaptchaCache(cacheProperties.getCacheStrategy(),cacheProperties.getExpireTime(),cacheProperties.getExpireTimeUnit());
    }



    @Bean
    @ConditionalOnMissingBean(value = {CacheProperties.class, CacheConfigEnable.class})
    public CacheProperties cacheProperties(){
        CacheProperties cacheProperties = new CacheProperties();
        cacheProperties.setCacheStrategy(CacheStrategyEnum.CAFFEINE);
        return cacheProperties;
    }

    @Bean
    public CaptchaCodeFilter captchaCodeFilter(SecurityProperties securityProperties,VerificationCodeMatch verificationCodeMatch,SmsFactory smsFactory){
        return new CaptchaCodeFilter(securityProperties,verificationCodeMatch,smsFactory);
    }


    @Bean("el")
    public AuthElPermission el(IdentifyRepository identifyRepository, SecurityProperties securityProperties){
        return new AuthElPermission(identifyRepository,securityProperties);
    }

 /*   @Bean
    public MybatisOrganizationInterceptor mybatisOrganizationInterceptor(){
        return new MybatisOrganizationInterceptor();
    }
*/



}
