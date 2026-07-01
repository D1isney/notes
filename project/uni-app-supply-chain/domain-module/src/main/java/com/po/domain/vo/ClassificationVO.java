package com.po.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Date;

/**
 *  视图类
 */
@Schema(name = " 视图类", description = " 视图类")
public class ClassificationVO extends BaseEntity {

    /**
     * 分类名称
     * 
     */
    @Schema(name = "name", description = "分类名称", type = "String")
    private String name;

    /**
     * 展示顺序
     * 
     */
    @Schema(name = "index", description = "展示顺序", type = "Integer")
    private Integer index;

    /**
     * 分类类型
     * 
     */
    @Schema(name = "type", description = "分类类型", type = "Integer")
    private Integer type;

    /**
     * 是否展示（默认添加不显示）
     * 
     */
    @Schema(name = "enable", description = "是否展示（默认添加不显示）", type = "Integer")
    private Integer enable;

    /**
     * 父级（默认：-1）
     * @see 
     */
    @Schema(name = "parentId", description = "父级（默认：-1）", type = "Long")
    private Long parentId;

    /**
     * 创建用户
     * 
     */
    @Schema(name = "createId", description = "创建用户", type = "Long")
    private Long createId;

    /**
     * 更新用户
     * 
     */
    @Schema(name = "updateId", description = "更新用户", type = "Long")
    private Long updateId;

    /**
     * 分类标题
     * 
     */
    @Schema(name = "title", description = "分类标题", type = "String")
    private String title;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getIndex() {
        return index;
    }

    public void setIndex(Integer index) {
        this.index = index;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getEnable() {
        return enable;
    }

    public void setEnable(Integer enable){
        this.enable = enable;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    @Override
    public String toString() {
        return "Classification{" +
                "name=name" +
                ", index=index" +
                ", type=type" +
                ", enable=enable" +
                ", parentId=parentId" +
                ", createId=createId" +
                ", updateId=updateId" +
                ", title=title" +
                '}';
    }
}