package com.po.auth.domain.dto.query;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.auth.domain.entity.SysOrganization;
import com.po.auth.domain.vo.SysOrganizationJoinVO;
import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *  分页参数类
 */
public class SysOrganizationQueryDTO extends BaseQueryDTO {


    private Long parentId;

    private String name;

    private String eqName;

    private String keyWord;

    public  SysOrganizationQueryDTO(){

    }

    public SysOrganizationQueryDTO(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }

    public SysOrganizationQueryDTO unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }

    public Page<SysOrganizationJoinVO> joinVOIPage(){
        Integer page = getPage();
        Integer limit = getLimit();
        if(Objects.isNull(page) || page <= NumberConstant.ZERO_INTEGER){
            page = NumberConstant.QUERY_PAGE;
        }
        if(Objects.isNull(limit) || limit <= NumberConstant.ZERO_INTEGER){
            limit = NumberConstant.QUERY_LIMIT;
        }
        return new Page<>(page,limit);
    }

    public Page<SysOrganization> iPage(){
        Integer page = getPage();
        Integer limit = getLimit();
        if(Objects.isNull(page) || page <= NumberConstant.ZERO_INTEGER){
            page = NumberConstant.QUERY_PAGE;
        }
        if(Objects.isNull(limit) || limit <= NumberConstant.ZERO_INTEGER){
            limit = NumberConstant.QUERY_LIMIT;
        }
        return new Page<>(page,limit);
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEqName() {
        return eqName;
    }

    public void setEqName(String eqName) {
        this.eqName = eqName;
    }

    public String getKeyWord() {
        return keyWord;
    }

    public void setKeyWord(String keyWord) {
        this.keyWord = keyWord;
    }
}