package com.po.context.config.properties;

import org.apache.ibatis.logging.Log;
import org.apache.ibatis.logging.nologging.NoLoggingImpl;
import org.apache.ibatis.logging.stdout.StdOutImpl;
import org.springframework.beans.factory.SmartInitializingSingleton;

public class GlobalContextProperties implements SmartInitializingSingleton {


    private boolean printSqlLog = true;

    private Class<? extends Log> sqlLog = StdOutImpl.class;

    private String frontLocation; //前端资源路径

    private String in18nBasePath = "i18n/message";

    public boolean isPrintSqlLog() {
        return printSqlLog;
    }

    public void setPrintSqlLog(boolean printSqlLog) {
        this.printSqlLog = printSqlLog;
    }

    public void setSqlLog(Class<? extends Log> sqlLog) {
        this.sqlLog = sqlLog;
    }

    public Class<? extends Log> getSqlLog() {
        if(!printSqlLog) return NoLoggingImpl.class;
        return sqlLog;
    }

    public String getFrontLocation() {
        return frontLocation;
    }

    public void setFrontLocation(String frontLocation) {
        this.frontLocation = frontLocation;
    }

    public String getIn18nBasePath() {
        return in18nBasePath;
    }

    public void setIn18nBasePath(String in18nBasePath) {
        this.in18nBasePath = in18nBasePath;
    }

    @Override
    public void afterSingletonsInstantiated() {
    }
}
