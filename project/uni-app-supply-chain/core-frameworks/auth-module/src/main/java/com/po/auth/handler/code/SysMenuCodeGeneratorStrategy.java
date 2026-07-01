package com.po.auth.handler.code;

import com.po.auth.repository.mapper.SysMenuMapper;
import com.po.context.common.strategy.code.AbstractTimeCodeGeneratorStrategy;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class SysMenuCodeGeneratorStrategy extends AbstractTimeCodeGeneratorStrategy implements Serializable {

    private static final long serialVersionUID = 1L;

    @Resource
    private SysMenuMapper sysMenuMapper;

    @Override
    protected String lastCode() {
        return null;
    }

}
