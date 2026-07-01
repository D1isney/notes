package com.po.domain.vo;

import com.po.context.domain.entity.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 *  视图类
 */
@Schema(name = " 视图类", description = " 视图类")
public class GoodsVO extends BaseEntity {

    /**
     * 分类id
     * 
     */
    @Schema(name = "classId", description = "分类id", type = "Long")
    private Long classId;

    /**
     * 剩余数量
     * 
     */
    @Schema(name = "num", description = "剩余数量", type = "Integer")
    private Integer num;

    /**
     * 是否展示（0：不展示；1：展示）
     * @see 
     */
    @Schema(name = "enable", description = "是否展示（0：不展示；1：展示）", type = "Integer")
    private Integer enable;

    /**
     * 是否缺货（0：不缺货；1：缺货）
     * @see 
     */
    @Schema(name = "outOfStock", description = "是否缺货（0：不缺货；1：缺货）", type = "Integer")
    private Integer outOfStock;

    /**
     * 物料顺序
     * 
     */
    @Schema(name = "index", description = "物料顺序", type = "Integer")
    private Integer index;

    /**
     * 图片位置
     * 
     */
    @Schema(name = "imgPath", description = "图片位置", type = "String")
    private String imgPath;

    /**
     * 物料描述
     * 
     */
    @Schema(name = "description", description = "物料描述", type = "String")
    private String description;

    /**
     * 原价
     * 
     */
    @Schema(name = "originalPrice", description = "原价", type = "BigDecimal")
    private BigDecimal originalPrice;

    /**
     * 是否打折（0：不打折；1：打折）
     * @see 
     */
    @Schema(name = "isDiscount", description = "是否打折（0：不打折；1：打折）", type = "Integer")
    private Integer isDiscount;

    /**
     * 折扣
     * 
     */
    @Schema(name = "discount", description = "折扣", type = "Double")
    private Double discount;

    /**
     * 销量
     * 
     */
    @Schema(name = "sales", description = "销量", type = "Long")
    private Long sales;

    /**
     * 虚假销量
     * 
     */
    @Schema(name = "falseSales", description = "虚假销量", type = "Long")
    private Long falseSales;

    /**
     * 是否启用虚假销量（0：不使用；1：使用）
     * @see 
     */
    @Schema(name = "enableSales", description = "是否启用虚假销量（0：不使用；1：使用）", type = "Integer")
    private Integer enableSales;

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


    @Override
    public String toString() {
        return "Goods{" +
                "classId=classId" +
                ", num=num" +
                ", enable=enable" +
                ", outOfStock=outOfStock" +
                ", index=index" +
                ", imgPath=imgPath" +
                ", description=description" +
                ", originalPrice=originalPrice" +
                ", isDiscount=isDiscount" +
                ", discount=discount" +
                ", sales=sales" +
                ", falseSales=falseSales" +
                ", enableSales=enableSales" +
                ", createId=createId" +
                ", updateId=updateId" +
                '}';
    }
}