package com.po.application.listener;

import java.io.Serial;
import java.io.Serializable;
import java.util.EventObject;

public abstract class DomainApplicationEvent extends EventObject implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private final long timestamp;
    /**
     * Constructs a prototypical Event.
     *
     * @param source the object on which the Event initially occurred
     * @throws IllegalArgumentException if source is null
     */
    public DomainApplicationEvent(Object source) {
        super(source);
        timestamp = System.currentTimeMillis();
    }

    public final long getTimestamp() {
        return this.timestamp;
    }
}
