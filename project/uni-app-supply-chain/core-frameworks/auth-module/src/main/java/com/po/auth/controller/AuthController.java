package com.po.auth.controller;

import com.po.auth.service.AuthService;
import com.po.context.auth.valid.VerificationCodeMatch;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * 现将登录以及登录验证的功能移除到 /login 对应类为@{LoginFormFilter}
 * 获得验证码 /captcha 对应为:{CaptchaCodeFilter}
 * 认证控制器类。
 *
 * <p>此类处理认证相关的HTTP请求，包括用户登录、验证码获取和手机验证码获取。</p>
 *
 * <p>它提供了三个主要的API端点：</p>
 * <ul>
 *     <li>POST /auth/login - 用户登录认证。</li>
 *     <li>GET /auth/getCaptcha - 获取验证码图片。</li>
 *     <li>GET /auth/getPhoneCaptcha/{phoneNumber} - 根据提供的手机号码获取手机验证码。</li>
 * </ul>
 *
 */
@RequestMapping("/auth")
@RestController
@Tag(name = "认证控制接口列表", description = "认证控制接口列表")
public class AuthController {
    /**
     * 认证服务组件。
     *
     * <p>用于执行认证相关的业务逻辑。</p>
     */
    private AuthService authService;

    private VerificationCodeMatch verificationCodeMatch;

    public AuthController(AuthService authService, VerificationCodeMatch verificationCodeMatch) {
        this.authService = authService;
        this.verificationCodeMatch = verificationCodeMatch;
    }

    /**
     * 用户登录认证。
     *
     * <p>接收用户登录参数，调用认证服务进行登录认证，并返回登录结果。</p>
     *
     * @param dto 登录参数数据传输对象。
     * @return 登录结果，包含登录VO信息。
     */
//    @PostMapping("/login")
//    @ResponseBody
//    @Operation(summary = "用户登录认证", description = "接收用户登录参数，调用认证服务进行登录认证，并返回登录结果。")
//    @Log(module = "认证模块",title = "用户登录认证", businessType = BusinessType.GRANT)
//    public R<LoginVO> login(@RequestBody LoginFormDTO dto) {
//        return R.ok(authService.login(dto));
//    }

    /**
     * 获取验证码图片。
     *
     * <p>生成验证码图片，并返回给客户端。</p>
     *
     * @return 验证码VO信息。
     */
//    @GetMapping("/getCaptcha")
//    @ResponseBody
//    @Operation(summary = "获取验证码图片", description = "生成验证码图片")
//    @Log(module = "认证模块",title = "获取验证码图片", businessType = BusinessType.GET_DATA)
//    public R<Captcha> getCaptcha() {
//        Captcha captcha = verificationCodeMatch.getCaptcha();
//        return R.ok(captcha);
//    }

    /**
     * 根据手机号码获取手机验证码。
     *
     * <p>根据提供的手机号码，生成并发送手机验证码。</p>
     *
     * @param phoneNumber 手机号码。
     * @return 手机验证码VO信息。
     */
//    @GetMapping("/getPhoneCaptcha/{phoneNumber}")
//    @ResponseBody
//    @Operation(
//            summary = "根据手机号码获取手机验证码",
//            description = "根据提供的手机号码，生成并发送手机验证码。",
//            parameters = {
//                    @Parameter(name = "phoneNumber", description = "手机号码", required = true,in = ParameterIn.PATH)
//            }
//    )
//    @Log(module = "认证模块",title = "根据手机号码获取手机验证码", businessType = BusinessType.GET_DATA)
//    public R<CaptchaVO> getPhoneCaptcha(@PathVariable String phoneNumber) {
//        return R.ok(authService.getPhoneCaptcha(phoneNumber));
//    }
}
