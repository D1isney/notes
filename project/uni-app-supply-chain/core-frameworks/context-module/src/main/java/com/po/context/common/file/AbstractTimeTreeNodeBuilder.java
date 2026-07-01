package com.po.context.common.file;

import com.po.context.domain.vo.TreeNode;
import com.po.context.file.DateTimeTreeNode;
import com.po.context.file.TreeNodeBuilder;
import com.po.context.strategy.convert.DataConvertStrategy;

import java.util.List;

public abstract class AbstractTimeTreeNodeBuilder<T> implements TreeNodeBuilder<T> {

    private final ParentChildrenTreeNodeBuild<T> parent;

    public AbstractTimeTreeNodeBuilder(ParentChildrenTreeNodeBuild<T> parent) {
        this.parent = parent;
    }

    /**
     * 根据时间分区并且构建树
     * @param tree
     * @return
     */
    public abstract List<TreeNode<T>> partitionAndBuild(List<DateTimeTreeNode<T>> tree);

    /**
     * 根据时间分区并且构建树
     * @param tree 数据
     * @param dateConvert 数据转换器
     * @return
     */
    public abstract List<TreeNode<T>> partitionAndBuild(List<T> tree, DataConvertStrategy<T, DateTimeTreeNode<T>> dateConvert);


    @Override
    public List<TreeNode<T>> builder(List<T> list, DataConvertStrategy<T, ? extends TreeNode<T>> dateConvert) {
        return parent.builder(list,dateConvert);
    }

    @Override
    public List<TreeNode<T>> builder(List<? extends TreeNode<T>> treeNodes) {
        return parent.builder(treeNodes);
    }
}
