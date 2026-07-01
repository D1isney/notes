package com.po.auth.handler.convert;

import com.po.auth.domain.dto.form.SysRoleFormDTO;
import com.po.auth.domain.entity.SysRole;
import com.po.auth.domain.vo.SysRoleVO;
import com.po.context.domain.dto.XyPoint;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 角色信息转换类接口
 */
@Mapper
public interface SysRoleConvert {

    SysRoleConvert INSTANCE = Mappers.getMapper(SysRoleConvert.class);

    /**
     * 将角色信息的保存或更新参数转换为实体类
     * <p>
     * 此方法用于将前端传递的DTO对象转换为后端数据库操作所需的实体类对象。
     * </p>
     *
     * @param dto 保存或更新参数
     * @return 实体类
     */
    SysRole sysRoleFormDTOToSysRole(SysRoleFormDTO dto);

    /**
     * 将角色信息实体类转换为VO
     * <p>
     * 此方法用于将实体类对象转换为前端展示所需的VO对象。
     * </p>
     *
     * @param sysRole 实体类
     * @return vo
     */
    SysRoleVO sysRoleToSysRoleVO(SysRole sysRole);

    /**
     * 将List数据转换为VO集合
     * <p>
     * 此方法用于将实体类列表转换为VO对象列表，便于前端展示。
     * </p>
     *
     * @param list 数据列表
     * @return VO集合
     */
    List<SysRoleVO> listSysRoleToListVO(List<SysRole> list);

    /**
     * 将角色信息实体类转换为KeyValueVO
     * <p>
     * 此方法用于将实体类对象转换为KeyValueVO对象，通常用于下拉选择框等场景。
     * </p>
     *
     * @param sysRole sysRole
     * @return KeyValueVO
     */
    @Mappings(value = {
            @Mapping(target = "x", source = "id"),
            @Mapping(target = "y", source = "roleName")
    })
    XyPoint<Long,String> sysRole2XyPoint(SysRole sysRole);

}