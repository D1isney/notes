package com.po.context.communication.plc;

import com.po.context.communication.Action;

import java.util.List;

public interface NodeAction {

    List<NodeCondition> nodeConditions();

    Action getAction();

    /**
     * 当值触发onChangeAction()函数时,Action.execute()的node入参值。
     * 当触发值监听的时候,可能需要其他点位的数据信息。所以需要有一个函数告诉Server需要哪些数据。
     * 当返回 null 时, 传入该PLC注册的所有node节点。
     * 当返回 empty() 传入该node点位所有相同group的所有node。
     * 当返回 不为空时，返回当前node地址的值 + 返回值中的地址的值。
     * @return
     */
    List<String> actionReadNode();

}
