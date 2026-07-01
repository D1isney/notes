package com.po.auth.service;

import com.po.auth.domain.dto.form.SysMenuFormDTO;
import com.po.auth.domain.dto.query.SysMenuQueryDTO;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.domain.vo.RouterVO;
import com.po.auth.domain.vo.SysMenuTreeVO;
import com.po.auth.domain.vo.SysMenuVO;

import java.util.List;

/**
 * 菜单权限信息 服务类
 */
public interface SysMenuService {

    /**
     * 根据条件获取所有数据列表。
     *
     * @return 数据列表
     */
    List<SysMenuVO> limitList(SysMenuQueryDTO dto);

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    SysMenuVO getInfoById(Long id);

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    void saveOrUpdate(SysMenuFormDTO dto);

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    void removeByIds(List<Long> ids);

    /**
     * 获取菜单树
     * @return 菜单树
     */
    List<SysMenuTreeVO> getTreeList();

    /**
     * 根据用户ID获取菜单列表
     * @param userId 用户ID
     * @return 菜单列表
     */
    List<RouterVO> getMenuListByUserId(Long userId);
}