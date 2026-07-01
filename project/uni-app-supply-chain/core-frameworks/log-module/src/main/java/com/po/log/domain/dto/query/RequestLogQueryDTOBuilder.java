package com.po.log.domain.dto.query;

import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 操作日志记录 查询参数类构建器
 */
public class RequestLogQueryDTOBuilder extends BaseQueryDTO {

    public  RequestLogQueryDTOBuilder(){

    }

    public RequestLogQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static RequestLogQueryDTOBuilder newBuild(){
        return new RequestLogQueryDTOBuilder();
    }

    public RequestLogQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public RequestLogQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public RequestLogQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public RequestLogQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public RequestLogQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public RequestLogQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public RequestLogQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public RequestLogQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public RequestLogQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public RequestLogQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public RequestLogQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public RequestLogQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public RequestLogQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public RequestLogQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public RequestLogQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }

    public RequestLogQueryDTO build(){
        RequestLogQueryDTO query = new RequestLogQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected RequestLogQueryDTO doBuilder(RequestLogQueryDTOBuilder builder,RequestLogQueryDTO dto){
        return dto;
    }


}