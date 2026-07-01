package com.po.auth.repository.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.po.auth.domain.entity.SysRoleMenu;
import com.po.auth.domain.vo.SysRoleMenuJoinVO;
import com.po.context.repository.mapper.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色和菜单关联信息 Mapper 接口
 */
@Mapper
public interface SysRoleMenuMapper extends IBaseMapper<SysRoleMenu, SysRoleMenuJoinVO> {

    /**
     * 保存分配权限
     *
     * @param roleId         角色id
     * @param selectMenuList 选择菜单列表
     */
    void saveAssignPermission(@Param("roleId") Long roleId, @Param("selectMenuList") List<Long> selectMenuList);
}