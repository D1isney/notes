package com.po.auth.handler.convert;


import cn.hutool.core.collection.CollUtil;
import com.po.auth.domain.dto.form.SysOrganizationFormDTO;
import com.po.auth.domain.entity.SysOrganization;
import com.po.auth.domain.vo.SysOrganizationVO;
import com.po.context.domain.dto.XyPoint;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *  转换类接口
 */
@Mapper
public interface SysOrganizationConvert {

    SysOrganizationConvert INSTANCE = Mappers.getMapper(SysOrganizationConvert.class);

    /**
     *  保存或更新参数转实体类
     * @param dto 保存或更新参数
     * @return 实体类
     */
     SysOrganization sysOrganizationFormDTOToSysOrganization(SysOrganizationFormDTO dto);

    /**
    *  实体类转VO
    * @return vo
    */
    SysOrganizationVO sysOrganizationToSysOrganizationVO(SysOrganization sysOrganization);

    /**
    * List数据转VO
    * @param list 数据列表
    * @return VO集合
    */
    List<SysOrganizationVO> listSysOrganizationToListVO(List<SysOrganization> list);

    @Mappings(value = {
            @Mapping(target = "x",source = "id"),
            @Mapping(target = "y",source = "name"),
    })
    XyPoint<Long,String> sysOrganization2XyPoint(SysOrganization sysOrganization);

    default List<SysOrganization> copy(List<SysOrganization> list,boolean copyMate){
        List<SysOrganization> r = new ArrayList<>();
        if(CollUtil.isEmpty(list)) return r;
        for (SysOrganization sysOrganization : list) {
             r.add(copy(sysOrganization,copyMate));
        }
        return r;
    }

    default SysOrganization copy(SysOrganization sysOrganization,boolean copyMate){
        SysOrganization copy = new SysOrganization();
        if(Objects.isNull(sysOrganization)) return copy;
        if(copyMate){
            copy.setId(sysOrganization.getId());
            copy.setCreateId(sysOrganization.getCreateId());
            copy.setUpdateId(sysOrganization.getUpdateId());
            copy.setCreateTime(sysOrganization.getCreateTime());
            copy.setUpdateTime(sysOrganization.getUpdateTime());
        }
          copy.setName(sysOrganization.getName());
          copy.setCode(sysOrganization.getCode());
          copy.setParentId(sysOrganization.getParentId());
          copy.setStatus(sysOrganization.getStatus());
          copy.setDelete(sysOrganization.getDelete());
          copy.setDescription(sysOrganization.getDescription());
        return copy;
    }





}