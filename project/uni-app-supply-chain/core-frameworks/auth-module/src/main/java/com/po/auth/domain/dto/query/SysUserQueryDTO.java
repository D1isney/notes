package com.po.auth.domain.dto.query;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.domain.vo.SysUserJoinVO;
import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 用户信息 分页参数类
 */
public class SysUserQueryDTO extends BaseQueryDTO {


    private Long organizationId;

    private String username;

    private String name;

    private String keyWord;

    public  SysUserQueryDTO(){

    }

    public SysUserQueryDTO(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }

    public SysUserQueryDTO unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }

    public Page<SysUserJoinVO> joinVOIPage(){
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

    public Page<SysUser> iPage(){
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



    public Long getOrganizationId() {
        return organizationId;
    }

    public void setOrganizationId(Long organizationId) {
        this.organizationId = organizationId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getKeyWord() {
        return keyWord;
    }

    public void setKeyWord(String keyWord) {
        this.keyWord = keyWord;
    }
}