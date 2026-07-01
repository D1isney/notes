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
package com.po.context.common.listen;


/**
 * token 侦听器
 */
public interface TokenListener {

	/**
	 * 每次登录时触发
	 * @param loginId 账号id
	 * @param tokenValue 本次登录产生的 token 值 
	 * @param userName   用户名
	 */
	void doLogin(Long loginId, String tokenValue,String userName);
			
	/**
	 * 每次注销时触发
	 * @param loginId 账号id
	 * @param tokenValue token值
	 * @param userName   用户名
	 */
	void doLogout(Object loginId, String tokenValue,String userName);
	
	/**
	 * 每次被踢下线时触发
	 * @param loginId 账号id 
	 * @param tokenValue token值
	 * @param userName   用户名
	 */
	void doKickOut(Object loginId, String tokenValue,String userName);

	/**
	 * 每次被顶下线时触发
	 * @param loginId 账号id
	 * @param tokenValue token值
	 * @param userName   用户名
	 */
	void doReplaced( Object loginId, String tokenValue,String userName);

	/**
	 * 每次被封禁时触发
	 * @param loginId 账号id
	 * @param disableTime 封禁时长，单位: 秒
	 * @param userName   用户名
	 */
	void doDisable(Object loginId, long disableTime,String userName);

	/**
	 * 每次被解封时触发
	 * @param loginId 账号id
	 * @param userName   用户名
	 */
	void doUntieDisable(Object loginId,String userName);

}
