package com.po.context.auth;

import java.io.Serializable;
import java.util.List;

public interface Organization {

    Long ROOT_ID = -1L;

    Serializable id();

    Serializable parentId();

    String name();

    String code();

    Organization root();

    List<Organization> children();

    Integer status();

    Integer delete();

    String description();

    boolean isRoot();

    /**
     * 实例,为多租户准备,目前可以忽略掉
     * @return
     */
    default Serializable instance(){
        return 1L;
    }

}
