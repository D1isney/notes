package com.po.file.controller;

import com.po.context.annotation.log.Log;
import com.po.file.domain.dto.form.FileDataFormDTO;
import com.po.file.domain.dto.query.FileDataQueryDTO;
import com.po.file.domain.dto.query.FileDataQueryDTO;
import com.po.file.domain.vo.FileDataVO;
import com.po.context.domain.vo.PageVO;
import com.po.context.domain.vo.R;
import com.po.context.common.enums.BusinessType;
import com.po.file.service.FileDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文件数据 服务实现类
 */
@RequestMapping("/fileData")
@Tag(name = "文件数据接口列表", description = "文件数据口列表")
@Validated
@RestController
public class FileDataController {

    @Resource
    private FileDataService fileDataService;

    /**
     * 获取符合条件的分页列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 包含分页文件数据列表的结果对象
     */
    @ResponseBody
    @GetMapping("list")
    @Operation(summary = "获取分页列表", description = "获取分页列表")
    @Log(module = "文件数据模块",title = "获取分页列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<PageVO> getPageList(@Valid FileDataQueryDTO dto) {
        PageVO list = fileDataService.getPageList(dto);
        return R.ok(list);
    }

    /**
     * 获取符合条件的所有数据列表。
     *
     * @return 包含数据列表的结果对象
     */
    @ResponseBody
    @GetMapping("limitList")
    @Operation(summary = "获取所有数据列表", description = "获取所有数据列表")
    @Log(module = "文件数据模块",title = "获取所有数据列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<List<FileDataVO>> limitList(FileDataQueryDTO dto) {
        List<FileDataVO> list = fileDataService.limitList(dto);
        return R.ok(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 包含单个数据的结果对象
     */
    @ResponseBody
    @GetMapping("getInfo/{id}")
    @Operation(
            summary = "根据ID获取单个数据",
            description = "根据ID获取单个数据",
            parameters = {
                    @Parameter(name = "id", description = "数据唯一标识符", required = true, in = ParameterIn.PATH)
            }
    )
    @Log(module = "文件数据模块",title = "根据ID获取单个数据", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<FileDataVO> getInfoById(@PathVariable("id") Long id) {
        FileDataVO fileData = fileDataService.getInfoById(id);
        return R.ok(fileData);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     * @return 操作成功的结果对象
     */
    @ResponseBody
    @PostMapping("saveOrUpdate")
    @Operation(summary = "保存或更新数据", description = "保存或更新数据")
    @Log(module = "文件数据模块",title = "根据ID获取单个数据", businessType = BusinessType.INSERT_OR_UPDATE)
    public R<Void> saveOrUpdate(@RequestBody FileDataFormDTO dto) {
        fileDataService.saveOrUpdate(dto);
        return R.ok();
    }

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     * @return 操作成功的结果对象
     */
    @ResponseBody
    @DeleteMapping
    @Operation(
            summary = "删除一个或多个数据记录",
            description = "删除一个或多个数据记录",
            parameters = {
                    @Parameter(name = "ids", description = "要删除的数据记录的ID列表", required = true,in = ParameterIn.QUERY)
            }
    )
    @Log(module = "文件数据模块",title = "删除一个或多个数据记录", businessType = BusinessType.DELETE)
    public R<Void> deleteById(@RequestParam @NotEmpty List<Long> ids) {
        fileDataService.removeByIds(ids);
        return R.ok();
    }
}
