package com.po.context.domain.vo;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Tag(name = "分页对象",description = "分页对象")
public class PageVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 记录总数
     */
    @Schema(description = "记录总数")
    private Long totalCount;

    /**
     * 每页记录数
     */
    @Schema(description = "每页记录数")
    private Long pageSize;

    /**
     * 总页数
     */
    @Schema(description = "总页数")
    private Long totalPage;

    /**
     * 当前页数
     */
    @Schema(description = "当前页数")
    private Long currPage;

    /**
     * 列表数据
     */
    @Schema(description = "列表数据")
    private List<?> list;

    /**
     * 分页构造器
     * @param page mp分页对象
     */
    public PageVO(IPage<?> page,List<?> list) {
        this.totalCount = page.getTotal();
        this.pageSize = page.getSize();
        this.totalPage = page.getPages();
        this.currPage = page.getCurrent();
        this.list = list;
    }

    public Long getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
    }

    public Long getPageSize() {
        return pageSize;
    }

    public void setPageSize(Long pageSize) {
        this.pageSize = pageSize;
    }

    public Long getTotalPage() {
        return totalPage;
    }

    public void setTotalPage(Long totalPage) {
        this.totalPage = totalPage;
    }

    public Long getCurrPage() {
        return currPage;
    }

    public void setCurrPage(Long currPage) {
        this.currPage = currPage;
    }

    public List<?> getList() {
        return list;
    }

    public void setList(List<?> list) {
        this.list = list;
    }
}
