package com.po.server.business.repository.mapper;

import com.po.domain.entity.Goods;
import com.po.context.repository.mapper.IBaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import com.po.domain.vo.GoodsJoinVO;
import com.po.domain.query.GoodsQueryDTO;

/**
 *  Mapper 接口
 */
@Mapper
public interface GoodsMapper extends IBaseMapper<Goods,GoodsJoinVO> {




}