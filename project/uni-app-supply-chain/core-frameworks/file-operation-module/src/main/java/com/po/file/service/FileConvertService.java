package com.po.file.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileConvertService {

    /**
     * 文件转换成PDF并上传
     *
     * @param userId 用户id
     * @param file   文件
     */
    void convertFileToPDFAndUpload(Long userId, MultipartFile file);

    /**
     * 文件转换成PDF并上传,并保存结构关系
     *
     * @param userId 用户id
     * @param file   文件
     */
    void convertFileToPDFAndUploadWithFileStructure(Long userId, Long fileStructureId, MultipartFile file);

}
