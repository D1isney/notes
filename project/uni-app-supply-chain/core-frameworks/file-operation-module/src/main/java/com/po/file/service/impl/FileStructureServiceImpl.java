package com.po.file.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.constant.NumberConstant;
import com.po.context.domain.vo.PageVO;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import com.po.context.config.validate.AddGroup;
import com.po.context.config.validate.UpdateGroup;
import com.po.file.build.BuildFileStructure;
import com.po.file.handler.convert.FileStructureConvert;
import com.po.file.domain.dto.form.DeleteStructureDTO;
import com.po.file.domain.dto.form.FileStructureFormDTO;
import com.po.file.domain.dto.query.FileStructureQueryDTO;
import com.po.file.domain.entity.FileStructure;
import com.po.file.domain.vo.FileStructureVO;
import com.po.file.repository.FileStructureRepository;
import com.po.file.service.FileStructureService;
import jakarta.annotation.Resource;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 文件结构 服务实现类
 */
public class FileStructureServiceImpl implements FileStructureService {

    @Resource
    private FileStructureRepository fileStructureRepository;


    /**
     * 获取符合条件分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
     */
    @Override
    public PageVO getPageList(FileStructureQueryDTO dto) {
        Page<FileStructure> pageList = fileStructureRepository.getCommonPageList(dto);
        return new PageVO(pageList, FileStructureConvert.INSTANCE.listFileStructureToListVO(pageList.getRecords()));
    }

