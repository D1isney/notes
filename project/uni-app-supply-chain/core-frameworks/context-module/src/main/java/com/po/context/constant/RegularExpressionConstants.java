package com.po.context.constant;

/**
 * 正则表达式常量类，用于存储常用的正则表达式模式。
 * <p>
 * 该类提供了一系列的公共静态常量，每个常量代表一个特定的正则表达式模式。
 * 这些模式可以用于验证字符串是否符合特定的格式，如电子邮件、电话号码、邮政编码等。
 * </p>
 * <p>
 * 常量列表：
 * <ul>
 *     <li>{@link #EMAIL_PATTERN}：电子邮件地址的正则表达式。</li>
 *     <li>{@link #PHONE_PATTERN}：手机号码的正则表达式。</li>
 *     <li>{@link #POSTAL_CODE_PATTERN}：邮政编码的正则表达式。</li>
 *     <li>{@link #ID_CARD_PATTERN}：身份证号码的正则表达式。</li>
 *     <li>{@link #URL_PATTERN}：URL地址的正则表达式。</li>
 *     <li>{@link #IP_ADDRESS_PATTERN}：IP地址的正则表达式。</li>
 *     <li>{@link #DATE_PATTERN}：日期格式的正则表达式。</li>
 *     <li>{@link #TIME_PATTERN}：时间格式的正则表达式。</li>
 *     <li>{@link #USERNAME_PATTERN}：用户名格式的正则表达式。</li>
 *     <li>{@link #PASSWORD_PATTERN}：密码格式的正则表达式。</li>
 *     <li>{@link #HEX_COLOR_PATTERN}：十六进制颜色代码的正则表达式。</li>
 * </ul>
 * </p>
 * <p>
 * 可以根据需要继续添加其他常用正则表达式常量。
 * </p>
 */
public interface RegularExpressionConstants {

    /**
     * 电子邮件地址的正则表达式。
     * <p>
     * 匹配标准的电子邮件地址格式。
     * </p>
     */
    String EMAIL_PATTERN = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";

    /**
     * 手机号码的正则表达式。
     * <p>
     * 匹配中国大陆地区的手机号码格式。
     * </p>
     */
    String PHONE_PATTERN = "^1[3-9]\\d{9}$";

    /**
     * 邮政编码的正则表达式。
     * <p>
     * 匹配中国大陆地区的邮政编码格式。
     * </p>
     */
    String POSTAL_CODE_PATTERN = "^\\d{6}$";

    /**
     * 身份证号码的正则表达式。
     * <p>
     * 匹配中国大陆地区的身份证号码格式，包括15位和18位。
     * </p>
     */
    String ID_CARD_PATTERN = "^\\d{15}|\\d{18}|\\d{17}[Xx]$";

    /**
     * URL地址的正则表达式。
     * <p>
     * 匹配标准的URL地址格式。
     * </p>
     */
    String URL_PATTERN = "^(https?|ftp)://[^\s/$.?#].[^\s]*$";

    /**
     * IP地址的正则表达式。
     * <p>
     * 匹配标准的IPv4地址格式。
     * </p>
     */
    String IP_ADDRESS_PATTERN = "^((25[0-5]|2[0-4]\\d|[01]?\\d\\d?)\\.){3}(25[0-5]|2[0-4]\\d|[01]?\\d\\d?)$";

    /**
     * 日期格式的正则表达式。
     * <p>
     * 匹配YYYY-MM-DD格式的日期。
     * </p>
     */
    String DATE_PATTERN = "^\\d{4}-\\d{2}-\\d{2}$";

    /**
     * 时间格式的正则表达式。
     * <p>
     * 匹配HH:mm:ss格式的时间。
     * </p>
     */
    String TIME_PATTERN = "^([01]?\\d|2[0-3]):[0-5]\\d(:[0-5]\\d)?$";

    /**
     * 用户名格式的正则表达式。
     * <p>
     * 匹配由3到16位字母、数字或下划线组成的用户名。
     * </p>
     */
    String USERNAME_PATTERN = "^[a-zA-Z0-9_]{3,16}$";

    /**
     * 密码格式的正则表达式。
     * <p>
     * 匹配至少8个字符，包含字母和数字的密码。
     * </p>
     */
    String PASSWORD_PATTERN = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$";

    /**
     * 十六进制颜色代码的正则表达式。
     * <p>
     * 匹配标准的十六进制颜色代码，如#FFFFFF或#FFF。
     * </p>
     */
    String HEX_COLOR_PATTERN = "^#?([a-fA-F0-9]{6}|[a-fA-F0-9]{3})$";

}