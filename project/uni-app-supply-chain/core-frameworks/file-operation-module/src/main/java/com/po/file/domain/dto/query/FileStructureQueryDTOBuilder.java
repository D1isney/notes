package com.po.file.domain.dto.query;

import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 文件结构 查询参数类构建器
 */
public class FileStructureQueryDTOBuilder extends BaseQueryDTO {

    public  FileStructureQueryDTOBuilder(){

    }

    public FileStructureQueryDTOBuilder(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }



    public static FileStructureQueryDTOBuilder newBuild(){
        return new FileStructureQueryDTOBuilder();
    }

    public FileStructureQueryDTOBuilder unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }


    public FileStructureQueryDTOBuilder page(Integer page){
        setPage(page);
        return this;
    }

    public FileStructureQueryDTOBuilder limit(Integer limit){
        setLimit(limit);
        return this;
    }

    public FileStructureQueryDTOBuilder order(String order){
        setOrder(order);
        return this;
    }

    public FileStructureQueryDTOBuilder sidx(String sidx){
        setSidx(sidx);
        return this;
    }


    public FileStructureQueryDTOBuilder createId(Long createId){
        setCreateId(createId);
        return this;
    }

    public FileStructureQueryDTOBuilder updateId(Long updateId){
        setUpdateId(updateId);
        return this;
    }

    public FileStructureQueryDTOBuilder startTime(Date startTime){
        setStartTime(startTime);
        return this;
    }

    public FileStructureQueryDTOBuilder updateTime(Date updateTime){
        setUpdateTime(updateTime);
        return this;
    }

    public FileStructureQueryDTOBuilder id(Long id){
        setId(id);
        return this;
    }

    public FileStructureQueryDTOBuilder ids(List<Long> ids){
        setIds(ids);
        return this;
    }

    public FileStructureQueryDTOBuilder ids(Long id){
        if(getIds() == null){
            setIds(new ArrayList<>());
        }
        getIds().add(id);
        return this;
    }

    public FileStructureQueryDTOBuilder code(String code){
        setCode(code);
        return this;
    }

    public FileStructureQueryDTOBuilder codes(List<String> codes){
        setCodes(codes);
        return this;
    }

    public FileStructureQueryDTOBuilder codes(String code){
        if(getCodes() == null){
            setCodes(new ArrayList<>());
        }
        getCodes().add(code);
        return this;
    }

    public FileStructureQueryDTO build(){
        FileStructureQueryDTO query = new FileStructureQueryDTO(getPage(),getLimit(),getCreateId(),getUpdateId(),getStartTime(),getEndTime(),getCreateTime(),getUpdateTime(),getIds(),getId(),getCode(),getCodes());
        return doBuilder(this,query);
    }

    protected FileStructureQueryDTO doBuilder(FileStructureQueryDTOBuilder builder,FileStructureQueryDTO dto){
        return dto;
    }


}