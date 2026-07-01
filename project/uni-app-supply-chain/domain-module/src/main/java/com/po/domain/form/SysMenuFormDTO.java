package com.po.domain.form;

import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 * 菜单权限信息 DTO类
 */
@Schema(description = "菜单权限信息新增/编辑参数类")
public class SysMenuFormDTO{

    /**
     * id
     */
    @NotNull
    @Schema(name = "id",description = "id",  type = "Long",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    /**
     * 菜单名称
     * 
     */
    @NotBlank
    @Schema(name = "menuName", description = "菜单名称", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String menuName;

    /**
     * 父菜单ID
     * 
     */
    @NotNull
    @Schema(name = "parentId", description = "父菜单ID", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long parentId;

    /**
     * 显示顺序
     * 
     */
    @NotNull
    @Schema(name = "orderNum", description = "显示顺序", type = "Integer",requiredMode = Schema.RequiredMode.AUTO)
    private Integer orderNum;

    /**
     * 路由地址
     * 
     */
    @NotBlank
    @Schema(name = "path", description = "路由地址", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String path;

    /**
     * 组件路径
     * 
     */
    @NotBlank
    @Schema(name = "component", description = "组件路径", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String component;

    /**
     * 路由名称
     * 
     */
    @NotBlank
    @Schema(name = "routeName", description = "路由名称", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String routeName;

    /**
     * 菜单类型（0目录 1菜单 2按钮）
     *  @see 
     */
    @NotNull
    @Schema(name = "menuType", description = "菜单类型（0目录 1菜单 2按钮）", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer menuType;

    /**
     * 菜单状态（0停用 1正常）
     *  @see 
     */
    @NotNull
    @Schema(name = "menuStatus", description = "菜单状态（0停用 1正常）", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer menuStatus;

    /**
     * 权限标识
     * 
     */
    @NotBlank
    @Schema(name = "menuPermission", description = "权限标识", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String menuPermission;

    /**
     * 菜单图标
     * 
     */
    @NotBlank
    @Schema(name = "menuIcon", description = "菜单图标", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String menuIcon;

    /**
     * 创建者
     * 
     */
    @NotNull
    @Schema(name = "createId", description = "创建者", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long createId;

    /**
     * 更新者
     * 
     */
    @NotNull
    @Schema(name = "updateId", description = "更新者", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long updateId;

    /**
     * 备注
     * 
     */
    @NotBlank
    @Schema(name = "remark", description = "备注", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String remark;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getMenuName() {
    return menuName;
}

    public void setMenuName(String menuName) {
        this.menuName = menuName;
}

    public Long getParentId() {
    return parentId;
}

    public void setParentId(Long parentId) {
        this.parentId = parentId;
}

    public Integer getOrderNum() {
    return orderNum;
}

    public void setOrderNum(Integer orderNum) {
        this.orderNum = orderNum;
}

    public String getPath() {
    return path;
}

    public void setPath(String path) {
        this.path = path;
}

    public String getComponent() {
    return component;
}

    public void setComponent(String component) {
        this.component = component;
}

    public String getRouteName() {
    return routeName;
}

    public void setRouteName(String routeName) {
        this.routeName = routeName;
}

    public Integer getMenuType() {
    return menuType;
}

    public void setMenuType(Integer menuType){
        this.menuType = menuType;
}

    public Integer getMenuStatus() {
    return menuStatus;
}

    public void setMenuStatus(Integer menuStatus){
        this.menuStatus = menuStatus;
}

    public String getMenuPermission() {
    return menuPermission;
}

    public void setMenuPermission(String menuPermission) {
        this.menuPermission = menuPermission;
}

    public String getMenuIcon() {
    return menuIcon;
}

    public void setMenuIcon(String menuIcon) {
        this.menuIcon = menuIcon;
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

    public String getRemark() {
    return remark;
}

    public void setRemark(String remark) {
        this.remark = remark;
}



}