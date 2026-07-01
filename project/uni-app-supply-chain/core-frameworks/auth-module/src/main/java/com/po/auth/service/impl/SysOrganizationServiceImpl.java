package com.po.auth.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.po.auth.application.domain.SysOrganizationDomainEntity;
import com.po.auth.application.model.SysOrganizationDomain;
import com.po.auth.domain.dto.form.SysOrganizationFormDTO;
import com.po.auth.domain.dto.query.SysOrganizationQueryDTO;
import com.po.auth.domain.entity.SysOrganization;
import com.po.auth.domain.vo.SysOrganizationJoinVO;
import com.po.auth.domain.vo.SysOrganizationVO;
import com.po.auth.handler.convert.SysOrganizationConvert;
import com.po.auth.repository.SysOrganizationRepository;
import com.po.auth.service.SysOrganizationService;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.utils.AssertUtil;
import com.po.context.config.validate.AddGroup;
import com.po.context.config.validate.UpdateGroup;
import com.po.context.domain.dto.XyPoint;
import com.po.context.domain.vo.PageVO;

import java.util.List;
import java.util.Objects;

/**
 *  服务实现类
 */
public class SysOrganizationServiceImpl implements SysOrganizationService {

    private final SysOrganizationRepository sysOrganizationRepository;


    public SysOrganizationServiceImpl(SysOrganizationRepository sysOrganizationRepository) {
        this.sysOrganizationRepository = sysOrganizationRepository;
    }


    /**
     * 获取符合条件分页数据列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 分页数据列表
    */
    @Override
    public PageVO getPageList(SysOrganizationQueryDTO dto) {
        IPage<SysOrganizationJoinVO> pageList = sysOrganizationRepository.pageList(dto.joinVOIPage(),dto);
        return new PageVO(pageList,pageList.getRecords());
    }

    /**
     * 符合条件的所有数据列表。
     *
     * @return 数据列表
     */
    @Override
    public List<SysOrganizationVO> limitList(SysOrganizationQueryDTO dto) {
        List<SysOrganization> list = sysOrganizationRepository.limitList(dto);
        return SysOrganizationConvert.INSTANCE.listSysOrganizationToListVO(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 单个数据
     */
    @Override
    public SysOrganizationVO getInfoById(Long id) {
        SysOrganization sysOrganization = sysOrganizationRepository.getById(id);
        AssertUtil.isNull(sysOrganization, ResultEnum.DATA_NOT_EXIST);
        return SysOrganizationConvert.INSTANCE.sysOrganizationToSysOrganizationVO(sysOrganization);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     */
    @Override
    public void saveOrUpdate(SysOrganizationFormDTO dto) {
        // 根据dto是否包含ID来确定是新增还是更新操作的类
        Class<?> groupClass = Objects.isNull(dto.getId()) ? AddGroup.class : UpdateGroup.class;
        // 验证传入的DTO对象是否合法，true表示需要进行非空验证
        AssertUtil.validateEntity(dto, true, groupClass);
        // 检查数据的唯一性
        checkDataUnique(dto);
        // 将DTO对象转换为实体对象
        SysOrganization sysOrganization = SysOrganizationConvert.INSTANCE.sysOrganizationFormDTOToSysOrganization(dto);
        SysOrganizationDomain sysOrganizationDomain = new SysOrganizationDomainEntity(sysOrganization,sysOrganizationRepository);
        sysOrganizationDomain.persist();
    }

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     */
    @Override
    public void removeByIds(List<Long> ids) {
        List<Long> idList = sysOrganizationRepository.recursionList(ids);
        sysOrganizationRepository.removeByIds(idList);
    }

    @Override
    public List<XyPoint<Long, String>> selectList(SysOrganizationQueryDTO dto) {
        LambdaQueryChainWrapper<SysOrganization> select = sysOrganizationRepository.lambdaQuery().select(SysOrganization::getId, SysOrganization::getName);
        List<SysOrganization> list = sysOrganizationRepository.where(select, dto).page(dto.iPage()).getRecords();
        return list.stream().map(SysOrganizationConvert.INSTANCE::sysOrganization2XyPoint).toList();
    }



    /**
     * 检查数据是否重复。
     *
     * @param dto 数据传输对象
     */
    private void checkDataUnique(SysOrganizationFormDTO dto) {
        //Long count = sysOrganizationRepository.checkDataUnique(dto);
        //AssertUtil.checkGreaterThan(count, NumberConstant.ZERO_LONG, ResultEnum.DATA_REPEAT_ERROR);
    }

}