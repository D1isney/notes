package com.po.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Date;

/**
 * 用户和角色关联信息 视图类
 */
@Schema(name = "用户和角色关联信息 视图类", description = "用户和角色关联信息 视图类")
public class SysUserRoleVO extends BaseEntity {

    /**
     * 用户ID
     * 
     */
    @Schema(name = "userId", description = "用户ID", type = "Long")
    private Long userId;

    /**
     * 角色ID
     * 
     */
    @Schema(name = "roleId", description = "角色ID", type = "Long")
    private Long roleId;

    /**
     * 创建人
     * 
     */
    @Schema(name = "createId", description = "创建人", type = "Long")
    private Long createId;

    /**
     * 更新人
     * 
     */
    @Schema(name = "updateId", description = "更新人", type = "Long")
    private Long updateId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public Long getCreateId() {
        return createId;
    }

    public void setCreateId(Long createId) {
        this.createId = createId;
    }

    public Long getUpdateId() {
        return updateId;
    }

    public void setUpdateId(Long updateId) {
        this.updateId = updateId;
    }


    @Override
    public String toString() {
        return "SysUserRole{" +
                "userId=userId" +
                ", roleId=roleId" +
                ", createId=createId" +
                ", updateId=updateId" +
                '}';
    }
}