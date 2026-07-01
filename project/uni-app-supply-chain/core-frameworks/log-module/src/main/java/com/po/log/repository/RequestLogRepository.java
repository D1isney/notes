package com.po.log.repository;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.constant.NumberConstant;
import com.po.context.repository.service.IBaseServiceImpl;
import com.po.context.strategy.code.CodeGeneratorStrategy;
import com.po.log.domain.dto.form.RequestLogFormDTO;
import com.po.log.domain.dto.query.RequestLogQueryDTO;
import com.po.log.domain.entity.RequestLog;
import com.po.log.domain.vo.RequestLogJoinVO;
import com.po.log.handler.code.RequestLogCodeGeneratorStrategy;
import com.po.log.repository.mapper.RequestLogMapper;
import jakarta.annotation.Resource;

import java.util.List;
import java.util.Objects;


/**
 * 操作日志记录 服务实现类
 */
public class RequestLogRepository extends IBaseServiceImpl<RequestLogMapper,RequestLog,RequestLogJoinVO> {


    @Resource
    private RequestLogCodeGeneratorStrategy requestLogCodeGenerator;

    /**
     * 获取符合条件的分页数据列表。
     *
     * @param page 分页对象，用于指定查询的分页信息
     * @param dto 包含查询条件的数据传输对象
     * @return 分页结果，包含符合条件的数据列表
     */
    public Page<RequestLog> getCommonPageList(Page<RequestLog> page, RequestLogQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        return where(dto).page(page);
    }

    /**
     * 检查是否唯一。
     *
     * @param dto 数据传输对象
     * @return 如果已存在，则返回大于0的计数；如果不存在，则返回0
     */
    public Long checkDataUnique(RequestLogFormDTO dto) {
        // todo 根据业务补充需要唯一限制的条件
        return lambdaQuery().ne(Objects.nonNull(dto.getId()),RequestLog::getId, dto.getId()).count();
    }

    /**
     * 获取符合条件的所有数据列表。
     * @param dto 包含查询条件的数据传输对象
     * @return 所有符合条件的数据列表
     */
    public List<RequestLog> limitList(RequestLogQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        LambdaQueryChainWrapper<RequestLog> where = where(dto);
        if(dto.getPage() > NumberConstant.ZERO_INTEGER && dto.getLimit() > NumberConstant.ZERO_INTEGER){
            return where.page(dto.iPage()).getRecords();
        }
        return where.list();
    }

    public LambdaQueryChainWrapper<RequestLog> where(RequestLogQueryDTO dto){
        return lambdaQuery().eq(Objects.nonNull(dto.getId()),RequestLog::getId,dto.getId())
                .eq(Objects.nonNull(dto.getCreateId()),RequestLog::getCreateId,dto.getCreateId())
                .eq(Objects.nonNull(dto.getUpdateId()),RequestLog::getUpdateId,dto.getUpdateId())
                .in(CollUtil.isNotEmpty(dto.getIds()),RequestLog::getId,dto.getIds())
                .orderByDesc(RequestLog::getId);
    }

    public boolean delete(RequestLogQueryDTO dto){
        return lambdaUpdate()
                .eq(Objects.nonNull(dto.getId()),RequestLog::getId,dto.getId())
                .in(CollUtil.isNotEmpty(dto.getIds()),RequestLog::getId,dto.getIds())
                .remove();
    }

    @Override
    public CodeGeneratorStrategy codeGeneratorStrategy(){
        return requestLogCodeGenerator;
    }


}