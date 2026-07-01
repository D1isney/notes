package com.po.auth.controller;

import com.po.auth.domain.dto.form.SysOrganizationFormDTO;
import com.po.auth.domain.dto.query.SysOrganizationQueryDTO;
import com.po.auth.domain.entity.SysOrganization;
import com.po.auth.domain.vo.SysOrganizationVO;
import com.po.auth.repository.SysOrganizationRepository;
import com.po.auth.service.SysOrganizationService;
import com.po.context.annotation.log.Log;
import com.po.context.auth.IdentifyRepository;
import com.po.context.common.enums.BusinessType;
import com.po.context.domain.dto.XyPoint;
import com.po.context.domain.vo.PageVO;
import com.po.context.domain.vo.R;
import com.po.context.domain.vo.TreeNode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 *  服务实现类
 */
@RestController
@RequestMapping("/sysOrganization")
@Tag(name = "接口列表", description = "口列表")
@Validated
public class SysOrganizationController {

    @Resource
    private SysOrganizationService sysOrganizationService;

    @Resource
    private SysOrganizationRepository sysOrganizationRepository;

    @Resource
    private IdentifyRepository identifyRepository;

    /**
     * 获取符合条件的分页列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 包含分页文件数据列表的结果对象
     */
    @GetMapping("list")
    @Operation(summary = "获取分页列表", description = "获取分页列表")
    @PreAuthorize("@el.hasPermission('sysOrganization:list')")
    @Log(module = "模块",title = "获取分页列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<PageVO> getPageList(@Valid SysOrganizationQueryDTO dto) {
        PageVO list = sysOrganizationService.getPageList(dto);
        return R.ok(list);
    }

    /**
     * 获取符合条件的所有数据列表。
     *
     * @return 包含数据列表的结果对象
     */
    @GetMapping("limitList")
    @Operation(summary = "获取所有数据列表", description = "获取所有数据列表")
    @PreAuthorize("@el.hasPermission('sysOrganization:list')")
    @Log(module = "模块",title = "获取所有数据列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<List<SysOrganizationVO>> limitList(@RequestParam SysOrganizationQueryDTO dto) {
        List<SysOrganizationVO> list = sysOrganizationService.limitList(dto);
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
    @PreAuthorize("@el.hasPermission('sysOrganization:list')")
    @Log(module = "模块",title = "根据ID获取单个数据", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<SysOrganizationVO> getInfoById(@PathVariable("id") Long id) {
        SysOrganizationVO fileData = sysOrganizationService.getInfoById(id);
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
    @PreAuthorize("@el.hasPermission('sysOrganization:list')")
    @Log(module = "模块",title = "根据ID获取单个数据", businessType = BusinessType.INSERT_OR_UPDATE)
    public R<Void> saveOrUpdate(@RequestBody SysOrganizationFormDTO dto) {
        sysOrganizationService.saveOrUpdate(dto);
        return R.ok();
    }

    @GetMapping("getOrganizationTree")
    @PreAuthorize("@el.hasPermission('sysOrganization:list')")
    @Operation(summary = "获取部门树", description = "获取部门树")
    public R<List<TreeNode<SysOrganization>>> getOrganizationTree() {
        List<TreeNode<SysOrganization>> treeNodes = sysOrganizationRepository.buildOrganizationTree(identifyRepository.curMember().organizationId());
        return R.ok(treeNodes);
    }


    @GetMapping("selectList")
    @Operation(
            summary = "获取所有数据列表",
            description = "获取所有数据列表",
            parameters = {
                    @Parameter(name = "name", description = "部门名称", required = true, in = ParameterIn.QUERY),
            }
    )
    public R<List<XyPoint<Long,String>>> selectList(SysOrganizationQueryDTO dto) {
        List<XyPoint<Long,String>> r = sysOrganizationService.selectList(dto);
        return R.ok(r);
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
    @PreAuthorize("@el.hasPermission('sysOrganization:delete')")
    @Log(module = "模块",title = "删除一个或多个数据记录", businessType = BusinessType.DELETE)
    public R<Void> delete(@RequestParam @NotEmpty List<Long> ids) {
        sysOrganizationService.removeByIds(ids);
        return R.ok();
    }

}
