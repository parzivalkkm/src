// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EventArgUtil.java

package ch.qos.logback.classic.spi;


public class EventArgUtil
{

    public EventArgUtil()
    {
    }

    public static final Throwable extractThrowable(Object argArray[])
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
        {
            throw new IllegalStateException("non-sensical empty or null argument array");
        } else
        {
            int trimemdLen = argArray.length - 1;
            Object trimmed[] = new Object[trimemdLen];
            System.arraycopy(((Object) (argArray)), 0, ((Object) (trimmed)), 0, trimemdLen);
            return trimmed;
        }
    }

    public static Object[] arrangeArguments(Object argArray[])
    {
        return argArray;
    }

    public static boolean successfulExtraction(Throwable throwable)
    {
        return throwable != null;
    }
}
