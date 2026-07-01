package com.po.auth.repository.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.po.auth.domain.entity.SysUserRole;
import com.po.auth.domain.vo.SysUserRoleJoinVO;
import com.po.context.repository.mapper.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户和角色关联信息Mapper接口，用于定义用户与角色关联关系的数据库操作。
 *
 * <p>该接口继承自BaseMapper，提供了分配角色给用户的方法。</p>
 *
 */
@Mapper
public interface SysUserRoleMapper extends IBaseMapper<SysUserRole, SysUserRoleJoinVO> {

    /**
     * 分配角色给用户。
     *
     * <p>该方法用于将多个角色ID与用户ID关联，从而赋予用户相应的角色。</p>
     *
     * @param userId 用户ID。
     * @param roleIds 角色ID列表。
     */
    void assignRole(@Param("userId") Long userId, @Param("roleIds") List<Long> roleIds);
}