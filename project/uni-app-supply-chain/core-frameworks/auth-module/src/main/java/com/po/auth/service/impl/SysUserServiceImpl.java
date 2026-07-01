package com.po.auth.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.auth.application.domain.SysOrganizationDomainEntity;
import com.po.auth.application.domain.SysRoleDomainEntity;
import com.po.auth.application.domain.SysUserDomainEntity;
import com.po.auth.application.domain.SysUserRoleDomainEntity;
import com.po.auth.application.model.SysOrganizationDomain;
import com.po.auth.application.model.SysRoleDomain;
import com.po.auth.application.model.SysUserDomain;
import com.po.auth.application.model.SysUserRoleDomain;
import com.po.auth.cache.SysUserCache;
import com.po.auth.cache.SysUserMenuCache;
import com.po.auth.cache.SysUserRoleCache;
import com.po.auth.domain.dto.form.SysUserFormDTO;
import com.po.auth.domain.dto.query.SysUserQueryDTO;
import com.po.auth.domain.dto.query.SysUserRoleQueryDTOBuilder;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.domain.entity.SysOrganization;
import com.po.auth.domain.entity.SysRole;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.domain.vo.SysUserVO;
import com.po.auth.event.UpdateLoginOutUserEvent;
import com.po.auth.event.UpdateLoginUserAddressInfoEvent;
import com.po.auth.handler.convert.SysUserConvert;
import com.po.auth.repository.*;
import com.po.auth.service.SysUserService;
import com.po.context.auth.IdentifyRepository;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.enums.YesOrNoEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import com.po.context.common.utils.IpUtil;
import com.po.context.common.utils.RegexUtil;
import com.po.context.config.properties.auth.SecurityProperties;
import com.po.context.config.validate.AddGroup;
import com.po.context.config.validate.UpdateGroup;
import com.po.context.constant.CharacterConstants;
import com.po.context.constant.auth.AuthorityTypeEnum;
import com.po.context.constant.auth.LoginErrorEnum;
import com.po.context.domain.dto.XyzPoint;
import com.po.context.domain.vo.PageVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * 用户信息相关 服务实现类
 */
public class SysUserServiceImpl implements SysUserService , UserDetailsService, UserDetailsPasswordService {

    private static final Logger log = LoggerFactory.getLogger(SysUserServiceImpl.class);

    private final SysUserRepository sysUserRepository;

    private final SysUserCache sysUserCache;

    private final SysUserRoleRepository sysUserRoleRepository;

    private final SysUserRoleCache sysUserRoleCache;

    private final PasswordEncoder passwordEncoder;

    private final SecurityProperties securityProperties;

    private final IdentifyRepository identifyRepository;

    private final SysRoleRepository sysRoleRepository;

    private final SysOrganizationRepository sysOrganizationRepository;

    private final SysUserMenuCache sysUserMenuCache;

    private final SysMenuRepository sysMenuRepository;


    public SysUserServiceImpl(SysUserRepository sysUserRepository, SysUserCache sysUserCache,
                              SysUserRoleRepository sysUserRoleRepository, SysUserRoleCache sysUserRoleCache,
                              PasswordEncoder passwordEncoder, SecurityProperties securityProperties,
                              IdentifyRepository identifyRepository,SysRoleRepository sysRoleRepository,
                              SysOrganizationRepository sysOrganizationRepository,SysUserMenuCache sysUserMenuCache,SysMenuRepository sysMenuRepository) {
        this.sysUserRepository = sysUserRepository;
        this.sysUserCache = sysUserCache;
        this.sysUserRoleRepository = sysUserRoleRepository;
        this.sysUserRoleCache = sysUserRoleCache;
        this.passwordEncoder = passwordEncoder;
        this.securityProperties = securityProperties;
        this.identifyRepository = identifyRepository;
        this.sysRoleRepository = sysRoleRepository;
        this.sysOrganizationRepository = sysOrganizationRepository;
        this.sysUserMenuCache = sysUserMenuCache;
        this.sysMenuRepository = sysMenuRepository;
    }

