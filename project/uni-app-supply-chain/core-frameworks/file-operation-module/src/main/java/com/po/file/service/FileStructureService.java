package com.po.file.service;

import com.po.file.domain.dto.form.DeleteStructureDTO;
import com.po.file.domain.dto.form.FileStructureFormDTO;
import com.po.file.domain.dto.query.FileStructureQueryDTO;
import com.po.file.domain.dto.query.FileStructureQueryDTO;
import com.po.file.domain.vo.FileStructureVO;
import com.po.context.domain.vo.PageVO;

import java.util.List;

/**
 * 文件结构 服务类
 */
public interface FileStructureService {

    /**
     * 获取符合条件分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
     */
    PageVO getPageList(FileStructureQueryDTO dto);

    /**
     * 符合条件的所有数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 数据列表
     */
    List<FileStructureVO> getAllList(FileStructureQueryDTO dto);

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    FileStructureVO getInfoById(Long id);

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    void saveOrUpdate(FileStructureFormDTO dto);

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    void removeByIds(List<Long> ids);

    /**
     * 添加一个新的文件结构节点.
     *
     * @param dto 包含新节点信息的数据传输对象
     */
    void addStructure(FileStructureFormDTO dto);

     /**
     * 更新文件结构信息。
     *
     * <p>
     * 此方法首先检查指定的节点是否存在，然后验证新的结构名称是否在父节点下重复，
     * 最后更新文件结构的信息。
     * </p>
     *
     * @param dto 包含要更新的文件结构信息的数据传输对象
     */
    void updateStructure(FileStructureFormDTO dto);

    /**
     * 删除指定的文件结构或文件.
     *
     * @param dto 包含待删除结构或文件信息的数据传输对象
     */
    void deleteStructureOrFile(DeleteStructureDTO dto);
}