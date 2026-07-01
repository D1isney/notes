package com.po.file.controller;

import com.po.context.auth.IdentifyMember;
import com.po.context.auth.IdentifyRepository;
import com.po.context.domain.vo.R;
import com.po.file.service.FileConvertService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RequestMapping("/file")
@Tag(name = "文件操作接口列表", description = "文件操作接口列表")
@Validated
@RestController
public class FileConvertController {

    @Resource
    private FileConvertService fileConvertService;

    @Resource
    private IdentifyRepository identifyRepository;

    /**
     * 转换文件为pdf
     */
    @ResponseBody
    @RequestMapping("convertFileToPDFAndUpload")
    public R<Void> convertFileToPDFAndUpload(@RequestParam("file") MultipartFile file) {
        IdentifyMember identifyMember = identifyRepository.curMember();
        fileConvertService.convertFileToPDFAndUpload(identifyMember.idAsLong(),file);
        return R.ok();
    }

}
