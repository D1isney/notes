package com.po.auth.handler.convert;

import com.po.auth.domain.dto.form.SysUserFormDTO;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.domain.vo.SysUserVO;
import com.po.context.domain.dto.XyzPoint;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 用户认证相关转换类接口
 */
@Mapper
public interface SysUserConvert {

    SysUserConvert INSTANCE = Mappers.getMapper(SysUserConvert.class);

    /**
     * 将用户认证相关的保存或更新参数转换为实体类
     * <p>
     * 此方法用于将前端传递的DTO对象转换为后端数据库操作所需的实体类对象。
     * </p>
     *
     * @param dto 保存或更新参数
     * @return 实体类
     */
    SysUser sysUserFormDTOToSysUser(SysUserFormDTO dto);

    /**
     * 将用户认证相关实体类转换为VO
     * <p>
     * 此方法用于将实体类对象转换为前端展示所需的VO对象。
     * </p>
     *
     * @param sysUser 实体类
     * @return vo
     */
    SysUserVO sysUserToSysUserVO(SysUser sysUser);

    /**
     * 将List数据转换为VO集合
     * <p>
     * 此方法用于将实体类列表转换为VO对象列表，便于前端展示。
     * </p>
     *
     * @param list 数据列表
     * @return VO集合
     */
    List<SysUserVO> listSysUserToListVO(List<SysUser> list);



    @Mappings(
            value = {
                    @Mapping(target = "x",source = "id"),
                    @Mapping(target = "y",source = "username"),
                    @Mapping(target = "z",source = "name")
            }
    )
    XyzPoint<Long,String,String> sysUser2XyzPoint(SysUser sysUser);




}