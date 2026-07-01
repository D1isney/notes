package com.po.domain.form;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;

/**
 *  DTO类
 */
@Schema(description = "新增/编辑参数类")
public class GoodsFormDTO{

    /**
     * id
     */
    @NotNull
    @Schema(name = "id",description = "id",  type = "Long",requiredMode = Schema.RequiredMode.REQUIRED)
    private Long id;

    /**
     * 分类id
     * 
     */
    @NotNull
    @Schema(name = "classId", description = "分类id", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long classId;

    /**
     * 剩余数量
     * 
     */
    @NotNull
    @Schema(name = "num", description = "剩余数量", type = "Integer",requiredMode = Schema.RequiredMode.AUTO)
    private Integer num;

    /**
     * 是否展示（0：不展示；1：展示）
     *  @see 
     */
    @NotNull
    @Schema(name = "enable", description = "是否展示（0：不展示；1：展示）", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer enable;

    /**
     * 是否缺货（0：不缺货；1：缺货）
     *  @see 
     */
    @NotNull
    @Schema(name = "outOfStock", description = "是否缺货（0：不缺货；1：缺货）", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer outOfStock;

    /**
     * 物料顺序
     * 
     */
    @NotNull
    @Schema(name = "index", description = "物料顺序", type = "Integer",requiredMode = Schema.RequiredMode.AUTO)
    private Integer index;

    /**
     * 图片位置
     * 
     */
    @NotBlank
    @Schema(name = "imgPath", description = "图片位置", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String imgPath;

    /**
     * 物料描述
     * 
     */
    @NotBlank
    @Schema(name = "description", description = "物料描述", type = "String",requiredMode = Schema.RequiredMode.AUTO)
    private String description;

    /**
     * 原价
     * 
     */
    @NotNull
    @Schema(name = "originalPrice", description = "原价", type = "BigDecimal",requiredMode = Schema.RequiredMode.AUTO)
    private BigDecimal originalPrice;

    /**
     * 是否打折（0：不打折；1：打折）
     *  @see 
     */
    @NotNull
    @Schema(name = "isDiscount", description = "是否打折（0：不打折；1：打折）", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer isDiscount;

    /**
     * 折扣
     * 
     */
    @NotNull
    @Schema(name = "discount", description = "折扣", type = "Double",requiredMode = Schema.RequiredMode.AUTO)
    private Double discount;

    /**
     * 销量
     * 
     */
    @NotNull
    @Schema(name = "sales", description = "销量", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long sales;

    /**
     * 虚假销量
     * 
     */
    @NotNull
    @Schema(name = "falseSales", description = "虚假销量", type = "Long",requiredMode = Schema.RequiredMode.AUTO)
    private Long falseSales;

    /**
     * 是否启用虚假销量（0：不使用；1：使用）
     *  @see 
     */
    @NotNull
    @Schema(name = "enableSales", description = "是否启用虚假销量（0：不使用；1：使用）", type = "Integer",requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer enableSales;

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

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getClassId() {
    return classId;
}

    public void setClassId(Long classId) {
        this.classId = classId;
}

    public Integer getNum() {
    return num;
}

    public void setNum(Integer num) {
        this.num = num;
}

    public Integer getEnable() {
    return enable;
}

    public void setEnable(Integer enable){
        this.enable = enable;
}

    public Integer getOutOfStock() {
    return outOfStock;
}

    public void setOutOfStock(Integer outOfStock){
        this.outOfStock = outOfStock;
}

    public Integer getIndex() {
    return index;
}

    public void setIndex(Integer index) {
        this.index = index;
}

    public String getImgPath() {
    return imgPath;
}

    public void setImgPath(String imgPath) {
        this.imgPath = imgPath;
}

    public String getDescription() {
    return description;
}

    public void setDescription(String description) {
        this.description = description;
}

    public BigDecimal getOriginalPrice() {
    return originalPrice;
}

    public void setOriginalPrice(BigDecimal originalPrice) {
        this.originalPrice = originalPrice;
}

    public Integer getIsDiscount() {
    return isDiscount;
}

    public void setIsDiscount(Integer isDiscount){
        this.isDiscount = isDiscount;
}

    public Double getDiscount() {
    return discount;
}

    public void setDiscount(Double discount) {
        this.discount = discount;
}

    public Long getSales() {
    return sales;
}

    public void setSales(Long sales) {
        this.sales = sales;
}

    public Long getFalseSales() {
    return falseSales;
}

    public void setFalseSales(Long falseSales) {
        this.falseSales = falseSales;
}

    public Integer getEnableSales() {
    return enableSales;
}

    public void setEnableSales(Integer enableSales){
        this.enableSales = enableSales;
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



}