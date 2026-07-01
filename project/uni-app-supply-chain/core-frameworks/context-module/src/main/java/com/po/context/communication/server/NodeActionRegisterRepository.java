package com.po.context.communication.server;

import com.po.context.communication.plc.Node;

import java.util.List;

public interface NodeActionRegisterRepository {

    String plcName();

    void register(List<Node> nodes);

    List<Node> read(String plcName,List<String> nodes);

    List<Node> getNodes();

    List<Node> getNodes(List<String> plcNames);

    List<Node> getNodes(int group);

    void store(List<Node> nodes);

    void init(InitNode initNode);

    /**
     * 是否执行单个node节点的action动作
     * @param action
     */
    void executeSingNodeAction(boolean action);

    /**
     * 是否执行多个node节点的联合条件的action.
     * @param action
     */
    void executeCombineNodesAction(boolean action);


    boolean getExecuteSingleAction();


    boolean getExecuteCombineNodesAction();

}
