package com.po.file.service;

import java.nio.file.Path;
import java.util.List;

public interface FileDeleteService {

    /**
     * 删除本地文件
     *
     * @param filePath 文件路径
     */
    void deleteLocalFile(Path filePath);

    /**
     * 删除本地文件集合
     *
     * @param filePaths 文件路径集合
     */
    void deleteLocalFiles(List<Path> filePaths);

}
