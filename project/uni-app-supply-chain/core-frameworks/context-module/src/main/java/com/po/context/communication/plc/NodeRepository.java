package com.po.context.communication.plc;

import java.util.List;

public interface NodeRepository {

   /**
    * 注册node
    * @param node
    */
   void registerNode(Node node);

   void registerNode(List<Node> nodes);

   /**
    * 注册触发条件
    * @param action
    */
   void registerAction(NodeAction action);

   void registerAction(List<NodeAction> actions);

   /**
    * 获取所有的node
    * @return
    */
   List<Node> getNodes();


}
