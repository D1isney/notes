package com.po.server.business.handler.code;

import com.po.context.common.strategy.code.AbstractTimeCodeGeneratorStrategy;
import com.po.server.business.repository.mapper.ClassificationMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import java.io.Serializable;

@Component
public class ClassificationCodeGeneratorStrategy extends AbstractTimeCodeGeneratorStrategy implements Serializable {

    private static final long serialVersionUID = 1L;

    @Resource
    private ClassificationMapper classificationMapper;

    @Override
    protected String lastCode() {
        return null;
    }

}
