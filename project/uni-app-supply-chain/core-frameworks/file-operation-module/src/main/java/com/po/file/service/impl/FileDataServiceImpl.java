package com.po.file.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.constant.NumberConstant;
import com.po.context.domain.vo.PageVO;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.AssertUtil;
import com.po.context.config.validate.AddGroup;
import com.po.context.config.validate.UpdateGroup;
import com.po.file.handler.convert.FileDataConvert;
import com.po.file.domain.dto.form.FileDataFormDTO;
import com.po.file.domain.dto.query.FileDataQueryDTO;
import com.po.file.domain.entity.FileData;
import com.po.file.domain.vo.FileDataVO;
import com.po.file.repository.FileDataRepository;
import com.po.file.service.FileDataService;
import jakarta.annotation.Resource;

import java.util.List;
import java.util.Objects;

/**
 * 文件数据 服务实现类
 */
public class FileDataServiceImpl implements FileDataService {

    @Resource
    private FileDataRepository fileDataRepository;

    /**
     * 获取符合条件分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
    */
    @Override
    public PageVO getPageList(FileDataQueryDTO dto) {
        Page<FileData> pageList = fileDataRepository.getCommonPageList(dto);
        return new PageVO(pageList, FileDataConvert.INSTANCE.listFileDataToListVO(pageList.getRecords()));
    }

    /**
     * 符合条件的所有数据列表。
     *
     * @return 数据列表
     */
    @Override
    public List<FileDataVO> limitList(FileDataQueryDTO dto) {
        List<FileData> list = fileDataRepository.limitList(dto);
        return FileDataConvert.INSTANCE.listFileDataToListVO(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    @Override
    public FileDataVO getInfoById(Long id) {
        FileData fileData = fileDataRepository.getById(id);
        AssertUtil.isNull(fileData, ResultEnum.DATA_NOT_EXIST);
        return FileDataConvert.INSTANCE.fileDataToFileDataVO(fileData);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    @Override
    public void saveOrUpdate(FileDataFormDTO dto) {
        // 根据dto是否包含ID来确定是新增还是更新操作的类
        Class<?> groupClass = Objects.isNull(dto.getId()) ? AddGroup.class : UpdateGroup.class;
        // 验证传入的DTO对象是否合法，true表示需要进行非空验证
        AssertUtil.validateEntity(dto, true, groupClass);
        // 检查数据的唯一性
        checkDataUnique(dto);
        // 将DTO对象转换为实体对象
        FileData fileData = FileDataConvert.INSTANCE.fileDataSaveOrUpdateDTOToFileData(dto);
        // 保存或更新实体对象到数据库
        fileDataRepository.saveOrUpdate(fileData);
    }

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    @Override
    public void removeByIds(List<Long> ids) {
        fileDataRepository.removeByIds(ids);
    }

    /**
     * 检查数据是否重复。
     *
     * @param dto 数据传输对象
     */
    private void checkDataUnique(FileDataFormDTO dto) {
        Long count = fileDataRepository.checkDataUnique(dto);
        AssertUtil.checkGreaterThan(count, NumberConstant.ZERO_LONG, ResultEnum.DATA_REPEAT_ERROR);
    }
}