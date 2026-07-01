package com.po.auth.application.domain;

import cn.hutool.core.util.StrUtil;
import com.po.auth.application.model.SysOrganizationDomain;
import com.po.auth.application.model.SysUserDomain;
import com.po.auth.domain.entity.SysUser;
import com.po.auth.repository.SysUserRepository;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.enums.YesOrNoEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.AssertUtil;
import com.po.context.constant.CharacterConstants;
import com.po.context.constant.auth.AuthConstant;
import com.po.context.constant.auth.IdentityErrorEnum;
import com.po.context.constant.auth.UserConstant;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Objects;

public class SysUserDomainEntity implements SysUserDomain {

    private final SysUser sysUser;
    private final String adminTag;
    private final SysUserRepository sysUserRepository;
    private int usernameLengthMin;
    private int usernameLengthMax;
    private int passwordLengthMin;
    private int passwordLengthMax;
    private String defaultPassword = UserConstant.DEFAULT_PASSWORD;
    private SysOrganizationDomain sysOrganizationDomain;
    private final PasswordEncoder passwordEncoder;
    public SysUserDomainEntity(SysUser sysUser,SysUserRepository sysUserRepository,PasswordEncoder passwordEncoder) {
        this(sysUser, AuthConstant.ADMIN_TAG,sysUserRepository,passwordEncoder);
    }

    public SysUserDomainEntity(SysUser sysUser,String adminTag,SysUserRepository sysUserRepository,PasswordEncoder passwordEncoder) {
        this.sysUser = sysUser;
        this.adminTag = adminTag;
        this.sysUserRepository = sysUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public boolean isAdmin() {
        return adminTag.equals(sysUser.getUsername());
    }

    @Override
    public void changePassword(String oldPassword, String newPassword, PasswordEncoder passwordEncoder) {
        //检查输入参数是否为空
        if(Objects.isNull(sysUser.getId())) throw new RRException(ResultEnum.ILLEGAL_DATA_ERROR);
        if(Objects.isNull(oldPassword) || StrUtil.isEmpty(oldPassword) || StrUtil.isBlank(oldPassword)) throw new RRException(IdentityErrorEnum.OLD_PASSWORD_IS_EMPTY);
        if(Objects.isNull(newPassword) || StrUtil.isEmpty(newPassword) || StrUtil.isBlank(newPassword)) throw new RRException(IdentityErrorEnum.OLD_PASSWORD_IS_EMPTY);
        if(verifyPasswordIsIllegal(newPassword)) throw new RRException(IdentityErrorEnum.PASSWORD_LENGTH_ERROR);
        if(!passwordEncoder.matches(oldPassword, sysUser.getPassword())) throw new RRException(IdentityErrorEnum.OLD_PASSWORD_ERROR);
        sysUser.setPassword(passwordEncoder.encode(newPassword));
        sysUserRepository.updateById(sysUser); //更新
    }



    @Override
    public void defaultPassword(String password) {
        defaultPassword = password;
    }

    @Override
    public void resetPassword(PasswordEncoder passwordEncoder) {
        if(Objects.isNull(sysUser.getId())) throw new RRException(ResultEnum.ILLEGAL_DATA_ERROR);
        sysUser.setPassword(passwordEncoder.encode(defaultPassword));
        sysUserRepository.updateById(sysUser);
    }

    @Override
    public boolean verifyPasswordIsIllegal(String password) {
        return Objects.isNull(password) || StrUtil.isEmpty(password) || StrUtil.isBlank(password) || password.length() < passwordLengthMin || password.length() > passwordLengthMax;
    }

    @Override
    public boolean verifyUsernameIsIllegal(String username) {
        return Objects.isNull(username) || StrUtil.isEmpty(username) || StrUtil.isBlank(username) || username.length() < usernameLengthMin || username.length() > usernameLengthMax;
    }


    @Override
    public void verifyDataIntegrity(SysUser sysUser) {
        AssertUtil.isNull(sysUser,ResultEnum.ILLEGAL_DATA_ERROR);
        AssertUtil.isNull(sysUser.getUsername(),IdentityErrorEnum.USERNAME_NOT_EMPTY);
        if(StrUtil.containsAny(sysUser.getUsername(), CharacterConstants.SPACE,CharacterConstants.TAB)) throw new RRException(IdentityErrorEnum.USERNAME_CONTAIN_SPACE);
        if(Objects.isNull(sysUser.getId())){
            SysUser old = sysUserRepository.getInfoByUserName(sysUser.getUsername());
            AssertUtil.isNotNull(old,IdentityErrorEnum.USERNAME_IS_HOLDER); //用户名被占用了
            if(Objects.isNull(sysUser.isWhite())) sysUser.setWhite(false);
            if(Objects.isNull(sysUser.getOnlineStatus())) sysUser.setOnlineStatus(YesOrNoEnum.NO.getCode());
            sysUser.setAccountNonExpired(true);
            sysUser.setAccountNonLocked(true);
            sysUser.setCredentialsNonExpired(true);
            sysUser.setEnabled(true);
            if(Objects.isNull(sysUser.getPassword())) sysUser.setPassword(defaultPassword);
            AssertUtil.isNull(sysUser.getPassword(),IdentityErrorEnum.PASSWORD_NOT_EMPTY);
            if(verifyPasswordIsIllegal(sysUser.password())) throw new RRException(IdentityErrorEnum.PASSWORD_LENGTH_ERROR);
            if(verifyUsernameIsIllegal(sysUser.getUsername())) throw new RRException(IdentityErrorEnum.PASSWORD_LENGTH_ERROR);
            sysUser.setPassword(passwordEncoder.encode(sysUser.password()));
        }else {
            SysUser old = sysUserRepository.getById(sysUser.getId());
            sysUser.setPassword(old.getPassword());
            AssertUtil.isFalse(Objects.equals(old.getUsername(),sysUser.getUsername()),IdentityErrorEnum.USERNAME_CANNOT_BE_CHANGE); //不可修改用户名
        }
    }

    @Override
    public boolean persist() {
        verifyDataIntegrity(sysUser);
        if(Objects.nonNull(sysOrganizationDomain)) sysOrganizationDomain.allocate4User(this);
        if(Objects.isNull(sysUser.getId())) {
            return sysUserRepository.save(sysUser);
        }
        return sysUserRepository.updateById(sysUser);
    }

    @Override
    public boolean isUnique() {
        SysUser old = sysUserRepository.getInfoByUserName(sysUser.getUsername());
        return Objects.isNull(old) || old.getId().equals(sysUser.getId());
    }

    @Override
    public void setOrganization(SysOrganizationDomain sysOrganizationDomain) {
        this.sysOrganizationDomain = sysOrganizationDomain;
    }

    @Override
    public SysUser getPrincipal() {
        return sysUser;
    }

    @Override
    public void setUsernameAndPasswordLength(int usernameMinLength, int usernameMaxLength, int passwordMinLength, int passwordMaxLength) {
        this.usernameLengthMin = usernameMinLength;
        this.usernameLengthMax = usernameMaxLength;
        this.passwordLengthMin = passwordMinLength;
        this.passwordLengthMax = passwordMaxLength;
    }

}
