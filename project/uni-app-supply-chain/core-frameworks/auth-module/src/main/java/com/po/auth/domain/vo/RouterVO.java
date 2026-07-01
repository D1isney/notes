package com.po.auth.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 路由信息传输对象。
 * 用于封装前端路由的相关信息，如路径、组件、名称、重定向、元数据和子路由。
 */
@Schema(description = "路由信息传输对象")
public class RouterVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 6855098963823260158L;

    /**
     * 路径。
     * <p>
     * 路由的路径。
     */
    @Schema(description = "路径")
    private String path;

    /**
     * 组件。
     * <p>
     * 对应的组件名称或路径。
     */
    @Schema(description = "组件")
    private String component;

    /**
     * 名字。
     * <p>
     * 路由的名称。
     */
    @Schema(description = "名字")
    private String name;

    /**
     * 重定向。
     * <p>
     * 重定向的目标路径。
     */
    @Schema(description = "重定向")
    private String redirect;

    /**
     * 元。
     * <p>
     * 路由的元数据信息。
     */
    @Schema(description = "元")
    private Meta meta;

    /**
     * 子路由。
     * <p>
     * 路由的子路由列表。
     */
    @Schema(description = "子路由")
    private List<RouterVO> children;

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRedirect() {
        return redirect;
    }

    public void setRedirect(String redirect) {
        this.redirect = redirect;
    }

    public Meta getMeta() {
        return meta;
    }

    public void setMeta(Meta meta) {
        this.meta = meta;
    }

    public List<RouterVO> getChildren() {
        return children;
    }

    public void setChildren(List<RouterVO> children) {
        this.children = children;
    }
}