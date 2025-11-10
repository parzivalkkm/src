// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoggingEvent.java

package org.slf4j.event;

import java.util.List;

// Referenced classes of package org.slf4j.event:
//            Level

public interface LoggingEvent
{

    public abstract Level getLevel();

    public abstract String getLoggerName();

    public abstract String getMessage();

    public abstract List getArguments();

    public abstract Object[] getArgumentArray();

    public abstract List getMarkers();

    public abstract List getKeyValuePairs();

    public abstract Throwable getThrowable();

    public abstract long getTimeStamp();

    public abstract String getThreadName();

    public String getCallerBoundary()
    {
        return null;
    }
}
