package com.po.file.build;

import cn.hutool.core.util.IdUtil;
import com.po.file.domain.dto.form.FileStructureFormDTO;
import com.po.file.domain.entity.FileStructure;

public class BuildFileStructure {

    /**
     * 构建默认的新增文件结构对象数据
     * @param dto 前端传递的结构对象
     * @param parent 父级结构对象
     * @return 新增的结构对象
     */
    public static FileStructure buildDefaultFileStructure(FileStructureFormDTO dto, FileStructure parent) {
        FileStructure fileStructure = new FileStructure();
        fileStructure.setUniqueId(String.valueOf(IdUtil.getSnowflakeNextId()));
        fileStructure.setParentId(dto.getParentId());
        fileStructure.setStructureName(dto.getStructureName());
        fileStructure.setLeftValue(parent.getRightValue());
        fileStructure.setRightValue(parent.getRightValue() + 1);
        return fileStructure;
    }

}
