// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultLoggingEvent.java

package org.slf4j.event;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.Marker;

// Referenced classes of package org.slf4j.event:
//            KeyValuePair, LoggingEvent, Level

public class DefaultLoggingEvent
    implements LoggingEvent
{

    public DefaultLoggingEvent(Level level, Logger logger)
    {
        this.logger = logger;
        this.level = level;
    }

    public void addMarker(Marker marker)
    {
        if(markers == null)
            markers = new ArrayList(2);
        markers.add(marker);
    }

    public List getMarkers()
    {
        return markers;
    }

    public void addArgument(Object p)
    {
        getNonNullArguments().add(p);
    }

    public transient void addArguments(Object args[])
    {
        getNonNullArguments().addAll(Arrays.asList(args));
    }

    private List getNonNullArguments()
    {
        if(arguments == null)
            arguments = new ArrayList(3);
        return arguments;
    }

    public List getArguments()
    {
        return arguments;
    }

    public Object[] getArgumentArray()
    {
        if(arguments == null)
            return null;
        else
            return arguments.toArray();
    }

    public void addKeyValue(String key, Object value)
    {
        getNonnullKeyValuePairs().add(new KeyValuePair(key, value));
    }

    private List getNonnullKeyValuePairs()
    {
        if(keyValuePairs == null)
            keyValuePairs = new ArrayList(4);
        return keyValuePairs;
    }

    public List getKeyValuePairs()
    {
        return keyValuePairs;
    }

    public void setThrowable(Throwable cause)
    {
        throwable = cause;
    }

    public Level getLevel()
    {
        return level;
    }

    public String getLoggerName()
    {
        return logger.getName();
    }

    public String getMessage()
    {
        return message;
    }

    public void setMessage(String message)
    {
        this.message = message;
    }

    public Throwable getThrowable()
    {
        return throwable;
    }

    public String getThreadName()
    {
        return threadName;
    }

    public long getTimeStamp()
    {
        return timeStamp;
    }

    public void setTimeStamp(long timeStamp)
    {
        this.timeStamp = timeStamp;
    }

    public void setCallerBoundary(String fqcn)
    {
        callerBoundary = fqcn;
    }

    public String getCallerBoundary()
    {
        return callerBoundary;
    }

    Logger logger;
    Level level;
    String message;
    List markers;
    List arguments;
    List keyValuePairs;
    Throwable throwable;
    String threadName;
    long timeStamp;
    String callerBoundary;
}
