package com.po.communication.plc;

import com.po.context.common.exception.RRException;
import com.po.context.communication.PlcInformation;
import com.po.context.communication.plc.Node;
import com.po.context.communication.server.PLCManager;
import com.po.context.constant.CharacterConstants;
import com.po.context.constant.PLCStatusEnum;
import com.po.plc.helper.OperateResult;
import com.po.plc.helper.PlcHelper;
import com.po.plc.helper.PlcHelperFactory;
import com.po.plc.helper.bean.Plc;
import com.po.plc.helper.bean.Variable;
import com.po.plc.helper.bean.VariableType;
import com.po.plc.helper.s7.S7Helper;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.*;

public abstract class AsbtractPLCManager implements PLCManager {

    private final Map<String,PlcInformation> plcInformationMap = new HashMap<>();

    public static void main(String[] args) throws Exception {
        InputStream in = Files.newInputStream(new File("Z:\\workspace\\develop-server-cli\\conf\\plc.yml").toPath());
        S7Helper plcHelper = PlcHelperFactory.createPlcHelper(in);
        OperateResult<Void> connect = plcHelper.connect();
        if(connect.isSuccess()) {
            System.out.println("连接成功!");
        }
        String id = plcHelper.getPlc().getId();
        System.out.println("id:"+id);
        Variable variable = new Variable();
        variable.setAddress("DB52.0");
        variable.setVariableType(VariableType.TYPE_BYTE);
        int nums = 1000;
        long start = System.currentTimeMillis();
        for (int i = 0; i < nums; i++) {
            OperateResult<byte[]> read = plcHelper.read(variable, (short) 65535);
            if(read.isSuccess()) {
                System.out.println("success");
            }
        }
        long end = System.currentTimeMillis();
        System.out.println((end - start) + "ms");
        plcHelper.close();
    }

    private Map<String,List<Integer>> partitionAndSort(List<Node> nodes) {
        Map<String,List<Integer>> addressMap = new HashMap<>();
        for (Node node : nodes) { //将所有的地址以前缀为标记分组。 比如:DB
            String address = node.address();
            StringBuilder prefix = new StringBuilder();
            StringBuilder suffix = new StringBuilder();
            boolean digit = false;
            boolean point = false;
            for (int i = 0; i < address.length(); i++) {
                char c = address.charAt(i);
                boolean d = Character.isDigit(c);
                if((digit && !d && c != CharacterConstants.POINT_CHAR) || (point && c == CharacterConstants.POINT_CHAR)){ //地址错误

                }
                if(!d && c != CharacterConstants.POINT_CHAR){
                    prefix.append(c);
                }else {
                    digit = true;
                    suffix.append(c);
                    if(c == CharacterConstants.POINT_CHAR){
                        point = true;
                    }
                }
            }
            List<Integer> floats = addressMap.computeIfAbsent(prefix.toString(), k -> new ArrayList<>());
            floats.add(Integer.parseInt(suffix.toString()));
        }
        //将地址进行排序
        addressMap.values().forEach(list -> list.sort(Comparator.naturalOrder()));
        return addressMap;
    }

    @Override
    public List<PlcInformation> createPlc(List<String> plcServerConfigs) {
        for (String plcServerConfig : plcServerConfigs) {
            createPlc(plcServerConfig);
        }
        return new ArrayList<>(plcInformationMap.values());
    }


    @Override
    public PlcInformation createPlc(String plcServerConfig) {
        PlcInformation connectMessage = getConnectMessage(plcServerConfig);
        plcInformationMap.put(connectMessage.getId(), connectMessage);
        return connectMessage;
    }


    @Override
    public Map<String,Boolean> startPlcServers() {
        Map<String, PlcInformation> ms = plcInformationMap;
        Map<String, Boolean> r = new HashMap<>();
        for (String key : ms.keySet()) {
            boolean b = startPlc(key);
            r.put(key, b);
        }
        return r;
    }

    @Override
    public Map<String,Boolean> stopPlcServers() {
        Map<String, PlcInformation> ms = plcInformationMap;
        Map<String, Boolean> r = new HashMap<>();
        for (String key : ms.keySet()) {
            boolean b = stopPlc(key);
            r.put(key, b);
        }
        return r;
    }

    @Override
    public boolean startPlc(String plcId) {
        boolean result = true;
        PlcInformation info = plcInformationMap.get(plcId);
        PLCStatusEnum status = info.getStatus();
        if(status.equals(PLCStatusEnum.UN_CONNECT) || status.equals(PLCStatusEnum.FAIL)){
            info.setStatus(PLCStatusEnum.CONNECTING);
            PlcHelper plcHelper = (PlcHelper) info.getPlcHelper();
            OperateResult<Void> connect = plcHelper.connect();
            if(connect.isSuccess()) {
                info.setStatus(PLCStatusEnum.CONNECTED);
            }else {
                info.setStatus(PLCStatusEnum.FAIL);
                result = false;
            }
        }
        return result;
    }

    @Override
    public boolean stopPlc(String plcId) {
        boolean result = true;
        PlcInformation info = plcInformationMap.get(plcId);
        PLCStatusEnum status = info.getStatus();
        if(status.equals(PLCStatusEnum.CONNECTED)){
            PlcHelper plcHelper = (PlcHelper) info.getPlcHelper();
            plcHelper.close();
            info.setStatus(PLCStatusEnum.UN_CONNECT);
        }else {
            result = false;
        }
        return result;
    }


    private PlcInformation getConnectMessage(String plcConfig) {
        try (InputStream in = new FileInputStream(plcConfig)){
            PlcHelper plcHelper = PlcHelperFactory.createPlcHelper(in);
            Plc plc = plcHelper.getPlc();
            String id = plc.getId();
            return createPlcMessage(id, plc, plcHelper);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RRException("plc连接信息创建失败!");
        }
    }

    protected PlcInformation createPlcMessage(String id,Plc plc,PlcHelper plcHelper){
        return new PlcInformation(id,plc,plcHelper);
    }


}
