package com.po.context.repository.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.po.context.domain.dto.BaseQueryDTO;
import org.apache.ibatis.annotations.Param;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public interface IBaseMapper<T,V> extends BaseMapper<T> {

    List<T> queryList(@Param("query") BaseQueryDTO query);

    int updateNotEmpty(@Param("entity")T t);

    int updateBatchNotEmpty(Collection<T> collection);

    IPage<V> pageList(IPage<V> page, @Param("query") BaseQueryDTO query);

    int updateBatchById(@Param("entity") T entity, Serializable[] ids);

    int updateBatchByIdNotEmpty(@Param("entity") T entity,Serializable[] ids);

    int deleteByCondition(@Param("query") BaseQueryDTO query);

}
