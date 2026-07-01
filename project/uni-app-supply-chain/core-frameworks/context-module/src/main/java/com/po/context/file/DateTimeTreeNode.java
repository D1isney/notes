package com.po.context.file;

import com.po.context.domain.vo.TreeNode;

import java.io.Serializable;
import java.util.Date;

public interface DateTimeTreeNode<T> extends TreeNode<T> {

    Date getDate();

    void setParentIdentifier(Serializable parentIdentifier);

    void setDir(boolean dir);

}
