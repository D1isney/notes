package com.po.auth.application.domain;

import cn.hutool.core.collection.CollUtil;
import com.po.auth.application.model.SysOrganizationDomain;
import com.po.auth.application.model.SysUserDomain;
import com.po.auth.domain.dto.query.SysOrganizationQueryDTO;
import com.po.auth.domain.dto.query.SysOrganizationQueryDTOBuilder;
import com.po.auth.domain.entity.SysOrganization;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.repository.SysOrganizationRepository;
import com.po.context.auth.Organization;
import com.po.context.common.enums.LogicDeleteEnum;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import com.po.context.constant.NumberConstant;
import com.po.context.constant.auth.OrganizationEnum;
import com.po.context.constant.auth.OrganizationStatusEnum;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SysOrganizationDomainEntity implements SysOrganizationDomain {

    private final SysOrganization sysOrganization;

    private final SysOrganizationRepository sysOrganizationRepository;

    public SysOrganizationDomainEntity(SysOrganization sysOrganization, SysOrganizationRepository sysOrganizationRepository) {
        this.sysOrganization = sysOrganization;
        this.sysOrganizationRepository = sysOrganizationRepository;
    }

    @Override
    public SysOrganization getPrincipal() {
        return sysOrganization;
    }


    @Override
    public void verifyDataIntegrity(SysOrganization sysOrganization) {
        if(Objects.isNull(sysOrganization.getId())) {
            if(Objects.isNull(sysOrganization.getName()) || sysOrganization.getName().isBlank()) {
                throw new RRException(OrganizationEnum.SYS_ORGANIZATION_NAME_IS_NULL);
            }
            if(!isUnique()){
                throw new RRException(OrganizationEnum.SYS_ORGANIZATION_NAME_ALREADY_PRESENT);
            }
            if(sysOrganization.getParentId() != null && !Organization.ROOT_ID.equals(sysOrganization.getParentId())) {
                SysOrganization parent = sysOrganizationRepository.getById(sysOrganization.getParentId());
                AssertUtil.isNull(parent, OrganizationEnum.SYS_ORGANIZATION_PARENT_NOT_EXITS);
            }else {
                sysOrganization.setParentId(Organization.ROOT_ID);
            }
            sysOrganization.setDelete(LogicDeleteEnum.NOT_DELETE.getCode());
            sysOrganization.setStatus(OrganizationStatusEnum.ENABLE.getCode());
            sysOrganization.setCode(sysOrganizationRepository.codeGeneratorStrategy().generator());
        }else {
            SysOrganization persist = sysOrganizationRepository.getById(sysOrganization.getId()); //当前数据库中的数据
            if(!persist.getName().equals(sysOrganization.getName())) { //修改了部门名称
                //检查名称是否已经被别的部门占用了
                AssertUtil.isTrue(!isUnique(), OrganizationEnum.SYS_ORGANIZATION_NAME_ALREADY_PRESENT);
                sysOrganization.setCode(persist.getCode());
                if(!persist.getParentId().equals(sysOrganization.getParentId())){ //修改了父节点
                    SysOrganization newParent = sysOrganizationRepository.getById(sysOrganization.getParentId());
                    AssertUtil.isNull(newParent, OrganizationEnum.SYS_ORGANIZATION_PARENT_NOT_EXITS);
                }
            }
        }
    }

    @Override
    public boolean persist() {
        verifyDataIntegrity(sysOrganization);
        if(Objects.isNull(sysOrganization.getId())) return sysOrganizationRepository.save(sysOrganization);
        return sysOrganizationRepository.updateById(sysOrganization);
    }

    @Override
    public boolean isUnique() {
        SysOrganizationQueryDTO build = SysOrganizationQueryDTOBuilder.newBuild().eqName(sysOrganization.getName()).unLimit().build();
        List<SysOrganization> olds = sysOrganizationRepository.limitList(build);
        return olds.isEmpty() || olds.size() == NumberConstant.ONE_INTEGER && olds.get(0).getId().equals(sysOrganization.getId());
    }

    @Override
    public List<SysOrganization> flat() {
        List<SysOrganization> result = new ArrayList<>();
        if(Objects.nonNull(sysOrganization)) {
            List<Organization> children = sysOrganization.children();
            result.add(sysOrganization);
            flat(result, children);
        }
        return result;
    }

    @Override
    public void allocate4User(SysUserDomain sysUserDomain) {
        SysUser user = sysUserDomain.getPrincipal();
        AssertUtil.isTrue(Objects.isNull(user), ResultEnum.ILLEGAL_DATA_ERROR);
        if(Objects.isNull(sysOrganization.getId())) persist();
        user.setSysOrganizationId(sysOrganization.getId());
    }

    private void flat(List<SysOrganization> container,List<Organization> data){
        if(!CollUtil.isEmpty(data)){
            for (SysOrganization organization : container) {
                container.add(organization);
                flat(container, organization.getChildren());
            }
        }
    }

}
