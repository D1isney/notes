package com.po.context.strategy.code;

/**
 * 全局的顶层编码构造器的顶层接口。该接口希望提供在模块中生成一个唯一的编码
 */
public interface CodeGeneratorStrategy {

    /**
     * 生成一个编码
     * @return
     */
    String generator();

}
