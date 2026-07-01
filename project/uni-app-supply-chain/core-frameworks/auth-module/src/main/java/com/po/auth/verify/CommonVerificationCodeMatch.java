package com.po.auth.verify;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.google.code.kaptcha.Producer;
import com.po.auth.build.BuildCaptchaVO;
import com.po.auth.cache.CaptchaCache;
import com.po.auth.domain.vo.CaptchaVO;
import com.po.context.constant.auth.CaptchaErrorEnum;
import com.po.context.auth.constant.CaptchaConstant;
import com.po.context.auth.constant.CaptchaStrategyEnum;
import com.po.context.auth.constant.CaptchaTypeEnum;
import com.po.context.auth.valid.Captcha;
import com.po.context.auth.valid.VerificationCodeMatch;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import com.po.context.config.properties.auth.SecurityProperties;
import com.po.context.constant.CharacterConstants;
import com.po.context.constant.NumberConstant;
import org.springframework.util.FastByteArrayOutputStream;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;
import java.util.Optional;

public class CommonVerificationCodeMatch implements VerificationCodeMatch {


    private SecurityProperties securityProperties;
    /**
     * 验证码生成器，用于生成文本类型的验证码。
     */
    private Producer captchaProducer;

    /**
     * 数学运算验证码生成器，用于生成数学运算类型的验证码。
     */
    private Producer captchaProducerMath;

    /**
     * 验证码缓存，用于存储生成的验证码。
     */
    private CaptchaCache captchaCache;


    public CommonVerificationCodeMatch(SecurityProperties securityProperties, Producer captchaProducer, Producer captchaProducerMath, CaptchaCache captchaCache) {
        this.securityProperties = securityProperties;
        this.captchaProducer = captchaProducer;
        this.captchaProducerMath = captchaProducerMath;
        this.captchaCache = captchaCache;
    }

    /**
     * 生成验证码。
     *
     * <p>根据配置的验证码类型，生成文本或数学运算类型的验证码，并将其缓存。</p>
     *
     * @return 验证码视图对象，包含验证码ID和Base64编码的图像数据。
     */
    @Override
    public CaptchaVO getCaptcha() {
        // 生成随机id数
        String verifyCodeId = RandomUtil.randomNumbers(CaptchaConstant.CAPTCHA_ID_LENGTH);
        String captchaStr;
        String correctCaptchaContent = "";
        // 缓冲图像
        BufferedImage image = null;
        // 生成验证码
        if (Objects.equals(securityProperties.getCaptchaType(), CaptchaTypeEnum.MATH)) {
            String capText = captchaProducerMath.createText();
            captchaStr = capText.substring(NumberConstant.ZERO_INTEGER, capText.lastIndexOf(CharacterConstants.AT));
            correctCaptchaContent = capText.substring(capText.lastIndexOf(CharacterConstants.AT) + NumberConstant.ONE_INTEGER);
            image = captchaProducerMath.createImage(captchaStr);
        } else if (Objects.equals(securityProperties.getCaptchaType(), CaptchaTypeEnum.TEXT)) {
            captchaStr = correctCaptchaContent = captchaProducer.createText();
            image = captchaProducer.createImage(captchaStr);
        } else {
            throw new RRException(CaptchaErrorEnum.CAPTCHA_NONSUPPORT_ERROR);
        }
        // 缓存
        captchaCache.set(verifyCodeId, correctCaptchaContent);
        // 转换流信息写出
        FastByteArrayOutputStream os = new FastByteArrayOutputStream();
        try {
            assert image != null;
            ImageIO.write(image, CharacterConstants.JPG, os);
        } catch (IOException e) {
            throw new RRException(CaptchaErrorEnum.CAPTCHA_GENERATION_FAILED);
        }
        // 输出流转换为Base64
        String encode = CaptchaConstant.BASE_64 + Base64.encode(os.toByteArray());
        return BuildCaptchaVO.buildCaptcha(verifyCodeId, encode);
    }

    @Override
    public boolean isMatch(Captcha captcha) {
        // 非手机号登录，需要验证验证码参数（手机号模式已通过参数类的分组进行校验）
        if (!Objects.equals(CaptchaStrategyEnum.SMS, captcha.strategy()) && securityProperties.isEnabledVerifyCode()) {
            // 参数校验
            AssertUtil.isTrue(StrUtil.isBlank(captcha.verifyKey()), CaptchaErrorEnum.CAPTCHA_ID_NOT_PROVIDED);
            AssertUtil.isTrue(StrUtil.isBlank(captcha.verifyCode()), CaptchaErrorEnum.CAPTCHA_NOT_PROVIDED);
        }else if(securityProperties.isEnabledVerifyCode()){
            // 进行验证码校验
            Optional.ofNullable(captchaCache).ifPresent(cache->{
                String captchaContent = cache.get(captcha.verifyKey());
                AssertUtil.isTrue(StrUtil.isBlank(captchaContent), CaptchaErrorEnum.CAPTCHA_EXPIRED);
                AssertUtil.isFalse(captchaContent.equals(captcha.verifyCode()), CaptchaErrorEnum.CAPTCHA_INCORRECT);
            });
            // 验证码校验通过，删除验证码缓存
        }
        AssertUtil.isTrue(!Objects.isNull(captcha.verifyKey()) || !Objects.isNull(captcha.verifyCode()), CaptchaErrorEnum.CAPTCHA_INCORRECT);
        Optional.ofNullable(captchaCache).ifPresent(cache->cache.delete(captcha.verifyKey()));
        return true;
    }

}
