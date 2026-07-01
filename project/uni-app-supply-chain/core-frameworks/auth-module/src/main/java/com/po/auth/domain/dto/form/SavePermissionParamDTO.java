package com.po.auth.domain.dto.form;

import com.po.context.domain.dto.BaseQueryDTO;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class SavePermissionParamDTO extends BaseQueryDTO {
    /**
     * 角色id
     */
    @NotNull
    private Long roleId;

    /**
     * 选择的权限列表
     */
    @NotEmpty
    private List<Long> selectMenuIdList;

    public @NotNull Long getRoleId() {
        return roleId;
    }

    public void setRoleId(@NotNull Long roleId) {
        this.roleId = roleId;
    }

    public @NotEmpty List<Long> getSelectMenuIdList() {
        return selectMenuIdList;
    }

    public void setSelectMenuIdList(@NotEmpty List<Long> selectMenuIdList) {
        this.selectMenuIdList = selectMenuIdList;
    }
}