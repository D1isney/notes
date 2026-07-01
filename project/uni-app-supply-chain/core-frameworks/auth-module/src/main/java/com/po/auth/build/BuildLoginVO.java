package com.po.auth.build;

import cn.hutool.core.util.StrUtil;
import com.po.auth.domain.entity.SysUser;
import com.po.context.auth.login.form.LoginFormDTO;
import com.po.context.auth.login.vo.LoginVO;
import com.po.context.common.utils.SpringContextProvider;
import com.po.context.config.properties.auth.JWTProperties;


/**
 * 登录信息构建工具类。
 *
 * 此类用于构建登录成功后返回给客户端的登录信息对象。
 * 它依赖于Spring框架的上下文工具类来获取JWT配置属性，并使用这些属性来构建登录信息。
 */
public class BuildLoginVO {

    /**
     * JWT配置属性，用于获取JWT的头部名称和前缀。
     */
    public static final JWTProperties JWT_PROPERTIES = SpringContextProvider.getBean(JWTProperties.class);

    /**
     * 构建默认的登录信息对象。
     *
     * 该方法根据用户提供的详细信息、令牌值和登录参数模型来构建一个登录信息对象。
     * 它设置了用户ID、令牌值、令牌名称、是否包含前缀和设备信息。
     *
     * @param dto 用户详细信息对象，包含用户ID等信息。
     * @param tokenValue 生成的JWT令牌值。
     * @param model 登录参数模型，包含设备信息等。
     * @return 返回构建好的登录信息对象。
     */
    public static LoginVO buildDefaultLoginVO(SysUser dto, String tokenValue, LoginFormDTO model) {
        LoginVO loginVO = new LoginVO();
        loginVO.setUserId(dto.idAsLong());
        loginVO.setTokenValue(tokenValue);
        loginVO.setTokenName(JWT_PROPERTIES.getHeader());
        loginVO.setHasPrefix(StrUtil.isNotBlank(JWT_PROPERTIES.getPrefix()));
        loginVO.setDevice(model.getDevice());
        return loginVO;
    }

}
