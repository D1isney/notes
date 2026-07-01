package com.po.file.repository.mapper;

import com.po.context.repository.mapper.IBaseMapper;
import com.po.file.domain.entity.FileStructure;
import com.po.file.domain.vo.FileStructureJoinVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 文件结构 Mapper 接口
 */
@Mapper
public interface FileStructureMapper extends IBaseMapper<FileStructure,FileStructureJoinVO> {


   /**
     * 更新大于指定右值的所有节点的左右值。
     *
     * <p>
     * 此方法用于在插入或删除节点后更新树结构中相关节点的左右值。
     * </p>
     *
     * @param rightValue 作为更新起点的右值
     */
    void updateLeftAndRightValues(@Param("rightValue") Integer rightValue);

    /**
     * 根据当前节点ID获取所有子节点。
     * @param structureId 当前节点ID
     * @return 所有子节点
     */
    List<FileStructure> getAllChildrenByCurrentStructureId(Long structureId);
}