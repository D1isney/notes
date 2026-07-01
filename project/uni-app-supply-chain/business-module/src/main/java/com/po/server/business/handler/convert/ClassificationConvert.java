package com.po.server.business.handler.convert;

import com.po.domain.entity.Classification;
import com.po.domain.form.ClassificationFormDTO;

import cn.hutool.core.collection.CollUtil;
import com.po.domain.vo.ClassificationVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *  转换类接口
 */
@Mapper
public interface ClassificationConvert {

    ClassificationConvert INSTANCE = Mappers.getMapper(ClassificationConvert.class);

    /**
     *  保存或更新参数转实体类
     * @param dto 保存或更新参数
     * @return 实体类
     */
     Classification classificationFormDTOToClassification(ClassificationFormDTO dto);

    /**
    *  实体类转VO
    * @return vo
    */
    ClassificationVO classificationToClassificationVO(Classification classification);

    /**
    * List数据转VO
    * @param list 数据列表
    * @return VO集合
    */
    List<ClassificationVO> listClassificationToListVO(List<Classification> list);


    default List<Classification> copy(List<Classification> list,boolean copyMate){
        List<Classification> r = new ArrayList<>();
        if(CollUtil.isEmpty(list)) return r;
        for (Classification classification : list) {
             r.add(copy(classification,copyMate));
        }
        return r;
    }

    default Classification copy(Classification classification,boolean copyMate){
        Classification copy = new Classification();
        if(Objects.isNull(classification)) return copy;
        if(copyMate){
            copy.setId(classification.getId());
            copy.setCreateId(classification.getCreateId());
            copy.setUpdateId(classification.getUpdateId());
            copy.setCreateTime(classification.getCreateTime());
            copy.setUpdateTime(classification.getUpdateTime());
        }
          copy.setName(classification.getName());
          copy.setIndex(classification.getIndex());
          copy.setType(classification.getType());
          copy.setEnable(classification.getEnable());
          copy.setParentId(classification.getParentId());
          copy.setTitle(classification.getTitle());
        return copy;
    }





}