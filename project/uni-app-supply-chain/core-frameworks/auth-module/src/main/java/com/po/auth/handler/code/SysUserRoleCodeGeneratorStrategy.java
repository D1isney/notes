package com.po.auth.handler.code;

import com.po.auth.repository.mapper.SysUserRoleMapper;
import com.po.context.common.strategy.code.AbstractTimeCodeGeneratorStrategy;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class SysUserRoleCodeGeneratorStrategy extends AbstractTimeCodeGeneratorStrategy implements Serializable {

    private static final long serialVersionUID = 1L;

    @Resource
    private SysUserRoleMapper sysUserRoleMapper;

    @Override
    protected String lastCode() {
        return null;
    }

}
