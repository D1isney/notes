package com.po.file.service;

import com.po.file.domain.dto.form.FileOperationLogFormDTO;
import com.po.file.domain.dto.query.FileOperationLogQueryDTO;
import com.po.file.domain.dto.query.FileOperationLogQueryDTO;
import com.po.file.domain.vo.FileOperationLogVO;
import com.po.context.domain.vo.PageVO;

import java.util.List;

/**
 * 文件操作记录 服务类
 */
public interface FileOperationLogService {

    /**
     * 获取符合条件分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
     */
    PageVO getPageList(FileOperationLogQueryDTO dto);

    /**
     * 符合条件的所有数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 数据列表
     */
    List<FileOperationLogVO> limitList(FileOperationLogQueryDTO dto);

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    FileOperationLogVO getInfoById(Long id);

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    void saveOrUpdate(FileOperationLogFormDTO dto);

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    void removeByIds(List<Long> ids);
}