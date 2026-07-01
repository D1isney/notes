package com.po.file.repository;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.constant.NumberConstant;
import com.po.context.repository.service.IBaseServiceImpl;
import com.po.context.strategy.code.CodeGeneratorStrategy;
import com.po.file.domain.dto.form.FileOperationLogFormDTO;
import com.po.file.domain.dto.query.FileOperationLogQueryDTO;
import com.po.file.domain.entity.FileOperationLog;
import com.po.file.domain.vo.FileOperationLogJoinVO;
import com.po.file.handler.code.FileOperationLogCodeGeneratorStrategy;
import com.po.file.repository.mapper.FileOperationLogMapper;
import jakarta.annotation.Resource;

import java.util.List;
import java.util.Objects;


/**
 * 文件操作记录 服务实现类
 */
public class FileOperationLogRepository extends IBaseServiceImpl<FileOperationLogMapper,FileOperationLog,FileOperationLogJoinVO> {


    @Resource
    private FileOperationLogCodeGeneratorStrategy fileOperationLogCodeGenerator;

    /**
     * 获取符合条件的分页数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 分页结果，包含符合条件的数据列表
     */
    public Page<FileOperationLog> getCommonPageList(FileOperationLogQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        return where(dto).page(dto.iPage());
    }

    /**
     * 检查是否唯一。
     *
     * @param dto 数据传输对象
     * @return 如果已存在，则返回大于0的计数；如果不存在，则返回0
     */
    public Long checkDataUnique(FileOperationLogFormDTO dto) {
        // todo 根据业务补充需要唯一限制的条件
        return lambdaQuery().ne(Objects.nonNull(dto.getId()),FileOperationLog::getId, dto.getId()).count();
    }

    /**
     * 获取符合条件的所有数据列表。
     * @param dto 包含查询条件的数据传输对象
     * @return 所有符合条件的数据列表
     */
    public List<FileOperationLog> limitList(FileOperationLogQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        LambdaQueryChainWrapper<FileOperationLog> where = where(dto);
        if(dto.getPage() > NumberConstant.ZERO_INTEGER && dto.getLimit() > NumberConstant.ZERO_INTEGER){
            return where.page(dto.iPage()).getRecords();
        }
        return where.list();
    }

    public LambdaQueryChainWrapper<FileOperationLog> where(FileOperationLogQueryDTO dto){
        return lambdaQuery().eq(Objects.nonNull(dto.getId()),FileOperationLog::getId,dto.getId())
                .eq(Objects.nonNull(dto.getCreateId()),FileOperationLog::getCreateId,dto.getCreateId())
                .eq(Objects.nonNull(dto.getUpdateId()),FileOperationLog::getUpdateId,dto.getUpdateId())
                .in(CollUtil.isNotEmpty(dto.getIds()),FileOperationLog::getId,dto.getIds())
                .orderByDesc(FileOperationLog::getId);
    }

    public boolean delete(FileOperationLogQueryDTO dto){
        return lambdaUpdate()
                .eq(Objects.nonNull(dto.getId()),FileOperationLog::getId,dto.getId())
                .in(CollUtil.isNotEmpty(dto.getIds()),FileOperationLog::getId,dto.getIds())
                .remove();
    }

    @Override
    public CodeGeneratorStrategy codeGeneratorStrategy(){
        return fileOperationLogCodeGenerator;
    }


}