package com.po.context.common.utils;

import cn.hutool.core.convert.Convert;
import cn.hutool.extra.servlet.JakartaServletUtil;
import cn.hutool.http.HttpStatus;
import com.po.context.config.properties.auth.JWTProperties;
import com.po.context.constant.CharacterConstants;
import com.po.context.common.properties.CommonProperties;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.MediaType;
import org.springframework.util.LinkedCaseInsensitiveMap;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * 客户端工具类，提供请求和响应处理功能。
 * <p>
 * 此类扩展自JakartaServletUtil，提供了一系列的静态方法，用于简化HTTP请求和响应的处理。
 * 主要功能包括获取请求参数、获取请求和响应对象、处理HTTP会话、渲染字符串到客户端等。
 * </p>
 * <p>
 * 使用示例：
 * <pre>
 * // 获取请求参数
 * String paramValue = ServletUtil.getParameter("paramName");
 *
 * // 渲染字符串到客户端
 * ServletUtil.renderString(response, "Hello, World!");
 * </pre>
 * </p>
 */
public class ServletUtil extends JakartaServletUtil {

    /**
     * 静态常量，用于获取通用属性配置。
     */
    public static final JWTProperties JWT_PROPERTIES = SpringContextProvider.getBean(JWTProperties.class);

    /**
     * 获取String类型的请求参数。
     * <p>
     * 如果请求中不存在该参数，则返回null。
     * </p>
     *
     * @param name 参数名
     * @return 参数值
     */
    public static String getParameter(String name) {
        return Objects.requireNonNull(getRequest()).getParameter(name);
    }

    /**
     * 获取String类型的请求参数，并提供默认值。
     * <p>
     * 如果请求中不存在该参数，则返回默认值。
     * </p>
     *
     * @param name 参数名
     * @param defaultValue 默认值
     * @return 参数值或默认值
     */
    public static String getParameter(String name, String defaultValue) {
        return Convert.toStr(Objects.requireNonNull(getRequest()).getParameter(name), defaultValue);
    }

    /**
     * 获取Integer类型的请求参数。
     * <p>
     * 如果请求中不存在该参数或参数值无法转换为Integer，则返回null。
     * </p>
     *
     * @param name 参数名
     * @return 参数值或null
     */
    public static Integer getParameterToInt(String name) {
        return Convert.toInt(Objects.requireNonNull(getRequest()).getParameter(name));
    }

    /**
     * 获取Integer类型的请求参数，并提供默认值。
     * <p>
     * 如果请求中不存在该参数或参数值无法转换为Integer，则返回默认值。
     * </p>
     *
     * @param name 参数名
     * @param defaultValue 默认值
     * @return 参数值或默认值
     */
    public static Integer getParameterToInt(String name, Integer defaultValue) {
        return Convert.toInt(Objects.requireNonNull(getRequest()).getParameter(name), defaultValue);
    }

    /**
     * 获取Boolean类型的请求参数。
     * <p>
     * 如果请求中不存在该参数或参数值无法转换为Boolean，则返回null。
     * </p>
     *
     * @param name 参数名
     * @return 参数值或null
     */
    public static Boolean getParameterToBool(String name) {
        return Convert.toBool(Objects.requireNonNull(getRequest()).getParameter(name));
    }

    /**
     * 获取Boolean类型的请求参数，并提供默认值。
     * <p>
     * 如果请求中不存在该参数或参数值无法转换为Boolean，则返回默认值。
     * </p>
     *
     * @param name 参数名
     * @param defaultValue 默认值
     * @return 参数值或默认值
     */
    public static Boolean getParameterToBool(String name, Boolean defaultValue) {
        return Convert.toBool(Objects.requireNonNull(getRequest()).getParameter(name), defaultValue);
    }

