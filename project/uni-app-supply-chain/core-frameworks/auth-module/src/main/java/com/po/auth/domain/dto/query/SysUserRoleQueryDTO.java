package com.po.auth.domain.dto.query;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.auth.domain.entity.SysUserRole;
import com.po.auth.domain.vo.SysUserRoleJoinVO;
import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 用户和角色关联信息 分页参数类
 */
public class SysUserRoleQueryDTO extends BaseQueryDTO {

    private List<Long> userIds;

    private Long userId;

    public SysUserRoleQueryDTO(){

    }

    public SysUserRoleQueryDTO(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }

    public SysUserRoleQueryDTO unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }

    public Page<SysUserRoleJoinVO> joinVOIPage(){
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

    public Page<SysUserRole> iPage(){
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

    public List<Long> getUserIds() {
        return userIds;
    }

    public void setUserIds(List<Long> userIds) {
        this.userIds = userIds;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}