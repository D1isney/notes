package com.po.file.domain.dto.query;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.constant.NumberConstant;
import com.po.context.domain.dto.BaseQueryDTO;
import com.po.file.domain.entity.FileStructure;
import com.po.file.domain.vo.FileStructureJoinVO;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 文件结构 分页参数类
 */
public class FileStructureQueryDTO extends BaseQueryDTO {

    public  FileStructureQueryDTO(){

    }

    public FileStructureQueryDTO(Integer page, Integer limit, Long createId, Long updateId, Date startTime, Date endTime, Date createTime, Date updateTime, List<Long> ids, Long id, String code, List<String> codes) {
        super(page, limit, createId, updateId, startTime, endTime, createTime, updateTime, ids, id, code, codes);
    }

    public FileStructureQueryDTO unLimit(){
        setPage(NumberConstant.UN_LIMIT);
        setLimit(NumberConstant.UN_LIMIT);
        return this;
    }

    public Page<FileStructureJoinVO> joinVOIPage(){
        Integer page = getPage();
        Integer limit = getLimit();
        if(Objects.isNull(page) || page <= NumberConstant.ZERO_INTEGER){
            page = NumberConstant.QUERY_PAGE;
        }
        if(Objects.isNull(limit) || limit <= NumberConstant.ZERO_INTEGER){
            limit = NumberConstant.QUERY_LIMIT;
        }
        return new Page<>(page,limit);
    }

    public Page<FileStructure> iPage(){
        Integer page = getPage();
        Integer limit = getLimit();
        if(Objects.isNull(page) || page <= NumberConstant.ZERO_INTEGER){
            page = NumberConstant.QUERY_PAGE;
        }
        if(Objects.isNull(limit) || limit <= NumberConstant.ZERO_INTEGER){
            limit = NumberConstant.QUERY_LIMIT;
        }
        return new Page<>(page,limit);
    }

}