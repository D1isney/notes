package com.po.log.handler.code;

import com.po.context.common.strategy.code.AbstractTimeCodeGeneratorStrategy;
import com.po.log.repository.mapper.RequestLogMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class RequestLogCodeGeneratorStrategy extends AbstractTimeCodeGeneratorStrategy implements Serializable {

    private static final long serialVersionUID = 1L;

    private RequestLogMapper requestLogMapper;

    @Override
    protected String lastCode() {
        return null;
    }

}
