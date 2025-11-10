// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Filter.java

package ch.qos.logback.core.filter;

import ch.qos.logback.core.spi.*;

public abstract class Filter extends ContextAwareBase
    implements LifeCycle
{

    public Filter()
    {
        start = false;
    }

    public void start()
    {
        start = true;
    }

    public boolean isStarted()
    {
        return start;
    }

    public void stop()
    {
        start = false;
    }

    public abstract FilterReply decide(Object obj);

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    private String name;
    boolean start;
}
