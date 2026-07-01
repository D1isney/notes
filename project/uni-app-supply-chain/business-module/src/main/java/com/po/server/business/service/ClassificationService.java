package com.po.server.business.service;

import com.po.domain.query.ClassificationQueryDTO;
import com.po.domain.form.ClassificationFormDTO;
import com.po.domain.vo.ClassificationVO;
import com.po.context.domain.vo.PageVO;

import java.util.List;

/**
 *  服务类
 */
public interface ClassificationService {

    /**
     * 获取符合条件分页数据列表。连表查询
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
     */
    PageVO getPageList(ClassificationQueryDTO dto);

    /**
     * 符合条件的所有数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 数据列表
     */
    List<ClassificationVO> limitList(ClassificationQueryDTO dto);

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    ClassificationVO getInfoById(Long id);

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    void saveOrUpdate(ClassificationFormDTO dto);

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    void removeByIds(List<Long> ids);

}