package com.po.file.repository.mapper;

import com.po.context.repository.mapper.IBaseMapper;
import com.po.file.domain.entity.FileData;
import com.po.file.domain.vo.FileDataJoinVO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文件数据 Mapper 接口
 */
@Mapper
public interface FileDataMapper extends IBaseMapper<FileData,FileDataJoinVO> {


}