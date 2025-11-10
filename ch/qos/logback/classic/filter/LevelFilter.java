// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LevelFilter.java

package ch.qos.logback.classic.filter;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.filter.AbstractMatcherFilter;
import ch.qos.logback.core.spi.FilterReply;

public class LevelFilter extends AbstractMatcherFilter
{

    public LevelFilter()
    {
    }

    public FilterReply decide(ILoggingEvent event)
    {
        if(!isStarted())
            return FilterReply.NEUTRAL;
        if(event.getLevel().equals(level))
            return onMatch;
        else
            return onMismatch;
    }

    public void setLevel(Level level)
    {
        this.level = level;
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
