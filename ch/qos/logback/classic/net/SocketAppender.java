// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SocketAppender.java

package ch.qos.logback.classic.net;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.net.AbstractSocketAppender;
import ch.qos.logback.core.spi.PreSerializationTransformer;

// Referenced classes of package ch.qos.logback.classic.net:
//            LoggingEventPreSerializationTransformer

public class SocketAppender extends AbstractSocketAppender
{

    public SocketAppender()
    {
        includeCallerData = false;
    }

    protected void postProcessEvent(ILoggingEvent event)
    {
        if(includeCallerData)
            event.getCallerData();
    }

    public void setIncludeCallerData(boolean includeCallerData)
    {
        this.includeCallerData = includeCallerData;
    }

    public PreSerializationTransformer getPST()
    {
        return pst;
    }

    protected volatile void postProcessEvent(Object obj)
    {
        postProcessEvent((ILoggingEvent)obj);
    }

    private static final PreSerializationTransformer pst = new LoggingEventPreSerializationTransformer();
    private boolean includeCallerData;

}
