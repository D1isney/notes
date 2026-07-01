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
 *  实体类
 */
@Schema(name = "实体类", description = " 实体类")
@TableName("classification")
public class Classification extends BaseEntity implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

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




    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    @Override
    public String toString() {
        return "Classification{" +
                "name=" + name +
                ", index=" + index +
                ", type=" + type +
                ", enable=" + enable +
                ", parentId=" + parentId +
                ", title=" + title +
            '}';
    }
}