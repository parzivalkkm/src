// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DeadEvent.java

package com.google.common.eventbus;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;

public class DeadEvent
{

    public DeadEvent(Object source, Object event)
    {
        this.source = Preconditions.checkNotNull(source);
        this.event = Preconditions.checkNotNull(event);
    }

    public Object getSource()
    {
        return source;
    }

    public Object getEvent()
    {
        return event;
    }

    public String toString()
    {
        return MoreObjects.toStringHelper(this).add("source", source).add("event", event).toString();
    }

    private final Object source;
    private final Object event;
}
