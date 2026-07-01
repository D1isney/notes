package com.po.context.auth;

import java.io.Serializable;

/**
 * 全局顶层的用户接口
 */
public interface IdentifyMember extends Serializable {

    Serializable getId();

    void setId(Serializable id);

    String username();

    void setUsername(String username);

    String password();

    void setPassword(String password);

    Serializable organizationId();

    Organization getOrganization();

    void setOrganization(Organization organization);
    /**
     * 是否为白名单,白名单用户在登录的时候可以不校验验证码。一般用于第三方应用调用时使用.
     * @return
     */
    Boolean isWhite();

    default Long idAsLong() {
        return (Long) this.getId();
    }

}
