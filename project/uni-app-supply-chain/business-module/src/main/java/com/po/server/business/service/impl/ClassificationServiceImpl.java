package com.po.server.business.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.context.config.validate.AddGroup;
import com.po.context.config.validate.UpdateGroup;
import com.po.context.constant.NumberConstant;
import com.po.server.business.handler.convert.ClassificationConvert;
import com.po.server.business.repository.ClassificationRepository;
import com.po.context.common.enums.ResultEnum;
import com.po.domain.vo.ClassificationJoinVO;
import com.po.domain.query.ClassificationQueryDTO;
import com.po.domain.form.ClassificationFormDTO;
import com.po.domain.vo.ClassificationVO;
import com.po.domain.entity.Classification;
import com.po.context.domain.vo.PageVO;
import com.po.server.business.service.ClassificationService;
import com.po.context.common.utils.AssertUtil;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;
import java.util.Objects;

/**
 *  服务实现类
 */
@Service
public class ClassificationServiceImpl implements ClassificationService {

    @Resource
    private ClassificationRepository classificationRepository;

    /**
     * 获取符合条件分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
    */
    @Override
    public PageVO getPageList(ClassificationQueryDTO dto) {
        IPage<ClassificationJoinVO> pageList = classificationRepository.pageList(dto.joinVOIPage(),dto);
        return new PageVO(pageList,pageList.getRecords());
    }

    /**
     * 符合条件的所有数据列表。
     *
     * @return 数据列表
     */
    @Override
    public List<ClassificationVO> limitList(ClassificationQueryDTO dto) {
        List<Classification> list = classificationRepository.limitList(dto);
        return ClassificationConvert.INSTANCE.listClassificationToListVO(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    @Override
    public ClassificationVO getInfoById(Long id) {
        Classification classification = classificationRepository.getById(id);
        AssertUtil.isNull(classification, ResultEnum.DATA_NOT_EXIST);
        return ClassificationConvert.INSTANCE.classificationToClassificationVO(classification);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    @Override
    public void saveOrUpdate(ClassificationFormDTO dto) {
        // 根据dto是否包含ID来确定是新增还是更新操作的类
        Class<?> groupClass = Objects.isNull(dto.getId()) ? AddGroup.class : UpdateGroup.class;
        // 验证传入的DTO对象是否合法，true表示需要进行非空验证
        AssertUtil.validateEntity(dto, true, groupClass);
        // 检查数据的唯一性
        checkDataUnique(dto);
        // 将DTO对象转换为实体对象
        Classification classification = ClassificationConvert.INSTANCE.classificationFormDTOToClassification(dto);
        // 保存或更新实体对象到数据库
        classificationRepository.saveOrUpdate(classification);
    }

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    @Override
    public void removeByIds(List<Long> ids) {
        classificationRepository.removeByIds(ids);
    }

    /**
     * 检查数据是否重复。
     *
     * @param dto 数据传输对象
     */
    private void checkDataUnique(ClassificationFormDTO dto) {
        //Long count = classificationRepository.checkDataUnique(dto);
        //AssertUtil.checkGreaterThan(count, NumberConstant.ZERO_LONG, ResultEnum.DATA_REPEAT_ERROR);
    }

}