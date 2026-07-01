package com.po.context.auth.constant;

/**
 * 验证码类型枚举类，用于定义不同的验证码类型。
 *
 * <p>该枚举类提供了两种验证码类型：文本类型和数学类型。
 * 每种类型都有对应的编码和描述信息，方便在系统中进行验证码的生成和管理。</p>
 *
 */
public enum CaptchaTypeEnum {
    /**
     * 文本类型的验证码。
     *
     * <p>该类型的验证码由文本组成，用户需要输入显示的文本内容进行验证。</p>
     */
    TEXT("text", "文本类型"),
    /**
     * 数学类型的验证码。
     *
     * <p>该类型的验证码由数学表达式组成，用户需要计算表达式的结果进行验证。</p>
     */
    MATH("math", "数学类型");

    /**
     * 验证码的类型编码。
     */
    private final String type;
    /**
     * 验证码的描述信息。
     */
    private final String msg;

    /**
     * 构造方法，初始化验证码的类型编码和描述信息。
     *
     * @param type 验证码的类型编码。
     * @param msg 验证码的描述信息。
     */
    CaptchaTypeEnum(String type, String msg) {
        this.type = type;
        this.msg = msg;
    }

    /**
     * 获取验证码的类型编码。
     *
     * @return 返回验证码的类型编码。
     */
    public String getType() {
        return type;
    }

    /**
     * 获取验证码的描述信息。
     *
     * @return 返回验证码的描述信息。
     */
    public String getMsg() {
        return msg;
    }
}