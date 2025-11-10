// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubstituteLoggingEvent.java

package org.slf4j.event;

import java.util.*;
import org.slf4j.Marker;
import org.slf4j.helpers.SubstituteLogger;

// Referenced classes of package org.slf4j.event:
//            LoggingEvent, Level

public class SubstituteLoggingEvent
    implements LoggingEvent
{

    public SubstituteLoggingEvent()
    {
    }

    public Level getLevel()
    {
        return level;
    }

    public void setLevel(Level level)
    {
        this.level = level;
    }

    public List getMarkers()
    {
        return markers;
    }

    public void addMarker(Marker marker)
    {
        if(marker == null)
            return;
        if(markers == null)
            markers = new ArrayList(2);
        markers.add(marker);
    }

    public String getLoggerName()
    {
        return loggerName;
    }

    public void setLoggerName(String loggerName)
    {
        this.loggerName = loggerName;
    }

    public SubstituteLogger getLogger()
    {
        return logger;
    }

    public void setLogger(SubstituteLogger logger)
    {
        this.logger = logger;
    }

    public String getMessage()
    {
        return message;
    }

    public void setMessage(String message)
    {
        this.message = message;
    }

    public Object[] getArgumentArray()
    {
        return argArray;
    }

    public void setArgumentArray(Object argArray[])
    {
        this.argArray = argArray;
    }

    public List getArguments()
    {
        if(argArray == null)
            return null;
        else
            return Arrays.asList(argArray);
    }

    public long getTimeStamp()
    {
        return timeStamp;
    }

    public void setTimeStamp(long timeStamp)
    {
        this.timeStamp = timeStamp;
    }

    public String getThreadName()
    {
        return threadName;
    }

    public void setThreadName(String threadName)
    {
        this.threadName = threadName;
    }

    public Throwable getThrowable()
    {
        return throwable;
    }

    public void setThrowable(Throwable throwable)
    {
        this.throwable = throwable;
    }

    public List getKeyValuePairs()
    {
        return keyValuePairList;
    }

    Level level;
    List markers;
    String loggerName;
    SubstituteLogger logger;
    String threadName;
    String message;
    Object argArray[];
    List keyValuePairList;
    long timeStamp;
    Throwable throwable;
}
