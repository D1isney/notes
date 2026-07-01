package com.po.auth.handler.code;

import com.po.auth.repository.mapper.SysRoleMapper;
import com.po.context.common.strategy.code.AbstractTimeCodeGeneratorStrategy;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class SysRoleCodeGeneratorStrategy extends AbstractTimeCodeGeneratorStrategy implements Serializable {

    private static final long serialVersionUID = 1L;

    @Resource
    private SysRoleMapper sysRoleMapper;

    @Override
    protected String lastCode() {
        return null;
    }

}
