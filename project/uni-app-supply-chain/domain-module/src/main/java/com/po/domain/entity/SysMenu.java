package com.po.domain.entity;
import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import com.baomidou.mybatisplus.annotation.FieldFill;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.io.Serial;
import java.util.Date;
import java.io.Serializable;

/**
 * 菜单权限信息 实体类
 */
@Schema(name = "菜单权限信息实体类", description = "菜单权限信息 实体类")
@TableName("sys_menu")
public class SysMenu extends BaseEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 菜单名称
     * 
     */
    @Schema(name = "menuName", description = "菜单名称", type = "String")
    private String menuName;

    /**
     * 父菜单ID
     * 
     */
    @Schema(name = "parentId", description = "父菜单ID", type = "Long")
    private Long parentId;

    /**
     * 显示顺序
     * 
     */
    @Schema(name = "orderNum", description = "显示顺序", type = "Integer")
    private Integer orderNum;

    /**
     * 路由地址
     * 
     */
    @Schema(name = "path", description = "路由地址", type = "String")
    private String path;

    /**
     * 组件路径
     * 
     */
    @Schema(name = "component", description = "组件路径", type = "String")
    private String component;

    /**
     * 路由名称
     * 
     */
    @Schema(name = "routeName", description = "路由名称", type = "String")
    private String routeName;

    /**
     * 菜单类型（0目录 1菜单 2按钮）
     * @see 
     */
    @Schema(name = "menuType", description = "菜单类型（0目录 1菜单 2按钮）", type = "Integer")
    private Integer menuType;

    /**
     * 菜单状态（0停用 1正常）
     * @see 
     */
    @Schema(name = "menuStatus", description = "菜单状态（0停用 1正常）", type = "Integer")
    private Integer menuStatus;

    /**
     * 权限标识
     * 
     */
    @Schema(name = "menuPermission", description = "权限标识", type = "String")
    private String menuPermission;

    /**
     * 菜单图标
     * 
     */
    @Schema(name = "menuIcon", description = "菜单图标", type = "String")
    private String menuIcon;

    /**
     * 备注
     * 
     */
    @Schema(name = "remark", description = "备注", type = "String")
    private String remark;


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




    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }


    @Override
    public String toString() {
        return "SysMenu{" +
                "menuName=" + menuName +
                ", parentId=" + parentId +
                ", orderNum=" + orderNum +
                ", path=" + path +
                ", component=" + component +
                ", routeName=" + routeName +
                ", menuType=" + menuType +
                ", menuStatus=" + menuStatus +
                ", menuPermission=" + menuPermission +
                ", menuIcon=" + menuIcon +
                ", remark=" + remark +
            '}';
    }
}