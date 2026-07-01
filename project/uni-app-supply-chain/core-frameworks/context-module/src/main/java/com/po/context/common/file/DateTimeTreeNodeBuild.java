package com.po.context.common.file;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import com.po.context.common.utils.AssertUtil;
import com.po.context.constant.DateConstant;
import com.po.context.constant.NumberConstant;
import com.po.context.domain.vo.TreeNode;
import com.po.context.file.DateTimeTreeNode;
import com.po.context.strategy.convert.DataConvertStrategy;

import java.io.Serializable;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class DateTimeTreeNodeBuild<T> extends AbstractTimeTreeNodeBuilder<T> {


    //根据年月日的层级来分层。最高为 treeLevel + 1 级的树高
    public static final int DEFAULT_TREE_LEVEL = 3;

    private final int treeLevel;

    public DateTimeTreeNodeBuild(ParentChildrenTreeNodeBuild<T> parentChildrenTreeNodeBuild) {
        this(parentChildrenTreeNodeBuild,DEFAULT_TREE_LEVEL);
    }

    public DateTimeTreeNodeBuild(ParentChildrenTreeNodeBuild<T> parentChildrenTreeNodeBuild,int treeLevel) {
        super(parentChildrenTreeNodeBuild);
        this.treeLevel = Math.min(DEFAULT_TREE_LEVEL,treeLevel);
    }

    @Override
    public List<TreeNode<T>> partitionAndBuild(List<T> tree, DataConvertStrategy<T, DateTimeTreeNode<T>> dateConvert) {
        AssertUtil.isEmpty(tree,"数据不能为空!");
        AssertUtil.isNull(dateConvert,"数据转换器不能为空!");
        List<DateTimeTreeNode<T>> convert = dateConvert.convert(tree);
        return partitionAndBuild(convert);
    }

    @Override
    public List<TreeNode<T>> partitionAndBuild(List<DateTimeTreeNode<T>> nodes) {
        checkIllegal(nodes);//检查数据的合法性
        //根据日期进行分组并生成对应的节点
        int level = treeLevel;
        List<DateTimeTreeNode<T>> year = CollUtil.newArrayList();
        List<DateTimeTreeNode<T>> month = CollUtil.newArrayList();
        List<DateTimeTreeNode<T>> day = CollUtil.newArrayList();
        Serializable lastParentId = PARENT_TOP_IDENTIFY;
        if(level > NumberConstant.ZERO_INTEGER){
            --level;
            lastParentId = generatorDateTree(null,DateConstant.YEAR_PATTERN,new ArrayList<>(),lastParentId,year,nodes);
        }
        if(level > NumberConstant.ZERO_INTEGER){
            --level;
            lastParentId = generatorDateTree(DateConstant.YEAR_PATTERN, DateConstant.MONTH_PATTERN,year,lastParentId,month,nodes);
        }
        if(level > NumberConstant.ZERO_INTEGER){
            --level;
            generatorDateTree(DateConstant.MONTH_PATTERN, DateConstant.DAY_PATTERN,month,lastParentId,day,nodes);
        }
        List<TreeNode<T>> treeNodes = new ArrayList<>(nodes.size() + year.size() + month.size() + day.size());
        if(!year.isEmpty()) treeNodes.addAll(year);
        if(!month.isEmpty()) treeNodes.addAll(month);
        if(!day.isEmpty()) treeNodes.addAll(day);
        treeNodes.addAll(nodes);
        return builder(treeNodes);
    }




    private void checkIllegal(List<DateTimeTreeNode<T>> nodes){
        //所有的节点都不需要有父节点。因为这个是根据日期来排序的,而且所有的节点都是数据节点。父节点由日期来决定
        for (DateTimeTreeNode<T> node : nodes) {
            AssertUtil.isTrue(Objects.isNull(node.getIdentifier()),"数据节点的唯一标识不能为空!");
            AssertUtil.isTrue(Objects.isNull(node.getName()),"数据节点的名称不能为空!");
            AssertUtil.isTrue(Objects.nonNull(node.getParentIdentifier()),"数据节点唯一标识为:" + node.getIdentifier() + ",名称为:" + node.getName() +"的父节点必须空!");
            AssertUtil.isTrue(node.isDir(),"数据节点不能声明为dir!");
            AssertUtil.isTrue(Objects.isNull(node.getDate()),"日期不能为空!");
        }
    }


    private Serializable generatorDateTree(String parentFormat, String format, List<DateTimeTreeNode<T>> parentNodes, Serializable lastParentIdentify, List<DateTimeTreeNode<T>> container, List<DateTimeTreeNode<T>> nodes){
        Set<String> uniqueName = CollUtil.newHashSet();
        Map<String,DateTimeTreeNode<T>> tempNode = new HashMap<>();
        Serializable parentIdentify = lastParentIdentify;
        Map<String, DateTimeTreeNode<T>> collect = parentNodes.stream().collect(Collectors.toMap(DateTimeTreeNode::getName, Function.identity()));
        for (DateTimeTreeNode<T> node : nodes) {
            String name = DateUtil.format(node.getDate(), format);
            if(uniqueName.contains(name)){
                DateTimeTreeNode<T> parentNode = tempNode.get(name);
                node.setParentIdentifier(parentNode.getIdentifier());//父节点已经有了,那么直接设置
                continue;
            }
            uniqueName.add(name);
            DateTimeTreeNode<T> parentNode = null;
            if(Objects.nonNull(parentFormat)){
                String parentName = DateUtil.format(node.getDate(), parentFormat);
                parentNode = collect.get(parentName); //父节点
            }
            parentIdentify = getTopNextIdentify(parentIdentify);
            DateTimeTreeNode<T> dir = newNodeDir(parentIdentify, Objects.isNull(parentNode) ? lastParentIdentify :  parentNode.getIdentifier(), true, name, node.getDate());
            node.setParentIdentifier(dir.getIdentifier());
            container.add(dir);
            tempNode.put(name,dir);
        }
        return parentIdentify;
    }

    protected abstract DateTimeTreeNode<T> newNodeDir(Serializable identifier, Serializable parentIdentifier, boolean dir, String name, Date time);


}
