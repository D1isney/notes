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
public class GoodsQueryDTOBuilder extends BaseQueryDTO {

    public  GoodsQueryDTOBuilder(){

    }

    public GoodsQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static GoodsQueryDTOBuilder newBuild(){
        return new GoodsQueryDTOBuilder();
    }

    public GoodsQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public GoodsQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public GoodsQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public GoodsQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public GoodsQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public GoodsQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public GoodsQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public GoodsQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public GoodsQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public GoodsQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public GoodsQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public GoodsQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public GoodsQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public GoodsQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public GoodsQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }

    public GoodsQueryDTO build(){
        GoodsQueryDTO query = new GoodsQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected GoodsQueryDTO doBuilder(GoodsQueryDTOBuilder builder,GoodsQueryDTO dto){
        return dto;
    }


}