// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StatusViaSLF4JLoggerFactory.java

package ch.qos.logback.classic.util;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.core.spi.ContextAwareBase;
import ch.qos.logback.core.status.*;
import org.slf4j.ILoggerFactory;
import org.slf4j.LoggerFactory;

public class StatusViaSLF4JLoggerFactory
{

    public StatusViaSLF4JLoggerFactory()
    {
    }

    public static void addInfo(String msg, Object o)
    {
        addStatus(new InfoStatus(msg, o));
    }

    public static void addError(String msg, Object o)
    {
        addStatus(new ErrorStatus(msg, o));
    }

    public static void addError(String msg, Object o, Throwable t)
    {
        addStatus(new ErrorStatus(msg, o, t));
    }

    public static void addStatus(Status status)
    {
        ILoggerFactory iLoggerFactory = LoggerFactory.getILoggerFactory();
        if(iLoggerFactory instanceof LoggerContext)
        {
            ContextAwareBase contextAwareBase = new ContextAwareBase();
            LoggerContext loggerContext = (LoggerContext)iLoggerFactory;
            contextAwareBase.setContext(loggerContext);
            contextAwareBase.addStatus(status);
        }
    }
}
