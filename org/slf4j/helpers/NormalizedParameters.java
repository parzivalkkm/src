// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NormalizedParameters.java

package org.slf4j.helpers;

import org.slf4j.event.LoggingEvent;

// Referenced classes of package org.slf4j.helpers:
//            MessageFormatter

public class NormalizedParameters
{

    public NormalizedParameters(String message, Object arguments[], Throwable throwable)
    {
        this.message = message;
        this.arguments = arguments;
        this.throwable = throwable;
    }

    public NormalizedParameters(String message, Object arguments[])
    {
        this(message, arguments, null);
    }

    public String getMessage()
    {
        return message;
    }

    public Object[] getArguments()
    {
        return arguments;
    }

    public Throwable getThrowable()
    {
        return throwable;
    }

    public static Throwable getThrowableCandidate(Object argArray[])
    {
        if(argArray == null || argArray.length == 0)
            return null;
        Object lastEntry = argArray[argArray.length - 1];
        if(lastEntry instanceof Throwable)
            return (Throwable)lastEntry;
        else
            return null;
    }

    public static Object[] trimmedCopy(Object argArray[])
    {
        if(argArray == null || argArray.length == 0)
            throw new IllegalStateException("non-sensical empty or null argument array");
        int trimmedLen = argArray.length - 1;
        Object trimmed[] = new Object[trimmedLen];
        if(trimmedLen > 0)
            System.arraycopy(((Object) (argArray)), 0, ((Object) (trimmed)), 0, trimmedLen);
        return trimmed;
    }

    public static NormalizedParameters normalize(String msg, Object arguments[], Throwable t)
    {
        if(t != null)
            return new NormalizedParameters(msg, arguments, t);
        if(arguments == null || arguments.length == 0)
            return new NormalizedParameters(msg, arguments, t);
        Throwable throwableCandidate = getThrowableCandidate(arguments);
        if(throwableCandidate != null)
        {
            Object trimmedArguments[] = MessageFormatter.trimmedCopy(arguments);
            return new NormalizedParameters(msg, trimmedArguments, throwableCandidate);
        } else
        {
            return new NormalizedParameters(msg, arguments);
        }
    }

    public static NormalizedParameters normalize(LoggingEvent event)
    {
        return normalize(event.getMessage(), event.getArgumentArray(), event.getThrowable());
    }

    final String message;
    final Object arguments[];
    final Throwable throwable;
}
