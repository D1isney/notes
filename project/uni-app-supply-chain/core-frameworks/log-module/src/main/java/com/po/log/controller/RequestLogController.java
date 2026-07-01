package com.po.log.controller;

import com.po.context.annotation.log.Log;
import com.po.context.domain.vo.PageVO;
import com.po.context.domain.vo.R;
import com.po.log.domain.dto.form.RequestLogFormDTO;
import com.po.log.domain.dto.query.RequestLogQueryDTO;
import com.po.log.domain.dto.query.RequestLogQueryDTO;
import com.po.log.domain.vo.RequestLogVO;
import com.po.context.common.enums.BusinessType;
import com.po.log.service.RequestLogService;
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
 * 操作日志记录 服务实现类
 */
@RequestMapping("/requestLog")
@RestController
@Tag(name = "操作日志记录接口列表", description = "操作日志记录口列表")
@Validated
public class RequestLogController {
    @Resource
    private RequestLogService requestLogService;

    /**
     * 获取符合条件的分页列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 包含分页文件数据列表的结果对象
     */
    @ResponseBody
    @GetMapping("list")
    @Operation(summary = "获取分页列表", description = "获取分页列表")
    @Log(module = "操作日志记录模块",title = "获取分页列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<PageVO> getPageList(@Valid RequestLogQueryDTO dto) {
        PageVO list = requestLogService.getPageList(dto);
        return R.ok(list);
    }

    /**
     * 获取符合条件的所有数据列表。
     *
     * @return 包含数据列表的结果对象
     */
    @ResponseBody
    @GetMapping("limitList")
    @Operation(summary = "获取符合条件的所有数据列表", description = "获取符合条件的所有数据列表")
    @Log(module = "操作日志记录模块",title = "获取符合条件的所有数据列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<List<RequestLogVO>> getAllList(RequestLogQueryDTO dto) {
        List<RequestLogVO> list = requestLogService.limitList(dto);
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
    @Log(module = "操作日志记录模块",title = "根据ID获取单个数据", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<RequestLogVO> getInfoById(@PathVariable("id") Long id) {
        RequestLogVO fileData = requestLogService.getInfoById(id);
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
    @Log(module = "操作日志记录模块",title = "根据ID获取单个数据", businessType = BusinessType.INSERT_OR_UPDATE)
    public R<Void> saveOrUpdate(@RequestBody RequestLogFormDTO dto) {
        requestLogService.saveOrUpdate(dto);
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
    @Log(module = "操作日志记录模块",title = "删除一个或多个数据记录", businessType = BusinessType.DELETE)
    public R<Void> deleteById(@RequestParam @NotEmpty List<Long> ids) {
        requestLogService.removeByIds(ids);
        return R.ok();
    }
}
