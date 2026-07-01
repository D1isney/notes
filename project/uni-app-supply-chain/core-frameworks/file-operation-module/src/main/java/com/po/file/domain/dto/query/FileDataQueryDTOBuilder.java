package com.po.file.domain.dto.query;

import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 文件数据 查询参数类构建器
 */
public class FileDataQueryDTOBuilder extends BaseQueryDTO {

    public  FileDataQueryDTOBuilder(){

    }

    public FileDataQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static FileDataQueryDTOBuilder newBuild(){
        return new FileDataQueryDTOBuilder();
    }

    public FileDataQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public FileDataQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public FileDataQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public FileDataQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public FileDataQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public FileDataQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public FileDataQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public FileDataQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public FileDataQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public FileDataQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public FileDataQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public FileDataQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public FileDataQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public FileDataQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public FileDataQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }

    public FileDataQueryDTO build(){
        FileDataQueryDTO query = new FileDataQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected FileDataQueryDTO doBuilder(FileDataQueryDTOBuilder builder,FileDataQueryDTO dto){
        return dto;
    }


}