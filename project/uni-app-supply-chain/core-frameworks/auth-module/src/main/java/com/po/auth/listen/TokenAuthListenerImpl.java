/*
 * Copyright 2020-2099 sa-token.cc
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.po.auth.listen;


import com.po.auth.repository.SysUserRepository;
import com.po.context.common.enums.YesOrNoEnum;
import com.po.context.common.listen.TokenListener;
import com.po.context.common.utils.SpringContextProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.InitializingBean;

import java.util.Objects;

/**
 * Token 侦听器
 *
 */
public class TokenAuthListenerImpl implements TokenListener, InitializingBean {

	private static final Logger log = LoggerFactory.getLogger(TokenAuthListenerImpl.class);

	public static SysUserRepository sysUserRepository;

	/**
	 * 每次登录时触发
	 *
	 * @param loginId    账号id
	 * @param tokenValue 本次登录产生的 token 值
	 * @param userName   用户名
	 */
	@Override
	public void doLogin(Long loginId, String tokenValue,String userName) {
		log.info("账号id: {} ，账号用户名: {} 登录成功，本次登录 token 为: {}", loginId,userName, tokenValue);
//		if(Objects.isNull(sysUserRepository)) {
//			try {
//				afterPropertiesSet();
//			}catch (Exception e) {
//				e.printStackTrace();
//			}
//		}
//		sysUserRepository.updateCurrentUserOnlineStatusAndLastTime(loginId,YesOrNoEnum.YES.getCode());
	}

	/**
	 * 每次注销时触发
	 *
	 * @param loginId    账号id
	 * @param tokenValue token值
	 * @param userName   用户名
	 */
	@Override
	public void doLogout(Object loginId, String tokenValue,String userName) {
		log.info("账号id: {} ，账号用户名: {} 注销成功，本次注销 token 为: {}", loginId,userName, tokenValue);
	}

	/**
	 * 每次被踢下线时触发
	 *
	 * @param loginId    账号id
	 * @param tokenValue token值
	 * @param userName   用户名
	 */
	@Override
	public void doKickOut(Object loginId, String tokenValue,String userName) {
		log.info("账号id: {} ，账号用户名: {} 被踢下线，本次踢出 token 为: {}", loginId, userName, tokenValue);
	}

	/**
	 * 每次被顶下线时触发
	 *
	 * @param loginId    账号id
	 * @param tokenValue token值
	 * @param userName   用户名
	 */
	@Override
	public void doReplaced(Object loginId, String tokenValue,String userName) {
		log.info("账号id: {} ，账号用户名: {} 被顶下线，本次顶出 token 为: {}", loginId, userName, tokenValue);
	}

	/**
	 * 每次被封禁时触发
	 *
	 * @param loginId     账号id
	 * @param disableTime 封禁时长，单位: 秒
	 * @param userName   用户名
	 */
	@Override
	public void doDisable(Object loginId, long disableTime,String userName) {
		log.info("账号id: {} ，账号用户名: {} 被封禁，封禁时长为: {} 秒", loginId, userName, disableTime);
	}

	/**
	 * 每次被解封时触发
	 *
	 * @param loginId 账号id
	 * @param userName   用户名
	 */
	@Override
	public void doUntieDisable(Object loginId,String userName) {
		log.info("账号id: {} ，账号用户名: {} 被解封", loginId, userName);
	}

	@Override
	public void afterPropertiesSet() throws Exception {
		sysUserRepository = SpringContextProvider.getBean(SysUserRepository.class);
	}
}
