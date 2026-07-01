package com.po.context.domain;

import java.io.Serial;
import java.io.Serializable;

public interface IDomain<T> extends Serializable {

    @Serial
    long serialVersionUID = 1L;

    T getPrincipal();

    void verifyDataIntegrity(T t);

    boolean persist();

    boolean isUnique();
}
