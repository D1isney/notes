package com.po.context.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.po.context.auth.IdentifyMember;
import com.po.context.auth.IdentifyRepository;
import com.po.context.auth.Organization;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.SpringContextProvider;
import com.po.context.config.properties.auth.SecurityProperties;
import com.po.context.constant.DateConstant;
import com.po.context.constant.NumberConstant;
import com.po.context.thread.IdentityContext;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.context.ApplicationContext;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.*;
import java.util.stream.Collectors;

public class BaseQueryDTO {

    /**
     * 当前页码
     */
//    @NotNull
//    @Min(1)
    @Schema(description = "当前页码", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer page = NumberConstant.QUERY_PAGE;

    /**
     * 每页显示条数
     */
//    @NotNull
//    @Min(1)
    @Schema(description = "每页显示条数", example = "10", requiredMode = Schema.RequiredMode.REQUIRED)
    private Integer limit = NumberConstant.QUERY_LIMIT;

    @Schema(description = "根据字段排序", example = "t.id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String sidx;

    @Schema(description = "排序方式", example = "asc", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String order;


    /**
     * 创建人
     */
    @Schema(description = "创建人", example = "1")
    private Long createId;

    /**
     * 修改人
     */
    @Schema(description = "修改人", example = "1")
    private Long updateId;

    /**
     * 开始时间
     */
    @Schema(description = "开始时间", example = "2023-01-01 00:00:00")
    @DateTimeFormat(pattern = DateConstant.DATE_TIME_PATTERN)
    private Date startTime;

    /**
     * 结束时间
     */
    @Schema(description = "结束时间", example = "2023-01-01 00:00:00")
    @DateTimeFormat(pattern = DateConstant.DATE_TIME_PATTERN)
    private Date endTime;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间", example = "2023-01-01 00:00:00")
    @DateTimeFormat(pattern = DateConstant.DATE_TIME_PATTERN)
    private Date createTime;

    /**
     * 修改时间
     */
    @Schema(description = "修改时间", example = "2023-01-01 00:00:00")
    @DateTimeFormat(pattern = DateConstant.DATE_TIME_PATTERN)
    private Date updateTime;

    @Schema(description = "ids数组", example = "{1,2,3}")
    private List<Long> ids;

    @Schema(description = "id", example = "1")
    private Long id;

    @Schema(description = "code编码", example = "20240101")
    private String code;

    @Schema(description = "code编码数组", example = "20240101")
    private List<String> codes;

    private String eqCode;

    private List<Long> organizationIds; //部门id 集合

    private boolean init;


    public BaseQueryDTO() {
    }

    public BaseQueryDTO(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        this.page = page;
        this.limit = limit;
        this.createId = createId;
        this.updateId = updateId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.createTime = createTime;
        this.updateTime = updateTime;
        this.ids = ids;
        this.id = id;
        this.code = code;
        this.codes = codes;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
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

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public List<Long> getIds() {
        return ids;
    }

    public void setIds(List<Long> ids) {
        this.ids = ids;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public List<String> getCodes() {
        return codes;
    }

    public void setCodes(List<String> codes) {
        this.codes = codes;
    }

    public String getSidx() {
        return sidx;
    }

    public void setSidx(String sidx) {
        this.sidx = sqlInject(sidx);
    }

    public String getOrder() {
        return order;
    }

    public void setOrder(String order) {
        this.order = sqlInject(order);
    }

    public String getEqCode() {
        return eqCode;
    }

    public void setEqCode(String eqCode) {
        this.eqCode = eqCode;
    }

    public List<Long> getOrganizationIds() {
        if(organizationIds == null || organizationIds.isEmpty()) processorOrganizationIds();//可能需要添加
        return organizationIds;
    }

    public void setOrganizationIds(List<Long> organizationIds) {
        if(organizationIds != null && !organizationIds.isEmpty()) init = true;
        this.organizationIds = organizationIds;
    }

    public Integer getOffset() {
        Integer page = this.page;
        Integer limit = this.limit;
        if((Objects.isNull(page) && Objects.isNull(limit)) || (page <= NumberConstant.ZERO_INTEGER && limit <= NumberConstant.ZERO_INTEGER)) {
            return null;
        }
        if(page <= NumberConstant.ZERO_INTEGER){
            page = NumberConstant.QUERY_PAGE;
        }

        if(Objects.isNull(limit) || limit <= NumberConstant.ZERO_INTEGER){
            limit = NumberConstant.QUERY_LIMIT;
        }
        return (page - NumberConstant.ONE_INTEGER) * limit;
    }

    public static String sqlInject(String str){
        if(StrUtil.isBlank(str)){
            return null;
        }
        //去掉'|"|;|\字符
        str = StrUtil.replace(str, "'", "");
        str = StrUtil.replace(str, "\"", "");
        str = StrUtil.replace(str, ";", "");
        str = StrUtil.replace(str, "\\", "");
        //转换成小写
        str = str.toLowerCase();
        //非法字符
        String[] keywords = {"truncate", "insert", "select", "delete", "update", "declare", "alert", "create ", "drop"};

        //判断是否包含非法字符
        for(String keyword : keywords){
            if(str.contains(keyword)){
                throw new RRException(ResultEnum.REQUEST_PARAM_ILLEGAL_ERROR);
            }
        }
        return str;
    }

    private void processorOrganizationIds(){
        if(!init || (organizationIds != null && !organizationIds.isEmpty())) return;
        ApplicationContext context = SpringContextProvider.context();
        Set<Serializable> ids = new HashSet<>();
        if(context != null){ //设置部门权限
            SecurityProperties securityProperties = context.getBean(SecurityProperties.class);
            String superManager = securityProperties.getSuperManager();
            IdentifyMember identifyMember = IdentityContext.get();
            if(superManager != null && identifyMember != null){
                if(superManager.equals(identifyMember.username())){ //是超级管理员则给所有的部门信息
                    setOrganizationIds(null);
                    return;
                }
                IdentifyRepository identifyRepository = context.getBean(IdentifyRepository.class);
                Organization organization = identifyRepository.curOrganization();
                if(organization != null){
                    ids.add(organization.id());
                    recursiveProcessorOrganizationIds(ids,organization.children());
                }
                if(ids.isEmpty()) setOrganizationIds(null);
                else setOrganizationIds(ids.stream().map(l-> (Long)l).collect(Collectors.toList()));
            }
        }
        if(ids.isEmpty()) setOrganizationIds(null);
        init = true;
    }

    private void recursiveProcessorOrganizationIds(Set<Serializable> container,List<Organization> children){
        if(container == null || container.isEmpty()) return;
        for (Organization child : children) {
            container.add(child.id());
            recursiveProcessorOrganizationIds(container, child.children());
        }
    }

}
