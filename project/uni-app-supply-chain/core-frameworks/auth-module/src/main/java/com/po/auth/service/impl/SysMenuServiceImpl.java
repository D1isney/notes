package com.po.auth.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.po.auth.application.domain.SysMenuDomainEntity;
import com.po.auth.application.model.SysMenuDomain;
import com.po.auth.cache.SysUserMenuCache;
import com.po.auth.constant.SysMenuConstant;
import com.po.auth.handler.convert.SysMenuConvert;
import com.po.auth.domain.dto.form.SysMenuFormDTO;
import com.po.auth.domain.dto.query.SysMenuQueryDTO;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.domain.entity.SysRoleMenu;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.domain.vo.RouterVO;
import com.po.auth.domain.vo.SysMenuTreeVO;
import com.po.auth.domain.vo.SysMenuVO;
import com.po.context.config.properties.auth.SecurityProperties;
import com.po.context.constant.auth.LoginErrorEnum;
import com.po.context.constant.auth.MenuTypeEnum;
import com.po.auth.repository.SysMenuRepository;
import com.po.auth.repository.SysRoleMenuRepository;
import com.po.auth.repository.SysUserRepository;
import com.po.auth.service.SysMenuService;
import com.po.auth.utils.MenuUtil;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.AssertUtil;
import com.po.context.common.utils.TreeBuilderUtil;
import com.po.context.config.validate.AddGroup;
import com.po.context.config.validate.UpdateGroup;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * 菜单权限信息 服务实现类
 */
public class SysMenuServiceImpl implements SysMenuService {

    private final SysMenuRepository sysMenuRepository;

    private final SysUserMenuCache sysUserMenuCache;

    private final SysRoleMenuRepository sysRoleMenuRepository;

    private final SysUserRepository sysUserRepository;

    private final SecurityProperties securityProperties;

    public SysMenuServiceImpl(SysMenuRepository sysMenuRepository, SysUserMenuCache sysUserMenuCache,
                              SysRoleMenuRepository sysRoleMenuRepository, SysUserRepository sysUserRepository,SecurityProperties securityProperties) {
        this.sysMenuRepository = sysMenuRepository;
        this.sysUserMenuCache = sysUserMenuCache;
        this.sysRoleMenuRepository = sysRoleMenuRepository;
        this.sysUserRepository = sysUserRepository;
        this.securityProperties = securityProperties;
    }

    /**
     * 根据条件获取所有数据列表。
     *
     * @return 数据列表
     */
    @Override
    public List<SysMenuVO> limitList(SysMenuQueryDTO dto) {
        List<SysMenu> list = sysMenuRepository.limitList(dto);
        return SysMenuConvert.INSTANCE.listSysMenuToListVO(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    @Override
    public SysMenuVO getInfoById(Long id) {
        SysMenu sysMenu = sysMenuRepository.getById(id);
        AssertUtil.isNull(sysMenu, ResultEnum.DATA_NOT_EXIST);
        return SysMenuConvert.INSTANCE.sysMenuToSysMenuVO(sysMenu);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    @Override
    public void saveOrUpdate(SysMenuFormDTO dto) {
        // 根据dto是否包含ID来确定是新增还是更新操作的类
        Class<?> groupClass = Objects.isNull(dto.getId()) ? AddGroup.class : UpdateGroup.class;
        // 验证传入的DTO对象是否合法，true表示需要进行非空验证
        AssertUtil.validateEntity(dto, true, groupClass);
        // 检查数据的唯一性
        checkDataUnique(dto);
        // 将DTO对象转换为SysMenu实体对象
        SysMenu sysMenu = SysMenuConvert.INSTANCE.sysMenuFormDTOToSysMenu(dto);
        // 保存或更新SysMenu实体对象到数据库
        SysMenuDomain sysMenuDomain = new SysMenuDomainEntity(sysMenu,securityProperties.getAuthorityType(),sysMenuRepository);
        boolean flag = sysMenuDomain.persist();
        // 如果是更新操作并且数据更新成功，则删除缓存
        if (Objects.nonNull(dto.getId()) && flag) {
            List<SysUser> userList = sysUserRepository.getUserListByMenuId(dto.getId());
            if(Objects.nonNull(sysUserMenuCache)) userList.forEach(user -> sysUserMenuCache.delete(user.getId()));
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
        //获取所有菜单
        List<Long> recursionMenuIds = sysMenuRepository.getBaseMapper().recursionMenuIds(ids);
        boolean flag = sysMenuRepository.removeByIds(ids); //将所有的菜单删除
        sysRoleMenuRepository.removeByMenuIds(recursionMenuIds); //删除角色对应的菜单
        if (flag) {
            List<SysUser> userList = sysUserRepository.getUserListByMenuIds(ids);
            if(Objects.nonNull(sysUserMenuCache)) userList.forEach(user -> sysUserMenuCache.delete(user.getId()));
        }
    }

    /**
     * 获取菜单树
     *
     * @return 菜单树
     */
    @Override
    public List<SysMenuTreeVO> getTreeList() {
        List<SysMenu> list = sysMenuRepository.list();
        List<SysMenuTreeVO> treeVOList = list.stream().map(SysMenuConvert.INSTANCE::sysMenuToSysMenuTreeVO).toList();
        return TreeBuilderUtil.buildTree(treeVOList, SysMenuConstant.ROOT_PARENT_ID, "id", "parentId", "children");
    }

    /**
     * 根据用户ID获取菜单列表
     *
     * @param userId 用户ID
     * @return 菜单列表
     */
    @Override
    public List<RouterVO> getMenuListByUserId(Long userId) {
        List<SysMenu> sysMenuList = Optional.ofNullable(sysUserMenuCache).
                                    flatMap(cache -> Optional.ofNullable(sysUserMenuCache.getMenuListByUserId(userId)))
                                    .orElseGet(() -> sysMenuRepository.getMenuListByUserId(userId));
        List<SysMenu> menuList = sysMenuList.stream().filter(menu -> !Objects.equals(menu.getMenuType(), MenuTypeEnum.BUTTON.getCode())).toList();
        return MenuUtil.makeRouter(menuList, SysMenuConstant.ROOT_PARENT_ID);
    }

    /**
     * 检查数据是否重复。
     *
     * @param dto 数据传输对象
     */
    private void checkDataUnique(SysMenuFormDTO dto) {
        Long count = sysMenuRepository.checkDataUnique(dto);
        AssertUtil.checkGreaterThan(count, SysMenuConstant.ROOT_PARENT_ID, ResultEnum.DATA_REPEAT_ERROR);
    }
}