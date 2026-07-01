package com.po.auth.domain.dto.query;

import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 角色和菜单关联信息 查询参数类构建器
 */
public class SysRoleMenuQueryDTOBuilder extends BaseQueryDTO {


    private Long roleId;

    private List<Long> roleIds;

    public  SysRoleMenuQueryDTOBuilder(){

    }

    public SysRoleMenuQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static SysRoleMenuQueryDTOBuilder newBuild(){
        return new SysRoleMenuQueryDTOBuilder();
    }

    public SysRoleMenuQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public SysRoleMenuQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public SysRoleMenuQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public SysRoleMenuQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }


    public SysRoleMenuQueryDTOBuilder roleId(Long roleId){
        this.roleId = roleId;
        return this;
    }

    public SysRoleMenuQueryDTOBuilder roleIds(List<Long> roleIds){
        this.roleIds = roleIds;
        return this;
    }

    public SysRoleMenuQueryDTO build(){
        SysRoleMenuQueryDTO query = new SysRoleMenuQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected SysRoleMenuQueryDTO doBuilder(SysRoleMenuQueryDTOBuilder builder,SysRoleMenuQueryDTO dto){
        dto.setRoleId(roleId);
        dto.setRoleIds(roleIds);
        return dto;
    }


}