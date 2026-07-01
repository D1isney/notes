/*
package com.po.auth.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.po.auth.cache.SysUserMenuCache;
import com.po.auth.cache.SysUserRoleCache;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.domain.entity.SysRole;
import com.po.auth.domain.entity.SysUser;
import com.po.context.constant.auth.AuthorityTypeEnum;
import com.po.context.constant.auth.LoginErrorEnum;
import com.po.auth.repository.SysMenuRepository;
import com.po.auth.repository.SysRoleRepository;
import com.po.auth.repository.SysUserRepository;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import com.po.context.common.utils.RegexUtil;
import com.po.context.config.properties.auth.SecurityProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

*/
/**
 * 自定义用户认证服务实现类。
 *
 * <p>该类实现了UserDetailsService和UserDetailsPasswordService接口，用于处理系统用户的认证和密码更新。</p>
 *
 * <p>主要功能包括：</p>
 * <ul>
 * <li>根据用户名或手机号获取用户信息：通过SysUserRepository查询用户信息，并转换为Spring Security的UserDetails对象。</li>
 * <li>获取用户权限：根据用户ID和权限类型，从SysUserRoleCache和SysUserMenuCache中获取用户的角色和菜单权限。</li>
 * <li>密码更新：在用户登录时自动更新密码。</li>
 * </ul>
 *
 * @see UserDetailsService
 * @see UserDetailsPasswordService
 * @see SysUserRepository
 * @see SecurityProperties
 * @see SysUserRoleCache
 * @see SysUserMenuCache
 *//*

public class CustomUserDetailsServiceImpl implements UserDetailsService, UserDetailsPasswordService {

    private static final Logger log = LoggerFactory.getLogger(CustomUserDetailsServiceImpl.class);

    private final SysUserRepository sysUserRepository;

    private final SecurityProperties securityProperties;

    private final SysUserRoleCache sysUserRoleCache;

    private final SysUserMenuCache sysUserMenuCache;

    private final SysRoleRepository sysRoleRepository;

    private final SysMenuRepository sysMenuRepository;


    public CustomUserDetailsServiceImpl(SysUserRepository sysUserRepository, SecurityProperties securityProperties, SysUserRoleCache sysUserRoleCache, SysUserMenuCache sysUserMenuCache, SysRoleRepository sysRoleRepository, SysMenuRepository sysMenuRepository) {
        this.sysUserRepository = sysUserRepository;
        this.securityProperties = securityProperties;
        this.sysUserRoleCache = sysUserRoleCache;
        this.sysUserMenuCache = sysUserMenuCache;
        this.sysRoleRepository = sysRoleRepository;
        this.sysMenuRepository = sysMenuRepository;
    }

    */
/**
     * 根据用户名获取用户信息。
     *
     * <p>该方法实现了UserDetailsService接口的loadUserByUsername方法，用于Spring Security的用户认证。</p>
     *
     * @param username 用户名
     * @return 用户信息
     * @throws UsernameNotFoundException 用户名未找到异常
     *//*

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return loadUserDetails(username);
    }

    */
/**
     * 根据手机号获取用户信息。
     *
     * <p>该方法用于手机号登录的场景，通过手机号查询用户信息并返回。</p>
     *
     * @param phone 手机号
     * @return 用户信息
     * @throws UsernameNotFoundException 用户名未找到异常
     *//*

    public UserDetails loadUserByPhone(String phone) throws UsernameNotFoundException {
        return loadUserDetails(phone);
    }

    */
/**
     * 加载用户详细信息。
     *
     * <p>该方法根据用户名或手机号查询用户信息，并设置用户权限。</p>
     *
     * @param identifier 用户名或手机号
     * @return 用户信息
     * @throws UsernameNotFoundException 用户名未找到异常
     *//*

    private UserDetails loadUserDetails(String identifier) throws UsernameNotFoundException {
        try {
            SysUser sysUser;
            String msg;
            if (RegexUtil.isValidPhone(identifier)) {
                sysUser = sysUserRepository.getInfoByPhone(identifier);
                msg = LoginErrorEnum.PHONE_NUMBER_ERROR.getMsg();
            } else {
                sysUser = sysUserRepository.getInfoByUserName(identifier);
                msg = LoginErrorEnum.USER_NAME_OR_PASSWORD_ERROR.getMsg();
            }
            AssertUtil.isNull(sysUser, msg);
            sysUser.setAuthorities(getAuthorities(sysUser.getId(), securityProperties.getAuthorityType()));
            return sysUser;
        } catch (Exception e) {
            log.error("用户认证异常: {}", e.getMessage(),e);
            throw e;
        }
    }

    */
/**
     * 更新用户密码。
     *
     * <p>该方法实现了UserDetailsPasswordService接口的updatePassword方法，用于在用户登录时自动更新密码。</p>
     *
     * @param user 用户信息
     * @param newPassword 新密码
     * @return 更新后的用户信息
     *//*

    @Override
    public UserDetails updatePassword(UserDetails user, String newPassword) {
        // 升级密码
        sysUserRepository.upgradePassword(user.getUsername(), newPassword);
        return user;
    }

    */
/**
     * 获取用户权限。
     *
     * <p>该方法根据用户ID和权限类型，从SysUserRoleCache和SysUserMenuCache中获取用户的角色和菜单权限。</p>
     *
     * @param userId 用户ID
     * @param type 权限类型
     * @return 用户权限集合
     *//*

    private Collection<? extends GrantedAuthority> getAuthorities(Long userId, AuthorityTypeEnum type) {
        if (Objects.equals(type, AuthorityTypeEnum.USER)) {
            return CollUtil.newArrayList();
        } else if (Objects.equals(type, AuthorityTypeEnum.ROLE)) {
            List<SysRole> sysRoles = Optional.ofNullable(sysUserRoleCache).
                    flatMap(cache -> Optional.ofNullable(sysUserRoleCache.getRoleListByUserId(userId)))
                    .orElse(sysRoleRepository.getRoleListByUserId(userId));
//            AssertUtil.isEmpty(sysRoles, LoginErrorEnum.CURRENT_USER_NOT_ROLE);
            return sysRoles.stream()
                    .map(role -> new SimpleGrantedAuthority(role.getRoleKey()))
                    .toList();
        } else if (Objects.equals(type, AuthorityTypeEnum.AUTHORITY)) {
            List<SysMenu> sysMenus = Optional.ofNullable(sysUserMenuCache)
                                            .flatMap(cache -> Optional.ofNullable(sysUserMenuCache.getMenuListByUserId(userId)))
                                            .orElse(sysMenuRepository.getMenuListByUserId(userId));
//            AssertUtil.isEmpty(sysMenus, LoginErrorEnum.CURRENT_USER_NOT_PERMISSION);
            return sysMenus.stream()
                    .map(menu -> new SimpleGrantedAuthority(menu.getMenuPermission()))
                    .toList();
        }else {
            throw new RRException(LoginErrorEnum.AUTHORITY_UNSUPPORTED);
        }
    }
}*/
