package com.po.auth.repository;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.po.auth.domain.dto.form.SysUserFormDTO;
import com.po.auth.domain.dto.query.SysUserQueryDTO;
import com.po.auth.domain.dto.query.SysUserQueryDTO;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.domain.vo.SysUserJoinVO;
import com.po.auth.handler.code.SysUserCodeGeneratorStrategy;
import com.po.auth.repository.mapper.SysUserMapper;
import com.po.context.common.enums.YesOrNoEnum;
import com.po.context.constant.NumberConstant;
import com.po.context.repository.service.IBaseServiceImpl;
import com.po.context.strategy.code.CodeGeneratorStrategy;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Objects;


/**
 * 用户认证相关 服务实现类
 */
@Repository
public class SysUserRepository extends IBaseServiceImpl<SysUserMapper,SysUser, SysUserJoinVO> {

    @Resource
    private SysUserCodeGeneratorStrategy sysUserCodeGenerator;


    /**
     * 获取符合条件的分页数据列表。
     *
     * @param dto 包含查询条件的数据传输对象
     * @return 分页结果，包含符合条件的数据列表
     */
    public Page<SysUser> getCommonPageList(SysUserQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        return where(lambdaQuery(),dto).page(dto.iPage());
    }


    /**
     * 获取符合条件的所有数据列表。
     * @param dto 包含查询条件的数据传输对象
     * @return 所有符合条件的数据列表
     */
    public List<SysUser> limitList(SysUserQueryDTO dto) {
        // todo 根据业务补充需要条件查询的条件
        LambdaQueryChainWrapper<SysUser> where = where(lambdaQuery(),dto);
        if(dto.getPage() > NumberConstant.ZERO_INTEGER && dto.getLimit() > NumberConstant.ZERO_INTEGER){
            return where.page(dto.iPage()).getRecords();
        }
        return where.list();
    }

    public LambdaQueryChainWrapper<SysUser> where(LambdaQueryChainWrapper<SysUser> queryChainWrapper ,SysUserQueryDTO dto){
        return queryChainWrapper
                .or(Objects.nonNull(dto.getKeyWord()),
                        or->or.like(SysUser::getName,dto.getKeyWord()).or().like(SysUser::getUsername,dto.getKeyWord()))
                .eq(Objects.nonNull(dto.getId()),SysUser::getId,dto.getId())
                .eq(Objects.nonNull(dto.getCreateId()),SysUser::getCreateId,dto.getCreateId())
                .eq(Objects.nonNull(dto.getUpdateId()),SysUser::getUpdateId,dto.getUpdateId())
                .in(CollUtil.isNotEmpty(dto.getIds()),SysUser::getId,dto.getIds())
                .in(CollUtil.isNotEmpty(dto.getOrganizationIds()),SysUser::organizationId,dto.getOrganizationIds())
                .like(Objects.nonNull(dto.getName()),SysUser::getName,dto.getName())
                .like(Objects.nonNull(dto.getUsername()),SysUser::getUsername,dto.getUsername())
                .orderByDesc(SysUser::getId);
    }

    public boolean delete(SysUserQueryDTO dto){
        return lambdaUpdate()
                .eq(Objects.nonNull(dto.getId()),SysUser::getId,dto.getId())
                .in(CollUtil.isNotEmpty(dto.getIds()),SysUser::getId,dto.getIds())
                .in(CollUtil.isNotEmpty(dto.getOrganizationIds()),SysUser::organizationId)
                .remove();
    }

    /**
     * 获取连表符合条件的分页数据列表。
     *
     * @param page 分页对象，用于指定查询的分页信息
     * @param dto  包含查询条件的数据传输对象
     * @return 分页结果，包含符合条件的数据列表
     */
    public Page<SysUser> getJoinPageList(Page<SysUser> page, SysUserQueryDTO dto) {
        return this.baseMapper.getJoinPageList(page, dto);
    }

    /**
     * 检查是否唯一。
     *
     * @param dto 数据传输对象
     * @return 如果已存在，则返回大于0的计数；如果不存在，则返回0
     */
    public Long checkDataUnique(SysUserFormDTO dto) {
        // todo 根据业务继续补充需要唯一限制的条件
        return lambdaQuery().eq(SysUser::getUsername, dto.getUsername()).count();
    }

    /**
     * 根据用户名获取用户信息
     *
     * @param userName 用户名
     * @return 用户信息
     */
    public SysUser getInfoByUserName(String userName) {
        return lambdaQuery().eq(SysUser::getUsername, userName).one();
    }

    /**
     * 更新密码
     *
     * @param userName    用户名
     * @param newPassword 新密码
     */
    public void upgradePassword(String userName, String newPassword) {
        lambdaUpdate()
                .eq(SysUser::getUsername, userName)
                .set(SysUser::getPassword, newPassword)
                .update(new SysUser());
    }

    /**
     * 根据菜单ID查询用户列表
     *
     * @param menuId 菜单ID
     * @return 用户列表
     */
    public List<SysUser> getUserListByMenuId(Long menuId) {
        return this.baseMapper.getUserListByMenuId(menuId);
    }

    /**
     * 根据菜单ID查询用户列表
     *
     * @param menuIds 菜单ID集合
     * @return 用户列表
     */
    public List<SysUser> getUserListByMenuIds(List<Long> menuIds) {
        return this.baseMapper.getUserListByMenuIds(menuIds);
    }

    /**
     * 更新当前用户在线状态
     *
     * @param userId 用户ID
     * @param code   状态码
     */
    public void updateCurrentUserOnlineStatusAndLastTime(Long userId, Integer code) {
        lambdaUpdate()
                .eq(SysUser::getId, userId)
                .set(SysUser::getOnlineStatus, code)
                .set(SysUser::getLastLoginTime, new Date())
                .update(new SysUser());
    }


    /**
     * 根据手机号获取用户信息
     *
     * @param phone 手机号
     * @return 用户信息
     */
    public SysUser getInfoByPhone(String phone) {
        return lambdaQuery().eq(SysUser::getPhone, phone).one();
    }

    /**
     * 更新当前用户IP和地址
     *
     * @param ipAddr IP地址
     * @param addr   地址
     */
    public void updateCurrentUserIpAndAddr(SysUser sysUser, String ipAddr, String addr) {
        sysUser.setLocationIp(ipAddr);
        sysUser.setHomeLocation(addr);
        sysUser.setLastLoginTime(DateUtil.date());
        sysUser.setOnlineStatus(YesOrNoEnum.YES.getCode());
        getBaseMapper().updateNotEmpty(sysUser);
    }

    @Override
    public CodeGeneratorStrategy codeGeneratorStrategy(){
        return sysUserCodeGenerator;
    }

}