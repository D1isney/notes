package com.po.context.common.handler;


import com.po.context.auth.IdentifyRepository;
import com.po.context.common.enums.CommonEnum;
import com.po.context.domain.vo.R;
import com.po.context.common.enums.ResultEnum;
import com.po.context.common.exception.RRException;
import com.po.context.i18n.I18nUtils;
import jakarta.annotation.Resource;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Path;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.MessageSource;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 全局异常统一处理
 */
@RestControllerAdvice
public class GlobalExceptionHandler implements Thread.UncaughtExceptionHandler {

    private final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @Resource
    private MessageSource messageSource;

    @Resource
    private IdentifyRepository identifyRepository;

    // --------------------------------参数校验异常处理-------------------------------------

    /**
     * 处理校验单个字段失败异常
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public R<Object> handleValidException(ConstraintViolationException e) {
        log.error(e.getMessage(),e);
        // 获取异常信息
        Set<ConstraintViolation<?>> constraintViolations = e.getConstraintViolations();
        // 将异常信息收集到Map，key为校验失败的字段，value为失败原因
        Map<Path, String> errorMap = constraintViolations.stream().collect(Collectors.toMap(ConstraintViolation::getPropertyPath, ConstraintViolation::getMessage));
        log.info("Error--->{}", errorMap);
        // 返回校验失败信息
        ResultEnum requestParamIllegalError = ResultEnum.REQUEST_PARAM_ILLEGAL_ERROR;
        R<Object> result = I18nUtils.getResult(requestParamIllegalError);
        if(result != null) return result;
        return R.error(requestParamIllegalError, errorMap);
    }

    /**
     * 处理验证异常
     */
    @ExceptionHandler({MethodArgumentNotValidException.class})
    public R<Object> handleValidateException(MethodArgumentNotValidException e) {
        log.error(e.getMessage(),e);
        BindingResult bindingResult = e.getBindingResult();
        Map<String, String> errorMap = new HashMap<>(8);
        // 将校验错误字段和错误信息提取到map中
        bindingResult.getFieldErrors().forEach(item -> errorMap.put(item.getField(), item.getDefaultMessage()));
        log.error(String.valueOf(errorMap));
        ResultEnum requestParamIllegalError = ResultEnum.REQUEST_PARAM_ILLEGAL_ERROR;
        R<Object> result = I18nUtils.getResult(requestParamIllegalError);
        if(result != null) return result;
        return R.error(requestParamIllegalError, errorMap);
    }

    /**
     * 处理验证exception
     */
    @ExceptionHandler({BindException.class})
    public R<Object> handleValidateException1(BindException e) {
        log.error(e.getMessage(),e);
        BindingResult bindingResult = e.getBindingResult();
        Map<String, String> errorMap = new HashMap<>(8);
        // 将校验错误字段和错误信息提取到map中
        bindingResult.getFieldErrors().forEach(item -> errorMap.put(item.getField(), item.getDefaultMessage()));
        ResultEnum requestParamIllegalError = ResultEnum.REQUEST_PARAM_ILLEGAL_ERROR;
        R<Object> result = I18nUtils.getResult(requestParamIllegalError);
        if(result != null) return result;
        return R.error(ResultEnum.REQUEST_PARAM_ILLEGAL_ERROR, errorMap);
    }
    // --------------------------------参数校验异常处理-------------------------------------

    /**
     * 处理自定义异常
     */
    @ExceptionHandler({RRException.class})
    public R<?> shopExceptionHandler(RRException e) {
        log.error(e.getMessage(),e);
        String i18nKey = e.getI18nKey();
        if(Objects.nonNull(i18nKey) && !i18nKey.isBlank()){
            String message = I18nUtils.getMessage(e);
            return R.error(e.getCode(), message, e.getData());
        }
        return R.error(e.getCode(), e.getMessage(), e.getData());
    }

    /**
     * 请求方式错误
     */
    @ExceptionHandler({MethodArgumentTypeMismatchException.class})
    public R<Object> methodArgumentTypeMismatchExceptionHandler(MethodArgumentTypeMismatchException e) {
        log.error(e.getMessage(),e);
        ResultEnum requestMethodError = ResultEnum.REQUEST_METHOD_ERROR;
        R<Object> result = I18nUtils.getResult(requestMethodError);
        if(result != null) return result;
        return R.error(requestMethodError);
    }

    @ExceptionHandler({HttpRequestMethodNotSupportedException.class})
    public R<Object> methodArgumentTypeMismatchExceptionHandler(HttpRequestMethodNotSupportedException e) {
        log.error(e.getMessage(),e);
        ResultEnum requestMethodError = ResultEnum.REQUEST_METHOD_ERROR;
        R<Object> result = I18nUtils.getResult(requestMethodError);
        if(result != null) return result;
        return R.error(ResultEnum.REQUEST_METHOD_ERROR);
    }

    /**
     * 请求参数的类型错误
     */
    @ExceptionHandler({HttpMessageNotReadableException.class})
    public R<Object> httpMessageNotReadableExceptionHandler(HttpMessageNotReadableException e) {
        log.error(e.getMessage(),e);
        ResultEnum requestMethodError = ResultEnum.REQUEST_ERROR;
        R<Object> result = I18nUtils.getResult(requestMethodError);
        if(result != null) return result;
        return R.error(ResultEnum.REQUEST_ERROR, e);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public void authenticationExceptionHandler(AccessDeniedException e) {
        log.error(e.getMessage(),e);
        throw e;
    }

    /**
     * 处理其他异常
     */
    @ExceptionHandler({Exception.class})
    public R<Object> handleOtherException(Exception e) {
        log.error(e.getMessage(),e);
        log.error("-------------------------------------------------------------------------");
        log.error(e.getMessage() + "------" + e.getClass());
        log.error(String.valueOf(e.getClass()));
        e.printStackTrace();
        ResultEnum defaultError = ResultEnum.DEFAULT_ERROR;
        R<Object> result = I18nUtils.getResult(defaultError);
        if(result != null) return result;
        return R.error(defaultError);
    }



    /**
     * Method invoked when the given thread terminates due to the
     * given uncaught exception.
     * <p>Any exception thrown by this method will be ignored by the
     * Java Virtual Machine.
     *
     * @param t the thread
     * @param e the exception
     */
    @Override
    public void uncaughtException(Thread t, Throwable e) {
        log.error(e.getMessage(),e);
        if (!(e instanceof AuthenticationException)) {
           log.error("登录过程出现异常");
        }
    }




}