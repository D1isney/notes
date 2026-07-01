package com.po.context.i18n;

import com.po.context.common.enums.CommonEnum;
import com.po.context.common.exception.RRException;
import com.po.context.common.utils.SpringContextProvider;
import com.po.context.domain.vo.R;
import com.po.context.thread.IdentityContext;
import org.springframework.context.MessageSource;

import java.util.Locale;
import java.util.Objects;

public class I18nUtils {


    public static String getMessage(CommonEnum commonEnum) {
        MessageSource bean = SpringContextProvider.getBean(MessageSource.class);
        if(bean != null && Objects.nonNull(commonEnum.getI18nKey()) && !commonEnum.getI18nKey().isBlank()) {
            Locale language = IdentityContext.getLanguage();
            return getMsg(bean,commonEnum,null,language);
        }
        return commonEnum.getMsg();
    }

    public static String getMessage(CommonEnum commonEnum, Object... args) {
        MessageSource bean = SpringContextProvider.getBean(MessageSource.class);
        if(bean != null && Objects.nonNull(commonEnum.getI18nKey()) && !commonEnum.getI18nKey().isBlank()) {
            Locale language = IdentityContext.getLanguage();
            return getMsg(bean,commonEnum,args,language);
        }
        return commonEnum.getMsg();
    }

    public static String getMessage(CommonEnum commonEnum, Object[] args, Locale language) {
        MessageSource bean = SpringContextProvider.getBean(MessageSource.class);
        if(bean != null && Objects.nonNull(commonEnum.getI18nKey()) && !commonEnum.getI18nKey().isBlank()) {
            return getMsg(bean,commonEnum,args,language);
        }
        return commonEnum.getMsg();
    }

    public static String getMessage(RRException rrException){
        MessageSource bean = SpringContextProvider.getBean(MessageSource.class);
        if(bean != null && Objects.nonNull(rrException.getI18nKey()) && !rrException.getI18nKey().isBlank()) {
            Locale language = IdentityContext.getLanguage();
            return getMsg(bean,rrException,language);
        }
        return rrException.getMessage();
    }

    public static R<Object> getResult(CommonEnum commonEnum) {
        Locale locale = IdentityContext.getLanguage();
        MessageSource messageSource = SpringContextProvider.getBean(MessageSource.class);
        if(Objects.nonNull(commonEnum.getI18nKey()) && !commonEnum.getI18nKey().isBlank()){
            String message = getMsg(messageSource,commonEnum,null,locale);
            return R.error(commonEnum.getCode(), message);
        }
        return null;
    }

    private static String getMsg(MessageSource bean,CommonEnum commonEnum, Object[] args, Locale language) {
        try {
            return bean.getMessage(commonEnum.getI18nKey(),args,language);
        }catch (Exception e){
            return commonEnum.getMsg();
        }
    }

    private static String getMsg(MessageSource bean,RRException rrException,Locale language) {
        try {
            return bean.getMessage(rrException.getI18nKey(),rrException.getI18nArgs(),language);
        }catch (Exception e){
            return rrException.getMessage();
        }
    }


}
