package com.po.auth.strategy.build;

import com.po.auth.domain.entity.SysOrganization;
import com.po.context.domain.vo.TreeNode;
import com.po.context.strategy.convert.DataConvertStrategy;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class OrganizationTreeDataConvertStrategy implements DataConvertStrategy<SysOrganization, TreeNode<SysOrganization>> {


    @Override
    public TreeNode<SysOrganization> convert(SysOrganization source) {
        TreeNode<SysOrganization> convert = new OrganizationTreeNode(source);
        return convert;
    }


    static class OrganizationTreeNode implements TreeNode<SysOrganization>{

        private final SysOrganization sysOrganization;

        private List<TreeNode<SysOrganization>> children = new ArrayList<>();

        public OrganizationTreeNode(SysOrganization sysOrganization) {
            this.sysOrganization = sysOrganization;
        }

        @Override
        public boolean isDir() {
            return true;
        }

        @Override
        public String getName() {
            return sysOrganization.getName();
        }

        @Override
        public Serializable getIdentifier() {
            return sysOrganization.getId();
        }

        @Override
        public Serializable getParentIdentifier() {
            return sysOrganization.getParentId();
        }

        @Override
        public SysOrganization getContent() {
            return sysOrganization;
        }

        @Override
        public List<TreeNode<SysOrganization>> getChildren() {
            return children;
        }
    }

}
