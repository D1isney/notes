package com.po.auth.controller;

import com.po.auth.domain.dto.form.SysUserFormDTO;
import com.po.auth.domain.dto.query.SysUserQueryDTO;
import com.po.auth.domain.vo.SysUserVO;
import com.po.auth.service.SysUserService;
import com.po.context.annotation.log.Log;
import com.po.context.auth.IdentifyMember;
import com.po.context.auth.IdentifyRepository;
import com.po.context.auth.Organization;
import com.po.context.common.enums.BusinessType;
import com.po.context.constant.CharacterConstants;
import com.po.context.domain.dto.XyzPoint;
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
 * 用户信息 服务实现类
 */
@RequestMapping("/sysUser")
@Tag(name = "用户信息模块接口列表", description = "用户信息模块口列表")
@Validated
@RestController
public class SysUserController {

    private final IdentifyRepository identifyRepository;

    private final SysUserService sysUserService;

    public SysUserController(SysUserService sysUserService, IdentifyRepository identifyRepository) {
        this.sysUserService = sysUserService;
        this.identifyRepository = identifyRepository;
    }

    /**
     * 获取分页用户信息相关列表。
     *
     * @param dto 包含查询条件和分页信息的数据传输对象
     * @return 包含分页文件数据列表的结果对象
     */
    @ResponseBody
    @GetMapping("list")
    @Operation(
            summary = "获取分页列表",
            description = "获取分页列表",
            parameters = {
                    @Parameter(name = "id", description = "数据唯一标识符", required = true, in = ParameterIn.QUERY),
                    @Parameter(name = "ids", description = "数据唯一标识符数组", required = true, in = ParameterIn.QUERY),
                    @Parameter(name = "organizationId", description = "部门id", required = true, in = ParameterIn.QUERY),
                    @Parameter(name = "organizationIds", description = "部门id数组", required = true, in = ParameterIn.QUERY),
                    @Parameter(name = "username", description = "用户名", required = true, in = ParameterIn.QUERY),
                    @Parameter(name = "name", description = "昵称", required = true, in = ParameterIn.QUERY),
            }
    )
    @PreAuthorize("@el.hasPermission('sysUser:list')")
    @Log(module = "用户信息相关",title = "获取分页列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<PageVO> getPageList(@Valid SysUserQueryDTO dto) {
        PageVO list = sysUserService.getPageList(dto);
        return R.ok(list);
    }

    /**
     * 获取符合条件的所有数据列表。
     *
     * @return 包含数据列表的结果对象
     */
    @GetMapping("limitList")
    @Operation(
            summary = "获取所有数据列表",
            description = "获取所有数据列表",
            parameters = {
                    @Parameter(name = "id", description = "数据唯一标识符", required = true, in = ParameterIn.QUERY),
                    @Parameter(name = "ids", description = "数据唯一标识符数组", required = true, in = ParameterIn.QUERY),
                    @Parameter(name = "organizationId", description = "部门id", required = true, in = ParameterIn.QUERY),
                    @Parameter(name = "organizationIds", description = "部门id数组", required = true, in = ParameterIn.QUERY),
                    @Parameter(name = "username", description = "用户名", required = true, in = ParameterIn.QUERY),
                    @Parameter(name = "name", description = "昵称", required = true, in = ParameterIn.QUERY),
            }
    )
    @PreAuthorize("@el.hasPermission('sysUser:list')")
    @Log(module = "用户信息模块",title = "获取所有数据列表", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<List<SysUserVO>> limitList(SysUserQueryDTO dto) {
        List<SysUserVO> list = sysUserService.limitList(dto);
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
    @PreAuthorize("@el.hasPermission('sysUser:list')")
    @Log(module = "用户信息模块",title = "根据ID获取单个数据", businessType = BusinessType.GET_DATA, isSaveResponseData = false)
    public R<SysUserVO> getInfoById(@PathVariable("id") Long id) {
        SysUserVO fileData = sysUserService.getInfoById(id);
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
    @PreAuthorize("@el.hasPermission('sysUser:saveOrUpdate')")
    @Log(module = "用户信息模块",title = "根据ID获取单个数据", businessType = BusinessType.INSERT_OR_UPDATE)
    public R<Void> saveOrUpdate(@RequestBody SysUserFormDTO dto) {
        sysUserService.saveOrUpdate(dto);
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
    @PreAuthorize("@el.hasPermission('sysUser:delete')")
    @Log(module = "用户信息模块",title = "删除一个或多个数据记录", businessType = BusinessType.DELETE)
    public R<Void> delete(@RequestParam @NotEmpty List<Long> ids) {
        sysUserService.removeByIds(ids);
        return R.ok();
    }

    /**
     * 分配角色
     *
     * @param roleIds 角色id集合
     */
    @ResponseBody
    @PostMapping("allocateRole")
    @Log(module = "用户信息模块",title = "分配角色", businessType = BusinessType.GRANT)
    @PreAuthorize("@el.hasPermission('sysUser:allocateRole')")
    @Operation(summary = "分配角色", description = "分配角色")
    public R<Void> allocateRole(@RequestParam Long userId, @RequestParam List<Long> roleIds) {
        sysUserService.assignRole(userId,roleIds);
        return R.ok();
    }

    @PostMapping("changePassword")
    @Operation(summary = "修改密码", description = "修改密码")
    public R<Void> changePassword(@RequestParam String oldPassword,@RequestParam String newPassword) {
        sysUserService.changePassword(oldPassword,newPassword);
        return R.ok();
    }

    @PostMapping("resetPassword")
    @Operation(summary = "重置密码", description = "重置密码")
    public R<Void> resetPassword(@RequestParam Long userId) {
        sysUserService.resetPassword(userId);
        return R.ok();
    }

    @GetMapping("selectList")
    @Operation(
            summary = "获取所有数据列表",
            description = "获取所有数据列表",
            parameters = {
                    @Parameter(name = "keyWords", description = "用户名/昵称", required = true, in = ParameterIn.QUERY),
            }
    )
    public R<List<XyzPoint<Long,String,String>>> selectList(SysUserQueryDTO dto) {
        List<XyzPoint<Long,String,String>> r = sysUserService.selectList(dto);
        return R.ok(r);
    }


    @Operation(summary = "获取当前登录用户信息", description = "获取当前登录用户信息")
    @GetMapping("getCurMember")
    public R<IdentifyMember> getCurMember() {
        IdentifyMember identifyMember = identifyRepository.curMember();
        Organization organization = identifyRepository.curOrganization();
        identifyMember.setOrganization(organization);
        identifyMember.setPassword(CharacterConstants.ASTERISK);
        return R.ok(identifyMember);
    }


}
