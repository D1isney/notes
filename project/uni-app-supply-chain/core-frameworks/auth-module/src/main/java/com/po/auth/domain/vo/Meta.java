package com.po.auth.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.io.Serializable;

/**
 * 元数据信息传输对象。
 * 用于封装页面或组件的元数据信息，如标题、图标和权限键。
 */
@Schema(description = "元数据信息传输对象")
public class Meta implements Serializable {

    @Serial
    private static final long serialVersionUID = -5585748971343932644L;

    /**
     * 标题。
     * <p>
     * 页面或组件的标题。
     */
    @Schema(description = "标题")
    private String title;

    /**
     * 图标。
     * <p>
     * 页面或组件的图标，通常是一个图标库中的图标名称。
     */
    @Schema(description = "图标")
    private String icon;

    /**
     * 权限键。
     * <p>
     * 用于权限控制的键，表示该页面或组件所需的权限。
     */
    @Schema(description = "权限键")
    private String permissionKey;

    public Meta() {
    }

    public Meta(String title, String elIcon, String permissionKey) {
        this.title = title;
        this.icon = elIcon;
        this.permissionKey = permissionKey;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getPermissionKey() {
        return permissionKey;
    }

    public void setPermissionKey(String permissionKey) {
        this.permissionKey = permissionKey;
    }
}