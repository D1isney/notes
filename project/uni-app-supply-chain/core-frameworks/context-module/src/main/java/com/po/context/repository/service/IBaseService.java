package com.po.context.repository.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.po.context.domain.dto.BaseQueryDTO;
import org.apache.ibatis.annotations.Param;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public interface IBaseService <T,V> extends IService<T> {

    List<T> queryList(BaseQueryDTO query);

    int updateNotEmpty(T t);

    int updateBatchNotEmpty(Collection<T> collection);

    IPage<V> pageList(IPage<V> page,BaseQueryDTO query);

    int updateBatchById(T entity, Serializable[] ids);

    int updateBatchByIdNotEmpty(T entity,Serializable[] ids);

}
