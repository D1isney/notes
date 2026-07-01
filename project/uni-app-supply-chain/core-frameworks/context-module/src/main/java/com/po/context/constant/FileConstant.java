package com.po.context.constant;

public interface FileConstant {

    /**
     * 临时目录路径
     *
     * <p>
     * 从系统属性获取的临时目录路径，通常用于存放临时文件。
     * </p>
     */
     String TEMP_DIR_PATH = System.getProperty("java.io.tmpdir");

    String CUR_DIR_PATH = System.getProperty("user.dir");


}
