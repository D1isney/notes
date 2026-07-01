package com.po.context.repository.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.po.context.domain.dto.BaseQueryDTO;
import com.po.context.repository.mapper.IBaseMapper;
import com.po.context.strategy.code.CodeGeneratorStrategy;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

public abstract class IBaseServiceImpl<M extends IBaseMapper<T,V>, T,V> extends ServiceImpl<M,T> implements IBaseService<T,V>{


    @Override
    public List<T> queryList(BaseQueryDTO query) {
        return getBaseMapper().queryList(query);
    }

    @Override
    public int updateNotEmpty(T t) {
        return getBaseMapper().updateNotEmpty(t);
    }

    @Override
    public int updateBatchNotEmpty(Collection<T> collection) {
        return getBaseMapper().updateBatchNotEmpty(collection);
    }

    @Override
    public IPage<V> pageList(IPage<V> page, BaseQueryDTO query) {
        return getBaseMapper().pageList(page, query);
    }

    @Override
    public int updateBatchById(T entity, Serializable[] ids) {
        return getBaseMapper().updateBatchById(entity, ids);
    }

    @Override
    public int updateBatchByIdNotEmpty(T entity, Serializable[] ids) {
        return getBaseMapper().updateBatchByIdNotEmpty(entity, ids);
    }

    public abstract CodeGeneratorStrategy codeGeneratorStrategy();

}
