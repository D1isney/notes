package com.po.auth.controller;

import com.po.auth.domain.dto.form.SavePermissionParamDTO;
import com.po.auth.domain.dto.form.SysRoleFormDTO;
import com.po.auth.domain.dto.query.SysRoleQueryDTO;
import com.po.auth.domain.vo.SysMenuVO;
import com.po.auth.domain.vo.SysRoleVO;
import com.po.auth.service.SysRoleService;
import com.po.context.annotation.log.Log;
import com.po.context.common.enums.BusinessType;
import com.po.context.domain.dto.XyPoint;
import com.po.context.domain.vo.PageVO;
import com.po.context.domain.vo.R;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色信息 服务实现类
 */
@RequestMapping("/sysRole")
@Tag(name = "角色信息接口列表", description = "角色信息口列表")
@Validated
@RestController
public class SysRoleController {

    private final SysRoleService sysRoleService;

    public SysRoleController(SysRoleService sysRoleService) {
        this.sysRoleService = sysRoleService;
    }

    /**
     * 获取分页角色信息列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 包含分页文件数据列表的结果对象
     */
    @GetMapping("list")
    @ResponseBody
    @Operation(summary = "获取分页列表", description = "获取分页列表")
    @PreAuthorize("@el.hasPermission('sysRole:list')")
    @Log(module = "角色信息模块",title = "获取分页列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<PageVO> getPageList(@Valid SysRoleQueryDTO dto) {
        PageVO list = sysRoleService.getPageList(dto);
        return R.ok(list);
    }

    /**
     * 根据条件获取所有数据列表。
     *
     * @return 包含数据列表的结果对象
     */
    @ResponseBody
    @GetMapping("limitList")
    @PreAuthorize("@el.hasPermission('sysRole:list')")
    @Operation(summary = "获取符合条件的所有数据列表", description = "获取符合条件的所有数据列表")
    @Log(module = "角色信息模块",title = "获取符合条件的所有数据列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<List<SysRoleVO>> limitList(SysRoleQueryDTO dto) {
        List<SysRoleVO> list = sysRoleService.limitList(dto);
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
    @PreAuthorize("@el.hasPermission('sysRole:list')")
    @Log(module = "角色信息模块",title = "根据ID获取单个数据", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<SysRoleVO> getInfoById(@PathVariable("id") Long id) {
        SysRoleVO fileData = sysRoleService.getInfoById(id);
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
    @PreAuthorize("@el.hasPermission('sysRole:saveOrUpdate')")
    @Log(module = "角色信息模块",title = "根据ID获取单个数据", businessType = BusinessType.INSERT_OR_UPDATE)
    public R<Void> saveOrUpdate(@RequestBody SysRoleFormDTO dto) {
        sysRoleService.saveOrUpdate(dto);
        return R.ok();
    }

    /**
     * 删除一个或多个数据记录。
     *
     * @param ids 要删除的数据记录的ID列表
     * @return 操作成功的结果对象
     */
    @ResponseBody
    @DeleteMapping("delete")
    @Operation(
            summary = "删除一个或多个数据记录",
            description = "删除一个或多个数据记录",
            parameters = {
                    @Parameter(name = "ids", description = "要删除的数据记录的ID列表", required = true,in = ParameterIn.QUERY)
            }
    )
    @PreAuthorize("@el.hasPermission('sysRole:delete')")
    @Log(module = "角色信息模块",title = "删除一个或多个数据记录", businessType = BusinessType.DELETE)
    public R<Void> delete(@RequestParam @NotEmpty List<Long> ids) {
        sysRoleService.removeByIds(ids);
        return R.ok();
    }


    /**
     * 获取支持前端下拉框选择的角色列表
     *
     * @return 角色列表
     */
    @ResponseBody
    @Operation(summary = "获取支持前端下拉框选择的角色列表", description = "获取支持前端下拉框选择的角色列表")
    @Log(module = "角色信息模块",title = "获取支持前端下拉框选择的角色列表", businessType = BusinessType.GET_DATA)
    @GetMapping("getRoleListFormatSelect")
    public R<List<XyPoint<Long,String>>> getRoleListFormatSelect(SysRoleQueryDTO dto){
        List<XyPoint<Long,String>> list = sysRoleService.getRoleListFormatSelect(dto);
        return R.ok(list);
    }

    /**
     * 获取当前角色已分配的权限集合
     *
     * @param roleId 角色ID
     * @return 权限集合
     */
    @ResponseBody
    @Operation(summary = "获取当前角色已分配的权限集合", description = "获取当前角色已分配的权限集合")
    @Log(module = "角色信息模块",title = "获取当前角色已分配的权限集合", businessType = BusinessType.GET_DATA)
    @PreAuthorize("@el.hasPermission('sysRole:list')")
    @GetMapping("getAssignPermissionMenuListByRoleId/{roleId}")
    public R<List<SysMenuVO>> getAssignPermissionMenuListByRoleId(@PathVariable Long roleId){
        List<SysMenuVO> assignMenuList = sysRoleService.getAssignPermissionMenuListByRoleId(roleId);
        return R.ok(assignMenuList);
    }

    /**
     * 分配权限
     *
     * @param param 参数
     */
    @ResponseBody
    @Operation(summary = "分配权限", description = "分配权限")
    @Log(module = "角色信息模块",title = "分配权限", businessType = BusinessType.GRANT)
    @PostMapping("saveAssignPermission")
    @PreAuthorize("@el.hasPermission('sysRole:saveAssignPermission')")
    public R<Void> saveAssignPermission(@RequestBody @Valid SavePermissionParamDTO param){
        sysRoleService.saveAssignPermission(param);
        return R.ok();
    }
}
