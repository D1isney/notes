package com.po.file.repository;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.constant.NumberConstant;
import com.po.context.repository.service.IBaseServiceImpl;
import com.po.context.strategy.code.CodeGeneratorStrategy;
import com.po.file.domain.dto.form.FileStructureFormDTO;
import com.po.file.domain.dto.query.FileStructureQueryDTO;
import com.po.file.domain.entity.FileStructure;
import com.po.file.domain.vo.FileStructureJoinVO;
import com.po.file.handler.code.FileStructureCodeGeneratorStrategy;
import com.po.file.repository.mapper.FileStructureMapper;
import jakarta.annotation.Resource;

import java.util.List;
import java.util.Objects;


/**
 * 文件结构 服务实现类
 */
public class FileStructureRepository extends IBaseServiceImpl<FileStructureMapper,FileStructure,FileStructureJoinVO> {


    @Resource
    private FileStructureCodeGeneratorStrategy fileStructureCodeGenerator;

    /**
     * 获取符合条件的分页数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 分页结果，包含符合条件的数据列表
     */
    public Page<FileStructure> getCommonPageList(FileStructureQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        return where(dto).page(dto.iPage());
    }


    /**
     * 获取符合条件的所有数据列表。
     * @param dto 包含查询条件的数据传输对象
     * @return 所有符合条件的数据列表
     */
    public List<FileStructure> limitList(FileStructureQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        LambdaQueryChainWrapper<FileStructure> where = where(dto);
        if(dto.getPage() > NumberConstant.ZERO_INTEGER && dto.getLimit() > NumberConstant.ZERO_INTEGER){
            return where.page(dto.iPage()).getRecords();
        }
        return where.list();
    }

    public LambdaQueryChainWrapper<FileStructure> where(FileStructureQueryDTO dto){
        return lambdaQuery().eq(Objects.nonNull(dto.getId()),FileStructure::getId,dto.getId())
                .eq(Objects.nonNull(dto.getCreateId()),FileStructure::getCreateId,dto.getCreateId())
                .eq(Objects.nonNull(dto.getUpdateId()),FileStructure::getUpdateId,dto.getUpdateId())
                .in(CollUtil.isNotEmpty(dto.getIds()),FileStructure::getId,dto.getIds())
                .orderByDesc(FileStructure::getId);
    }

    public boolean delete(FileStructureQueryDTO dto){
        return lambdaUpdate()
                .eq(Objects.nonNull(dto.getId()),FileStructure::getId,dto.getId())
                .in(CollUtil.isNotEmpty(dto.getIds()),FileStructure::getId,dto.getIds())
                .remove();
    }

    @Override
    public CodeGeneratorStrategy codeGeneratorStrategy(){
        return fileStructureCodeGenerator;
    }




    /**
     * 检查是否唯一。
     *
     * @param dto 数据传输对象
     * @return 如果已存在，则返回大于0的计数；如果不存在，则返回0
     */
    public Long checkDataUnique(FileStructureFormDTO dto) {
        // todo 根据业务补充需要唯一限制的条件
        return lambdaQuery()
                .eq(FileStructure::getStructureName, dto.getStructureName())
                .eq(FileStructure::getParentId, dto.getParentId())
                .ne(Objects.nonNull(dto.getId()),FileStructure::getId, dto.getId()).count();
    }

    /**
     * 获取符合条件的所有数据列表。
     * @param dto 包含查询条件的数据传输对象
     * @return 所有符合条件的数据列表
     */
    public List<FileStructure> getAllList(FileStructureQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        return lambdaQuery().list();
    }

    /**
     * 更新所有左值右值大于等于父节点右值的节点。
     * @param rightValue 右值
     */
    public void updateLeftAndRightValues(Integer rightValue) {
        this.baseMapper.updateLeftAndRightValues(rightValue);
    }

    /**
     * 获取当前节点id的所有子节点列表。
     * @param structureId 节点ID
     * @return 子节点的ID列表
     */
    public List<FileStructure> getAllChildrenByCurrentStructureId(Long structureId) {
        return this.baseMapper.getAllChildrenByCurrentStructureId(structureId);
    }

}