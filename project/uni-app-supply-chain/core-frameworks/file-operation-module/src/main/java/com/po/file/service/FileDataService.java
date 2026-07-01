package com.po.file.service;

import com.po.file.domain.dto.form.FileDataFormDTO;
import com.po.file.domain.dto.query.FileDataQueryDTO;
import com.po.file.domain.dto.query.FileDataQueryDTO;
import com.po.file.domain.vo.FileDataVO;
import com.po.context.domain.vo.PageVO;

import java.util.List;

/**
 * 文件数据 服务类
 */
public interface FileDataService {

    /**
     * 获取符合条件分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
     */
    PageVO getPageList(FileDataQueryDTO dto);

    /**
     * 符合条件的所有数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 数据列表
     */
    List<FileDataVO> limitList(FileDataQueryDTO dto);

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    FileDataVO getInfoById(Long id);

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    void saveOrUpdate(FileDataFormDTO dto);

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    void removeByIds(List<Long> ids);
}