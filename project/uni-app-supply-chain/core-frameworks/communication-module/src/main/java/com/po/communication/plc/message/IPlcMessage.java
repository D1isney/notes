//package com.po.communication.plc.message;
//
//import com.po.context.communication.PlcMessage;
//import com.po.context.constant.PLCStatusEnum;
//import com.po.plc.helper.PlcHelper;
//import com.po.plc.helper.bean.Plc;
//
//public class IPlcMessage implements PlcMessage {
//
//    private String id;
//    private PLCStatusEnum status;
//    private Plc plc;
//    private PlcHelper plcHelper;
//
//    public IPlcMessage(Plc plc, PlcHelper plcHelper) {
//        this.plc = plc;
//        this.plcHelper = plcHelper;
//        this.status = PLCStatusEnum.UN_CONNECT;
//    }
//
//    @Override
//    public String getId() {
//        return plc.getId();
//    }
//
//    @Override
//    public PLCStatusEnum getStatus() {
//        return status;
//    }
//
//    @Override
//    public String getUrl() {
//        return plc.getHost();
//    }
//
//    @Override
//    public Object getPlc() {
//        return plc;
//    }
//
//    @Override
//    public Object getPlcHelper() {
//        return plcHelper;
//    }
//
//    public void setStatus(PLCStatusEnum status) {
//        this.status = status;
//    }
//
//    public void setPlc(Plc plc) {
//        this.plc = plc;
//    }
//
//    public void setPlcHelper(PlcHelper plcHelper) {
//        this.plcHelper = plcHelper;
//    }
//}