    /**
     * 获取分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
    */
    @Override
    public PageVO getPageList(SysUserQueryDTO dto) {
        Page<SysUser> pageList = sysUserRepository.getCommonPageList(dto);
        processSensitiveInfo(pageList.getRecords());
        return new PageVO(pageList,SysUserConvert.INSTANCE.listSysUserToListVO(pageList.getRecords()));
    }

    @Override
    public List<SysUserVO> limitList(SysUserQueryDTO dto) {
        List<SysUser> list = sysUserRepository.limitList(dto);
        processSensitiveInfo(list);
        return SysUserConvert.INSTANCE.listSysUserToListVO(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    @Override
    public SysUserVO getInfoById(Long id) {
        SysUser sysUser = Optional.ofNullable(sysUserCache).flatMap(cache -> Optional.ofNullable(sysUserCache.get(id))).orElseGet(() -> sysUserRepository.getById(id));
        AssertUtil.isNull(sysUser, ResultEnum.DATA_NOT_EXIST);
        processSensitiveInfo(Collections.singletonList(sysUser));
        return SysUserConvert.INSTANCE.sysUserToSysUserVO(sysUser);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    @Override
    public void saveOrUpdate(SysUserFormDTO dto) {
        if (Objects.nonNull(dto.getId())) AssertUtil.validateEntity(dto, true, UpdateGroup.class);
        else AssertUtil.validateEntity(dto, true, AddGroup.class);
        SysUser sysUser = SysUserConvert.INSTANCE.sysUserFormDTOToSysUser(dto);
        //如果id为空,说明要添加.需要检查账号名的唯一性
        SysUserDomain sysUserDomain = sysUserDomain(sysUser);
        sysUserDomain.persist();//
        // 更新完成后删除缓存
        if (Objects.nonNull(dto.getId()) && Objects.nonNull(sysUserCache)) {
            sysUserCache.delete(dto.getId());
        }
    }

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeByIds(List<Long> ids) {
        sysUserRoleRepository.delete(SysUserRoleQueryDTOBuilder.newBuild().userIds(ids).build());
        sysUserRepository.removeByIds(ids);
        if(Objects.nonNull(sysUserCache)) sysUserCache.deleteBatch(ids);
    }

    /**
     * 为指定用户分配角色。
     * @param userId 用户ID
     * @param roleIds 角色ID列表
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void assignRole(Long userId, List<Long> roleIds) {
        SysUser sysUser = sysUserRepository.getById(userId);
        SysUserDomain sysUserDomain = sysUserDomain(sysUser);
        List<SysRoleDomain> sysRoleDomainList = new ArrayList<>();
        List<SysRole> sysRoles = sysRoleRepository.listByIds(roleIds);
        for (SysRole sysRole : sysRoles) {
            SysRoleDomain sysRoleDomain = new SysRoleDomainEntity(sysRole,sysRoleRepository);
            sysRoleDomainList.add(sysRoleDomain);
        }
        SysUserRoleDomain sysUserRoleDomain = new SysUserRoleDomainEntity(sysUserRoleRepository,sysUserDomain,sysRoleDomainList);
        sysUserRoleDomain.allocateRoles2User();
        if(Objects.nonNull(sysUserRoleCache)) sysUserRoleCache.delete(userId);
    }

    @Override
        public void changePassword(String oldPassword, String newPassword) {
        SysUser identifyMember = (SysUser) identifyRepository.curMember();
        sysUserDomain(identifyMember).changePassword(oldPassword,newPassword,passwordEncoder);
    }

    @Override
    public void resetPassword(Long userId) {
        SysUser identifyMember = sysUserRepository.getById(userId);
        sysUserDomain(identifyMember).resetPassword(passwordEncoder);
    }

    @Override
    public List<XyzPoint<Long,String,String>> selectList(SysUserQueryDTO dto) {
        List<SysUser> records = sysUserRepository.where(sysUserRepository.lambdaQuery().select(SysUser::getId, SysUser::getName, SysUser::getUsername), dto).page(dto.iPage()).getRecords();
        return records.stream().map(SysUserConvert.INSTANCE::sysUser2XyzPoint).toList();
    }

    private SysUserDomain sysUserDomain(SysUser identifyMember) {
        SysUserDomain sysUserDomain = new SysUserDomainEntity(identifyMember,securityProperties.getSuperManager(),sysUserRepository,passwordEncoder);
        sysUserDomain.setUsernameAndPasswordLength(securityProperties.getUsernameLengthMin(),
                                                    securityProperties.getUsernameLengthMax(),
                                                    securityProperties.getPasswordLengthMin(),
                                                    securityProperties.getPasswordLengthMax());
        sysUserDomain.defaultPassword(securityProperties.getDefaultPassword());
        if(Objects.nonNull(identifyMember.getSysOrganizationId())) {
            SysOrganization sysOrganization = sysOrganizationRepository.getById(identifyMember.getSysOrganizationId());
            SysOrganizationDomain sysOrganizationDomain = new SysOrganizationDomainEntity(sysOrganization,sysOrganizationRepository);
            sysUserDomain.setOrganization(sysOrganizationDomain);
        }
        return sysUserDomain;
    }



    /**
     * 更新用户登录信息。
     * @param event 更新登录信息的事件对象
     */
    @Async("taskExecutor")
    @EventListener
    public void updateLoginInfo(UpdateLoginUserAddressInfoEvent event){
        String ipAddr = IpUtil.getIpAddr(event.getRequest());
        String addr = IpUtil.getHomeAddrByIp(ipAddr);
        sysUserRepository.updateCurrentUserIpAndAddr(event.getSysUser(),ipAddr,addr);
        log.info("用户[{}]登录信息更新成功，IP:{},地址:{}",event.getSysUser().getName(),ipAddr,addr);
    }

    @Async("taskExecutor")
    @EventListener
    public void updateLoginOutInfo(UpdateLoginOutUserEvent event){
        SysUser sysUser = event.getSysUser();
        sysUser.setOnlineStatus(YesOrNoEnum.NO.getCode());
        sysUserRepository.getBaseMapper().updateNotEmpty(sysUser);
        log.info("用户[{}]显现信息更新成功!", sysUser.getName());
    }

    private void processSensitiveInfo(List<SysUser> sysUserList) {
        if(!CollUtil.isEmpty(sysUserList)) sysUserList.forEach(sysUser -> sysUser.setPassword(CharacterConstants.ASTERISK));
    }


    /**
     * 根据用户名获取用户信息。
     *
     * <p>该方法实现了UserDetailsService接口的loadUserByUsername方法，用于Spring Security的用户认证。</p>
     *
     * @param username 用户名
     * @return 用户信息
     * @throws UsernameNotFoundException 用户名未找到异常
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return loadUserDetails(username);
    }

    /**
     * 根据手机号获取用户信息。
     *
     * <p>该方法用于手机号登录的场景，通过手机号查询用户信息并返回。</p>
     *
     * @param phone 手机号
     * @return 用户信息
     * @throws UsernameNotFoundException 用户名未找到异常
     */
    @Override
    public UserDetails loadUserByPhone(String phone) throws UsernameNotFoundException {
        return loadUserDetails(phone);
    }

    /**
     * 加载用户详细信息。
     *
     * <p>该方法根据用户名或手机号查询用户信息，并设置用户权限。</p>
     *
     * @param identifier 用户名或手机号
     * @return 用户信息
     * @throws UsernameNotFoundException 用户名未找到异常
     */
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

    /**
     * 更新用户密码。
     *
     * <p>该方法实现了UserDetailsPasswordService接口的updatePassword方法，用于在用户登录时自动更新密码。</p>
     *
     * @param user 用户信息
     * @param newPassword 新密码
     * @return 更新后的用户信息
     */
    @Override
    public UserDetails updatePassword(UserDetails user, String newPassword) {
        // 升级密码
        sysUserRepository.upgradePassword(user.getUsername(), newPassword);
        return user;
    }

    /**
     * 获取用户权限。
     *
     * <p>该方法根据用户ID和权限类型，从SysUserRoleCache和SysUserMenuCache中获取用户的角色和菜单权限。</p>
     *
     * @param userId 用户ID
     * @param type 权限类型
     * @return 用户权限集合
     */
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
}