package com.po.domain.query;

import java.util.*;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.domain.dto.BaseQueryDTO;
import com.po.context.constant.NumberConstant;
import java.util.Date;
import java.util.List;

/**
 * 角色信息 查询参数类构建器
 */
public class SysRoleQueryDTOBuilder extends BaseQueryDTO {

    public  SysRoleQueryDTOBuilder(){

    }

    public SysRoleQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static SysRoleQueryDTOBuilder newBuild(){
        return new SysRoleQueryDTOBuilder();
    }

    public SysRoleQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public SysRoleQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public SysRoleQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public SysRoleQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public SysRoleQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public SysRoleQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public SysRoleQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public SysRoleQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public SysRoleQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public SysRoleQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public SysRoleQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public SysRoleQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public SysRoleQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public SysRoleQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public SysRoleQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }

    public SysRoleQueryDTO build(){
        SysRoleQueryDTO query = new SysRoleQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected SysRoleQueryDTO doBuilder(SysRoleQueryDTOBuilder builder,SysRoleQueryDTO dto){
        return dto;
    }


}