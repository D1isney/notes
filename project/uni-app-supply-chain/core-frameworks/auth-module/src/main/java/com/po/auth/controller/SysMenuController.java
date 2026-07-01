package com.po.auth.controller;

import com.po.auth.domain.dto.form.SysMenuFormDTO;
import com.po.auth.domain.vo.RouterVO;
import com.po.auth.domain.vo.SysMenuTreeVO;
import com.po.auth.domain.vo.SysMenuVO;
import com.po.auth.service.SysMenuService;
import com.po.auth.utils.SecurityUtil;
import com.po.context.annotation.log.Log;
import com.po.context.common.enums.BusinessType;
import com.po.context.domain.vo.R;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜单权限信息 服务实现类
 */
@RequestMapping("/sysMenu")
@Tag(name = "菜单权限信息接口列表", description = "菜单权限信息口列表")
@Validated
@RestController
public class SysMenuController {

    private SysMenuService sysMenuService;

    public SysMenuController(SysMenuService sysMenuService) {
        this.sysMenuService = sysMenuService;
    }

    /**
     * 获取树形数据列表。
     *
     * @return 包含数据列表的结果对象
     */
    @ResponseBody
    @GetMapping("getTreeList")
    @Operation(summary = "获取树形数据列表", description = "获取树形数据列表")
    @PreAuthorize("@el.hasPermission('sysMenu:list')")
    @Log(module = "菜单权限信息模块",title = "获取树形数据列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<List<SysMenuTreeVO>> getTreeList() {
        List<SysMenuTreeVO> list = sysMenuService.getTreeList();
        return R.ok(list);
    }

    /**
     * 根据ID获取单个数据。
     *
     * @param id 数据的唯一标识符
     * @return 包含单个数据的结果对象
     */
    @ResponseBody
    @GetMapping("/getInfo/{id}")
    @Operation(
            summary = "根据ID获取单个数据",
            description = "根据ID获取单个数据",
            parameters = {
                    @Parameter(name = "id", description = "数据唯一标识符", required = true, in = ParameterIn.PATH)
            }
    )
    @PreAuthorize("@el.hasPermission('sysMenu:list')")
    @Log(module = "菜单权限信息模块",title = "根据ID获取单个数据", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<SysMenuVO> getInfoById(@PathVariable("id") Long id) {
        SysMenuVO info = sysMenuService.getInfoById(id);
        return R.ok(info);
    }

    /**
     * 保存或更新数据。
     *
     * @param dto 数据传输对象
     * @return 操作成功的结果对象
     */
    @ResponseBody
    @PostMapping("/saveOrUpdate")
    @Operation(summary = "保存或更新数据", description = "保存或更新数据")
    @PreAuthorize("@el.hasPermission('sysMenu:saveOrUpdate')")
    @Log(module = "菜单权限信息模块",title = "根据ID获取单个数据", businessType = BusinessType.INSERT_OR_UPDATE)
    public R<Void> saveOrUpdate(@RequestBody SysMenuFormDTO dto) {
        sysMenuService.saveOrUpdate(dto);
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
            summary = "删除一个菜单(仅能传递一个id)",
            description = "删除一个(仅能传递一个id)",
            parameters = {
                    @Parameter(name = "ids", description = "要删除的数据记录的ID列表", required = true,in = ParameterIn.QUERY)
            }
    )
    @PreAuthorize("@el.hasPermission('sysMenu:delete')")
    @Log(module = "菜单权限信息模块",title = "删除一个菜单", businessType = BusinessType.DELETE)
    public R<Void> delete(@RequestParam @NotEmpty @Max(1) List<Long> ids) {
        sysMenuService.removeByIds(ids);
        return R.ok();
    }

    /**
     * 获取登录系统的菜单
     */
    @ResponseBody
    @GetMapping("/getMenuListByUserId")
    @PreAuthorize("@el.hasPermission('sysMenu:list')")
    @Operation(summary = "获取登录系统的菜单", description = "获取登录系统的菜单")
    public R<List<RouterVO>> getMenuListByUserId() {
        List<RouterVO> list = sysMenuService.getMenuListByUserId(SecurityUtil.getLoginIdAsLong());
        return R.ok(list);
    }

}
