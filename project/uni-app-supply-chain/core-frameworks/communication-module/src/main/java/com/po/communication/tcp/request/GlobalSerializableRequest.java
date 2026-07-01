package com.po.communication.tcp.request;

import com.po.context.communication.IConnector;
import com.po.context.communication.processor.Command;
import com.po.context.communication.processor.CommandProcessor;

import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class GlobalSerializableRequest<R,T> implements IRequest<T>, CommandProcessor<R,T> {

    private static final AtomicInteger SEQUENCE = new AtomicInteger(0);

    private static final Map<Integer, CyclicBarrier> BARRIERS = new ConcurrentHashMap<>();

    private IConnector<T> connector;

    public GlobalSerializableRequest(IConnector<T> connector) {
        this.connector = connector;
    }

    @Override
    public boolean sendMessage(T t, boolean sync) {
        return sendMessage(t,sync,-1,null);
    }


    @Override
    public boolean sendMessage(T t, boolean sync,long time, TimeUnit timeUnit) {
        int s = SEQUENCE.incrementAndGet();
        CyclicBarrier cyclicBarrier = new CyclicBarrier(2);
        BARRIERS.put(s, cyclicBarrier);
        boolean b = doSendMessage(t, s, connector);
        if(!b) return false;
        try {
            if (sync && (timeUnit == null || time <= 0)) {
                cyclicBarrier.await();
            }else if(sync){
                cyclicBarrier.await(time, timeUnit);
            }else {
                BARRIERS.remove(s);
            }
            return true;
        }catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    protected abstract boolean doSendMessage(T t, int sequence,IConnector<T> connector);

    @Override
    public void process(Command<R> command, IConnector<T> connector) throws Exception {
        Serializable identifier = command.identifier();
        CyclicBarrier remove = BARRIERS.remove((int)identifier);
        if(remove != null) {
            remove.await();
        }
    }

    protected IConnector<T> getConnector() {
        return connector;
    }

}
