package com.po.auth.service;

import com.po.auth.domain.dto.form.SavePermissionParamDTO;
import com.po.auth.domain.dto.form.SysRoleFormDTO;
import com.po.auth.domain.dto.query.SysRoleQueryDTO;
import com.po.auth.domain.vo.SysMenuVO;
import com.po.auth.domain.vo.SysRoleVO;
import com.po.context.domain.dto.XyPoint;
import com.po.context.domain.vo.PageVO;

import java.util.List;

/**
 * 角色信息 服务类
 */
public interface SysRoleService {

    /**
     * 获取分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
     */
    PageVO getPageList(SysRoleQueryDTO dto);

    /**
     * 根据条件获取所有数据列表。
     *
     * @return 数据列表
     */
    List<SysRoleVO> limitList(SysRoleQueryDTO dto);

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    SysRoleVO getInfoById(Long id);

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    void saveOrUpdate(SysRoleFormDTO dto);

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    void removeByIds(List<Long> ids);

    /**
     * 获取支持前端下拉框选择的角色列表
     *
     * @return 角色列表
     */
    List<XyPoint<Long, String>> getRoleListFormatSelect(SysRoleQueryDTO dto);

    /**
     * 根据角色ID获取分配的权限菜单列表
     * @param roleId 角色ID
     * @return 权限菜单列表
     */
    List<SysMenuVO> getAssignPermissionMenuListByRoleId(Long roleId);

    /**
     * 为角色分配权限菜单
     * @param dto 参数
     */
    void saveAssignPermission(SavePermissionParamDTO dto);
}