    /**
     * 符合条件的所有数据列表。
     *
     * @return 数据列表
     */
    @Override
    public List<FileStructureVO> getAllList(FileStructureQueryDTO dto) {
        List<FileStructure> list = fileStructureRepository.getAllList(dto);
        return FileStructureConvert.INSTANCE.listFileStructureToListVO(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    @Override
    public FileStructureVO getInfoById(Long id) {
        FileStructure fileStructure = fileStructureRepository.getById(id);
        AssertUtil.isNull(fileStructure, ResultEnum.DATA_NOT_EXIST);
        return FileStructureConvert.INSTANCE.fileStructureToFileStructureVO(fileStructure);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    @Override
    public void saveOrUpdate(FileStructureFormDTO dto) {
        // 根据dto是否包含ID来确定是新增还是更新操作的类
        Class<?> groupClass = Objects.isNull(dto.getId()) ? AddGroup.class : UpdateGroup.class;
        // 验证传入的DTO对象是否合法，true表示需要进行非空验证
        AssertUtil.validateEntity(dto, true, groupClass);
        // 检查数据的唯一性
        checkDataUnique(dto);
        // 将DTO对象转换为实体对象
        FileStructure fileStructure = FileStructureConvert.INSTANCE.fileStructureSaveOrUpdateDTOToFileStructure(dto);
        // 保存或更新实体对象到数据库
        fileStructureRepository.saveOrUpdate(fileStructure);
    }

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    @Override
    public void removeByIds(List<Long> ids) {
        fileStructureRepository.removeByIds(ids);
    }

    /**
     * 添加一个新的文件结构节点.
     *
     * @param dto 包含新节点信息的数据传输对象
     */
    @Override
    public void addStructure(FileStructureFormDTO dto) {
        FileStructure parentStructure = fileStructureRepository.getById(dto.getParentId());
        AssertUtil.isNull(parentStructure, ResultEnum.DATA_NOT_EXIST);
        checkDataUnique(dto);
        // 更新所有左值右值大于等于父节点右值的节点，将其值加 2
        fileStructureRepository.updateLeftAndRightValues(parentStructure.getRightValue());
        FileStructure fileStructure = BuildFileStructure.buildDefaultFileStructure(dto, parentStructure);
        fileStructureRepository.save(fileStructure);
        // 更新父节点的右值
        parentStructure.setRightValue(parentStructure.getRightValue() + 2);
        fileStructureRepository.updateById(parentStructure);
    }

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
    @Override
    public void updateStructure(FileStructureFormDTO dto) {
        FileStructure selectById = fileStructureRepository.getById(dto.getParentId());
        AssertUtil.isNull(selectById, ResultEnum.DATA_NOT_EXIST);
        checkDataUnique(dto);
        selectById.setStructureName(dto.getStructureName());
        fileStructureRepository.updateById(selectById);
    }

    /**
     * 删除结构或文件操作
     *
     * <p>
     * 此方法根据传入的数据传输对象（DTO）中的类型对列表进行分组，
     * 并分别处理文件结构和文件数据的删除操作。对于文件结构，
     * 它调用专门的方法来删除文件结构；对于文件数据，它批量删除文件记录，
     * 并在本地文件系统中重命名对应的文件以标记为已删除状态。
     * 如果在文件操作过程中发生异常，则会尝试回滚文件名到原始状态。
     * </p>
     *
     * @param dto 包含要删除的文件或结构信息的DTO
     * @throws RRException 如果文件删除失败或者文件回滚过程中出现问题
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteStructureOrFile(DeleteStructureDTO dto) {
        //// 根据type进行分组
        //Map<Integer, List<DeleteStructureItemDTO>> collect = dto.getList().stream().collect(Collectors.groupingBy(DeleteStructureItemDTO::getType));
        //List<DeleteStructureItemDTO> structureDTOList = collect.get(StructureEnum.FILE_STRUCTURE.getCode());
        //List<DeleteStructureItemDTO> fileDataDTOList = collect.get(StructureEnum.FILE.getCode());
        //StringBuilder path = new StringBuilder();
        //if (CollUtil.isNotEmpty(structureDTOList)) {
        //    structureDTOList.forEach(item -> deleteFileStructure(item.getId(), path));
        //}
        //if (CollUtil.isNotEmpty(fileDataDTOList)) {
        //    List<Long> ids = fileDataDTOList.stream().map(item -> Long.valueOf(item.getId())).collect(Collectors.toList());
        //    List<FileData> fileDataList = fileDataService.listByIds(ids);
        //    List<Path> deleteFilePathList = fileDataList.stream().map(item -> Paths.get(uploadPath).resolveSibling(item.getFileUrl())).collect(Collectors.toList());
        //    // 获取所有原始文件名
        //    for (Path filePath : deleteFilePathList) {
        //        String fileName = filePath.getFileName().toString();
        //        path.append("/").append(fileName).append(";");
        //        originalFileNames.add(fileName);
        //    }
        //    // 修改文件名
        //    try {
        //        for (Path filePath : deleteFilePathList) {
        //            if (Files.exists(filePath)) {
        //                String fileName = filePath.getFileName().toString();
        //                String timestamp = String.valueOf(System.currentTimeMillis());
        //                String newFileName = generateNewFileName(fileName, timestamp);
        //                Path newFilePath = Paths.get(filePath.getParent().toString(), newFileName);
        //                deletedFilePath.add(newFilePath);
        //                Files.move(filePath, newFilePath, StandardCopyOption.REPLACE_EXISTING);
        //            }
        //        }
        //    } catch (Exception e) {
        //        rollbackFileNames(deletedFilePath, originalFileNames);
        //        e.printStackTrace();
        //        throw new RRException("文件删除失败");
        //    }
        //    fileDataService.deleteBatchDataFile(fileDataList);
        //}
        //
        //String stringPath = path.toString();
        //String[] split = stringPath.split(";");
        //StringBuilder stringBuilder = new StringBuilder();
        //for (String s : split) {
        //    if (StrUtil.isNotBlank(s)) {
        //        stringBuilder.append(dto.getPath()).append(s).append(";");
        //    }
        //}
        //String string = stringBuilder.substring(0, stringBuilder.length() - 1);
        //saveLog(userId, OperationTypeEnum.DELETE.getCode(), string);
    }

    /**
     * 删除指定的文件结构节点及其子节点，并处理相关的本地文件。
     *
     * @param structureId 要删除的文件结构ID
     * @param pathBuilder 路径
     */
    public void deleteFileStructure(Long structureId, StringBuilder pathBuilder) {
        //FileStructure fileStructure = fileStructureDao.getById(structureId);
        //AssertUtil.isNull(fileStructure, ResultEnum.DATA_NOT_EXIST);
        //List<Long> allChildrenIds = getAllChildrenIdsByCurrentStructureId(structureId);
        //
        //String originalPath = uploadPath + getPath(fileStructure, true);
        //File directory = new File(originalPath);
        //pathBuilder.append("/").append(fileStructure.getStructureName()).append(";");
        //
        //try {
        //    traverseAndRenameFiles(directory, new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()), pathBuilder);
        //} catch (IOException e) {
        //    rollbackFileNames(deletedFilePath, originalFileNames);
        //    throw new RRException("文件删除失败");
        //}
        //
        //if (CollUtil.isNotEmpty(childrenIds)) {
        //    childrenIds.add(structureId);
        //    List<FileData> fileDataList = getFileDataByFileStructureIds(childrenIds);
        //    fileDataService.deleteBatchDataFile(fileDataList);
        //    batchDeleteStructures(childrenIds, true);
        //} else {
        //    List<FileData> fileDataList = fileDataMapper.selectByFileStructureId(structureId);
        //    fileDataService.deleteBatchDataFile(fileDataList);
        //    removeById(structureId);
        //}
    }

    /**
     * 根据当前文件结构ID获取其所有子节点的ID列表。
     *
     * @param structureId 当前文件结构ID
     * @return 子节点ID列表
     */
    public List<FileStructure> getAllChildrenByCurrentStructureId(Long structureId) {
        return fileStructureRepository.getAllChildrenByCurrentStructureId(structureId);
    }

    /**
     * 根据当前文件结构ID获取其所有子节点的ID列表。
     *
     * @param structureId 当前文件结构ID
     * @return 子节点ID列表
     */
    private List<Long> getAllChildrenIdsByCurrentStructureId(Long structureId) {
        List<FileStructure> list = fileStructureRepository.getAllChildrenByCurrentStructureId(structureId);
        if (CollUtil.isEmpty(list)){
            return Collections.emptyList();
        }
        return list.stream().map(FileStructure::getId).collect(Collectors.toList());
    }

    /**
     * 检查数据是否重复。
     *
     * @param dto 数据传输对象
     */
    private void checkDataUnique(FileStructureFormDTO dto) {
        Long count = fileStructureRepository.checkDataUnique(dto);
        AssertUtil.checkGreaterThan(count, NumberConstant.ZERO_LONG, ResultEnum.DATA_REPEAT_ERROR);
    }
}