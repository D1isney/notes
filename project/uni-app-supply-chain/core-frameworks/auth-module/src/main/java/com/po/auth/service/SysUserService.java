package com.po.auth.service;

import com.po.auth.domain.dto.form.SysUserFormDTO;
import com.po.auth.domain.dto.form.SysUserSelectDTO;
import com.po.auth.domain.dto.query.SysUserQueryDTO;
import com.po.auth.domain.dto.query.SysUserQueryDTO;
import com.po.auth.domain.vo.SysUserVO;
import com.po.context.domain.dto.XyzPoint;
import com.po.context.domain.vo.PageVO;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

/**
 * 用户信息相关 服务类
 */
public interface SysUserService {

    /**
     * 获取分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
     */
    PageVO getPageList(SysUserQueryDTO dto);

    /**
     * 符合条件的所有数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 数据列表
     */
    List<SysUserVO> limitList(SysUserQueryDTO dto);

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    SysUserVO getInfoById(Long id);

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    void saveOrUpdate(SysUserFormDTO dto);

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    void removeByIds(List<Long> ids);

    /**
     * 为指定用户分配角色。
     * @param userId 用户ID
     * @param roleIds 角色ID列表
     */
    void assignRole(Long userId, List<Long> roleIds);


    void changePassword(String oldPassword, String newPassword);


    void resetPassword(Long userId);

    List<XyzPoint<Long,String,String>> selectList(SysUserQueryDTO dto);

    UserDetails loadUserByPhone(String principal);
}