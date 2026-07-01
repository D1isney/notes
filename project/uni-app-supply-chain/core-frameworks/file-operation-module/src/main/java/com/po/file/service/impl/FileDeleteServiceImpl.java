package com.po.file.service.impl;

import com.po.context.common.enums.FileErrorEnum;
import com.po.context.common.exception.RRException;
import com.po.file.service.FileDeleteService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileDeleteServiceImpl implements FileDeleteService {

    /**
     * 删除本地文件
     *
     * @param filePath 文件路径
     */
    @Override
    public void deleteLocalFile(Path filePath) {
        try {
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new RRException(FileErrorEnum.DELETE_FAIL);
        }
    }

    /**
     * 删除本地文件
     *
     * @param filePaths 文件路径集合
     */
    @Override
    public void deleteLocalFiles(List<Path> filePaths) {
        for (Path filePath : filePaths) {
            try {
                Files.deleteIfExists(filePath);
            } catch (IOException e) {
                throw new RRException(FileErrorEnum.DELETE_FAIL);
            }
        }
    }
}
