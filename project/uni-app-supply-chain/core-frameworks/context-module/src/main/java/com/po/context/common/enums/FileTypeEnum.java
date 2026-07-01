package com.po.context.common.enums;

public enum FileTypeEnum {
    /**
     * 文本文件
     */
    TXT("txt"),

    /**
     * PDF文档
     */
    PDF("pdf"),

    /**
     * Word文档
     */
    DOC("doc"),
    DOCX("docx"),

    /**
     * Excel电子表格
     */
    XLS("xls"),
    XLSX("xlsx"),

    /**
     * PowerPoint幻灯片
     */
    PPT("ppt"),
    PPTX("pptx"),

    /**
     * 图片文件
     */
    JPG("jpg"),
    JPEG("jpeg"),
    PNG("png"),
    GIF("gif"),
    BMP("bmp"),

    /**
     * 压缩文件
     */
    ZIP("zip"),
    RAR("rar"),
    TAR("tar"),
    GZ("gz"),

    /**
     * 音频文件
     */
    WAV("wav"),
    MIDI("midi"),
    FLAC("flac"),
    MP3("mp3"),

    /**
     * 视频文件
     */
    MPG("mpg"),
    MPEG("mpeg"),
    MOV("mov"),
   avi("avi"),
    WMV("wmv"),
    MPEG4("mp4"),

    /**
     * HTML页面
     */
    HTML("html"),
    HTM("htm"),

    /**
     * CSS样式表
     */
    CSS("css"),

    /**
     * JavaScript脚本
     */
    JS("js"),

    /**
     * Java类文件
     */
    JAVA("java"),
    CLASS("class"),

    /**
     * C/C++源代码文件
     */
    C("c"),
    CPP("cpp"),
    H("h"),
    HPP("hpp"),

    /**
     * Python脚本
     */
    PYTHON("py"),

    /**
     * SQL文件
     */
    SQL("sql"),

    /**
     * 批处理脚本
     */
    BATCH("bat"),

    /**
     * 配置文件
     */
    CONFIG("config");

    private final String type;

    FileTypeEnum(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}