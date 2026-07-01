package com.po.auth.repository.mapper;

import com.po.auth.domain.entity.SysOrganization;
import com.po.auth.domain.vo.SysOrganizationJoinVO;
import com.po.context.repository.mapper.IBaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.io.Serializable;
import java.util.List;

/**
 *  Mapper 接口
 */
@Mapper
public interface SysOrganizationMapper extends IBaseMapper<SysOrganization, SysOrganizationJoinVO> {


    String lastCode();

    /**
     * 递归查询以rootId为root节点的所有部门
     * @param rootId
     * @return
     */
    List<SysOrganization> recursionList(@Param("rootId") Serializable rootId);

    List<Long> recursionListIds(@Param("rootId") Serializable rootId);

    List<Long> recursionListRootIds(@Param("rootIds") List<Long> rootIds);

}