// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DefaultLoggingEventBuilder.java

package org.slf4j.spi;

import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.event.*;

// Referenced classes of package org.slf4j.spi:
//            LoggingEventAware, LoggingEventBuilder, CallerBoundaryAware

public class DefaultLoggingEventBuilder
    implements LoggingEventBuilder, CallerBoundaryAware
{

    public DefaultLoggingEventBuilder(Logger logger, Level level)
    {
        this.logger = logger;
        loggingEvent = new DefaultLoggingEvent(level, logger);
    }

    public LoggingEventBuilder addMarker(Marker marker)
    {
        loggingEvent.addMarker(marker);
        return this;
    }

    public LoggingEventBuilder setCause(Throwable t)
    {
        loggingEvent.setThrowable(t);
        return this;
    }

    public LoggingEventBuilder addArgument(Object p)
    {
        loggingEvent.addArgument(p);
        return this;
    }

    public LoggingEventBuilder addArgument(Supplier objectSupplier)
    {
        loggingEvent.addArgument(objectSupplier.get());
        return this;
    }

    public void setCallerBoundary(String fqcn)
    {
        loggingEvent.setCallerBoundary(fqcn);
    }

    public void log()
    {
        log(((LoggingEvent) (loggingEvent)));
    }

    public LoggingEventBuilder setMessage(String message)
    {
        loggingEvent.setMessage(message);
        return this;
    }

    public LoggingEventBuilder setMessage(Supplier messageSupplier)
    {
        loggingEvent.setMessage((String)messageSupplier.get());
        return this;
    }

    public void log(String message)
    {
        loggingEvent.setMessage(message);
        log(((LoggingEvent) (loggingEvent)));
    }

    public void log(String message, Object arg)
    {
        loggingEvent.setMessage(message);
        loggingEvent.addArgument(arg);
        log(((LoggingEvent) (loggingEvent)));
    }

    public void log(String message, Object arg0, Object arg1)
    {
        loggingEvent.setMessage(message);
        loggingEvent.addArgument(arg0);
        loggingEvent.addArgument(arg1);
        log(((LoggingEvent) (loggingEvent)));
    }

    public transient void log(String message, Object args[])
    {
        loggingEvent.setMessage(message);
        loggingEvent.addArguments(args);
        log(((LoggingEvent) (loggingEvent)));
    }

    public void log(Supplier messageSupplier)
    {
        if(messageSupplier == null)
            log((String)null);
        else
            log((String)messageSupplier.get());
    }

    protected void log(LoggingEvent aLoggingEvent)
    {
        setCallerBoundary(DLEB_FQCN);
        if(logger instanceof LoggingEventAware)
            ((LoggingEventAware)logger).log(aLoggingEvent);
        else
            logViaPublicSLF4JLoggerAPI(aLoggingEvent);
    }

    private void logViaPublicSLF4JLoggerAPI(LoggingEvent aLoggingEvent)
    {
        Object argArray[] = aLoggingEvent.getArgumentArray();
        int argLen = argArray != null ? argArray.length : 0;
        Throwable t = aLoggingEvent.getThrowable();
        int tLen = t != null ? 1 : 0;
        String msg = aLoggingEvent.getMessage();
        Object combinedArguments[] = new Object[argLen + tLen];
        if(argArray != null)
            System.arraycopy(((Object) (argArray)), 0, ((Object) (combinedArguments)), 0, argLen);
        if(t != null)
            combinedArguments[argLen] = t;
        msg = mergeMarkersAndKeyValuePairs(aLoggingEvent, msg);
        static class _cls1
        {

            static final int $SwitchMap$org$slf4j$event$Level[];

            static 
            {
                $SwitchMap$org$slf4j$event$Level = new int[Level.values().length];
                try
                {
                    $SwitchMap$org$slf4j$event$Level[Level.TRACE.ordinal()] = 1;
                }
                catch(NoSuchFieldError nosuchfielderror) { }
                try
                {
                    $SwitchMap$org$slf4j$event$Level[Level.DEBUG.ordinal()] = 2;
                }
                catch(NoSuchFieldError nosuchfielderror1) { }
                try
                {
                    $SwitchMap$org$slf4j$event$Level[Level.INFO.ordinal()] = 3;
                }
                catch(NoSuchFieldError nosuchfielderror2) { }
                try
                {
                    $SwitchMap$org$slf4j$event$Level[Level.WARN.ordinal()] = 4;
                }
                catch(NoSuchFieldError nosuchfielderror3) { }
                try
                {
                    $SwitchMap$org$slf4j$event$Level[Level.ERROR.ordinal()] = 5;
                }
                catch(NoSuchFieldError nosuchfielderror4) { }
            }
        }

        switch(_cls1..SwitchMap.org.slf4j.event.Level[aLoggingEvent.getLevel().ordinal()])
        {
        case 1: // '\001'
            logger.trace(msg, combinedArguments);
            break;

        case 2: // '\002'
            logger.debug(msg, combinedArguments);
            break;

        case 3: // '\003'
            logger.info(msg, combinedArguments);
            break;

        case 4: // '\004'
            logger.warn(msg, combinedArguments);
            break;

        case 5: // '\005'
            logger.error(msg, combinedArguments);
            break;
        }
    }

    private String mergeMarkersAndKeyValuePairs(LoggingEvent aLoggingEvent, String msg)
    {
        StringBuilder sb = null;
        if(aLoggingEvent.getMarkers() != null)
        {
            sb = new StringBuilder();
            for(Iterator iterator = aLoggingEvent.getMarkers().iterator(); iterator.hasNext(); sb.append(' '))
            {
                Marker marker = (Marker)iterator.next();
                sb.append(marker);
            }

        }
        if(aLoggingEvent.getKeyValuePairs() != null)
        {
            if(sb == null)
                sb = new StringBuilder();
            for(Iterator iterator1 = aLoggingEvent.getKeyValuePairs().iterator(); iterator1.hasNext(); sb.append(' '))
            {
                KeyValuePair kvp = (KeyValuePair)iterator1.next();
                sb.append(kvp.key);
                sb.append('=');
                sb.append(kvp.value);
            }

        }
        if(sb != null)
        {
            sb.append(msg);
            return sb.toString();
        } else
        {
            return msg;
        }
    }

    public LoggingEventBuilder addKeyValue(String key, Object value)
    {
        loggingEvent.addKeyValue(key, value);
        return this;
    }

    public LoggingEventBuilder addKeyValue(String key, Supplier value)
    {
        loggingEvent.addKeyValue(key, value.get());
        return this;
    }

    static String DLEB_FQCN = org/slf4j/spi/DefaultLoggingEventBuilder.getName();
    protected DefaultLoggingEvent loggingEvent;
    protected Logger logger;

}
