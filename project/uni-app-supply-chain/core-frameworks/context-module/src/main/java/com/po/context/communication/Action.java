package com.po.context.communication;

import com.po.context.communication.plc.Node;

import java.util.List;

public interface Action {

    List<Node> execute(List<Node> node);

}
