// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventRecordingLogger.java

package org.slf4j.event;

import java.util.Queue;
import org.slf4j.Marker;
import org.slf4j.helpers.LegacyAbstractLogger;
import org.slf4j.helpers.SubstituteLogger;

// Referenced classes of package org.slf4j.event:
//            SubstituteLoggingEvent, Level

public class EventRecordingLogger extends LegacyAbstractLogger
{

    public EventRecordingLogger(SubstituteLogger logger, Queue eventQueue)
    {
        this.logger = logger;
        name = logger.getName();
        this.eventQueue = eventQueue;
    }

    public String getName()
    {
        return name;
    }

    public boolean isTraceEnabled()
    {
        return true;
    }

    public boolean isDebugEnabled()
    {
        return true;
    }

    public boolean isInfoEnabled()
    {
        return true;
    }

    public boolean isWarnEnabled()
    {
        return true;
    }

    public boolean isErrorEnabled()
    {
        return true;
    }

    protected void handleNormalizedLoggingCall(Level level, Marker marker, String msg, Object args[], Throwable throwable)
    {
        SubstituteLoggingEvent loggingEvent = new SubstituteLoggingEvent();
        loggingEvent.setTimeStamp(System.currentTimeMillis());
        loggingEvent.setLevel(level);
        loggingEvent.setLogger(logger);
        loggingEvent.setLoggerName(name);
        if(marker != null)
            loggingEvent.addMarker(marker);
        loggingEvent.setMessage(msg);
        loggingEvent.setThreadName(Thread.currentThread().getName());
        loggingEvent.setArgumentArray(args);
        loggingEvent.setThrowable(throwable);
        eventQueue.add(loggingEvent);
    }

    protected String getFullyQualifiedCallerName()
    {
        return null;
    }

    private static final long serialVersionUID = 0xfd8e6d2a07bf98d3L;
    String name;
    SubstituteLogger logger;
    Queue eventQueue;
    static final boolean RECORD_ALL_EVENTS = true;
}
