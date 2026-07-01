package com.po.server.business.handler.convert;

import com.po.domain.entity.Goods;
import com.po.domain.form.GoodsFormDTO;

import cn.hutool.core.collection.CollUtil;
import com.po.domain.vo.GoodsVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *  转换类接口
 */
@Mapper
public interface GoodsConvert {

    GoodsConvert INSTANCE = Mappers.getMapper(GoodsConvert.class);

    /**
     *  保存或更新参数转实体类
     * @param dto 保存或更新参数
     * @return 实体类
     */
     Goods goodsFormDTOToGoods(GoodsFormDTO dto);

    /**
    *  实体类转VO
    * @return vo
    */
    GoodsVO goodsToGoodsVO(Goods goods);

    /**
    * List数据转VO
    * @param list 数据列表
    * @return VO集合
    */
    List<GoodsVO> listGoodsToListVO(List<Goods> list);


    default List<Goods> copy(List<Goods> list,boolean copyMate){
        List<Goods> r = new ArrayList<>();
        if(CollUtil.isEmpty(list)) return r;
        for (Goods goods : list) {
             r.add(copy(goods,copyMate));
        }
        return r;
    }

    default Goods copy(Goods goods,boolean copyMate){
        Goods copy = new Goods();
        if(Objects.isNull(goods)) return copy;
        if(copyMate){
            copy.setId(goods.getId());
            copy.setCreateId(goods.getCreateId());
            copy.setUpdateId(goods.getUpdateId());
            copy.setCreateTime(goods.getCreateTime());
            copy.setUpdateTime(goods.getUpdateTime());
        }
          copy.setClassId(goods.getClassId());
          copy.setNum(goods.getNum());
          copy.setEnable(goods.getEnable());
          copy.setOutOfStock(goods.getOutOfStock());
          copy.setIndex(goods.getIndex());
          copy.setImgPath(goods.getImgPath());
          copy.setDescription(goods.getDescription());
          copy.setOriginalPrice(goods.getOriginalPrice());
          copy.setIsDiscount(goods.getIsDiscount());
          copy.setDiscount(goods.getDiscount());
          copy.setSales(goods.getSales());
          copy.setFalseSales(goods.getFalseSales());
          copy.setEnableSales(goods.getEnableSales());
        return copy;
    }





}