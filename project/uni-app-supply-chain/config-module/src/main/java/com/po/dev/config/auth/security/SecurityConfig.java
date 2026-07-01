package com.po.dev.config.auth.security;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.po.auth.cache.*;
import com.po.auth.filter.*;
import com.po.auth.handler.CustomAccessDeniedHandler;
import com.po.auth.handler.CustomAuthenticationHandler;
import com.po.auth.phone.PhoneAuthenticationFilter;
import com.po.auth.phone.PhoneAuthenticationProvider;
import com.po.auth.repository.IdentityMemberRepository;
import com.po.auth.strategy.login.LoginFactory;
import com.po.context.annotation.auth.AnonymousAccess;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.AssertUtil;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.context.config.properties.auth.SecurityProperties;
import com.po.context.constant.AnonymousAccessUrlConstant;
import com.po.context.constant.CharacterConstants;
import com.po.context.constant.auth.PasswordEncoderTypeEnum;
import com.po.context.constant.auth.RequestMethodEnum;
import com.po.dev.config.auth.AuthConfigEnable;
import jakarta.annotation.Resource;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.core.GrantedAuthorityDefaults;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutFilter;
import org.springframework.security.web.context.request.async.WebAsyncManagerIntegrationFilter;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Spring Security 权限配置。
 * <p>
 * 此类用于配置 Spring Security 的权限控制，包括请求授权、异常处理、会话管理、跨站请求伪造保护和自定义过滤器。
 * 它定义了安全过滤器链、电话认证过滤器、密码编码器和忽略 URL 配置。
 * </p>
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@ConditionalOnBean(AuthConfigEnable.class)
public class SecurityConfig implements ApplicationContextAware {

    /**
     * 安全属性配置。
     */
    @Resource
    private SecurityProperties securityProperties;

    /**
     * 自定义用户详情服务。
     */
    @Resource
    private UserDetailsService userDetailsService;

    @Resource
    private JWTValidationFilter jwtValidationFilter;

    private ApplicationContext applicationContext;

    @Resource
    private LoginFormFilter loginFormFilter;

    @Resource
    private CaptchaCodeFilter captchaCodeFilter;

    @Resource
    private LoginOutFilter loginOutFilter;

    @Autowired(required = false)
    private CorsFilter corsFilter;

    @Resource
    private AuthorizationPathFilter authorizationPathFilter;
    /**
     * 构建安全过滤器链。
     * <p>
     * 该方法配置了请求授权、异常处理、会话管理、跨站请求伪造保护和自定义过滤器。
     * 它定义了哪些请求路径是公开的，哪些需要认证，以及如何处理认证和拒绝访问的异常。
     * </p>
     *
     * @param http HttpSecurity 实例。
     * @return 返回构建好的 SecurityFilterChain。
     * @throws Exception 可能抛出的异常。
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        RequestMappingHandlerMapping requestMappingHandlerMapping = applicationContext.getBean(RequestMappingHandlerMapping.class);
        Map<RequestMappingInfo, HandlerMethod> handlerMethodMap = requestMappingHandlerMapping.getHandlerMethods();
        Map<String, Set<String>> anonymousUrl = getAnonymousUrl(handlerMethodMap);
        for (Set<String> value : anonymousUrl.values()) {
            for (String url : value) {
                if(!url.endsWith(CharacterConstants.DIAGONAL)){
                    securityProperties.getIgnoreUrls().add(url + CharacterConstants.ASTERISK + CharacterConstants.ASTERISK);
                }
            }
        }
        http
                .authorizeHttpRequests(requestMatcherRegistry ->
                        requestMatcherRegistry.requestMatchers(securityProperties.getIgnoreUrls().toArray(new String[0])).permitAll()
                                .requestMatchers(Arrays.stream(AnonymousAccessUrlConstant.values()).map(AnonymousAccessUrlConstant::getUrl).toArray(String[]::new)).permitAll()
                                .anyRequest().authenticated()
                )
                .exceptionHandling(httpSecurityExceptionHandlingConfigurer ->
                        httpSecurityExceptionHandlingConfigurer
                                .accessDeniedHandler(customAccessDeniedHandler())
                                .authenticationEntryPoint(customAuthenticationHandler())
                )
                .authenticationProvider(phoneAuthenticationProvider())
                .authenticationProvider(daoAuthenticationProvider())
                .exceptionHandling(configurer ->{
                    configurer.accessDeniedHandler(customAccessDeniedHandler());
                })
                .sessionManagement(configurer -> configurer.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(AbstractHttpConfigurer::disable)
                .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::disable))
        ;
        if(Objects.nonNull(corsFilter)){
            http.addFilterBefore(corsFilter, WebAsyncManagerIntegrationFilter.class);
        }
        http.addFilterBefore(
                phoneAuthenticationFilter(authenticationManager(http.getSharedObject(AuthenticationConfiguration.class))),
                UsernamePasswordAuthenticationFilter.class);
        http.
                addFilterBefore(jwtValidationFilter, UsernamePasswordAuthenticationFilter.class).
                addFilterBefore(loginFormFilter, JWTValidationFilter.class).
                addFilterBefore(captchaCodeFilter, JWTValidationFilter.class).
                addFilterBefore(loginOutFilter, LogoutFilter.class).
                addFilterAfter(authorizationPathFilter, AuthorizationFilter.class);
        return http.build();
    }


    /**
     * 创建 DaoAuthenticationProvider 实例。
     * <p>
     * 此方法创建了一个 DaoAuthenticationProvider 实例，用于处理基于数据库的用户认证。
     * 它将用户详情服务设置为自定义的用户详情服务，并使用密码编码器进行密码验证。
     * </p>
     *
     * @return 返回创建的 DaoAuthenticationProvider 实例。
     */
    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    /**
     * 创建电话认证过滤器。
     *
     * @param authenticationManager 认证管理器。
     * @return 返回创建的电话认证过滤器。
     */
    @Bean
    public PhoneAuthenticationFilter phoneAuthenticationFilter(AuthenticationManager authenticationManager) {
        return new PhoneAuthenticationFilter(authenticationManager);
    }

