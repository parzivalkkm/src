// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NOPLoggingEventBuilder.java

package org.slf4j.spi;

import java.util.function.Supplier;
import org.slf4j.Marker;

// Referenced classes of package org.slf4j.spi:
//            LoggingEventBuilder

public class NOPLoggingEventBuilder
    implements LoggingEventBuilder
{

    private NOPLoggingEventBuilder()
    {
    }

    public static LoggingEventBuilder singleton()
    {
        return SINGLETON;
    }

    public LoggingEventBuilder addMarker(Marker marker)
    {
        return singleton();
    }

    public LoggingEventBuilder addArgument(Object p)
    {
        return singleton();
    }

    public LoggingEventBuilder addArgument(Supplier objectSupplier)
    {
        return singleton();
    }

    public LoggingEventBuilder addKeyValue(String key, Object value)
    {
        return singleton();
    }

    public LoggingEventBuilder addKeyValue(String key, Supplier value)
    {
        return singleton();
    }

    public LoggingEventBuilder setCause(Throwable cause)
    {
        return singleton();
    }

    public void log()
    {
    }

    public LoggingEventBuilder setMessage(String message)
    {
        return this;
    }

    public LoggingEventBuilder setMessage(Supplier messageSupplier)
    {
        return this;
    }

    public void log(String s)
    {
    }

    public void log(Supplier supplier)
    {
    }

    public void log(String s, Object obj)
    {
    }

    public void log(String s, Object obj, Object obj1)
    {
    }

    public transient void log(String s, Object aobj[])
    {
    }

    static final NOPLoggingEventBuilder SINGLETON = new NOPLoggingEventBuilder();

}
