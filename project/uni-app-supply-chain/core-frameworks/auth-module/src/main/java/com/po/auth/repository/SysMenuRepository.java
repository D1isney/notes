package com.po.auth.repository;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.auth.domain.dto.form.SysMenuFormDTO;
import com.po.auth.domain.dto.query.SysMenuQueryDTO;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.domain.vo.SysMenuJoinVO;
import com.po.auth.handler.code.SysMenuCodeGeneratorStrategy;
import com.po.auth.repository.mapper.SysMenuMapper;
import com.po.context.constant.NumberConstant;
import com.po.context.repository.service.IBaseServiceImpl;
import com.po.context.strategy.code.CodeGeneratorStrategy;
import jakarta.annotation.Resource;

import java.util.List;
import java.util.Objects;


/**
 * 菜单权限信息 服务实现类
 */
public class SysMenuRepository extends IBaseServiceImpl<SysMenuMapper,SysMenu, SysMenuJoinVO> {

    @Resource
    private SysMenuCodeGeneratorStrategy sysMenuCodeGenerator;

    /**
     * 获取符合条件的分页数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 分页结果，包含符合条件的数据列表
     */
    public Page<SysMenu> getCommonPageList(SysMenuQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        return where(lambdaQuery(),dto).page(dto.iPage());
    }


    /**
     * 获取符合条件的所有数据列表。
     * @param dto 包含查询条件的数据传输对象
     * @return 所有符合条件的数据列表
     */
    public List<SysMenu> limitList(SysMenuQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        LambdaQueryChainWrapper<SysMenu> where = where(lambdaQuery(),dto);
        if(dto.getPage() > NumberConstant.ZERO_INTEGER && dto.getLimit() > NumberConstant.ZERO_INTEGER){
            return where.page(dto.iPage()).getRecords();
        }
        return where.list();
    }

    public LambdaQueryChainWrapper<SysMenu> where(LambdaQueryChainWrapper<SysMenu> lambdaQuery,SysMenuQueryDTO dto){
        return lambdaQuery.eq(Objects.nonNull(dto.getId()),SysMenu::getId,dto.getId())
                .eq(Objects.nonNull(dto.getCreateId()),SysMenu::getCreateId,dto.getCreateId())
                .eq(Objects.nonNull(dto.getUpdateId()),SysMenu::getUpdateId,dto.getUpdateId())
                .in(CollUtil.isNotEmpty(dto.getIds()),SysMenu::getId,dto.getIds())
                .orderByDesc(SysMenu::getId);
    }

    public boolean delete(SysMenuQueryDTO dto){
        return lambdaUpdate()
                .eq(Objects.nonNull(dto.getId()),SysMenu::getId,dto.getId())
                .in(CollUtil.isNotEmpty(dto.getIds()),SysMenu::getId,dto.getIds())
                .remove();
    }

    /**
     * 检查是否唯一。
     *
     * @param dto 数据传输对象
     * @return 如果已存在，则返回大于0的计数；如果不存在，则返回0
     */
    public Long checkDataUnique(SysMenuFormDTO dto) {
        // 菜单权限名称唯一以及同级下菜单名称唯一
        return lambdaQuery()
                .and(query ->
                        query.eq(SysMenu::getMenuPermission, dto.getMenuPermission())
                                .or(q -> q.eq(SysMenu::getParentId, dto.getParentId())
                                        .eq(SysMenu::getMenuName, dto.getMenuName())
                                ))
                .count();
    }

    /**
     * 根据状态查询菜单列表
     * @param code 菜单状态
     * @return 菜单列表
     */
    public List<SysMenu> listByStatus(Integer code) {
        return lambdaQuery().eq(SysMenu::getMenuStatus, code).list();
    }

    /**
     * 根据用户id获取的对应的菜单列表
     *
     * @param userId 用户id
     * @return 菜单列表
     */
    public List<SysMenu> getMenuListByUserId(Long userId) {
        return this.baseMapper.getMenuListByUserId(userId);
    }

    /**
     * 根据角色ID查询菜单列表
     * @param roleId 角色ID
     * @return 菜单列表
     */
    public List<SysMenu> getMenuListByRoleId(Long roleId) {
        return this.baseMapper.getMenuListByRoleId(roleId);
    }

    /**
     * 根据菜单ID查询其子菜单列表
     * @param ids 菜单ID集合
     * @return
     */
    public List<SysMenu> getMenuChildrenListByIds(List<Long> ids) {
        return lambdaQuery().in(SysMenu::getParentId, ids).list();
    }


    @Override
    public CodeGeneratorStrategy codeGeneratorStrategy(){
        return sysMenuCodeGenerator;
    }



}