package com.po.context.common.strategy.code;


import com.po.context.strategy.code.CodeGeneratorStrategy;

public interface TimeCodeGeneratorStrategy extends CodeGeneratorStrategy {

     enum Format {
        yyyyMMdd,
        yyMMdd;
    }


}
