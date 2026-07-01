package com.po.file.handler.code;

import com.po.context.common.strategy.code.AbstractTimeCodeGeneratorStrategy;
import com.po.file.repository.mapper.FileDataMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class FileDataCodeGeneratorStrategy extends AbstractTimeCodeGeneratorStrategy implements Serializable {

    private static final long serialVersionUID = 1L;



    @Override
    protected String lastCode() {
        return null;
    }

}
