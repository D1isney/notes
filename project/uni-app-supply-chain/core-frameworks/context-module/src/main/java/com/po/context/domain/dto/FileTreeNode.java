package com.po.context.domain.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class FileTreeNode<T> {

    /**
     * 是否为文件夹
     */
    private boolean isDir;

    /**
     * 文件名
     */
    private String fileName;

    /**
     * 唯一标识符
     */
    private Serializable identifier;

    /**
     * 文件内容
     */
    private T content;

    /**
     * 父节点唯一标识
     */
    private Serializable parentIdentifier;

    /**
     * 子文件
     */
    private List<FileTreeNode<T>> children = new ArrayList<>();

    public boolean isDir() {
        return isDir;
    }

    public void setDir(boolean dir) {
        isDir = dir;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Serializable getIdentifier() {
        return identifier;
    }

    public void setIdentifier(Serializable identifier) {
        this.identifier = identifier;
    }

    public T getContent() {
        return content;
    }

    public void setContent(T content) {
        this.content = content;
    }

    public Serializable getParentIdentifier() {
        return parentIdentifier;
    }

    public void setParentIdentifier(Serializable parentIdentifier) {
        this.parentIdentifier = parentIdentifier;
    }

    public List<FileTreeNode<T>> getChildren() {
        return children;
    }

    public void setChildren(List<FileTreeNode<T>> children) {
        this.children = children;
    }
}
