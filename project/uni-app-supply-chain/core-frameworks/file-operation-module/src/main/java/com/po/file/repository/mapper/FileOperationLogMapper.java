package com.po.file.repository.mapper;

import com.po.context.repository.mapper.IBaseMapper;
import com.po.file.domain.entity.FileOperationLog;
import com.po.file.domain.vo.FileOperationLogJoinVO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文件操作记录 Mapper 接口
 */
@Mapper
public interface FileOperationLogMapper extends IBaseMapper<FileOperationLog,FileOperationLogJoinVO> {


}