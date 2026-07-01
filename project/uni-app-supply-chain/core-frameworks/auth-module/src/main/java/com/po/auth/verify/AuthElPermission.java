package com.po.auth.verify;

import com.po.auth.domain.entity.SysUser;
import com.po.context.auth.ElPermission;
import com.po.context.auth.IdentifyRepository;
import com.po.context.config.properties.auth.SecurityProperties;
import com.po.context.constant.CharacterConstants;
import com.po.context.constant.auth.AuthorityTypeEnum;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.util.AntPathMatcher;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class AuthElPermission implements ElPermission {

    private final IdentifyRepository identifyRepository;

    private final SecurityProperties securityProperties;

    private final AntPathMatcher antPathMatcher = new AntPathMatcher();

    public AuthElPermission(IdentifyRepository identifyRepository, SecurityProperties securityProperties) {
        this.identifyRepository = identifyRepository;
        this.securityProperties = securityProperties;
    }

    @Override
    public Boolean hasPermission(String... permissions) {
        AuthorityTypeEnum authorityType = securityProperties.getAuthorityType();
        if(isSuperAdmin() || Objects.isNull(authorityType) || AuthorityTypeEnum.USER.equals(authorityType) ) return true; //超级管理员或者不启动权限校验无条件通过校验
        if(AuthorityTypeEnum.AUTHORITY.equals(authorityType)) return hasAuth(permissions);
        else return hasRole(permissions);
    }

//    @Override
    public Boolean hasPermissionPath(String accessPath, String[] pathPermissions) {
        if(isSuperAdmin()) return true; //超级管理员无条件通过校验
        return Arrays.stream(pathPermissions).anyMatch(permission -> antPathMatcher.match(permission, accessPath));
    }


    private Boolean hasAuth(String... permissions){
        SysUser identifyMember = (SysUser) identifyRepository.curMember();
        Collection<? extends GrantedAuthority> authorities = identifyMember.getAuthorities();
        String start = permissions[0].split(CharacterConstants.COLON)[0];
        Set<String> collect = authorities.stream().map(GrantedAuthority::getAuthority).filter(permission -> permission.startsWith(start)).collect(Collectors.toSet());
        return Arrays.stream(permissions).anyMatch(collect::contains) || isMatch(collect, permissions);
    }

    private Boolean hasRole(String... roles) {
        if(isSuperAdmin()) return true; //超级管理员或者不启动权限校验无条件通过校验
        SysUser identifyMember = (SysUser) identifyRepository.curMember();
        Set<String> collect = identifyMember.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toSet());
        return  Arrays.stream(roles).anyMatch(collect::contains);
    }

    private boolean isSuperAdmin() {
        return securityProperties.getSuperManager().equals(identifyRepository.curMember().username());
    }

    private boolean isMatch(Set<String> collect, String... pathPermissions) {
        for (String permission : pathPermissions) {
            for (String ownerPermission : collect) {
                if (ownerPermission.endsWith(CharacterConstants.ASTERISK)) {
                    ownerPermission = ownerPermission.replace(CharacterConstants.ASTERISK,CharacterConstants.POINT + CharacterConstants.ASTERISK);
                    if(permission.matches(ownerPermission)) return true;
                }
            }
        }
        return false;
    }




}
