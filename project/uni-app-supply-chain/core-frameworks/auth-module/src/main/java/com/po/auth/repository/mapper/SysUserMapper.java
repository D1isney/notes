package com.po.auth.repository.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.auth.domain.dto.query.SysUserQueryDTO;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.domain.vo.SysUserJoinVO;
import com.po.context.repository.mapper.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户信息相关Mapper接口，用于定义与用户信息相关的数据库操作。
 *
 * <p>该接口继承自BaseMapper，提供了根据菜单ID查询用户列表、根据多个菜单ID查询用户列表以及获取用户分页列表的方法。</p>
 *
 */
@Mapper
public interface SysUserMapper extends IBaseMapper<SysUser, SysUserJoinVO> {

    /**
     * 根据菜单ID获取用户列表。
     *
     * @param menuId 菜单ID。
     * @return 返回用户列表。
     */
    List<SysUser> getUserListByMenuId(@Param("id") Long menuId);

    /**
     * 根据多个菜单ID获取用户列表。
     *
     * @param menuIds 菜单ID列表。
     * @return 返回用户列表。
     */
    List<SysUser> getUserListByMenuIds(@Param("list") List<Long> menuIds);

    /**
     * 获取用户分页列表。
     *
     * @param page 分页对象。
     * @param dto 用户查询DTO。
     * @return 返回用户分页对象。
     */
    Page<SysUser> getJoinPageList(Page<SysUser> page, SysUserQueryDTO dto);
}