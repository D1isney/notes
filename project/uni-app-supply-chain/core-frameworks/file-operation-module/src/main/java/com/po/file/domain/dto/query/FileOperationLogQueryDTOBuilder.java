package com.po.file.domain.dto.query;

import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 文件操作记录 查询参数类构建器
 */
public class FileOperationLogQueryDTOBuilder extends BaseQueryDTO {

    public  FileOperationLogQueryDTOBuilder(){

    }

    public FileOperationLogQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static FileOperationLogQueryDTOBuilder newBuild(){
        return new FileOperationLogQueryDTOBuilder();
    }

    public FileOperationLogQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public FileOperationLogQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public FileOperationLogQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public FileOperationLogQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public FileOperationLogQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public FileOperationLogQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public FileOperationLogQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public FileOperationLogQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public FileOperationLogQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public FileOperationLogQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public FileOperationLogQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public FileOperationLogQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public FileOperationLogQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public FileOperationLogQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public FileOperationLogQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }

    public FileOperationLogQueryDTO build(){
        FileOperationLogQueryDTO query = new FileOperationLogQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected FileOperationLogQueryDTO doBuilder(FileOperationLogQueryDTOBuilder builder,FileOperationLogQueryDTO dto){
        return dto;
    }


}