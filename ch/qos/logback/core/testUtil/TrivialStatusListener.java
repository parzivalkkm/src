// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TrivialStatusListener.java

package ch.qos.logback.core.testUtil;

import ch.qos.logback.core.spi.LifeCycle;
import ch.qos.logback.core.status.Status;
import ch.qos.logback.core.status.StatusListener;
import java.util.ArrayList;
import java.util.List;

public class TrivialStatusListener
    implements StatusListener, LifeCycle
{

    public TrivialStatusListener()
    {
        list = new ArrayList();
        start = false;
    }

    public void addStatusEvent(Status status)
    {
        if(!isStarted())
        {
            return;
        } else
        {
            list.add(status);
            return;
        }
    }

    public void start()
    {
        start = true;
    }

    public void stop()
    {
        start = false;
    }

    public boolean isStarted()
    {
        return start;
    }

    public List list;
    boolean start;
}
