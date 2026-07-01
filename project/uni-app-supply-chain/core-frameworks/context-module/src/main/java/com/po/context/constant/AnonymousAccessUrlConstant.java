package com.po.context.constant;

public enum AnonymousAccessUrlConstant {

    WEB_SOCKET("/websocket/**","websocket忽略的字段!");

    ;

    public static final String ANONYMOUS_ANY = "/**";

    private final String url;
    private final String description;

    AnonymousAccessUrlConstant(String url, String description) {
        this.url = url;
        this.description = description;
    }
    public String getUrl() {
        return url;
    }
    public String getDescription() {
        return description;
    }

}