    /**
     * 不走过滤器链的放行配置。
     * <p>
     * 该方法配置了哪些请求路径应该被忽略，不经过过滤器链。
     * </p>
     *
     * @return 返回 WebSecurityCustomizer 实例。
     */
    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return (web) -> {
           /* web.ignoring().requestMatchers(Arrays.stream(AnonymousAccessUrlConstant.values()).map(AnonymousAccessUrlConstant::getUrl).toArray(String[]::new));
            if(!securityProperties.isEnableGlobalInterceptor()){
                web.ignoring().requestMatchers(AnonymousAccessUrlConstant.ANONYMOUS_ANY);
                return;
            }*/
//            if (CollectionUtil.isNotEmpty(securityProperties.getIgnoreUrls())) {
//                web.ignoring().requestMatchers(securityProperties.getIgnoreUrls().toArray(new String[0]));
//            }
        };
    }

    /**
     * 手动注入 AuthenticationManager。
     * <p>
     * 该方法从认证配置中获取 AuthenticationManager 实例。
     * </p>
     *
     * @param authenticationConfiguration 认证配置。
     * @return 返回 AuthenticationManager 实例。
     * @throws Exception 可能抛出的异常。
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * 创建密码编码器。
     * <p>
     * 该方法根据配置文件中的编码器类型创建相应的密码编码器。
     * </p>
     *
     * @return 返回创建的密码编码器。
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        // 尝试从配置文件读取encoderType
        PasswordEncoderTypeEnum encoderTypeEnum = PasswordEncoderTypeEnum.get(securityProperties.getEncoderKey());
        AssertUtil.isNull(encoderTypeEnum, ResultEnum.PASSWORD_ENCODER_KEY_NONSUPPORT_ERROR.getMsg());
        // 构建密码编码器映射
        Map<String, PasswordEncoder> encoders = Stream.of(PasswordEncoderTypeEnum.values())
                .collect(Collectors.toMap(PasswordEncoderTypeEnum::getEncoderKey, PasswordEncoderTypeEnum::getEncoder));
        // 返回 DelegatingPasswordEncoder，默认使用配置的 encoderTypeEnum
        return new DelegatingPasswordEncoder(encoderTypeEnum.getEncoderKey(), encoders);
    }


    private Map<String, Set<String>> getAnonymousUrl(Map<RequestMappingInfo, HandlerMethod> handlerMethodMap) {
        Map<String, Set<String>> anonymousUrls = new HashMap<>(6);
        Set<String> get = new HashSet<>();
        Set<String> post = new HashSet<>();
        Set<String> put = new HashSet<>();
        Set<String> patch = new HashSet<>();
        Set<String> delete = new HashSet<>();
        Set<String> all = new HashSet<>();
        for (Map.Entry<RequestMappingInfo, HandlerMethod> infoEntry : handlerMethodMap.entrySet()) {
            HandlerMethod handlerMethod = infoEntry.getValue();
            AnonymousAccess anonymousAccess = handlerMethod.getMethodAnnotation(AnonymousAccess.class);
            if (anonymousAccess != null && !Objects.isNull(infoEntry.getKey().getPatternsCondition())) {
                List<RequestMethod> requestMethods = new ArrayList<>(infoEntry.getKey().getMethodsCondition().getMethods());
                RequestMethodEnum request = RequestMethodEnum.find(CollUtil.isEmpty(requestMethods) ? RequestMethodEnum.ALL.getType() : requestMethods.get(0).name());
                switch (Objects.requireNonNull(request)) {
                    case GET:
                        get.addAll(infoEntry.getKey().getPatternsCondition().getPatterns());
                        break;
                    case POST:
                        post.addAll(infoEntry.getKey().getPatternsCondition().getPatterns());
                        break;
                    case PUT:
                        put.addAll(infoEntry.getKey().getPatternsCondition().getPatterns());
                        break;
                    case PATCH:
                        patch.addAll(infoEntry.getKey().getPatternsCondition().getPatterns());
                        break;
                    case DELETE:
                        delete.addAll(infoEntry.getKey().getPatternsCondition().getPatterns());
                        break;
                    default:
                        all.addAll(infoEntry.getKey().getPatternsCondition().getPatterns());
                        break;
                }
            }
        }
        anonymousUrls.put(RequestMethodEnum.GET.getType(), get);
        anonymousUrls.put(RequestMethodEnum.POST.getType(), post);
        anonymousUrls.put(RequestMethodEnum.PUT.getType(), put);
        anonymousUrls.put(RequestMethodEnum.PATCH.getType(), patch);
        anonymousUrls.put(RequestMethodEnum.DELETE.getType(), delete);
        anonymousUrls.put(RequestMethodEnum.ALL.getType(), all);
        return anonymousUrls;
    }


    @Bean
    @ConditionalOnMissingBean(CustomAuthenticationHandler.class)
    public CustomAuthenticationHandler customAuthenticationHandler() {
        return new CustomAuthenticationHandler();
    }

    @Bean
    @ConditionalOnMissingBean(CustomAccessDeniedHandler.class)
    public CustomAccessDeniedHandler customAccessDeniedHandler() {
        return new CustomAccessDeniedHandler();
    }

    @Bean
    @ConditionalOnMissingBean(PhoneAuthenticationProvider.class)
    public PhoneAuthenticationProvider phoneAuthenticationProvider() {
        return new PhoneAuthenticationProvider();
    }



    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }



    @Bean
    public JWTValidationFilter jwtValidationFilter(JWTProperties jwtProperties, SecurityProperties securityProperties,
                                                   @Autowired(required = false) TokenCache tokenCache, @Autowired(required = false) SysUserCache sysUserCache,
                                                   CustomAuthenticationHandler customizationHandler, @Autowired(required = false) SysUserMenuCache sysUserMenuCache,
                                                   @Autowired(required = false) SysUserRoleCache sysUserRoleCache, IdentityMemberRepository identityMemberRepository) {
        return new JWTValidationFilter(jwtProperties,securityProperties,tokenCache,sysUserCache,customizationHandler,sysUserMenuCache,sysUserRoleCache,identityMemberRepository);
    }

    @Bean
    public LoginFormFilter loginFormFilter(LoginFactory loginFactory) {
        return new LoginFormFilter(loginFactory);
    }

    @Bean
    public LoginOutFilter loginOutFilter(JWTProperties jwtProperties, SysUserCache sysUserCache, TokenCache tokenCache, LoginFactory loginFactory, LoginDeviceCache loginDeviceCache) {
        return new LoginOutFilter(sysUserCache,tokenCache,loginDeviceCache,loginFactory,jwtProperties);
    }

    @Bean
    public AuthorizationPathFilter authorizationPathFilter(SecurityProperties securityProperties, JWTProperties jwtProperties) {
        return new AuthorizationPathFilter(securityProperties.getAuthorityType(),jwtProperties,securityProperties);
    }

    @Bean
    public GrantedAuthorityDefaults grantedAuthorityDefaults() {
        return new GrantedAuthorityDefaults(CharacterConstants.EMPTY);
    }



}