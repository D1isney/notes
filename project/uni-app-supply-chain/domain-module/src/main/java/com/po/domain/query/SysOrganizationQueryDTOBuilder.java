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
public class SysOrganizationQueryDTOBuilder extends BaseQueryDTO {

    public  SysOrganizationQueryDTOBuilder(){

    }

    public SysOrganizationQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static SysOrganizationQueryDTOBuilder newBuild(){
        return new SysOrganizationQueryDTOBuilder();
    }

    public SysOrganizationQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public SysOrganizationQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public SysOrganizationQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public SysOrganizationQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public SysOrganizationQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public SysOrganizationQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public SysOrganizationQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public SysOrganizationQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public SysOrganizationQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public SysOrganizationQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public SysOrganizationQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public SysOrganizationQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public SysOrganizationQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public SysOrganizationQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public SysOrganizationQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }

    public SysOrganizationQueryDTO build(){
        SysOrganizationQueryDTO query = new SysOrganizationQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected SysOrganizationQueryDTO doBuilder(SysOrganizationQueryDTOBuilder builder,SysOrganizationQueryDTO dto){
        return dto;
    }


}