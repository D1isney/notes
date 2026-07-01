package com.po.auth.repository;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.po.auth.domain.dto.form.SysRoleFormDTO;
import com.po.auth.domain.dto.query.SysRoleQueryDTO;
import com.po.auth.domain.dto.query.SysRoleQueryDTO;
import com.po.auth.domain.entity.SysRole;
import com.po.auth.domain.vo.SysRoleJoinVO;
import com.po.auth.handler.code.SysRoleCodeGeneratorStrategy;
import com.po.auth.repository.mapper.SysRoleMapper;
import com.po.context.common.enums.YesOrNoEnum;
import com.po.context.constant.NumberConstant;
import com.po.context.repository.service.IBaseServiceImpl;
import com.po.context.strategy.code.CodeGeneratorStrategy;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;


/**
 * 角色信息 服务实现类
 */
@Repository
public class SysRoleRepository extends IBaseServiceImpl<SysRoleMapper,SysRole, SysRoleJoinVO> {

    @Resource
    private SysRoleCodeGeneratorStrategy sysRoleCodeGenerator;

    /**
     * 获取分页数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 分页结果，包含符合条件的数据列表
     */
    public Page<SysRole> getPageList(SysRoleQueryDTO dto) {
        return where(lambdaQuery(),dto).page(dto.iPage());
    }


    /**
     * 根据用户id获取角色列表
     *
     * @param userId 用户id
     * @return 角色列表
     */
    public List<SysRole> getRoleListByUserId(Long userId) {
        return this.baseMapper.getRoleListByUserId(userId);
    }


    /**
     * 获取符合条件的所有数据列表。
     * @param dto 包含查询条件的数据传输对象
     * @return 所有符合条件的数据列表
     */
    public List<SysRole> limitList(SysRoleQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        LambdaQueryChainWrapper<SysRole> where = where(lambdaQuery(),dto);
        if(dto.getPage() > NumberConstant.ZERO_INTEGER && dto.getLimit() > NumberConstant.ZERO_INTEGER){
            return where.page(dto.iPage()).getRecords();
        }
        return where.list();
    }

    public LambdaQueryChainWrapper<SysRole> where(LambdaQueryChainWrapper<SysRole> lambdaQuery, SysRoleQueryDTO dto){
        return lambdaQuery
                .eq(Objects.nonNull(dto.getId()),SysRole::getId,dto.getId())
                .and(Objects.nonNull(dto.getKeyWord()) && StrUtil.isNotBlank(dto.getKeyWord()),
                        query-> query.like(SysRole::getRoleName,dto.getKeyWord())
                                .or().
                                like(SysRole::getRoleKey,dto.getKeyWord()))
                .eq(Objects.nonNull(dto.getRoleStatus()), SysRole::getRoleStatus, dto.getRoleStatus())
                .eq(Objects.nonNull(dto.getCreateId()),SysRole::getCreateId,dto.getCreateId())
                .eq(Objects.nonNull(dto.getUpdateId()),SysRole::getUpdateId,dto.getUpdateId())
                .eq(Objects.nonNull(dto.getRoleKeyEq()),SysRole::getRoleKey,dto.getRoleKeyEq())
                .eq(Objects.nonNull(dto.getRoleNameEq()),SysRole::getRoleName,dto.getRoleNameEq())
                .like(Objects.nonNull(dto.getRoleName()),SysRole::getRoleName,dto.getRoleName())
                .like(Objects.nonNull(dto.getRoleKey()),SysRole::getRoleKey,dto.getRoleKey())
                .in(CollUtil.isNotEmpty(dto.getIds()),SysRole::getId,dto.getIds())
                .apply(Objects.nonNull(dto.getUserId()),"id in(select role_id from sys_user_role where user_id = {0})",dto.getUserId())
                .orderByDesc(SysRole::getId);
    }

    public boolean delete(SysRoleQueryDTO dto){
        return lambdaUpdate()
                .eq(Objects.nonNull(dto.getId()),SysRole::getId,dto.getId())
                .in(CollUtil.isNotEmpty(dto.getIds()),SysRole::getId,dto.getIds())
                .remove();
    }

    @Override
    public CodeGeneratorStrategy codeGeneratorStrategy(){
        return sysRoleCodeGenerator;
    }

}