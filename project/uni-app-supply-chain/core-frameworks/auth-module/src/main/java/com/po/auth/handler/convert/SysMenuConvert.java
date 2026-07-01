package com.po.auth.handler.convert;

import com.po.auth.domain.dto.form.SysMenuFormDTO;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.domain.vo.SysMenuTreeVO;
import com.po.auth.domain.vo.SysMenuVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 菜单权限信息转换类接口。
 *
 * <p>该接口定义了菜单权限信息的数据转换逻辑，包括从DTO到实体类的转换、从实体类到VO的转换，以及列表和树形结构的转换。</p>
 */
@Mapper
public interface SysMenuConvert {
    /**
     * 单例引用。
     */
    SysMenuConvert INSTANCE = Mappers.getMapper(SysMenuConvert.class);

    /**
     * 菜单权限信息保存或更新参数转实体类。
     *
     * <p>将保存或更新参数的DTO转换为实体类。</p>
     *
     * @param dto 保存或更新参数的DTO。
     * @return 转换后的实体类。
     */
    SysMenu sysMenuFormDTOToSysMenu(SysMenuFormDTO dto);

    /**
     * 菜单权限信息实体类转VO。
     *
     * <p>将实体类转换为VO。</p>
     *
     * @param sysMenu 实体类。
     * @return 转换后的VO。
     */
    SysMenuVO sysMenuToSysMenuVO(SysMenu sysMenu);

    /**
     * List数据转VO。
     *
     * <p>将实体类列表转换为VO列表。</p>
     *
     * @param list 实体类列表。
     * @return 转换后的VO列表。
     */
    List<SysMenuVO> listSysMenuToListVO(List<SysMenu> list);

    /**
     * 菜单权限信息实体类转树形VO。
     *
     * <p>将实体类转换为树形VO。</p>
     *
     * @param sysMenu 实体类。
     * @return 转换后的树形VO。
     */
    SysMenuTreeVO sysMenuToSysMenuTreeVO(SysMenu sysMenu);
}