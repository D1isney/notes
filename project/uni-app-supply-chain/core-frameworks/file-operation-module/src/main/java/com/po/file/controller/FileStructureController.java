package com.po.file.controller;

import com.po.file.domain.dto.form.DeleteStructureDTO;
import com.po.file.domain.dto.form.FileStructureFormDTO;
import com.po.context.domain.vo.R;
import com.po.context.config.validate.AddGroup;
import com.po.context.config.validate.UpdateGroup;
import com.po.file.service.FileStructureService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 文件结构 服务实现类
 */
@RequestMapping("/fileStructure")
@Tag(name = "文件结构接口列表", description = "文件结构口列表")
@Validated
@RestController
public class FileStructureController {

    @Resource
    private FileStructureService fileStructureService;

    /**
     * 新增一个文件结构节点.
     *
     * @param dto 包含新增节点所需信息的数据传输对象
     * @return 操作结果
     */
    @ResponseBody
    @Operation(summary = "新增一个文件结构节点", description = "新增一个文件结构节点")
    @PostMapping("add")
    public R<Void> addNode(@RequestBody @Validated({AddGroup.class}) FileStructureFormDTO dto) {
        fileStructureService.addStructure(dto);
        return R.ok();
    }

    /**
     * 更新文件结构节点的信息.
     *
     * @param dto 包含更新节点所需信息的数据传输对象
     * @return 操作结果
     */
    @ResponseBody
    @Operation(summary = "更新文件结构节点的信息", description = "更新文件结构节点的信息")
    @PutMapping("edit")
    public R<Void> updateNode(@RequestBody @Validated({UpdateGroup.class}) FileStructureFormDTO dto) {
        fileStructureService.updateStructure(dto);
        return R.ok();
    }

    /**
     * 删除指定的文件结构节点/文件数据.
     *
     * @param dto 包含要删除节点信息的数据传输对象
     * @return 操作结果
     */
    @ResponseBody
    @Operation(summary = "删除指定的文件结构节点/文件数据", description = "删除指定的文件结构节点/文件数据")
    @DeleteMapping("delete")
    public R<Void> deleteNode(@Validated @RequestBody DeleteStructureDTO dto) {
        fileStructureService.deleteStructureOrFile(dto);
        return R.ok();
    }
}
