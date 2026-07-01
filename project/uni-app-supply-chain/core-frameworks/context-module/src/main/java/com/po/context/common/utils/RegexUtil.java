package com.po.context.common.utils;

import com.po.context.constant.RegularExpressionConstants;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 正则表达式工具类，用于验证输入字符串是否匹配指定的正则表达式。
 */
public class RegexUtil {

    /**
     * 验证输入的字符串是否匹配指定的正则表达式
     *
     * @param input   需要验证的字符串
     * @param pattern 正则表达式
     * @return 是否匹配
     */
    public static boolean matches(String input, String pattern) {
        if (input == null || pattern == null) {
            return false;
        }
        Pattern compiledPattern = Pattern.compile(pattern);
        Matcher matcher = compiledPattern.matcher(input);
        return matcher.matches();
    }

    /**
     * 验证邮箱
     *
     * @param email 邮箱地址
     * @return 是否为有效的邮箱地址
     */
    public static boolean isValidEmail(String email) {
        return matches(email, RegularExpressionConstants.EMAIL_PATTERN);
    }

    /**
     * 验证手机号
     *
     * @param phone 手机号码
     * @return 是否为有效的手机号码
     */
    public static boolean isValidPhone(String phone) {
        return matches(phone, RegularExpressionConstants.PHONE_PATTERN);
    }

    /**
     * 验证邮政编码
     *
     * @param postalCode 邮政编码
     * @return 是否为有效的邮政编码
     */
    public static boolean isValidPostalCode(String postalCode) {
        return matches(postalCode, RegularExpressionConstants.POSTAL_CODE_PATTERN);
    }

    /**
     * 验证身份证号码
     *
     * @param idCard 身份证号码
     * @return 是否为有效的身份证号码
     */
    public static boolean isValidIdCard(String idCard) {
        return matches(idCard, RegularExpressionConstants.ID_CARD_PATTERN);
    }

    /**
     * 验证URL
     *
     * @param url URL地址
     * @return 是否为有效的URL地址
     */
    public static boolean isValidURL(String url) {
        return matches(url, RegularExpressionConstants.URL_PATTERN);
    }

    /**
     * 验证IP地址
     *
     * @param ipAddress IP地址
     * @return 是否为有效的IP地址
     */
    public static boolean isValidIPAddress(String ipAddress) {
        return matches(ipAddress, RegularExpressionConstants.IP_ADDRESS_PATTERN);
    }

    /**
     * 验证日期格式（YYYY-MM-DD）
     *
     * @param date 日期字符串
     * @return 是否为有效的日期格式
     */
    public static boolean isValidDate(String date) {
        return matches(date, RegularExpressionConstants.DATE_PATTERN);
    }

    /**
     * 验证时间格式（HH:MM 或 HH:MM:SS）
     *
     * @param time 时间字符串
     * @return 是否为有效时间格式
     */
    public static boolean isValidTime(String time) {
        return matches(time, RegularExpressionConstants.TIME_PATTERN);
    }

    /**
     * 验证用户名
     *
     * @param username 用户名
     * @return 是否为有效的用户名
     */
    public static boolean isValidUsername(String username) {
        return matches(username, RegularExpressionConstants.USERNAME_PATTERN);
    }

    /**
     * 验证密码
     *
     * @param password 密码
     * @return 是否为有效的密码
     */
    public static boolean isValidPassword(String password) {
        return matches(password, RegularExpressionConstants.PASSWORD_PATTERN);
    }

    /**
     * 验证十六进制颜色代码
     *
     * @param color 十六进制颜色代码
     * @return 是否为有效的十六进制颜色代码
     */
    public static boolean isValidHexColor(String color) {
        return matches(color, RegularExpressionConstants.HEX_COLOR_PATTERN);
    }

    /**
     * 主方法，用于测试正则表达式验证功能
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 测试示例
        System.out.println(isValidEmail("example@example.com")); // true
        System.out.println(isValidPhone("13812345678")); // true
        System.out.println(isValidPostalCode("100000")); // true
        System.out.println(isValidIdCard("123456789012345")); // true
        System.out.println(isValidURL("https://www.example.com")); // true
        System.out.println(isValidIPAddress("192.168.0.1")); // true
        System.out.println(isValidDate("2023-11-11")); // true
        System.out.println(isValidTime("23:59:59")); // true
        System.out.println(isValidUsername("user_name123")); // true
        System.out.println(isValidPassword("Password1")); // true
        System.out.println(isValidHexColor("#FFFFFF")); // true
    }
}