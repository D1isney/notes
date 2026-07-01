package com.po.auth.domain.dto.query;

import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 用户和角色关联信息 查询参数类构建器
 */
public class SysUserRoleQueryDTOBuilder extends BaseQueryDTO {

    private List<Long> userIds;

    private Long userId;

    public  SysUserRoleQueryDTOBuilder(){

    }

    public SysUserRoleQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static SysUserRoleQueryDTOBuilder newBuild(){
        return new SysUserRoleQueryDTOBuilder();
    }

    public SysUserRoleQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public SysUserRoleQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public SysUserRoleQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public SysUserRoleQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public SysUserRoleQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public SysUserRoleQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public SysUserRoleQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public SysUserRoleQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public SysUserRoleQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public SysUserRoleQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public SysUserRoleQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public SysUserRoleQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public SysUserRoleQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public SysUserRoleQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public SysUserRoleQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }

    public SysUserRoleQueryDTOBuilder userIds(List<Long> userIds){
        this.userIds = userIds;
        return this;
    }

    public SysUserRoleQueryDTOBuilder userId(Long userId){
        this.userId = userId;
        return this;
    }

    public SysUserRoleQueryDTO build(){
        SysUserRoleQueryDTO query = new SysUserRoleQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected SysUserRoleQueryDTO doBuilder(SysUserRoleQueryDTOBuilder builder,SysUserRoleQueryDTO dto){
        dto.setUserIds(userIds);
        dto.setUserId(userId);
        return dto;
    }


}