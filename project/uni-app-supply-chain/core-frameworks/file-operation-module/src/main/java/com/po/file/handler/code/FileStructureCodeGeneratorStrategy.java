package com.po.file.handler.code;

import com.po.context.common.strategy.code.AbstractTimeCodeGeneratorStrategy;
import com.po.file.repository.mapper.FileStructureMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class FileStructureCodeGeneratorStrategy extends AbstractTimeCodeGeneratorStrategy implements Serializable {

    private static final long serialVersionUID = 1L;

    private FileStructureMapper fileStructureMapper;

    @Override
    protected String lastCode() {
        return null;
    }

}
