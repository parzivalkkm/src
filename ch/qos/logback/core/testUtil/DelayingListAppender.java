// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DelayingListAppender.java

package ch.qos.logback.core.testUtil;

import ch.qos.logback.core.read.ListAppender;

public class DelayingListAppender extends ListAppender
{

    public DelayingListAppender()
    {
        delay = 1;
        interrupted = false;
    }

    public void setDelay(int ms)
    {
        delay = ms;
    }

    public void append(Object e)
    {
        try
        {
            Thread.sleep(delay);
        }
        catch(InterruptedException ie)
        {
            interrupted = true;
        }
        super.append(e);
    }

    public int delay;
    public boolean interrupted;
}
