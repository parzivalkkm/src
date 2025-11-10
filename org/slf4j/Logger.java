// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Logger.java

package org.slf4j;

import org.slf4j.event.EventConstants;
import org.slf4j.event.Level;
import org.slf4j.spi.DefaultLoggingEventBuilder;
import org.slf4j.spi.LoggingEventBuilder;
import org.slf4j.spi.NOPLoggingEventBuilder;

// Referenced classes of package org.slf4j:
//            Marker

public interface Logger
{

    public abstract String getName();

    public LoggingEventBuilder makeLoggingEventBuilder(Level level)
    {
        return new DefaultLoggingEventBuilder(this, level);
    }

    public LoggingEventBuilder atLevel(Level level)
    {
        if(isEnabledForLevel(level))
            return makeLoggingEventBuilder(level);
        else
            return NOPLoggingEventBuilder.singleton();
    }

    public boolean isEnabledForLevel(Level level)
    {
        int levelInt = level.toInt();
        switch(levelInt)
        {
        case 0: // '\0'
            return isTraceEnabled();

        case 10: // '\n'
            return isDebugEnabled();

        case 20: // '\024'
            return isInfoEnabled();

        case 30: // '\036'
            return isWarnEnabled();

        case 40: // '('
            return isErrorEnabled();
        }
        throw new IllegalArgumentException((new StringBuilder()).append("Level [").append(level).append("] not recognized.").toString());
    }

    public abstract boolean isTraceEnabled();

    public abstract void trace(String s);

    public abstract void trace(String s, Object obj);

    public abstract void trace(String s, Object obj, Object obj1);

    public transient abstract void trace(String s, Object aobj[]);

    public abstract void trace(String s, Throwable throwable);

    public abstract boolean isTraceEnabled(Marker marker);

    public LoggingEventBuilder atTrace()
    {
        if(isTraceEnabled())
            return makeLoggingEventBuilder(Level.TRACE);
        else
            return NOPLoggingEventBuilder.singleton();
    }

    public abstract void trace(Marker marker, String s);

    public abstract void trace(Marker marker, String s, Object obj);

    public abstract void trace(Marker marker, String s, Object obj, Object obj1);

    public transient abstract void trace(Marker marker, String s, Object aobj[]);

    public abstract void trace(Marker marker, String s, Throwable throwable);

    public abstract boolean isDebugEnabled();

    public abstract void debug(String s);

    public abstract void debug(String s, Object obj);

    public abstract void debug(String s, Object obj, Object obj1);

    public transient abstract void debug(String s, Object aobj[]);

    public abstract void debug(String s, Throwable throwable);

    public abstract boolean isDebugEnabled(Marker marker);

    public abstract void debug(Marker marker, String s);

    public abstract void debug(Marker marker, String s, Object obj);

    public abstract void debug(Marker marker, String s, Object obj, Object obj1);

    public transient abstract void debug(Marker marker, String s, Object aobj[]);

    public abstract void debug(Marker marker, String s, Throwable throwable);

    public LoggingEventBuilder atDebug()
    {
        if(isDebugEnabled())
            return makeLoggingEventBuilder(Level.DEBUG);
        else
            return NOPLoggingEventBuilder.singleton();
    }

    public abstract boolean isInfoEnabled();

    public abstract void info(String s);

    public abstract void info(String s, Object obj);

    public abstract void info(String s, Object obj, Object obj1);

    public transient abstract void info(String s, Object aobj[]);

    public abstract void info(String s, Throwable throwable);

    public abstract boolean isInfoEnabled(Marker marker);

    public abstract void info(Marker marker, String s);

    public abstract void info(Marker marker, String s, Object obj);

    public abstract void info(Marker marker, String s, Object obj, Object obj1);

    public transient abstract void info(Marker marker, String s, Object aobj[]);

    public abstract void info(Marker marker, String s, Throwable throwable);

    public LoggingEventBuilder atInfo()
    {
        if(isInfoEnabled())
            return makeLoggingEventBuilder(Level.INFO);
        else
            return NOPLoggingEventBuilder.singleton();
    }

    public abstract boolean isWarnEnabled();

    public abstract void warn(String s);

    public abstract void warn(String s, Object obj);

    public transient abstract void warn(String s, Object aobj[]);

    public abstract void warn(String s, Object obj, Object obj1);

    public abstract void warn(String s, Throwable throwable);

    public abstract boolean isWarnEnabled(Marker marker);

    public abstract void warn(Marker marker, String s);

    public abstract void warn(Marker marker, String s, Object obj);

    public abstract void warn(Marker marker, String s, Object obj, Object obj1);

    public transient abstract void warn(Marker marker, String s, Object aobj[]);

    public abstract void warn(Marker marker, String s, Throwable throwable);

    public LoggingEventBuilder atWarn()
    {
        if(isWarnEnabled())
            return makeLoggingEventBuilder(Level.WARN);
        else
            return NOPLoggingEventBuilder.singleton();
    }

    public abstract boolean isErrorEnabled();

    public abstract void error(String s);

    public abstract void error(String s, Object obj);

    public abstract void error(String s, Object obj, Object obj1);

    public transient abstract void error(String s, Object aobj[]);

    public abstract void error(String s, Throwable throwable);

    public abstract boolean isErrorEnabled(Marker marker);

    public abstract void error(Marker marker, String s);

    public abstract void error(Marker marker, String s, Object obj);

    public abstract void error(Marker marker, String s, Object obj, Object obj1);

    public transient abstract void error(Marker marker, String s, Object aobj[]);

    public abstract void error(Marker marker, String s, Throwable throwable);

    public LoggingEventBuilder atError()
    {
        if(isErrorEnabled())
            return makeLoggingEventBuilder(Level.ERROR);
        else
            return NOPLoggingEventBuilder.singleton();
    }

    public static final String ROOT_LOGGER_NAME = "ROOT";
}
