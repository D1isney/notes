package com.po.context.constant;

import java.io.File;

/**
 * 提供一组常用的字符符号常量。
 */
public interface CharacterConstants {

    /**
     * 点号。
     */
     String POINT = ".";

     Character POINT_CHAR = '.';

    /**
     * 换行符。
     */
     String NEW_LINE = "\n";
    
    /**
     * 制表符。
     */
     String TAB = "\t";


     String NEW_LINE_TAB = "\r\n";

     char END_SYMBOL_R = '\r';

     char END_SYMBOL_N = '\n';

    /**
     * HTTP 请求类型
     */

    String GET = "GET";

    String POST = "POST";

    String PUT = "PUT";

    String DELETE = "DELETE";

    String OPTIONS = "OPTIONS";

    String PATCH = "PATCH";

    /**
     * 请求头参数
     */

    String AUTHORIZATION = "Authorization";

    String CACHE_CONTROL = "Cache-Control";

    String CONTENT_TYPE = "Content-Type";


    /**
     * 空格符。
     */
     String SPACE = " ";

     String NULL_STR = "null";

     String EMPTY = "";

     char CHAR_EMPTY = '0';

    /**
     * 逗号。
     */
     String COMMA = ",";
    
    /**
     * 分号。
     */
     String SEMICOLON = ";";
    
    /**
     * 冒号。
     */
     String COLON = ":";
    
    /**
     * 双引号。
     */
     String QUOTE = "\"";
    
    /**
     * 单引号。
     */
     String APOSTROPHE = "'";
    
    /**
     * 左括号。
     */
     String OPEN_PARENTHESIS = "(";
    
    /**
     * 右括号。
     */
     String CLOSE_PARENTHESIS = ")";
    
    /**
     * 左方括号。
     */
     String OPEN_BRACKET = "[";
    
    /**
     * 右方括号。
     */
     String CLOSE_BRACKET = "]";
    
    /**
     * 左大括号。
     */
     String OPEN_BRACE = "{";
    
    /**
     * 右大括号。
     */
     String CLOSE_BRACE = "}";
    
    /**
     * 小于号。
     */
     String LESS_THAN = "<";
    
    /**
     * 大于号。
     */
     String GREATER_THAN = ">";
    
    /**
     * 等号。
     */
     String EQUALS = "=";
    
    /**
     * 加号。
     */
     String PLUS = "+";
    
    /**
     * 减号。
     */
     String MINUS = "-";
    
    /**
     * 乘号。
     */
     String ASTERISK = "*";
    
    /**
     * 除号。
     */
     String SLASH = "/";
    
    /**
     * 反斜杠。
     */
     String BACKSLASH = "\\";
    
    /**
     * 井号。
     */
     String HASH = "#";
    
    /**
     * 美元符号。
     */
     String DOLLAR = "$";
    
    /**
     * 百分号。
     */
     String PERCENT = "%";
    
    /**
     * 和号。
     */
     String AMPERSAND = "&";
    
    /**
     * 竖线。
     */
     String PIPE = "|";
    
    /**
     * 插入符号。
     */
     String CARET = "^";
    
    /**
     * 波浪号。
     */
     String TILDE = "~";
    
    /**
     * 艾特符号。
     */
     String AT = "@";
    
    /**
     * 问号。
     */
     String QUESTION_MARK = "?";
    
    /**
     * 感叹号。
     */
     String EXCLAMATION_MARK = "!";
    /**
     * 斜杆
     */
    String DIAGONAL = "/";

    /**
     * 文件系统分隔符
     */
    String SYS_DIAGONAL = File.separator;

    /**
     * 下划线
     */
    String UNDERLINE = "_";


    String ENCODING_UTF_8 = "UTF-8";


    String JPG = "jpg";

    String JPG_SUFFIX = ".jpg";

    String JPEG = "jpeg";

    String JPEG_SUFFIX = ".jpeg";

    String PNG = "png";

    String PNG_SUFFIX = ".png";

}