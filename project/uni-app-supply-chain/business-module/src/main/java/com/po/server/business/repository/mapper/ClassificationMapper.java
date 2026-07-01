package com.po.server.business.repository.mapper;

import com.po.domain.entity.Classification;
import com.po.context.repository.mapper.IBaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import com.po.domain.vo.ClassificationJoinVO;
import com.po.domain.query.ClassificationQueryDTO;

/**
 *  Mapper 接口
 */
@Mapper
public interface ClassificationMapper extends IBaseMapper<Classification,ClassificationJoinVO> {




}