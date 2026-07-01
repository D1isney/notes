package com.po.file.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.constant.NumberConstant;
import com.po.context.domain.vo.PageVO;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.AssertUtil;
import com.po.context.config.validate.AddGroup;
import com.po.context.config.validate.UpdateGroup;
import com.po.file.handler.convert.FileOperationLogConvert;
import com.po.file.domain.dto.form.FileOperationLogFormDTO;
import com.po.file.domain.dto.query.FileOperationLogQueryDTO;
import com.po.file.domain.entity.FileOperationLog;
import com.po.file.domain.vo.FileOperationLogVO;
import com.po.file.repository.FileOperationLogRepository;
import com.po.file.service.FileOperationLogService;
import jakarta.annotation.Resource;

import java.util.List;
import java.util.Objects;

/**
 * 文件操作记录 服务实现类
 */
public class FileOperationLogServiceImpl implements FileOperationLogService {

    @Resource
    private FileOperationLogRepository fileOperationLogRepository;

    /**
     * 获取符合条件分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
    */
    @Override
    public PageVO getPageList(FileOperationLogQueryDTO dto) {
        Page<FileOperationLog> pageList = fileOperationLogRepository.getCommonPageList(dto);
        return new PageVO(pageList, FileOperationLogConvert.INSTANCE.listFileOperationLogToListVO(pageList.getRecords()));
    }

    /**
     * 符合条件的所有数据列表。
     *
     * @return 数据列表
     */
    @Override
    public List<FileOperationLogVO> limitList(FileOperationLogQueryDTO dto) {
        List<FileOperationLog> list = fileOperationLogRepository.limitList(dto);
        return FileOperationLogConvert.INSTANCE.listFileOperationLogToListVO(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    @Override
    public FileOperationLogVO getInfoById(Long id) {
        FileOperationLog fileOperationLog = fileOperationLogRepository.getById(id);
        AssertUtil.isNull(fileOperationLog, ResultEnum.DATA_NOT_EXIST);
        return FileOperationLogConvert.INSTANCE.fileOperationLogToFileOperationLogVO(fileOperationLog);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    @Override
    public void saveOrUpdate(FileOperationLogFormDTO dto) {
        // 根据dto是否包含ID来确定是新增还是更新操作的类
        Class<?> groupClass = Objects.isNull(dto.getId()) ? AddGroup.class : UpdateGroup.class;
        // 验证传入的DTO对象是否合法，true表示需要进行非空验证
        AssertUtil.validateEntity(dto, true, groupClass);
        // 检查数据的唯一性
        checkDataUnique(dto);
        // 将DTO对象转换为实体对象
        FileOperationLog fileOperationLog = FileOperationLogConvert.INSTANCE.fileOperationLogSaveOrUpdateDTOToFileOperationLog(dto);
        // 保存或更新实体对象到数据库
        fileOperationLogRepository.saveOrUpdate(fileOperationLog);
    }

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    @Override
    public void removeByIds(List<Long> ids) {
        fileOperationLogRepository.removeByIds(ids);
    }

    /**
     * 检查数据是否重复。
     *
     * @param dto 数据传输对象
     */
    private void checkDataUnique(FileOperationLogFormDTO dto) {
        Long count = fileOperationLogRepository.checkDataUnique(dto);
        AssertUtil.checkGreaterThan(count, NumberConstant.ZERO_LONG, ResultEnum.DATA_REPEAT_ERROR);
    }
}