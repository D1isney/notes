package com.po.auth.domain.dto.query;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.auth.domain.entity.SysRoleMenu;
import com.po.auth.domain.vo.SysRoleMenuJoinVO;
import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 角色和菜单关联信息 分页参数类
 */
public class SysRoleMenuQueryDTO extends BaseQueryDTO {

    private Long roleId;

    private List<Long> roleIds;

    public  SysRoleMenuQueryDTO(){

    }

    public SysRoleMenuQueryDTO(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }

    public SysRoleMenuQueryDTO unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }

    public Page<SysRoleMenuJoinVO> joinVOIPage(){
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

    public Page<SysRoleMenu> iPage(){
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

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public List<Long> getRoleIds() {
        return roleIds;
    }

    public void setRoleIds(List<Long> roleIds) {
        this.roleIds = roleIds;
    }
}