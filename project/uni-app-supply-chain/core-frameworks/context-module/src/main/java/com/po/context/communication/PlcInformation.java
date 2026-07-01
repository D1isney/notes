package com.po.context.communication;

import com.po.context.constant.PLCStatusEnum;

public class PlcInformation {

    private String id;

    private PLCStatusEnum status = PLCStatusEnum.UN_CONNECT;

    private Object plc;

    private Object plcHelper;

    public PlcInformation(String id, Object plc, Object plcHelper) {
        this.id = id;
        this.plc = plc;
        this.plcHelper = plcHelper;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public PLCStatusEnum getStatus() {
        return status;
    }

    public void setStatus(PLCStatusEnum status) {
        this.status = status;
    }

    public Object getPlc() {
        return plc;
    }

    public void setPlc(Object plc) {
        this.plc = plc;
    }

    public Object getPlcHelper() {
        return plcHelper;
    }

    public void setPlcHelper(Object plcHelper) {
        this.plcHelper = plcHelper;
    }
}
