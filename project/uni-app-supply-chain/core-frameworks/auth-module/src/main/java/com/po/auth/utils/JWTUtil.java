package com.po.auth.utils;

import cn.hutool.json.JSONObject;
import cn.hutool.jwt.JWT;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.auth.template.JwtTemplate;
import com.po.context.common.utils.AssertUtil;
import com.po.context.common.utils.SpringContextProvider;

import java.util.Map;

/**
 * jwt 操作工具类封装
 */
public class JWTUtil {
	/**
	 * jwt配置对象
	 */
	public static final JWTProperties JWT_PROPERTIES = SpringContextProvider.getBean(JWTProperties.class);

	/**
	 * 底层 jwtTemplate 对象
	 */
	public static JwtTemplate jwtTemplate = new JwtTemplate();


	/**
	 * 获取 jwt 秘钥
	 * @return jwt 秘钥
	 */
	private static String getJwtSecretKey() {
		String jwtSecretKey = JWT_PROPERTIES.getJwtSecretKey();
		AssertUtil.isNull(jwtSecretKey, "请配置 jwt 秘钥");
		return jwtSecretKey;
	}

	/**
	 * 创建 jwt
	 * @param loginId 账号id
	 * @param device 设备类型
	 * @param timeout token有效期 (单位 秒)
	 * @param extraData 扩展数据
	 * @return jwt-token
	 */
	public static String createToken( Object loginId, String device,
									 long timeout, Map<String, Object> extraData) {
		return jwtTemplate.createToken(loginId, device, timeout, extraData, getJwtSecretKey());
	}

	
	// ------ 解析 

    /**
     * jwt 解析 
     * @param token Jwt-Token值
     * @return 解析后的jwt 对象 
     */
    public static JWT parseToken(String token) {
		return jwtTemplate.parseToken(token, getJwtSecretKey());
    }

    /**
     * 获取 jwt 数据载荷 （校验 sign、loginType、timeout） 
     * @param token token值
     * @return 载荷 
     */
    public static JSONObject getPayloads(String token) {
    	return jwtTemplate.getPayloads(token, getJwtSecretKey());
    }

    /**
     * 获取 jwt 代表的账号id
     * @param token Token值
     * @return 值
     */
    public static Long getLoginId(String token) {
    	return jwtTemplate.getLoginId(token,getJwtSecretKey());
    }

	public static String getDevice(String token) {
		return jwtTemplate.getDevice(token,getJwtSecretKey());
	}

}
