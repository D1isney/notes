package com.po.auth.repository;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.auth.domain.dto.form.SysRoleMenuFormDTO;
import com.po.auth.domain.dto.query.SysRoleMenuQueryDTO;
import com.po.auth.domain.entity.SysRoleMenu;
import com.po.auth.domain.vo.SysRoleMenuJoinVO;
import com.po.auth.handler.code.SysRoleMenuCodeGeneratorStrategy;
import com.po.auth.repository.mapper.SysRoleMenuMapper;
import com.po.context.constant.NumberConstant;
import com.po.context.repository.service.IBaseServiceImpl;
import com.po.context.strategy.code.CodeGeneratorStrategy;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;


/**
 * 角色和菜单关联信息 服务实现类
 */
@Repository
public class SysRoleMenuRepository extends IBaseServiceImpl<SysRoleMenuMapper,SysRoleMenu, SysRoleMenuJoinVO> {


    @Resource
    private SysRoleMenuCodeGeneratorStrategy sysRoleMenuCodeGenerator;


    /**
     * 获取符合条件的分页数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 分页结果，包含符合条件的数据列表
     */
    public Page<SysRoleMenu> getCommonPageList(SysRoleMenuQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        return where(lambdaQuery(),dto).page(dto.iPage());
    }

    /**
     * 检查是否唯一。
     *
     * @param dto 数据传输对象
     * @return 如果已存在，则返回大于0的计数；如果不存在，则返回0
     */
    public Long checkDataUnique(SysRoleMenuFormDTO dto) {
        // todo 根据业务补充需要唯一限制的条件
        return lambdaQuery().ne(Objects.nonNull(dto.getId()),SysRoleMenu::getId, dto.getId()).count();
    }

    /**
     * 获取符合条件的所有数据列表。
     * @param dto 包含查询条件的数据传输对象
     * @return 所有符合条件的数据列表
     */
    public List<SysRoleMenu> limitList(SysRoleMenuQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        LambdaQueryChainWrapper<SysRoleMenu> where = where(lambdaQuery(),dto);
        if(dto.getPage() > NumberConstant.ZERO_INTEGER && dto.getLimit() > NumberConstant.ZERO_INTEGER){
            return where.page(dto.iPage()).getRecords();
        }
        return where.list();
    }

    public LambdaQueryChainWrapper<SysRoleMenu> where(LambdaQueryChainWrapper<SysRoleMenu> lambdaQuery,SysRoleMenuQueryDTO dto){
        return lambdaQuery
                .eq(Objects.nonNull(dto.getRoleId()),SysRoleMenu::getRoleId,dto.getRoleId())
                .eq(Objects.nonNull(dto.getId()),SysRoleMenu::getId,dto.getId())
                .eq(Objects.nonNull(dto.getCreateId()),SysRoleMenu::getCreateId,dto.getCreateId())
                .eq(Objects.nonNull(dto.getUpdateId()),SysRoleMenu::getUpdateId,dto.getUpdateId())
                .in(CollUtil.isNotEmpty(dto.getIds()),SysRoleMenu::getId,dto.getIds())
                .in(CollUtil.isNotEmpty(dto.getRoleIds()),SysRoleMenu::getRoleId,dto.getRoleIds())
                .orderByDesc(SysRoleMenu::getId);
    }

    public boolean delete(SysRoleMenuQueryDTO dto){
        return lambdaUpdate()
                .eq(Objects.nonNull(dto.getId()),SysRoleMenu::getId,dto.getId())
                .in(CollUtil.isNotEmpty(dto.getIds()),SysRoleMenu::getId,dto.getIds())
                .remove();
    }



    /**
     * 根据角色ID删除角色和菜单关联信息
     *
     * @param ids 角色ID列表
     */
    public void removeByRoleIds(List<Long> ids) {
        lambdaUpdate().in(SysRoleMenu::getRoleId, ids).remove();
    }

    /**
     * 根据菜单ID查询角色和菜单关联信息
     *
     * @param ids 菜单ID列表
     * @return 角色和菜单关联信息列表
     */
    public List<SysRoleMenu> getListByMenuIds(List<Long> ids) {
        return lambdaQuery().in(SysRoleMenu::getMenuId, ids).list();
    }

    /**
     * 根据角色ID查询角色和菜单关联信息
     *
     * @param ids 角色ID列表
     * @return 角色和菜单关联信息列表
     */
    public List<SysRoleMenu> getListByRoleIds(List<Long> ids) {
        return lambdaQuery().in(SysRoleMenu::getRoleId, ids).list();
    }

    /**
     * 根据角色ID删除角色和菜单关联信息
     *
     * @param roleId 角色ID
     */
    public void removeByRoleId(Long roleId) {
        lambdaUpdate().eq(SysRoleMenu::getRoleId, roleId).remove();
    }

    /**
     * 保存角色和菜单关联信息
     *
     * @param roleId         角色ID
     * @param selectMenuList 选中的菜单
     */
    public void saveAssignPermission(Long roleId, List<Long> selectMenuList) {
        this.baseMapper.saveAssignPermission(roleId, selectMenuList);
    }

    /**
     * 根据菜单ID删除角色和菜单关联信息
     * @param deleteMenuIds 菜单ID列表
     */
    public void removeByMenuIds(List<Long> deleteMenuIds) {
        lambdaUpdate().in(SysRoleMenu::getMenuId, deleteMenuIds).remove();
    }

    @Override
    public CodeGeneratorStrategy codeGeneratorStrategy(){
        return sysRoleMenuCodeGenerator;
    }


}