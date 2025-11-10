// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LogContext.java

package org.jfree.util;


// Referenced classes of package org.jfree.util:
//            Log

public class LogContext
{

    public LogContext(String contextPrefix)
    {
        this.contextPrefix = contextPrefix;
    }

    public boolean isDebugEnabled()
    {
        return Log.isDebugEnabled();
    }

    public boolean isInfoEnabled()
    {
        return Log.isInfoEnabled();
    }

    public boolean isWarningEnabled()
    {
        return Log.isWarningEnabled();
    }

    public boolean isErrorEnabled()
    {
        return Log.isErrorEnabled();
    }

    public void debug(Object message)
    {
        log(3, message);
    }

    public void debug(Object message, Exception e)
    {
        log(3, message, e);
    }

    public void info(Object message)
    {
        log(2, message);
    }

    public void info(Object message, Exception e)
    {
        log(2, message, e);
    }

    public void warn(Object message)
    {
        log(1, message);
    }

    public void warn(Object message, Exception e)
    {
        log(1, message, e);
    }

    public void error(Object message)
    {
        log(0, message);
    }

    public void error(Object message, Exception e)
    {
        log(0, message, e);
    }

    public void log(int level, Object message)
    {
        if(contextPrefix != null)
            Log.getInstance().doLog(level, new Log.SimpleMessage(contextPrefix, ":", message));
        else
            Log.getInstance().doLog(level, message);
    }

    public void log(int level, Object message, Exception e)
    {
        if(contextPrefix != null)
            Log.getInstance().doLog(level, new Log.SimpleMessage(contextPrefix, ":", message), e);
        else
            Log.getInstance().doLog(level, message, e);
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(!(o instanceof LogContext))
            return false;
        LogContext logContext = (LogContext)o;
        if(contextPrefix != null)
        {
            if(!contextPrefix.equals(logContext.contextPrefix))
                return false;
        } else
        if(logContext.contextPrefix != null)
            return false;
        return true;
    }

    public int hashCode()
    {
        return contextPrefix == null ? 0 : contextPrefix.hashCode();
    }

    private String contextPrefix;
}
