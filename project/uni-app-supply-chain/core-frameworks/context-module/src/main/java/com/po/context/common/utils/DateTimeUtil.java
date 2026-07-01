package com.po.context.common.utils;

import cn.hutool.core.date.DateUtil;

import java.lang.management.ManagementFactory;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/**
 * 时间工具类
 */
public class DateTimeUtil {

    private static final String[] PARSE_PATTERNS = {
            "yyyy-MM-dd", "yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm", "yyyy-MM",
            "yyyy/MM/dd", "yyyy/MM/dd HH:mm:ss", "yyyy/MM/dd HH:mm", "yyyy/MM",
            "yyyy.MM.dd", "yyyy.MM.dd HH:mm:ss", "yyyy.MM.dd HH:mm", "yyyy.MM"
    };

    /**
     * 获取当前日期
     *
     * @return 当前日期的字符串形式
     */
    public static String getDate() {
        return DateUtil.formatDate(new Date());
    }

    /**
     * 获取当前时间
     *
     * @return 当前时间的字符串形式
     */
    public static String getTime() {
        return DateUtil.formatDateTime(new Date());
    }

    /**
     * 获取当前日期和时间
     *
     * @return 当前日期和时间的字符串形式
     */
    public static String dateTimeNow() {
        return DateUtil.format(new Date(), "yyyyMMddHHmmss");
    }

    /**
     * 当前时间
     * @return
     */
    public static Date now(){
        return DateUtil.date();
    }


    /**
     * 将日期格式化为字符串
     *
     * @param format 日期格式
     * @param date   日期对象
     * @return 格式化后的日期字符串
     */
    public static String parseDateToStr(String format, Date date) {
        return DateUtil.format(date, format);
    }

    /**
     * 将字符串解析为日期
     *
     * @param format   日期格式
     * @param dateTime 日期字符串
     * @return 解析后的日期对象
     */
    public static Date dateTime(String format, String dateTime) {
        return DateUtil.parse(dateTime, format);
    }

    /**
     * 获取日期路径，格式为yyyy/MM/dd
     *
     * @return 日期路径字符串
     */
    public static String datePath() {
        return DateUtil.format(new Date(), "yyyy/MM/dd");
    }

    /**
     * 获取日期时间，格式为yyyyMMdd
     *
     * @return 日期时间字符串
     */
    public static String dateTime() {
        return DateUtil.format(new Date(), "yyyyMMdd");
    }

    /**
     * 解析日期字符串为日期对象
     *
     * @param str 日期字符串
     * @return 解析后的日期对象
     */
    public static Date parseDate(Object str) {
        return DateUtil.parse(str.toString());
    }

    /**
     * 获取服务器启动时间
     *
     * @return 服务器启动时间的日期对象
     */
    public static Date getServerStartDate() {
        return new Date(System.currentTimeMillis() - ManagementFactory.getRuntimeMXBean().getUptime());
    }

    /**
     * 计算两个日期之间的天数差
     *
     * @param date1 第一个日期
     * @param date2 第二个日期
     * @return 天数差
     */
    public static int differentDaysByMillisecond(Date date1, Date date2) {
        long diff = date2.getTime() - date1.getTime();
        return (int) TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
    }

    /**
     * 获取两个日期之间的时间差
     *
     * @param endDate 结束日期
     * @param nowDate 当前日期
     * @return 时间差字符串
     */
    public static String getDatePoor(Date endDate, Date nowDate) {
        long diff = endDate.getTime() - nowDate.getTime();
        long day = diff / (1000 * 60 * 60 * 24);
        long hour = (diff / (1000 * 60 * 60)) % 24;
        long min = (diff / (1000 * 60)) % 60;
        return day + "天" + hour + "小时" + min + "分钟";
    }

    /**
     * 在当前时间增加指定时间
     *
     * @param amount 加入的时间量
     * @param unit   时间单位
     * @return 新的日期对象
     */
    public static Date addTime(long amount, TimeUnit unit) {
        return DateUtil.offsetSecond(new Date(), (int) unit.toSeconds(amount));
    }

    /**
     * 在当前时间减少指定时间
     *
     * @param amount 加入的时间量
     * @param unit   时间单位
     * @return 新的日期对象
     */
    public static Date subtractTime(long amount, TimeUnit unit) {
        return DateUtil.offsetSecond(new Date(), -(int) unit.toSeconds(amount));
    }

    /**
     * 获取当前时间距离指定时间还有多久
     *
     * @param date 指定的日期
     * @return 时间差字符串
     */
    public static String getTimeRemaining(Date date) {
        long diff = date.getTime() - new Date().getTime();
        long day = diff / (1000 * 60 * 60 * 24);
        long hour = (diff / (1000 * 60 * 60)) % 24;
        long min = (diff / (1000 * 60)) % 60;
        long sec = (diff / 1000) % 60;
        return day + "天" + hour + "小时" + min + "分钟" + sec + "秒";
    }
}