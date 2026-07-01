package com.po.auth.strategy.login;

import com.po.context.auth.login.form.LoginFormDTO;
import com.po.context.auth.login.form.LoginOutFormDTO;
import com.po.context.auth.login.vo.LoginVO;

/**
 * 登录策略接口。
 *
 * <p>该接口定义了登录策略的基本方法，用于不同登录方式的实现。</p>
 *
 * @see com.po.context.auth.login.form.LoginFormDTO
 * @see LoginVO
 */
public interface LoginStrategy {
    /**
     * 执行登录操作。
     *
     * <p>该方法根据传入的登录参数数据传输对象和登录参数模型，执行具体的登录认证逻辑。</p>
     *
     * @param dto 登录参数数据传输对象，包含客户端发送的登录信息。
     * @return 登录视图对象，包含登录结果和用户信息。
     */
    LoginVO login(LoginFormDTO dto);

    boolean logout(LoginOutFormDTO loginOutFormDTO);

}