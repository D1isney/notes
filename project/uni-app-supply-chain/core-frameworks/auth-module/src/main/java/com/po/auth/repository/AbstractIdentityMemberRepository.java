package com.po.auth.repository;

import com.po.context.auth.IdentifyMember;
import com.po.context.auth.IdentifyRepository;
import com.po.context.constant.CharacterConstants;
import com.po.context.constant.NumberConstant;
import com.po.context.thread.IdentityContext;

import java.util.Locale;
import java.util.Objects;

public abstract class AbstractIdentityMemberRepository implements IdentifyRepository {



    @Override
    public IdentifyMember curMember() {
        return IdentityContext.get();
    }

    @Override
    public void setCurContext(IdentifyMember curMember,String token) {
        IdentityContext.set(curMember);
        IdentityContext.setToken(token);
    }

    @Override
    public void removeCurContext() {
        IdentityContext.remove();
    }

    @Override
    public String curToken() {
        return IdentityContext.getToken();
    }


    @Override
    public Locale curLocale() {
        return IdentityContext.getLanguage();
    }

    @Override
    public void setLanguage(String language) {
        Locale locale = getLocale(language);
        IdentityContext.setLanguage(locale);
    }

    protected Locale getLocale(String language) {
        if (Objects.isNull(language) || language.isBlank()) {
            return Locale.getDefault();
        }
        String[] split = language.split(CharacterConstants.UNDERLINE);
        if(!NumberConstant.TWO_INTEGER.equals(split.length)){
            return Locale.getDefault();
        }
        return new Locale(split[0], split[1]);
    }

}
