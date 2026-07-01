package com.po.auth.repository;

import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.po.auth.constant.SysOrganizationConstant;
import com.po.auth.domain.dto.form.SysOrganizationFormDTO;
import com.po.auth.domain.dto.query.SysOrganizationQueryDTO;
import com.po.auth.domain.dto.query.SysOrganizationQueryDTOBuilder;
import com.po.auth.domain.entity.SysOrganization;
import com.po.auth.domain.vo.SysOrganizationJoinVO;
import com.po.auth.handler.code.SysOrganizationCodeGeneratorStrategy;
import com.po.auth.repository.mapper.SysOrganizationMapper;
import com.po.auth.strategy.build.OrganizationTreeDataConvertStrategy;
import com.po.context.auth.Organization;
import com.po.context.common.file.ParentChildrenTreeNodeBuild;
import com.po.context.domain.vo.TreeNode;
import com.po.context.strategy.code.CodeGeneratorStrategy;
import com.po.context.repository.service.IBaseServiceImpl;
import jakarta.annotation.Resource;
import org.checkerframework.checker.units.qual.A;
import org.springframework.stereotype.Repository;
import com.po.context.constant.NumberConstant;
import cn.hutool.core.collection.CollUtil;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Objects;
import java.util.List;


/**
 *  服务实现类
 */
@Repository
public class SysOrganizationRepository extends IBaseServiceImpl<SysOrganizationMapper, SysOrganization, SysOrganizationJoinVO> {

    @Resource
    private SysOrganizationCodeGeneratorStrategy sysOrganizationCodeGenerator;

    private final ParentChildrenTreeNodeBuild<SysOrganization> parentChildrenTreeNodeBuild = new ParentChildrenTreeNodeBuild<>();

    private final OrganizationTreeDataConvertStrategy organizationTreeDataConvertStrategy = new OrganizationTreeDataConvertStrategy();



    /**
     * 获取符合条件的所有数据列表。
     * @param dto 包含查询条件的数据传输对象
     * @return 所有符合条件的数据列表
     */
    public List<SysOrganization> limitList(SysOrganizationQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        LambdaQueryChainWrapper<SysOrganization> where = where(lambdaQuery(),dto);
        if(dto.getPage() > NumberConstant.ZERO_INTEGER && dto.getLimit() > NumberConstant.ZERO_INTEGER){
            return where.page(dto.iPage()).getRecords();
        }
        return where.list();
    }

    public LambdaQueryChainWrapper<SysOrganization> where(LambdaQueryChainWrapper<SysOrganization> lambdaQuery,SysOrganizationQueryDTO dto){
        return lambdaQuery
                .eq(Objects.nonNull(dto.getId()),SysOrganization::getId,dto.getId())
                .like(Objects.nonNull(dto.getName()),SysOrganization::getName,dto.getName())
                            .eq(Objects.nonNull(dto.getEqName()),SysOrganization::getName,dto.getEqName())
                            .eq(Objects.nonNull(dto.getCreateId()),SysOrganization::getCreateId,dto.getCreateId())
                            .eq(Objects.nonNull(dto.getUpdateId()),SysOrganization::getUpdateId,dto.getUpdateId())
                            .in(CollUtil.isNotEmpty(dto.getOrganizationIds()),SysOrganization::getId,dto.getOrganizationIds())
                            .orderByDesc(SysOrganization::getId);
    }

    public boolean delete(SysOrganizationQueryDTO dto){
        return lambdaUpdate()
                .eq(Objects.nonNull(dto.getId()),SysOrganization::getId,dto.getId())
                .in(CollUtil.isNotEmpty(dto.getIds()),SysOrganization::getId,dto.getIds())
                .remove();
    }

    @Override
    public CodeGeneratorStrategy codeGeneratorStrategy(){
        return sysOrganizationCodeGenerator;
    }


    public List<SysOrganization> recursionList(Serializable rootId) {
        return getBaseMapper().recursionList(rootId);
    }

    public List<Long> recursionList(List<Long> rootIds) {
        return getBaseMapper().recursionListRootIds(rootIds);
    }


    public List<TreeNode<SysOrganization>> buildOrganizationTree(Serializable rootId) {
        return parentChildrenTreeNodeBuild.builder(recursionList(rootId),organizationTreeDataConvertStrategy);
    }


    public SysOrganization buildOrganization(Serializable rootId) {
        List<TreeNode<SysOrganization>> treeNodes = buildOrganizationTree(rootId);
        if(treeNodes.isEmpty()) return null;
        TreeNode<SysOrganization> root = treeNodes.get(0);
        List<TreeNode<SysOrganization>> children = root.getChildren();
        recursionBuildOrganization(root,children);
        return root.getContent();
    }

    private void recursionBuildOrganization(TreeNode<SysOrganization> root,List<TreeNode<SysOrganization>> children) {
        if(Objects.isNull(root) || Objects.isNull(children) || children.isEmpty()) return;
        SysOrganization rootContent = root.getContent();
        List<Organization> childrenContent = new ArrayList<>(children.size());
        rootContent.setChildren(childrenContent);
        for (TreeNode<SysOrganization> child : children) {
            SysOrganization childContent = child.getContent();
            childrenContent.add(childContent);
            recursionBuildOrganization(child,child.getChildren());
        }

    }



}