    /**
     * 获取所有请求参数的不可修改映射。
     *
     * @param request 请求对象
     * @return 参数映射
     */
    public static Map<String, String[]> getParams(ServletRequest request) {
        final Map<String, String[]> map = request.getParameterMap();
        return Collections.unmodifiableMap(map);
    }

    /**
     * 获取所有请求参数的映射，并将数组类型的参数值转换为逗号分隔的字符串。
     *
     * @param request 请求对象
     * @return 参数映射
     */
    public static Map<String, String> getParamMap(ServletRequest request) {
        Map<String, String> params = new HashMap<>();
        for (Map.Entry<String, String[]> entry : getParams(request).entrySet()) {
            params.put(entry.getKey(), StringUtils.join(entry.getValue(), CharacterConstants.COMMA));
        }
        return params;
    }

    /**
     * 获取当前请求的HttpServletRequest对象。
     *
     * @return HttpServletRequest对象或null
     */
    public static HttpServletRequest getRequest() {
        try {
            return Objects.requireNonNull(getRequestAttributes()).getRequest();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 获取当前请求的HttpServletResponse对象。
     *
     * @return HttpServletResponse对象或null
     */
    public static HttpServletResponse getResponse() {
        try {
            return Objects.requireNonNull(getRequestAttributes()).getResponse();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 获取当前请求的HTTP会话。
     *
     * @return HttpSession对象
     */
    public static HttpSession getSession() {
        return Objects.requireNonNull(getRequest()).getSession();
    }

    /**
     * 获取ServletRequestAttributes对象。
     *
     * @return ServletRequestAttributes对象或null
     */
    public static ServletRequestAttributes getRequestAttributes() {
        try {
            RequestAttributes attributes = RequestContextHolder.getRequestAttributes();
            return (ServletRequestAttributes) attributes;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 获取请求头。
     *
     * @param request 请求对象
     * @param name 头名称
     * @return 头值
     */
    public static String getHeader(HttpServletRequest request, String name) {
        String value = request.getHeader(name);
        if (StringUtils.isEmpty(value)) {
            return StringUtils.EMPTY;
        }
        return urlDecode(value);
    }

    /**
     * 获取请求头。
     *
     * @param name 头名称
     * @return 头值
     */
    public static String getHeader(String name) {
        HttpServletRequest request = getRequest();
        assert request != null;
        return getHeader(request, name);
    }
    
     /**
     * 获取当前请求的token。
     *
     * @return 头值
     */
    public static String getToken() {
        HttpServletRequest request = getRequest();
        assert request != null;
        return getHeader(request, JWT_PROPERTIES.getHeader());
    }

    /**
     * 获取所有请求头的映射。
     *
     * @param request 请求对象
     * @return 头映射
     */
    public static Map<String, String> getHeaders(HttpServletRequest request) {
        Map<String, String> map = new LinkedCaseInsensitiveMap<>();
        Enumeration<String> enumeration = request.getHeaderNames();
        if (enumeration != null) {
            while (enumeration.hasMoreElements()) {
                String key = enumeration.nextElement();
                String value = request.getHeader(key);
                map.put(key, value);
            }
        }
        return map;
    }

    /**
     * 将字符串渲染到客户端。
     *
     * @param response 响应对象
     * @param string 待渲染的字符串
     */
    public static void renderString(HttpServletResponse response, String string) {
        try {
            response.setStatus(HttpStatus.HTTP_OK);
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.setCharacterEncoding(StandardCharsets.UTF_8.toString());
            response.getWriter().print(string);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 对字符串进行URL编码。
     *
     * @param str 待编码的字符串
     * @return 编码后的字符串
     */
    public static String urlEncode(String str) {
        return URLEncoder.encode(str, StandardCharsets.UTF_8);
    }

    /**
     * 对字符串进行URL解码。
     *
     * @param str 待解码的字符串
     * @return 解码后的字符串
     */
    public static String urlDecode(String str) {
        return URLDecoder.decode(str, StandardCharsets.UTF_8);
    }

}