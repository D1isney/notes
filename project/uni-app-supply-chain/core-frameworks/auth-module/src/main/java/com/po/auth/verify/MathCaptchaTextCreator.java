package com.po.auth.verify;

import com.google.code.kaptcha.text.impl.DefaultTextCreator;

import java.security.SecureRandom;
import java.util.Random;

/**
 * 数字验证码文本生成器。
 *
 * 此类用于生成包含数学运算的验证码文本。它继承自 DefaultTextCreator 类，并重写了 getText 方法以生成包含加法、减法和乘法运算的验证码。
 * 该验证码文本生成器旨在提高验证码的安全性和复杂性，同时为用户提供一种验证用户身份的方式。
 *
 * @see DefaultTextCreator
 */
public class MathCaptchaTextCreator extends DefaultTextCreator {
    /**
     * 0到10的数字字符串数组。
     *
     * 用于将数字转换为对应的字符串表示，以生成验证码文本。
     */
    private static final String[] NUMBERS = "0,1,2,3,4,5,6,7,8,9,10".split(",");

    /**
     * 生成验证码文本。
     *
     * 该方法使用 SecureRandom 随机生成两个数字，并根据随机选择的运算符（加法、减法或乘法）生成一个数学表达式。
     * 如果运算符是除法，它会检查除数是否为零，并确保结果是一个整数。
     * 最终生成的验证码文本是一个数学表达式后跟一个特殊字符和运算结果。
     *
     * @return 返回生成的验证码文本。
     */
    @Override
    public String getText() {
        int result;
        Random random = new SecureRandom();
        int x = random.nextInt(10);
        int y = random.nextInt(10);
        StringBuilder suChinese = new StringBuilder();
        int round = (int) Math.round(Math.random() * 2);
        if (round == 0) {
            result = x * y;
            suChinese.append(NUMBERS[x]);
            suChinese.append("*");
            suChinese.append(NUMBERS[y]);
        } else if (round == 1) {
            if (!(x == 0) && y % x == 0) {
                result = y / x;
                suChinese.append(NUMBERS[y]);
                suChinese.append("/");
                suChinese.append(NUMBERS[x]);
            } else {
                result = x + y;
                suChinese.append(NUMBERS[x]);
                suChinese.append("+");
                suChinese.append(NUMBERS[y]);
            }
        } else if (round == 2) {
            if (x >= y) {
                result = x - y;
                suChinese.append(NUMBERS[x]);
                suChinese.append("-");
                suChinese.append(NUMBERS[y]);
            } else {
                result = y - x;
                suChinese.append(NUMBERS[y]);
                suChinese.append("-");
                suChinese.append(NUMBERS[x]);
            }
        } else {
            result = x + y;
            suChinese.append(NUMBERS[x]);
            suChinese.append("+");
            suChinese.append(NUMBERS[y]);
        }
        suChinese.append("=?@").append(result);
        return suChinese.toString();
    }
}