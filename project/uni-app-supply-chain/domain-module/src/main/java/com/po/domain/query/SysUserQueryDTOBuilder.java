package com.po.domain.query;

import java.util.*;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.domain.dto.BaseQueryDTO;
import com.po.context.constant.NumberConstant;
import java.util.Date;
import java.util.List;

/**
 * 用户信息 查询参数类构建器
 */
public class SysUserQueryDTOBuilder extends BaseQueryDTO {

    public  SysUserQueryDTOBuilder(){

    }

    public SysUserQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static SysUserQueryDTOBuilder newBuild(){
        return new SysUserQueryDTOBuilder();
    }

    public SysUserQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public SysUserQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public SysUserQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public SysUserQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public SysUserQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public SysUserQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public SysUserQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public SysUserQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public SysUserQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public SysUserQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public SysUserQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public SysUserQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public SysUserQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public SysUserQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public SysUserQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }

    public SysUserQueryDTO build(){
        SysUserQueryDTO query = new SysUserQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected SysUserQueryDTO doBuilder(SysUserQueryDTOBuilder builder,SysUserQueryDTO dto){
        return dto;
    }


}