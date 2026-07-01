package com.po.context.thread;

import com.po.context.auth.IdentifyMember;
import com.po.context.auth.Organization;

import java.util.Locale;

/**
 * 当前用户上下文
 */
public class IdentityContext {

    private static final ThreadLocal<IdentifyMember> THREAD_THREAD_LOCAL = new ThreadLocal<>();

    private static final ThreadLocal<String> TOKEN_THREAD_LOCAL = new ThreadLocal<>();

    private static final ThreadLocal<Locale> LANGUAGE_THREAD_LOCAL  = ThreadLocal.withInitial(Locale::getDefault);

    private static final ThreadLocal<Organization> ORGANIZATION_THREAD_LOCAL = new ThreadLocal<>();

    public static IdentifyMember get() {
        return THREAD_THREAD_LOCAL.get();
    }

    public static void set(IdentifyMember member) {
        THREAD_THREAD_LOCAL.set(member);
    }

    public static void removeIdentifyMember() {
        THREAD_THREAD_LOCAL.remove();
    }

    public static String getToken() {
        return TOKEN_THREAD_LOCAL.get();
    }

    public static void setToken(String token) {
        TOKEN_THREAD_LOCAL.set(token);
    }

    public static void removeToken() {
        TOKEN_THREAD_LOCAL.remove();
    }

    public static Locale getLanguage() {
        return LANGUAGE_THREAD_LOCAL.get();
    }

    public static void setLanguage(Locale language) {
        LANGUAGE_THREAD_LOCAL.set(language);
    }

    public static void removeLanguage() {
        LANGUAGE_THREAD_LOCAL.remove();
    }

    public static Organization getOrganization() {
        return ORGANIZATION_THREAD_LOCAL.get();
    }

    public static void setOrganization(Organization organization) {
        ORGANIZATION_THREAD_LOCAL.set(organization);
    }

    public static void removeOrganization() {
        ORGANIZATION_THREAD_LOCAL.remove();
    }

    public static void remove(){
        removeIdentifyMember();
        removeToken();
        removeLanguage();
        removeOrganization();
    }


}
