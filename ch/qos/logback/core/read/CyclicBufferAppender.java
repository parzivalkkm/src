// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CyclicBufferAppender.java

package ch.qos.logback.core.read;

import ch.qos.logback.core.AppenderBase;
import ch.qos.logback.core.helpers.CyclicBuffer;

public class CyclicBufferAppender extends AppenderBase
{

    public CyclicBufferAppender()
    {
        maxSize = 512;
    }

    public void start()
    {
        cb = new CyclicBuffer(maxSize);
        super.start();
    }

    public void stop()
    {
        cb = null;
        super.stop();
    }

    protected void append(Object eventObject)
    {
        if(!isStarted())
        {
            return;
        } else
        {
            cb.add(eventObject);
            return;
        }
    }

    public int getLength()
    {
        if(isStarted())
            return cb.length();
        else
            return 0;
    }

    public Object get(int i)
    {
        if(isStarted())
            return cb.get(i);
        else
            return null;
    }

    public void reset()
    {
        cb.clear();
    }

    public int getMaxSize()
    {
        return maxSize;
    }

    public void setMaxSize(int maxSize)
    {
        this.maxSize = maxSize;
    }

    CyclicBuffer cb;
    int maxSize;
}
