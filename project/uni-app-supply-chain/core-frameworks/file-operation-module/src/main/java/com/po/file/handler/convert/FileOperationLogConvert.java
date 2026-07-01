package com.po.file.handler.convert;

import com.po.file.domain.dto.form.FileOperationLogFormDTO;
import com.po.file.domain.entity.FileOperationLog;
import com.po.file.domain.vo.FileOperationLogVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 文件操作记录 转换类接口
 */
@Mapper
public interface FileOperationLogConvert {

    FileOperationLogConvert INSTANCE = Mappers.getMapper(FileOperationLogConvert.class);

    /**
     * 文件操作记录 保存或更新参数转实体类
     * @param dto 保存或更新参数
     * @return 实体类
     */
     FileOperationLog fileOperationLogSaveOrUpdateDTOToFileOperationLog(FileOperationLogFormDTO dto);

    /**
    * 文件操作记录 实体类转VO
    * @return vo
    */
    FileOperationLogVO fileOperationLogToFileOperationLogVO(FileOperationLog fileOperationLog);

    /**
    * List数据转VO
    * @param list 数据列表
    * @return VO集合
    */
    List<FileOperationLogVO> listFileOperationLogToListVO(List<FileOperationLog> list);
}