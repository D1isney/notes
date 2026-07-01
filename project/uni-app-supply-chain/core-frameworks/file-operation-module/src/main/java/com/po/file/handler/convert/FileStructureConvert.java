package com.po.file.handler.convert;

import com.po.file.domain.dto.form.FileStructureFormDTO;
import com.po.file.domain.entity.FileStructure;
import com.po.file.domain.vo.FileStructureVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 文件结构 转换类接口
 */
@Mapper
public interface FileStructureConvert {

    FileStructureConvert INSTANCE = Mappers.getMapper(FileStructureConvert.class);

    /**
     * 文件结构 保存或更新参数转实体类
     * @param dto 保存或更新参数
     * @return 实体类
     */
    FileStructure fileStructureSaveOrUpdateDTOToFileStructure(FileStructureFormDTO dto);

    /**
    * 文件结构 实体类转VO
    * @return vo
    */
    FileStructureVO fileStructureToFileStructureVO(FileStructure fileStructure);

    /**
    * List数据转VO
    * @param list 数据列表
    * @return VO集合
    */
    List<FileStructureVO> listFileStructureToListVO(List<FileStructure> list);
}