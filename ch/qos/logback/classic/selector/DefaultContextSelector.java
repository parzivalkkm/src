// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultContextSelector.java

package ch.qos.logback.classic.selector;

import ch.qos.logback.classic.LoggerContext;
import java.util.Arrays;
import java.util.List;

// Referenced classes of package ch.qos.logback.classic.selector:
//            ContextSelector

public class DefaultContextSelector
    implements ContextSelector
{

    public DefaultContextSelector(LoggerContext context)
    {
        defaultLoggerContext = context;
    }

    public LoggerContext getLoggerContext()
    {
        return getDefaultLoggerContext();
    }

    public LoggerContext getDefaultLoggerContext()
    {
        return defaultLoggerContext;
    }

    public LoggerContext detachLoggerContext(String loggerContextName)
    {
        return defaultLoggerContext;
    }

    public List getContextNames()
    {
        return Arrays.asList(new String[] {
            defaultLoggerContext.getName()
        });
    }

    public LoggerContext getLoggerContext(String name)
    {
        if(defaultLoggerContext.getName().equals(name))
            return defaultLoggerContext;
        else
            return null;
    }

    private LoggerContext defaultLoggerContext;
}
