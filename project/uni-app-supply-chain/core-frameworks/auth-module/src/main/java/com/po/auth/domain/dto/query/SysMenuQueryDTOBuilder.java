package com.po.auth.domain.dto.query;

import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 菜单权限信息 查询参数类构建器
 */
public class SysMenuQueryDTOBuilder extends BaseQueryDTO {


    private Long roleId;

    private String keyWord;

    public SysMenuQueryDTOBuilder(){

    }

    public SysMenuQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static SysMenuQueryDTOBuilder newBuild(){
        return new SysMenuQueryDTOBuilder();
    }

    public SysMenuQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public SysMenuQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public SysMenuQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public SysMenuQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public SysMenuQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public SysMenuQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public SysMenuQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public SysMenuQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public SysMenuQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public SysMenuQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public SysMenuQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public SysMenuQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public SysMenuQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public SysMenuQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public SysMenuQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }

    public SysMenuQueryDTOBuilder keyWord(String keyWord){
        this.keyWord = keyWord;
        return this;
    }

    public SysMenuQueryDTOBuilder roleId(Long roleId){
        this.roleId = roleId;
        return this;
    }

    public SysMenuQueryDTO build(){
        SysMenuQueryDTO query = new SysMenuQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected SysMenuQueryDTO doBuilder(SysMenuQueryDTOBuilder builder,SysMenuQueryDTO dto){
        dto.setRoleId(roleId);
        dto.setKeyWord(keyWord);
        return dto;
    }


}