package com.po.context.domain.vo;

import java.io.Serializable;
import java.util.List;

public interface TreeNode<T> {

    boolean isDir();

    String getName();

    Serializable getIdentifier();

    Serializable getParentIdentifier();

    T getContent();

    List<TreeNode<T>> getChildren();

}
