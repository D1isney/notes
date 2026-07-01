package com.po.log.service;

import com.po.context.domain.vo.PageVO;
import com.po.log.domain.dto.form.RequestLogFormDTO;
import com.po.log.domain.dto.query.RequestLogQueryDTO;
import com.po.log.domain.vo.RequestLogVO;

import java.util.List;

/**
 * 操作日志记录 服务类
 */
public interface RequestLogService {

    /**
     * 获取符合条件分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
     */
    PageVO getPageList(RequestLogQueryDTO dto);

    /**
     * 符合条件的所有数据列表。
     *
     * @return 数据列表
     */
    List<RequestLogVO> limitList(RequestLogQueryDTO dto);

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    RequestLogVO getInfoById(Long id);

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    void saveOrUpdate(RequestLogFormDTO dto);

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    void removeByIds(List<Long> ids);

    /**
     * 异步保存日志信息。
     * @param event 日志信息
     */
    void saveLog(RequestLogFormDTO event);
}