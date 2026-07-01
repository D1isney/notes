package com.po.context.file;

import com.po.context.domain.vo.TreeNode;
import com.po.context.strategy.convert.DataConvertStrategy;

import java.io.Serializable;
import java.util.List;

public interface TreeNodeBuilder<T> {

    Serializable PARENT_TOP_IDENTIFY = -1L;

    default Serializable getTopNextIdentify(Serializable parentIdentify) {
        return (Long)parentIdentify - 1;
    }

    List<TreeNode<T>> builder(List<? extends TreeNode<T>> treeNodes);

    List<TreeNode<T>> builder(List<T> list, DataConvertStrategy<T,? extends TreeNode<T>> dateConvert);



}
