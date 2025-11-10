// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NOPLogger.java

package org.slf4j.helpers;

import org.slf4j.Logger;
import org.slf4j.Marker;

// Referenced classes of package org.slf4j.helpers:
//            NamedLoggerBase

public class NOPLogger extends NamedLoggerBase
    implements Logger
{

    protected NOPLogger()
    {
    }

    public String getName()
    {
        return "NOP";
    }

    public final boolean isTraceEnabled()
    {
        return false;
    }

    public final void trace(String s)
    {
    }

    public final void trace(String s, Object obj)
    {
    }

    public final void trace(String s, Object obj, Object obj1)
    {
    }

    public final transient void trace(String s, Object aobj[])
    {
    }

    public final void trace(String s, Throwable throwable)
    {
    }

    public final boolean isDebugEnabled()
    {
        return false;
    }

    public final void debug(String s)
    {
    }

    public final void debug(String s, Object obj)
    {
    }

    public final void debug(String s, Object obj, Object obj1)
    {
    }

    public final transient void debug(String s, Object aobj[])
    {
    }

    public final void debug(String s, Throwable throwable)
    {
    }

    public final boolean isInfoEnabled()
    {
        return false;
    }

    public final void info(String s)
    {
    }

    public final void info(String s, Object obj)
    {
    }

    public final void info(String s, Object obj, Object obj1)
    {
    }

    public final transient void info(String s, Object aobj[])
    {
    }

    public final void info(String s, Throwable throwable)
    {
    }

    public final boolean isWarnEnabled()
    {
        return false;
    }

    public final void warn(String s)
    {
    }

    public final void warn(String s, Object obj)
    {
    }

    public final void warn(String s, Object obj, Object obj1)
    {
    }

    public final transient void warn(String s, Object aobj[])
    {
    }

    public final void warn(String s, Throwable throwable)
    {
    }

    public final boolean isErrorEnabled()
    {
        return false;
    }

    public final void error(String s)
    {
    }

    public final void error(String s, Object obj)
    {
    }

    public final void error(String s, Object obj, Object obj1)
    {
    }

    public final transient void error(String s, Object aobj[])
    {
    }

    public final void error(String s, Throwable throwable)
    {
    }

    public final boolean isTraceEnabled(Marker marker)
    {
        return false;
    }

    public final void trace(Marker marker1, String s)
    {
    }

    public final void trace(Marker marker1, String s, Object obj)
    {
    }

    public final void trace(Marker marker1, String s, Object obj, Object obj1)
    {
    }

    public final transient void trace(Marker marker1, String s, Object aobj[])
    {
    }

    public final void trace(Marker marker1, String s, Throwable throwable)
    {
    }

    public final boolean isDebugEnabled(Marker marker)
    {
        return false;
    }

    public final void debug(Marker marker1, String s)
    {
    }

    public final void debug(Marker marker1, String s, Object obj)
    {
    }

    public final void debug(Marker marker1, String s, Object obj, Object obj1)
    {
    }

    public final transient void debug(Marker marker1, String s, Object aobj[])
    {
    }

    public final void debug(Marker marker1, String s, Throwable throwable)
    {
    }

    public boolean isInfoEnabled(Marker marker)
    {
        return false;
    }

    public final void info(Marker marker1, String s)
    {
    }

    public final void info(Marker marker1, String s, Object obj)
    {
    }

    public final void info(Marker marker1, String s, Object obj, Object obj1)
    {
    }

    public final transient void info(Marker marker1, String s, Object aobj[])
    {
    }

    public final void info(Marker marker1, String s, Throwable throwable)
    {
    }

    public final boolean isWarnEnabled(Marker marker)
    {
        return false;
    }

    public final void warn(Marker marker1, String s)
    {
    }

    public final void warn(Marker marker1, String s, Object obj)
    {
    }

    public final void warn(Marker marker1, String s, Object obj, Object obj1)
    {
    }

    public final transient void warn(Marker marker1, String s, Object aobj[])
    {
    }

    public final void warn(Marker marker1, String s, Throwable throwable)
    {
    }

    public final boolean isErrorEnabled(Marker marker)
    {
        return false;
    }

    public final void error(Marker marker1, String s)
    {
    }

    public final void error(Marker marker1, String s, Object obj)
    {
    }

    public final void error(Marker marker1, String s, Object obj, Object obj1)
    {
    }

    public final transient void error(Marker marker1, String s, Object aobj[])
    {
    }

    public final void error(Marker marker1, String s, Throwable throwable)
    {
    }

    private static final long serialVersionUID = 0xf8d276c818e64667L;
    public static final NOPLogger NOP_LOGGER = new NOPLogger();

}
