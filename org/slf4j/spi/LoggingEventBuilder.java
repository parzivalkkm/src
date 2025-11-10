// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoggingEventBuilder.java

package org.slf4j.spi;

import java.util.function.Supplier;
import org.slf4j.Marker;

public interface LoggingEventBuilder
{

    public abstract LoggingEventBuilder setCause(Throwable throwable);

    public abstract LoggingEventBuilder addMarker(Marker marker);

    public abstract LoggingEventBuilder addArgument(Object obj);

    public abstract LoggingEventBuilder addArgument(Supplier supplier);

    public abstract LoggingEventBuilder addKeyValue(String s, Object obj);

    public abstract LoggingEventBuilder addKeyValue(String s, Supplier supplier);

    public abstract LoggingEventBuilder setMessage(String s);

    public abstract LoggingEventBuilder setMessage(Supplier supplier);

    public abstract void log();

    public abstract void log(String s);

    public abstract void log(String s, Object obj);

    public abstract void log(String s, Object obj, Object obj1);

    public transient abstract void log(String s, Object aobj[]);

    public abstract void log(Supplier supplier);
}
