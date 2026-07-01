package com.po.auth.domain.dto.query;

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

    private Long parentId; //父节点id

    private String name;

    private String eqName;

    private String keyWord;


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

    public SysOrganizationQueryDTOBuilder parentId(Long parentId){
        this.parentId = parentId;
        return this;
    }

    public SysOrganizationQueryDTOBuilder name(String name){
        this.name = name;
        return this;
    }

    public SysOrganizationQueryDTOBuilder eqName(String eqName){
        this.eqName = eqName;
        return this;
    }

    public Long getParentId() {
        return parentId;
    }
    public String getName() {
        return name;
    }
    public String getEqName() {
        return eqName;
    }

    public String getKeyWord() {
        return keyWord;
    }

    public SysOrganizationQueryDTO build(){
        SysOrganizationQueryDTO query = new SysOrganizationQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected SysOrganizationQueryDTO doBuilder(SysOrganizationQueryDTOBuilder builder,SysOrganizationQueryDTO dto){
        dto.setParentId(getParentId());
        dto.setName(getName());
        dto.setEqName(getEqName());
        dto.setKeyWord(getKeyWord());
        return dto;
    }


}