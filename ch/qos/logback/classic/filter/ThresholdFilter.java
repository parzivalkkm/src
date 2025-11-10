// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ThresholdFilter.java

package ch.qos.logback.classic.filter;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.filter.Filter;
import ch.qos.logback.core.spi.FilterReply;

public class ThresholdFilter extends Filter
{

    public ThresholdFilter()
    {
    }

    public FilterReply decide(ILoggingEvent event)
    {
        if(!isStarted())
            return FilterReply.NEUTRAL;
        if(event.getLevel().isGreaterOrEqual(level))
            return FilterReply.NEUTRAL;
        else
            return FilterReply.DENY;
    }

    public void setLevel(String level)
    {
        this.level = Level.toLevel(level);
    }

    public void start()
    {
        if(level != null)
            super.start();
    }

    public volatile FilterReply decide(Object obj)
    {
        return decide((ILoggingEvent)obj);
    }

    Level level;
}
