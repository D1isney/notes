package com.po.domain.query;

import java.util.*;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.domain.dto.BaseQueryDTO;
import com.po.context.constant.NumberConstant;
import java.util.Date;
import java.util.List;

/**
 *  查询参数类构建器
 */
public class ClassificationQueryDTOBuilder extends BaseQueryDTO {

    public  ClassificationQueryDTOBuilder(){

    }

    public ClassificationQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static ClassificationQueryDTOBuilder newBuild(){
        return new ClassificationQueryDTOBuilder();
    }

    public ClassificationQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public ClassificationQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public ClassificationQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public ClassificationQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public ClassificationQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public ClassificationQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public ClassificationQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public ClassificationQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public ClassificationQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public ClassificationQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public ClassificationQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public ClassificationQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public ClassificationQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public ClassificationQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public ClassificationQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }

    public ClassificationQueryDTO build(){
        ClassificationQueryDTO query = new ClassificationQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected ClassificationQueryDTO doBuilder(ClassificationQueryDTOBuilder builder,ClassificationQueryDTO dto){
        return dto;
    }


}