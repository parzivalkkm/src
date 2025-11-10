// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AsyncAppender.java

package ch.qos.logback.classic;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AsyncAppenderBase;

// Referenced classes of package ch.qos.logback.classic:
//            Level

public class AsyncAppender extends AsyncAppenderBase
{

    public AsyncAppender()
    {
        includeCallerData = false;
    }

    protected boolean isDiscardable(ILoggingEvent event)
    {
        Level level = event.getLevel();
        return level.toInt() <= 20000;
    }

    protected void preprocess(ILoggingEvent eventObject)
    {
        eventObject.prepareForDeferredProcessing();
        if(includeCallerData)
            eventObject.getCallerData();
    }

    public boolean isIncludeCallerData()
    {
        return includeCallerData;
    }

    public void setIncludeCallerData(boolean includeCallerData)
    {
        this.includeCallerData = includeCallerData;
    }

    protected volatile void preprocess(Object obj)
    {
        preprocess((ILoggingEvent)obj);
    }

    protected volatile boolean isDiscardable(Object obj)
    {
        return isDiscardable((ILoggingEvent)obj);
    }

    boolean includeCallerData;
}
