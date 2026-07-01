package com.po.auth.application.model;

import com.po.auth.domain.entity.SysUser;
import com.po.context.domain.IDomain;
import org.springframework.security.crypto.password.PasswordEncoder;

public interface SysUserDomain extends IDomain<SysUser> {

    boolean isAdmin();

    void changePassword(String oldPassword, String newPassword, PasswordEncoder passwordEncoder);

    void setUsernameAndPasswordLength(int usernameMinLength, int usernameMaxLength, int passwordMinLength, int passwordMaxLength);

    void defaultPassword(String password);

    void resetPassword(PasswordEncoder passwordEncoder);

    boolean verifyPasswordIsIllegal(String password);

    boolean verifyUsernameIsIllegal(String username);

    void setOrganization(SysOrganizationDomain sysOrganizationDomain);

}
