package com.po.context.common.file;

import cn.hutool.core.collection.CollUtil;
import com.po.context.common.enums.FileErrorEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import com.po.context.domain.vo.TreeNode;
import com.po.context.file.TreeNodeBuilder;
import com.po.context.strategy.convert.DataConvertStrategy;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ParentChildrenTreeNodeBuild<T> implements TreeNodeBuilder<T> {


    @Override
    public List<TreeNode<T>> builder(List<T> list, DataConvertStrategy<T, ? extends TreeNode<T>> dateConvert) {
        AssertUtil.isEmpty(list,"要转换的数据不能为空!");
        AssertUtil.isNull(dateConvert,"数据转换器不能为空!");
        return builder(dateConvert.convert(list));
    }

    @Override
    public List<TreeNode<T>> builder(List<? extends TreeNode<T>> treeNodes) {
        //根据父节点进行分成
        if(CollUtil.isEmpty(treeNodes)) throw new RRException(FileErrorEnum.DATA_IS_NULL);
        checkUnique(treeNodes);//检查唯一身份信息
        //根据父节点分级
        Map<Serializable, List<TreeNode<T>>> collect = treeNodes.stream().collect(Collectors.groupingBy(TreeNode::getParentIdentifier));
        checkNodeHaveChildren(treeNodes,collect); //检查数据节点是否有子节点
        Map<Serializable, TreeNode<T>> collectNode = treeNodes.stream().collect(Collectors.toMap(TreeNode::getIdentifier, Function.identity()));
        List<TreeNode<T>> r = CollUtil.newArrayList();
        for (TreeNode<T> node : treeNodes) { //构建树节点
            doBuild(r,node,collect, collectNode);
        }
        return r;
    }

    private void doBuild(List<TreeNode<T>> r,TreeNode<T> cur, Map<Serializable, List<TreeNode<T>>> parents,Map<Serializable, TreeNode<T>> collectNode) {
        List<TreeNode<T>> nodeList = parents.get(cur.getParentIdentifier());
        TreeNode<T> treeNode = collectNode.get(cur.getParentIdentifier());
        if(Objects.isNull(nodeList)|| Objects.isNull(treeNode)) { //那么当前节点为顶级的父节点直接添加
            r.add(cur);
        }else {//说明该节点是子节点。需要去找他的父节点
            treeNode.getChildren().add(cur);
        }
    }


    /**
     * 检查数据节点是否有子节点。因为子节点时真实的文件而不是文件夹,所以不允许有子节点
     * @param treeNodes
     */
    private void checkNodeHaveChildren(List<? extends TreeNode<T>> treeNodes,Map<Serializable, List<TreeNode<T>>> collect) {
        for (TreeNode<T> treeNode : treeNodes) {
            List<TreeNode<T>> nodeList = collect.get(treeNode.getIdentifier());
            if(Objects.nonNull(nodeList) && !treeNode.isDir()){
                throw new RRException("唯一标识为:" + treeNode.getIdentifier() + ",名称为:" + treeNode.getName() + "的节点为数据节点,不允许有子节点!");
            }
        }
    }

    private void checkUnique(List<? extends TreeNode<T>> treeNodes) {
        Set<Serializable> ids = CollUtil.newHashSet();
        for (TreeNode<T> treeNode : treeNodes) {
            if(Objects.isNull(treeNode.getIdentifier()) || Objects.isNull(treeNode.getParentIdentifier())){
                throw new RRException("节点的唯一标识以及父节点的唯一标识不能为空!");
            }
            if(ids.contains(treeNode.getIdentifier())){
                throw new RRException("数节点的唯一身份标识不能重复!");
            }
            ids.add(treeNode.getIdentifier());
        }
    }


}
