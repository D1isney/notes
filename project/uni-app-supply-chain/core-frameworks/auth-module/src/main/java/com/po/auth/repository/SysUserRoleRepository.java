package com.po.auth.repository;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.po.auth.domain.dto.form.SysUserRoleFormDTO;
import com.po.auth.domain.dto.query.SysUserRoleQueryDTO;
import com.po.auth.domain.entity.SysUserRole;
import com.po.auth.domain.vo.SysUserRoleJoinVO;
import com.po.auth.handler.code.SysUserRoleCodeGeneratorStrategy;
import com.po.auth.repository.mapper.SysUserRoleMapper;
import com.po.context.constant.NumberConstant;
import com.po.context.repository.service.IBaseServiceImpl;
import com.po.context.strategy.code.CodeGeneratorStrategy;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;


/**
 * 用户和角色关联信息 服务实现类
 */
@Repository
public class SysUserRoleRepository extends IBaseServiceImpl<SysUserRoleMapper,SysUserRole, SysUserRoleJoinVO> {

    @Resource
    private SysUserRoleCodeGeneratorStrategy sysUserRoleCodeGenerator;



    /**
     * 获取符合条件的分页数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 分页结果，包含符合条件的数据列表
     */
    public Page<SysUserRole> getCommonPageList(SysUserRoleQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        return where(lambdaQuery(),dto).page(dto.iPage());
    }

    /**
     * 检查是否唯一。
     *
     * @param dto 数据传输对象
     * @return 如果已存在，则返回大于0的计数；如果不存在，则返回0
     */
    public Long checkDataUnique(SysUserRoleFormDTO dto) {
        // todo 根据业务补充需要唯一限制的条件
        return lambdaQuery().ne(Objects.nonNull(dto.getId()),SysUserRole::getId, dto.getId()).count();
    }

    /**
     * 获取符合条件的所有数据列表。
     * @param dto 包含查询条件的数据传输对象
     * @return 所有符合条件的数据列表
     */
    public List<SysUserRole> limitList(SysUserRoleQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        LambdaQueryChainWrapper<SysUserRole> where = where(lambdaQuery(),dto);
        if(dto.getPage() > NumberConstant.ZERO_INTEGER && dto.getLimit() > NumberConstant.ZERO_INTEGER){
            return where.page(dto.iPage()).getRecords();
        }
        return where.list();
    }

    public LambdaQueryChainWrapper<SysUserRole> where(LambdaQueryChainWrapper<SysUserRole> lambdaQuery, SysUserRoleQueryDTO dto){
        return lambdaQuery
                .eq(Objects.nonNull(dto.getId()),SysUserRole::getId,dto.getId())
                .eq(Objects.nonNull(dto.getCreateId()),SysUserRole::getCreateId,dto.getCreateId())
                .eq(Objects.nonNull(dto.getUpdateId()),SysUserRole::getUpdateId,dto.getUpdateId())
                .eq(Objects.nonNull(dto.getUserId()),SysUserRole::getUserId,dto.getUserId())
                .in(CollUtil.isNotEmpty(dto.getIds()),SysUserRole::getId,dto.getIds())
                .in(CollUtil.isNotEmpty(dto.getUserIds()),SysUserRole::getUserId,dto.getUserIds())
                .orderByDesc(SysUserRole::getId);
    }

    public boolean delete(SysUserRoleQueryDTO dto){
        return lambdaUpdate()
                .eq(Objects.nonNull(dto.getId()),SysUserRole::getId,dto.getId())
                .in(CollUtil.isNotEmpty(dto.getIds()),SysUserRole::getId,dto.getIds())
                .in(CollUtil.isNotEmpty(dto.getUserIds()),SysUserRole::getUserId,dto.getUserIds())
                .remove();
    }

    /**
     * 根据角色ID删除用户和角色关联信息
     * @param ids 角色ID列表
     */
    public void removeByRoleIds(List<Long> ids) {
        lambdaUpdate().in(SysUserRole::getRoleId, ids).remove();
    }

    /**
     * 根据角色ID查询用户和角色关联信息
     * @param ids 角色ID列表
     * @return 用户和角色关联信息列表
     */
    public List<SysUserRole> getListByRoleIds(List<Long> ids) {
        return lambdaQuery().in(SysUserRole::getRoleId, ids).list();
    }

    /**
     * 根据角色ID查询用户和角色关联信息
     * @param id 角色ID
     * @return 用户和角色关联信息列表
     */
    public List<SysUserRole> getListByRoleId(Long id) {
        return lambdaQuery().eq(SysUserRole::getRoleId, id).list();
    }

    /**
     * 根据用户ID删除用户和角色关联信息
     * @param userId 用户ID
     */
    public void removeByUserId(Long userId) {
        lambdaUpdate().eq(SysUserRole::getRoleId, userId).remove();
    }

    /**
     * 分配角色
     * @param userId 用户ID
     * @param roleIds 角色ID列表
     */
    public void assignRole(Long userId, List<Long> roleIds) {
        this.baseMapper.assignRole(userId, roleIds);
    }


    @Override
    public CodeGeneratorStrategy codeGeneratorStrategy() {
        return sysUserRoleCodeGenerator;
    }
}