package com.po.domain.form;

import java.util.Date;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 *  DTO类
 */
@Schema(description = "新增/编辑参数类")
public class ClassificationFormDTO{

    /**
     * id
     */
    @NotNull
    @Schema(name = "id",description = "id",  type = "Long",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    /**
     * 分类名称
     * 
     */
    @NotBlank
    @Schema(name = "name", description = "分类名称", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String name;

    /**
     * 展示顺序
     * 
     */
    @NotNull
    @Schema(name = "index", description = "展示顺序", type = "Integer",requiredMode = Schema.RequiredMode.AUTO)
    private Integer index;

    /**
     * 分类类型
     * 
     */
    @NotNull
    @Schema(name = "type", description = "分类类型", type = "Integer",requiredMode = Schema.RequiredMode.AUTO)
    private Integer type;

    /**
     * 是否展示（默认添加不显示）
     * 
     */
    @NotNull
    @Schema(name = "enable", description = "是否展示（默认添加不显示）", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer enable;

    /**
     * 父级（默认：-1）
     *  @see 
     */
    @NotNull
    @Schema(name = "parentId", description = "父级（默认：-1）", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long parentId;

    /**
     * 创建用户
     * 
     */
    @NotNull
    @Schema(name = "createId", description = "创建用户", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long createId;

    /**
     * 更新用户
     * 
     */
    @NotNull
    @Schema(name = "updateId", description = "更新用户", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long updateId;

    /**
     * 分类标题
     * 
     */
    @NotBlank
    @Schema(name = "title", description = "分类标题", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String title;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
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



}