package com.po.context.auth;

import java.io.Serializable;
import java.util.Locale;

/**
 * 用户信息获取
 */
public interface IdentifyRepository {

    IdentifyMember getByIdentify(Serializable identify);

    IdentifyMember curMember();

    void setCurContext(IdentifyMember curMember,String token);

    void setLanguage(String language);

    void removeCurContext();

    String curToken();

    Locale curLocale();

    /**
     * 获取当前用的部门信息
     * @return
     */
    Organization curOrganization();

}
