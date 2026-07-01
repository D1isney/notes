package com.po.web.server.controller;

import com.po.context.annotation.log.Log;
import com.po.domain.query.ClassificationQueryDTO;
import com.po.domain.form.ClassificationFormDTO;
import com.po.domain.vo.ClassificationVO;
import com.po.context.domain.vo.PageVO;
import com.po.context.domain.vo.R;
import com.po.server.business.service.ClassificationService;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.*;
import com.po.context.common.enums.BusinessType;
import io.swagger.v3.oas.annotations.enums.ParameterIn;

/**
 *  服务实现类
 */
@RestController
@RequestMapping("/classification")
@Tag(name = "接口列表", description = "口列表")
@Validated
public class ClassificationController {

    @Resource
    private ClassificationService classificationService;

    /**
     * 获取符合条件的分页列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 包含分页文件数据列表的结果对象
     */
    @GetMapping("list")
    @Operation(summary = "获取分页列表", description = "获取分页列表")
    @Log(module = "模块",title = "获取分页列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<PageVO> getPageList(@Valid ClassificationQueryDTO dto) {
        PageVO list = classificationService.getPageList(dto);
        return R.ok(list);
    }

    /**
     * 获取符合条件的所有数据列表。
     *
     * @return 包含数据列表的结果对象
     */
    @GetMapping("limitList")
    @Operation(summary = "获取所有数据列表", description = "获取所有数据列表")
    @Log(module = "模块",title = "获取所有数据列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<List<ClassificationVO>> limitList(ClassificationQueryDTO dto) {
        List<ClassificationVO> list = classificationService.limitList(dto);
        return R.ok(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 包含单个数据的结果对象
     */
    @GetMapping("getInfo/{id}")
    @Operation(
            summary = "根据ID获取单个数据",
            description = "根据ID获取单个数据",
            parameters = {
                    @Parameter(name = "id", description = "数据唯一标识符", required = true, in = ParameterIn.PATH)
            }
    )
    @Log(module = "模块",title = "根据ID获取单个数据", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<ClassificationVO> getInfoById(@PathVariable("id") Long id) {
        ClassificationVO fileData = classificationService.getInfoById(id);
        return R.ok(fileData);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     * @return 操作成功的结果对象
     */
    @PostMapping("saveOrUpdate")
    @Operation(summary = "保存或更新数据", description = "保存或更新数据")
    @Log(module = "模块",title = "根据ID获取单个数据", businessType = BusinessType.INSERT_OR_UPDATE)
    public R<Void> saveOrUpdate(@RequestBody ClassificationFormDTO dto) {
        classificationService.saveOrUpdate(dto);
        return R.ok();
    }

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     * @return 操作成功的结果对象
     */
    @DeleteMapping("delete")
    @Operation(
            summary = "删除一个或多个数据记录",
            description = "删除一个或多个数据记录",
            parameters = {
                    @Parameter(name = "ids", description = "要删除的数据记录的ID列表", required = true,in = ParameterIn.QUERY)
            }
    )
    @Log(module = "模块",title = "删除一个或多个数据记录", businessType = BusinessType.DELETE)
    public R<Void> delete(@RequestParam @NotEmpty List<Long> ids) {
        classificationService.removeByIds(ids);
        return R.ok();
    }

}
