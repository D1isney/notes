package com.po.context.common.utils;

import cn.hutool.json.JSONUtil;
import com.po.context.common.enums.CommonEnum;
import com.po.context.common.exception.RRException;
import com.po.context.domain.vo.R;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/**
 * 响应工具类，用于构建HTTP响应。
 * <p>
 * 此类提供了一系列静态方法，用于快速构建HTTP响应。主要功能包括：
 * 1. 构建错误响应：将错误信息以JSON格式写入HTTP响应体。
 * 2. 支持自定义错误码和错误消息：通过{@link CommonEnum}或{@link RRException}传递错误信息。
 * </p>
 * <p>
 * 使用示例：
 * <pre>
 * // 构建一个错误响应，使用CommonEnum
 * ResponseUtil.writeErrMsg(response, CommonEnum.SYS_ERROR);
 *
 * // 构建一个错误响应，使用RRException
 * ResponseUtil.writeErrMsg(response, new RRException("自定义错误消息"));
 * </pre>
 * </p>
 * <p>
 * 注意：此类方法假设HTTP响应的内容类型为JSON，字符编码为UTF-8。
 * </p>
 */
public class ResponseUtil {

    /**
     * 构建一个错误响应，使用CommonEnum传递错误信息。
     * <p>
     * 此方法将错误信息以JSON格式写入HTTP响应体。错误信息包括错误码和错误消息。
     * </p>
     *
     * @param response 当前的HTTP响应对象
     * @param commonEnum 包含错误码和错误消息的枚举
     */
    public static void writeErrMsg(HttpServletResponse response, CommonEnum commonEnum) {
       writeMsg0(response,R.error(commonEnum));
    }

    /**
     * 构建一个错误响应，使用RRException传递错误信息。
     * <p>
     * 此方法将错误信息以JSON格式写入HTTP响应体。错误信息包括错误码和错误消息。
     * </p>
     *
     * @param response 当前的HTTP响应对象
     * @param e 包含错误码和错误消息的异常
     */
    public static void writeErrMsg(HttpServletResponse response, RRException e) {
        writeMsg0(response,R.error(e.getCode(), e.getMessage()));
    }

    public static void writeMsg(HttpServletResponse response, R<?> r) {
        writeMsg0(response,r);
    }


    private static void writeMsg0(HttpServletResponse response, R<?> r) {
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        try (PrintWriter writer = response.getWriter()) {
            String jsonResponse = JSONUtil.toJsonStr(r);
            writer.print(jsonResponse);
            // 确保将响应内容写入到输出流
            writer.flush();
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }



    public static ResponseEntity<StreamingResponseBody> send404() {
        ResponseEntity.BodyBuilder bodyBuilder = ResponseEntity.status(HttpStatus.NOT_FOUND);
        bodyBuilder.contentType(MediaType.valueOf("application/json;charset=UTF-8"));
        StreamingResponseBody body = (out) -> {
            out.write("文件下载失败".getBytes(StandardCharsets.UTF_8));
        };
        return bodyBuilder.body(body);
    }

    /**
     * 文件下载
     * @param content 文件内容
     * @param userAgent 代理参数-用于区分是IE浏览器还是chrome浏览器
     * @param fileName 文件名
     * @return
     */
    public static ResponseEntity<StreamingResponseBody> response(byte[] content, String userAgent, String fileName){
        return response(content.length,userAgent,fileName,body(content));
    }

    /**
     *
     * @param length 下载的文件内容长度
     * @param userAgent 代理参数-用于区分是IE浏览器还是chrome浏览器
     * @param fileName 文件名
     * @param inputStream 数据流
     * @return
     */
    public static ResponseEntity<StreamingResponseBody> response(int length, String userAgent, String fileName,InputStream inputStream){
        return response(length,userAgent,fileName,body(inputStream));
    }

    /**
     *
     * @param length 下载的文件内容长度
     * @param userAgent 代理参数-用于区分是IE浏览器还是chrome浏览器
     * @param fileName 文件名
     * @param responseBody 响应的内容,需要通过该接口将数据刷出去
     * @return
     */
    public static ResponseEntity<StreamingResponseBody> response(long length, String userAgent, String fileName, StreamingResponseBody responseBody){
        try {
            return ResponseEntity.ok().
                    //contentType(MediaType.APPLICATION_OCTET_STREAM).
                            contentLength(length)
                    .header("Content-Disposition", "attachment; filename*=UTF-8''" +
                            (userAgent.indexOf("MSIE") > 0 ?
                                    new String(fileName.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1)
                                    : URLEncoder.encode(fileName, StandardCharsets.UTF_8))
                    )
                    .header("fileName",(userAgent.indexOf("MSIE") > 0 ?
                            new String(fileName.getBytes(StandardCharsets.UTF_8), StandardCharsets.ISO_8859_1)
                            : URLEncoder.encode(fileName, StandardCharsets.UTF_8)))
                    .header("Access-Control-Expose-Headers", "fileName")
                    .contentType(MediaType.MULTIPART_FORM_DATA)
                    .body(responseBody);
        }catch (Exception e){
            e.printStackTrace();
        }
        return send404();
    }


    public static StreamingResponseBody body(byte[] data){
        return (out->{
            out.write(data);
        });
    }

    public static StreamingResponseBody body(InputStream in){
        return (out->{
            try {
                byte[] b = new byte[2048];
                for (int len = in.read(b); //
                     len != -1; //
                     len = in.read(b)//
                ) {
                    out.write(b, 0, len);
                }
            }finally {
                IoUtils.close(in);
            }
        });
    }



}