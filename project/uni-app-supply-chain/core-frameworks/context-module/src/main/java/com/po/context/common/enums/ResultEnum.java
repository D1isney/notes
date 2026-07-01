package com.po.context.common.enums;


/**
 * 接口返回枚举类，用于定义接口返回的状态码和消息。
 * <p>
 * 该枚举类实现了CommonEnum接口，提供了一组标准的接口返回状态码和对应的描述信息。
 * 这些状态码和描述信息可以用于统一接口的返回格式，方便前端处理。
 * </p>
 */
public enum ResultEnum implements CommonEnum {

    /**
     * 请求成功。
     * <p>
     * 状态码为0，表示请求处理成功，无错误发生。
     * </p>
     */
    REQUEST_SUCCESS(0, "请求成功","request.successful"),

    /**
     * 访问路径不存在。
     * <p>
     * 状态码为404，表示请求的路径在系统中不存在。
     * </p>
     */
    PATH_NOT_EXIST_ERROR(404, "访问路径不存在","the.access.path.does.not.exist"),
    /**
     * 无权限访问。
     * <p>
     * 状态码为403，表示当前用户没有权限访问请求的资源。
     * </p>
     */
    PERMISSION_DENIED_ERROR(403, "无访问权限","unauthorized.access"),
    /**
     * 请求方式错误。
     * <p>
     * 状态码为500，表示请求使用了不正确的方法（如GET请求代替POST请求）。
     * </p>
     */
    REQUEST_METHOD_ERROR(405, "请求方式错误","request.mode.error"),

    /**
     * 请求方式错误,支持的是get请求
     */
    REQUEST_METHOD_ERROR_GET(406, "请求方式错误!","request.method.error"),

    REQUEST_METHOD_ERROR_POST(407, "请求方式错误!","request.method.error"),

    /**
     * 请求方式错误,支持的是put请求
     */
    REQUEST_METHOD_ERROR_PUT(408, "请求方式错误!","request.method.error"),
    /**
     * 请求方式错误,支持的是DELETE请求
     */
    REQUEST_METHOD_ERROR_DELETE(409, "请求方式错误!","request.method.error"),


    REQUEST_PATH_ERROR(410, "请求路径错误!","request.path.error"),




    /**
     * 请求异常。
     * <p>
     * 状态码为500，表示请求处理过程中发生异常。
     * </p>
     */
    REQUEST_ERROR(500, "请求异常","request.exception"),



    /**
     * 请求过于频繁。
     * <p>
     * 状态码为500，表示用户请求频率过高，可能需要限制或延迟请求。
     * </p>
     */
    REQUEST_FREQUENT_ERROR(500, "请求过于频繁","requests.are.too.frequent"),

    /**
     * 请求重复。
     * <p>
     * 状态码为500，表示用户重复发送了相同的请求。
     * </p>
     */
    REQUEST_REPEAT_ERROR(500, "请求重复","request.repetition"),

    /**
     * 请求参数有误。
     * <p>
     * 状态码为500，表示请求参数不符合预期，无法处理。
     * </p>
     */
    REQUEST_PARAM_ILLEGAL_ERROR(500, "请求参数有误","incorrect.request.parameter"),

    /**
     * 系统未知异常，请联系管理员。
     * <p>
     * 状态码为500，表示系统发生未知异常，需要联系管理员处理。
     * </p>
     */
    DEFAULT_ERROR(500, "系统未知异常，请联系管理员","if.the.system.is.abnormal.contact.the.administrator"),

    /**
     * 配置文件的密码加密处理类型不支持。
     * <p>
     * 状态码为500，表示配置文件中指定的密码加密处理类型不支持。
     * </p>
     */
    PASSWORD_ENCODER_KEY_NONSUPPORT_ERROR(500, "配置文件的密码加密处理类型不支持","the.password.encryption.processing.type.of.the.configuration.file.is.not.supported"),

    /**
     * 数据重复。
     * <p>
     * 状态码为500，表示尝试插入或更新的数据已存在。
     * </p>
     */
    DATA_REPEAT_ERROR(500, "数据重复","data.duplication"),

    /**
     * 参数需要加密传递。
     * <p>
     * 状态码为500，表示请求的参数需要加密后传递。
     * </p>
     */
    PARAM_HAVE_ENCRYPT(500, "参数需要加密传递","parameters.need.to.be.passed.encrypted"),

    /**
     * 重置的侦听器集合不可以为空。
     * <p>
     * 状态码为500，表示重置的侦听器集合不可以为空。
     * </p>
     */
    LISTEN_LIST_NOT_NULL(500, "重置的侦听器集合不可以为空","the.reset.listener.collection.cannot.be.empty"),
    /**
     * 侦听器不可以为空。
     * <p>
     * 状态码为500，表示侦听器不可以为空。
     * </p>
     */
    LISTENER_NOT_NULL(500, "侦听器不可以为空","the.monitor.must.not.be.empty"),

    /**
     * 数据不存在。
     * <p>
     * 状态码为500，表示请求的数据不存在。
     * </p>
     */
    DATA_NOT_EXIST(500, "数据不存在","data.does.not.exist"),

    /**
     * 开启文档工具未开启。
     */
    DOCUMENT_TOOL_NOT_START(500, "开启文档工具未开启","the.document.opening.tool.is.not.started"),

    /**
     * 文档工具启动异常
     */
    DOCUMENT_TOOL_START_ERROR(500, "文档工具启动异常","the.document.tool.fails.to.start"),

    /**
     * 文档工具关闭异常
     */
    DOCUMENT_TOOL_SHUTDOWN_ERROR(500, "文档工具关闭异常","document.tool.shutdown.exception"),

    ILLEGAL_DATA_ERROR(500,"非法的数据!","illegal.data"),

    SERVER_INTERN_ERROR(500,"服务器内部错误!","server.internal.error"),



    ;
    /**
     * 状态码。
     */
    private final int code;

    /**
     * 描述信息。
     */
    private final String msg;

    private final String i18nKey;

    /**
     * 获取状态码。
     *
     * @return 状态码
     */
    @Override
    public Integer getCode() {
        return code;
    }

    /**
     * 获取描述信息。
     *
     * @return 描述信息
     */
    @Override
    public String getMsg() {
        return msg;
    }

    @Override
    public String getI18nKey() {
        return i18nKey;
    }

    /**
     * 构造函数，用于创建枚举值。
     *
     * @param code 状态码
     * @param msg  描述信息
     */
    ResultEnum(int code, String msg, String i18nKey) {
        this.code = code;
        this.msg = msg;
        this.i18nKey = i18nKey;
    }
}
