package com.po.auth.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.auth.application.domain.SysMenuDomainEntity;
import com.po.auth.application.domain.SysRoleDomainEntity;
import com.po.auth.application.domain.SysRoleMenuDomainEntity;
import com.po.auth.application.model.SysMenuDomain;
import com.po.auth.application.model.SysRoleDomain;
import com.po.auth.application.model.SysRoleMenuDomain;
import com.po.auth.cache.SysUserRoleCache;
import com.po.auth.domain.dto.form.SavePermissionParamDTO;
import com.po.auth.domain.dto.form.SysRoleFormDTO;
import com.po.auth.domain.dto.query.SysRoleQueryDTO;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.domain.entity.SysRole;
import com.po.auth.domain.entity.SysRoleMenu;
import com.po.auth.domain.entity.SysUserRole;
import com.po.auth.domain.vo.SysMenuVO;
import com.po.auth.domain.vo.SysRoleVO;
import com.po.auth.handler.convert.SysMenuConvert;
import com.po.auth.handler.convert.SysRoleConvert;
import com.po.auth.repository.SysMenuRepository;
import com.po.auth.repository.SysRoleMenuRepository;
import com.po.auth.repository.SysRoleRepository;
import com.po.auth.repository.SysUserRoleRepository;
import com.po.auth.service.SysMenuService;
import com.po.auth.service.SysRoleService;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.enums.YesOrNoEnum;
import com.po.context.common.utils.AssertUtil;
import com.po.context.config.properties.auth.SecurityProperties;
import com.po.context.config.validate.AddGroup;
import com.po.context.config.validate.UpdateGroup;
import com.po.context.constant.NumberConstant;
import com.po.context.constant.auth.AuthorityTypeEnum;
import com.po.context.domain.dto.XyPoint;
import com.po.context.domain.vo.PageVO;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 角色信息 服务实现类
 */
public class SysRoleServiceImpl implements SysRoleService {

    private final SysRoleRepository sysRoleRepository;

    private final SysUserRoleRepository sysUserRoleRepository;

    private final SysRoleMenuRepository sysRoleMenuRepository;

    private final SysUserRoleCache sysUserRoleCache;

    private final SecurityProperties securityProperties;

    private final SysMenuRepository sysMenuRepository;

    private final SysMenuService menuService;

    public SysRoleServiceImpl(SysRoleRepository sysRoleRepository, SysUserRoleRepository sysUserRoleRepository, SysRoleMenuRepository sysRoleMenuRepository, SysUserRoleCache sysUserRoleCache, SecurityProperties securityProperties, SysMenuRepository sysMenuRepository,SysMenuService menuService) {
        this.sysRoleRepository = sysRoleRepository;
        this.sysUserRoleRepository = sysUserRoleRepository;
        this.sysRoleMenuRepository = sysRoleMenuRepository;
        this.sysUserRoleCache = sysUserRoleCache;
        this.securityProperties = securityProperties;
        this.sysMenuRepository = sysMenuRepository;
        this.menuService = menuService;
    }

    /**
     * 获取分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
     */
    @Override
    public PageVO getPageList(SysRoleQueryDTO dto) {
        Page<SysRole> pageList = sysRoleRepository.getPageList(dto);
        return new PageVO(pageList, SysRoleConvert.INSTANCE.listSysRoleToListVO(pageList.getRecords()));
    }

