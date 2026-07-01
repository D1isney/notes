package com.po.context.communication.convert;

import com.po.context.communication.processor.Command;

public interface CommandConvert <R,T>{

    Command<R> deserialize(T t);

    T serialize(R r);

}
