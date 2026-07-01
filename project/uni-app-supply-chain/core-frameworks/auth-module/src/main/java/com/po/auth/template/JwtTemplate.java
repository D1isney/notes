package com.po.auth.template;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.json.JSONException;
import cn.hutool.json.JSONObject;
import cn.hutool.jwt.JWT;
import cn.hutool.jwt.JWTException;
import cn.hutool.jwt.signers.JWTSigner;
import cn.hutool.jwt.signers.JWTSignerUtil;
import com.po.auth.constant.JWTConstant;
import com.po.context.constant.auth.TokenErrorEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * jwt 操作模板方法封装
 *
 * @author click33
 * @since 1.31.0
 */
public class JwtTemplate {

    private static final Logger log = LoggerFactory.getLogger(JwtTemplate.class);

    /**
     * 创建 jwt （
     * @param loginId   账号id
     * @param device    设备类型
     * @param timeout   token有效期 (单位 秒)
     * @param extraData 扩展数据
     * @param secretKey 秘钥
     * @return jwt-token
     */
    public String createToken(Object loginId, String device,
                              long timeout, Map<String, Object> extraData, String secretKey) {
        long effTime = timeout;
        if (timeout != JWTConstant.NEVER_EXPIRE) {
            effTime = timeout * 1000 + System.currentTimeMillis();
        }
        // 创建
        JWT jwt = JWT.create()
                .setPayload(JWTConstant.LOGIN_ID, loginId)
                .setPayload(JWTConstant.DEVICE, device)
                .setPayload(JWTConstant.EFF, effTime)
                // 塞入一个随机字符串，防止同账号同一毫秒下每次生成的 token 都一样的
                .setPayload(JWTConstant.RN_STR, RandomUtil.randomString(32))
                .addPayloads(extraData)
                ;
        // 返回
        return generateToken(jwt, secretKey);
    }

    /**
     * 为 JWT 对象和 secretKey 秘钥，生成 token 字符串
     *
     * @param jwt       JWT构建对象
     * @param secretKey 秘钥
     * @return 根据 JWT 对象和 secretKey 秘钥，生成的 token 字符串
     */
    public String generateToken(JWT jwt, String secretKey) {
        return jwt.setSigner(createSigner(secretKey)).sign();
    }

    /**
     * 返回 jwt 使用的签名算法
     *
     * @param secretKey 秘钥
     * @return /
     */
    public JWTSigner createSigner(String secretKey) {
        return JWTSignerUtil.hs256(secretKey.getBytes());
    }

    // ------ 解析

    /**
     * jwt 解析
     *
     * @param token          Jwt-Token值
     * @param secretKey      秘钥
     * @return 解析后的jwt 对象
     */
    public JWT parseToken(String token, String secretKey) {
        AssertUtil.isNull(secretKey, "请配置 jwt 秘钥");
        AssertUtil.isNull(token, "token不可为空");
        // 解析
        JWT jwt;
        try {
            jwt = JWT.of(token);
        } catch (JWTException | JSONException e) {
            log.error("jwt 解析失败：{}", token, e);
            throw new RRException(TokenErrorEnum.TOKEN_PARSE_ERROR);
        }
        // 校验 Token 签名
        boolean verify = jwt.setSigner(createSigner(secretKey)).verify();
        if (!verify) {
            log.error("jwt 签名无效：{}", token);
            throw new RRException(TokenErrorEnum.INVALID_KEY_ERROR);
        }
        // 返回 
        return jwt;
    }

    /**
     * 获取 jwt 数据载荷 （校验 sign、loginType、timeout）
     *
     * @param token     token值
     * @param secretKey 秘钥
     * @return 载荷
     */
    public JSONObject getPayloads(String token, String secretKey) {
        return parseToken(token, secretKey).getPayloads();
    }


    /**
     * 获取 jwt 代表的账号id
     *
     * @param token     Token值
     * @param secretKey 秘钥
     * @return 值
     */
    public Long getLoginId(String token, String secretKey) {
        return getPayloads(token, secretKey).getLong(JWTConstant.LOGIN_ID);
    }

    /**
     * 获取 jwt 代表的账号id
     *
     * @param token     Token值
     * @param secretKey 秘钥
     * @return 值
     */
    public String getDevice(String token, String secretKey) {
        return getPayloads(token, secretKey).getStr(JWTConstant.DEVICE);
    }
}
