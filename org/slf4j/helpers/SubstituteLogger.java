// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubstituteLogger.java

package org.slf4j.helpers;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.event.*;
import org.slf4j.spi.LoggingEventBuilder;

// Referenced classes of package org.slf4j.helpers:
//            NOPLogger

public class SubstituteLogger
    implements Logger
{

    public SubstituteLogger(String name, Queue eventQueue, boolean createdPostInitialization)
    {
        this.name = name;
        this.eventQueue = eventQueue;
        this.createdPostInitialization = createdPostInitialization;
    }

    public String getName()
    {
        return name;
    }

    public LoggingEventBuilder makeLoggingEventBuilder(Level level)
    {
        return _mthdelegate().makeLoggingEventBuilder(level);
    }

    public LoggingEventBuilder atLevel(Level level)
    {
        return _mthdelegate().atLevel(level);
    }

    public boolean isEnabledForLevel(Level level)
    {
        return _mthdelegate().isEnabledForLevel(level);
    }

    public boolean isTraceEnabled()
    {
        return _mthdelegate().isTraceEnabled();
    }

    public void trace(String msg)
    {
        _mthdelegate().trace(msg);
    }

    public void trace(String format, Object arg)
    {
        _mthdelegate().trace(format, arg);
    }

    public void trace(String format, Object arg1, Object arg2)
    {
        _mthdelegate().trace(format, arg1, arg2);
    }

    public transient void trace(String format, Object arguments[])
    {
        _mthdelegate().trace(format, arguments);
    }

    public void trace(String msg, Throwable t)
    {
        _mthdelegate().trace(msg, t);
    }

    public boolean isTraceEnabled(Marker marker)
    {
        return _mthdelegate().isTraceEnabled(marker);
    }

    public void trace(Marker marker, String msg)
    {
        _mthdelegate().trace(marker, msg);
    }

    public void trace(Marker marker, String format, Object arg)
    {
        _mthdelegate().trace(marker, format, arg);
    }

    public void trace(Marker marker, String format, Object arg1, Object arg2)
    {
        _mthdelegate().trace(marker, format, arg1, arg2);
    }

    public transient void trace(Marker marker, String format, Object arguments[])
    {
        _mthdelegate().trace(marker, format, arguments);
    }

    public void trace(Marker marker, String msg, Throwable t)
    {
        _mthdelegate().trace(marker, msg, t);
    }

    public LoggingEventBuilder atTrace()
    {
        return _mthdelegate().atTrace();
    }

    public boolean isDebugEnabled()
    {
        return _mthdelegate().isDebugEnabled();
    }

    public void debug(String msg)
    {
        _mthdelegate().debug(msg);
    }

    public void debug(String format, Object arg)
    {
        _mthdelegate().debug(format, arg);
    }

    public void debug(String format, Object arg1, Object arg2)
    {
        _mthdelegate().debug(format, arg1, arg2);
    }

    public transient void debug(String format, Object arguments[])
    {
        _mthdelegate().debug(format, arguments);
    }

    public void debug(String msg, Throwable t)
    {
        _mthdelegate().debug(msg, t);
    }

    public boolean isDebugEnabled(Marker marker)
    {
        return _mthdelegate().isDebugEnabled(marker);
    }

    public void debug(Marker marker, String msg)
    {
        _mthdelegate().debug(marker, msg);
    }

    public void debug(Marker marker, String format, Object arg)
    {
        _mthdelegate().debug(marker, format, arg);
    }

    public void debug(Marker marker, String format, Object arg1, Object arg2)
    {
        _mthdelegate().debug(marker, format, arg1, arg2);
    }

    public transient void debug(Marker marker, String format, Object arguments[])
    {
        _mthdelegate().debug(marker, format, arguments);
    }

    public void debug(Marker marker, String msg, Throwable t)
    {
        _mthdelegate().debug(marker, msg, t);
    }

    public LoggingEventBuilder atDebug()
    {
        return _mthdelegate().atDebug();
    }

    public boolean isInfoEnabled()
    {
        return _mthdelegate().isInfoEnabled();
    }

    public void info(String msg)
    {
        _mthdelegate().info(msg);
    }

    public void info(String format, Object arg)
    {
        _mthdelegate().info(format, arg);
    }

    public void info(String format, Object arg1, Object arg2)
    {
        _mthdelegate().info(format, arg1, arg2);
    }

    public transient void info(String format, Object arguments[])
    {
        _mthdelegate().info(format, arguments);
    }

    public void info(String msg, Throwable t)
    {
        _mthdelegate().info(msg, t);
    }

    public boolean isInfoEnabled(Marker marker)
    {
        return _mthdelegate().isInfoEnabled(marker);
    }

    public void info(Marker marker, String msg)
    {
        _mthdelegate().info(marker, msg);
    }

    public void info(Marker marker, String format, Object arg)
    {
        _mthdelegate().info(marker, format, arg);
    }

    public void info(Marker marker, String format, Object arg1, Object arg2)
    {
        _mthdelegate().info(marker, format, arg1, arg2);
    }

    public transient void info(Marker marker, String format, Object arguments[])
    {
        _mthdelegate().info(marker, format, arguments);
    }

    public void info(Marker marker, String msg, Throwable t)
    {
        _mthdelegate().info(marker, msg, t);
    }

    public LoggingEventBuilder atInfo()
    {
        return _mthdelegate().atInfo();
    }

    public boolean isWarnEnabled()
    {
        return _mthdelegate().isWarnEnabled();
    }

    public void warn(String msg)
    {
        _mthdelegate().warn(msg);
    }

    public void warn(String format, Object arg)
    {
        _mthdelegate().warn(format, arg);
    }

    public void warn(String format, Object arg1, Object arg2)
    {
        _mthdelegate().warn(format, arg1, arg2);
    }

    public transient void warn(String format, Object arguments[])
    {
        _mthdelegate().warn(format, arguments);
    }

    public void warn(String msg, Throwable t)
    {
        _mthdelegate().warn(msg, t);
    }

    public boolean isWarnEnabled(Marker marker)
    {
        return _mthdelegate().isWarnEnabled(marker);
    }

    public void warn(Marker marker, String msg)
    {
        _mthdelegate().warn(marker, msg);
    }

    public void warn(Marker marker, String format, Object arg)
    {
        _mthdelegate().warn(marker, format, arg);
    }

    public void warn(Marker marker, String format, Object arg1, Object arg2)
    {
        _mthdelegate().warn(marker, format, arg1, arg2);
    }

    public transient void warn(Marker marker, String format, Object arguments[])
    {
        _mthdelegate().warn(marker, format, arguments);
    }

    public void warn(Marker marker, String msg, Throwable t)
    {
        _mthdelegate().warn(marker, msg, t);
    }

    public LoggingEventBuilder atWarn()
    {
        return _mthdelegate().atWarn();
    }

    public boolean isErrorEnabled()
    {
        return _mthdelegate().isErrorEnabled();
    }

    public void error(String msg)
    {
        _mthdelegate().error(msg);
    }

    public void error(String format, Object arg)
    {
        _mthdelegate().error(format, arg);
    }

    public void error(String format, Object arg1, Object arg2)
    {
        _mthdelegate().error(format, arg1, arg2);
    }

    public transient void error(String format, Object arguments[])
    {
        _mthdelegate().error(format, arguments);
    }

    public void error(String msg, Throwable t)
    {
        _mthdelegate().error(msg, t);
    }

    public boolean isErrorEnabled(Marker marker)
    {
        return _mthdelegate().isErrorEnabled(marker);
    }

    public void error(Marker marker, String msg)
    {
        _mthdelegate().error(marker, msg);
    }

    public void error(Marker marker, String format, Object arg)
    {
        _mthdelegate().error(marker, format, arg);
    }

    public void error(Marker marker, String format, Object arg1, Object arg2)
    {
        _mthdelegate().error(marker, format, arg1, arg2);
    }

    public transient void error(Marker marker, String format, Object arguments[])
    {
        _mthdelegate().error(marker, format, arguments);
    }

    public void error(Marker marker, String msg, Throwable t)
    {
        _mthdelegate().error(marker, msg, t);
    }

    public LoggingEventBuilder atError()
    {
        return _mthdelegate().atError();
    }

    public boolean equals(Object o)
    {
        if(this == o)
            return true;
        if(o == null || getClass() != o.getClass())
            return false;
        SubstituteLogger that = (SubstituteLogger)o;
        return name.equals(that.name);
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    public Logger _mthdelegate()
    {
        if(_delegate != null)
            return _delegate;
        if(createdPostInitialization)
            return NOPLogger.NOP_LOGGER;
        else
            return getEventRecordingLogger();
    }

    private Logger getEventRecordingLogger()
    {
        if(eventRecordingLogger == null)
            eventRecordingLogger = new EventRecordingLogger(this, eventQueue);
        return eventRecordingLogger;
    }

    public void setDelegate(Logger delegate)
    {
        _delegate = delegate;
    }

    public boolean isDelegateEventAware()
    {
        if(delegateEventAware != null)
            return delegateEventAware.booleanValue();
        try
        {
            logMethodCache = _delegate.getClass().getMethod("log", new Class[] {
                org/slf4j/event/LoggingEvent
            });
            delegateEventAware = Boolean.TRUE;
        }
        catch(NoSuchMethodException e)
        {
            delegateEventAware = Boolean.FALSE;
        }
        return delegateEventAware.booleanValue();
    }

    public void log(LoggingEvent event)
    {
        if(isDelegateEventAware())
            try
            {
                logMethodCache.invoke(_delegate, new Object[] {
                    event
                });
            }
            catch(IllegalAccessException illegalaccessexception) { }
            catch(IllegalArgumentException illegalargumentexception) { }
            catch(InvocationTargetException invocationtargetexception) { }
    }

    public boolean isDelegateNull()
    {
        return _delegate == null;
    }

    public boolean isDelegateNOP()
    {
        return _delegate instanceof NOPLogger;
    }

    private final String name;
    private volatile Logger _delegate;
    private Boolean delegateEventAware;
    private Method logMethodCache;
    private EventRecordingLogger eventRecordingLogger;
    private final Queue eventQueue;
    public final boolean createdPostInitialization;
}
