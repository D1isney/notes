package com.po.auth.repository.mapper;

import com.po.auth.domain.entity.SysRole;
import com.po.auth.domain.vo.SysRoleJoinVO;
import com.po.context.repository.mapper.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色信息 Mapper 接口
 */
@Mapper
public interface SysRoleMapper extends IBaseMapper<SysRole, SysRoleJoinVO> {

    /**
     * 根据用户id获取角色列表
     * @param userId 用户id
     * @return 角色列表
     */
    List<SysRole> getRoleListByUserId(@Param("userId") Long userId);
}