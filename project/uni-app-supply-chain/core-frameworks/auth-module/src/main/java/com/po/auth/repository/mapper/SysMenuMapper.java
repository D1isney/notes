package com.po.auth.repository.mapper;

import com.po.auth.domain.entity.SysMenu;
import com.po.auth.domain.vo.SysMenuJoinVO;
import com.po.context.repository.mapper.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 菜单权限信息Mapper接口，用于定义与菜单权限相关的数据库操作。
 *
 * <p>该接口继承自BaseMapper，提供了根据用户ID和角色ID查询菜单列表的方法。</p>
 *
 */
@Mapper
public interface SysMenuMapper extends IBaseMapper<SysMenu, SysMenuJoinVO> {

    /**
     * 根据用户ID获取菜单列表。
     *
     * @param userId 用户ID。
     * @return 返回菜单列表。
     */
    List<SysMenu> getMenuListByUserId(@Param("userId") Long userId);

    /**
     * 根据角色ID获取菜单列表。
     *
     * @param roleId 角色ID。
     * @return 返回菜单列表。
     */
    List<SysMenu> getMenuListByRoleId(@Param("roleId") Long roleId);

    /**
     * 递归查找所有的权限菜单
     * @param rootIds
     * @return
     */
    List<Long> recursionMenuIds(@Param("rootIds") List<Long> rootIds);
}