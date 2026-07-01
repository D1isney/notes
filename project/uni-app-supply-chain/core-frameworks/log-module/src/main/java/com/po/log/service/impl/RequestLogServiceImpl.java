package com.po.log.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.AssertUtil;
import com.po.context.config.validate.AddGroup;
import com.po.context.config.validate.UpdateGroup;
import com.po.context.constant.NumberConstant;
import com.po.context.domain.vo.PageVO;
import com.po.log.handler.convert.RequestLogConvert;
import com.po.log.domain.dto.form.RequestLogFormDTO;
import com.po.log.domain.dto.query.RequestLogQueryDTO;
import com.po.log.domain.entity.RequestLog;
import com.po.log.domain.vo.RequestLogVO;
import com.po.log.repository.RequestLogRepository;
import com.po.log.service.RequestLogService;
import jakarta.annotation.Resource;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;

import java.util.List;
import java.util.Objects;

/**
 * 操作日志记录 服务实现类
 */
public class RequestLogServiceImpl implements RequestLogService {

    @Resource
    private RequestLogRepository requestLogRepository;

    /**
     * 获取符合条件分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
     */
    @Override
    public PageVO getPageList(RequestLogQueryDTO dto) {
        Page<RequestLog> page = new Page<>(dto.getPage(), dto.getLimit());
        Page<RequestLog> pageList = requestLogRepository.getCommonPageList(page, dto);
        return new PageVO(pageList, RequestLogConvert.INSTANCE.listRequestLogToListVO(pageList.getRecords()));
    }

    /**
     * 符合条件的所有数据列表。
     *
     * @return 数据列表
     */
    @Override
    public List<RequestLogVO> limitList(RequestLogQueryDTO dto) {
        List<RequestLog> list = requestLogRepository.limitList(dto);
        return RequestLogConvert.INSTANCE.listRequestLogToListVO(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    @Override
    public RequestLogVO getInfoById(Long id) {
        RequestLog requestLog = requestLogRepository.getById(id);
        AssertUtil.isNull(requestLog, ResultEnum.DATA_NOT_EXIST);
        return RequestLogConvert.INSTANCE.requestLogToRequestLogVO(requestLog);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    @Override
    public void saveOrUpdate(RequestLogFormDTO dto) {
        // 根据dto是否包含ID来确定是新增还是更新操作的类
        Class<?> groupClass = Objects.isNull(dto.getId()) ? AddGroup.class : UpdateGroup.class;
        // 验证传入的DTO对象是否合法，true表示需要进行非空验证
        AssertUtil.validateEntity(dto, true, groupClass);
        // 检查数据的唯一性
        checkDataUnique(dto);
        // 将DTO对象转换为实体对象
        RequestLog requestLog = RequestLogConvert.INSTANCE.requestLogFormDTOToRequestLog(dto);
        // 保存或更新实体对象到数据库
        requestLogRepository.saveOrUpdate(requestLog);
    }

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    @Override
    public void removeByIds(List<Long> ids) {
        requestLogRepository.removeByIds(ids);
    }

    /**
     * 检查数据是否重复。
     *
     * @param dto 数据传输对象
     */
    private void checkDataUnique(RequestLogFormDTO dto) {
        Long count = requestLogRepository.checkDataUnique(dto);
        AssertUtil.checkGreaterThan(count, NumberConstant.ZERO_LONG, ResultEnum.DATA_REPEAT_ERROR);
    }

    /**
     * 异步监听事件，用于保存日志信息。
     * @param event 日志记录
     */
    @Async("taskExecutor")
    @EventListener
    public void saveLog(RequestLogFormDTO event) {
        // 将DTO对象转换为实体对象
        RequestLog requestLog = RequestLogConvert.INSTANCE.requestLogFormDTOToRequestLog(event);
        // 保存或更新实体对象到数据库
        requestLogRepository.saveOrUpdate(requestLog);
    }
}