    /**
     * 根据条件获取所有数据列表。
     *
     * @return 数据列表
     */
    @Override
    public List<SysRoleVO> limitList(SysRoleQueryDTO dto) {
        List<SysRole> list = sysRoleRepository.limitList(dto);
        return SysRoleConvert.INSTANCE.listSysRoleToListVO(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    @Override
    public SysRoleVO getInfoById(Long id) {
        SysRole sysRole = sysRoleRepository.getById(id);
        AssertUtil.isNull(sysRole, ResultEnum.DATA_NOT_EXIST);
        return SysRoleConvert.INSTANCE.sysRoleToSysRoleVO(sysRole);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    @Override
    public void saveOrUpdate(SysRoleFormDTO dto) {
        Long roleId = dto.getId();
        // 根据dto是否包含ID来确定是新增还是更新操作的类
        Class<?> groupClass = Objects.isNull(roleId) ? AddGroup.class : UpdateGroup.class;
        // 验证传入的DTO对象是否合法，true表示需要进行非空验证
        AssertUtil.validateEntity(dto, true, groupClass);
        // 检查数据的唯一性
//        checkDataUnique(dto);
        // 将DTO对象转换为实体对象
        SysRole sysRole = SysRoleConvert.INSTANCE.sysRoleFormDTOToSysRole(dto);
        SysRoleDomain sysRoleDomain = new SysRoleDomainEntity(sysRole,sysRoleRepository);
        sysRoleDomain.persist();
        // 保存或更新实体对象到数据库
        boolean flag = sysRoleRepository.saveOrUpdate(sysRole);
        // 如果是更新操作并且数据更新成功，则删除缓存
        if (Objects.nonNull(roleId) && flag) {
            clearRoleAboutCache(roleId);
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
        if(CollUtil.isEmpty(ids)) return;
        AuthorityTypeEnum authorityType = securityProperties.getAuthorityType();
        sysUserRoleRepository.removeByRoleIds(ids);
        if (Objects.equals(authorityType, AuthorityTypeEnum.AUTHORITY) || Objects.equals(authorityType, AuthorityTypeEnum.AUTHORITY_PATH)) {
            // 当前权限模式为 authority 模式下
            // 校验角色是否关联菜单
            List<SysRoleMenu> sysRoleMenuList = sysRoleMenuRepository.getListByRoleIds(ids);
            menuService.removeByIds(sysRoleMenuList.stream().map(SysRoleMenu::getId).collect(Collectors.toList()));
            // 删除用户角色和角色菜单关联数据
            sysRoleMenuRepository.removeByRoleIds(ids);
        }
        // 删除角色数据
        sysRoleRepository.removeByIds(ids);
    }

    /**
     * 获取支持前端下拉框选择的角色列表
     *
     * @return 角色列表
     */
    @Override
    public List<XyPoint<Long,String>> getRoleListFormatSelect(SysRoleQueryDTO dto) {
        dto.setRoleStatus(YesOrNoEnum.YES.getCode());
        LambdaQueryChainWrapper<SysRole> select = sysRoleRepository.lambdaQuery().select(SysRole::getId, SysRole::getRoleName, SysRole::getRoleKey);
        List<SysRole> list = sysRoleRepository.where(select, dto).page(dto.iPage()).getRecords();
        return list.stream().map(SysRoleConvert.INSTANCE::sysRole2XyPoint).toList();
    }

    /**
     * 根据角色ID获取分配的权限菜单列表
     * @param roleId 角色ID
     * @return 权限菜单列表
     */
    @Override
    public List<SysMenuVO> getAssignPermissionMenuListByRoleId(Long roleId) {
        List<SysMenu> menuList = sysMenuRepository.getMenuListByRoleId(roleId);
        return SysMenuConvert.INSTANCE.listSysMenuToListVO(menuList);
    }

    /**
     * 为角色分配权限菜单
     * @param dto 参数
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveAssignPermission(SavePermissionParamDTO dto) {
        Long roleId = dto.getRoleId();
        SysRoleMenuDomain sysRoleMenuDomain = new SysRoleMenuDomainEntity(sysRoleMenuRepository);
        SysRoleDomain sysRoleDomain = new SysRoleDomainEntity(sysRoleRepository.getById(roleId),sysRoleRepository);
        List<SysMenuDomain> menuDomains = new ArrayList<>();
        List<SysMenu> menuList = sysMenuRepository.listByIds(dto.getSelectMenuIdList());
        for (SysMenu sysMenu : menuList) menuDomains.add(new SysMenuDomainEntity(sysMenu,securityProperties.getAuthorityType(),sysMenuRepository));
        sysRoleMenuDomain.allocate(sysRoleDomain,menuDomains);
        sysRoleMenuDomain.assignPermission();
        // 删除缓存
        clearRoleAboutCache(roleId);
    }


    /**
     * 清除角色相关的缓存。
     * @param roleId 角色id
     */
    private void clearRoleAboutCache(Long roleId) {
        // 删除缓存
        List<SysUserRole> sysUserRoleList = sysUserRoleRepository.getListByRoleId(roleId);
        List<Long> userIds = sysUserRoleList.stream().map(SysUserRole::getUserId).toList();
        if(Objects.nonNull(sysUserRoleCache)) userIds.forEach(sysUserRoleCache::delete);
    }
}