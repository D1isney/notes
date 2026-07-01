package com.po.auth.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户和角色关联信息 实体类
 */
@Schema(name = "用户和角色关联信息实体类", description = "用户和角色关联信息 实体类")
@TableName("sys_user_role")
public class SysUserRole extends BaseEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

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


    @Override
    public String toString() {
        return "SysUserRole{" +
                "userId=userId" +
                ", roleId=roleId" +
            '}';
    }
}