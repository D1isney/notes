package com.po.file.handler.convert;

import com.po.file.domain.dto.form.FileDataFormDTO;
import com.po.file.domain.entity.FileData;
import com.po.file.domain.vo.FileDataVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 文件数据 转换类接口
 */
@Mapper
public interface FileDataConvert {

    FileDataConvert INSTANCE = Mappers.getMapper(FileDataConvert.class);

    /**
     * 文件数据 保存或更新参数转实体类
     * @param dto 保存或更新参数
     * @return 实体类
     */
     FileData fileDataSaveOrUpdateDTOToFileData(FileDataFormDTO dto);

    /**
    * 文件数据 实体类转VO
    * @return vo
    */
    FileDataVO fileDataToFileDataVO(FileData fileData);

    /**
    * List数据转VO
    * @param list 数据列表
    * @return VO集合
    */
    List<FileDataVO> listFileDataToListVO(List<FileData> list);
}