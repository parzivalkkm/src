// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FormattingTuple.java

package org.slf4j.helpers;


public class FormattingTuple
{

    public FormattingTuple(String message)
    {
        this(message, null, null);
    }

    public FormattingTuple(String message, Object argArray[], Throwable throwable)
    {
        this.message = message;
        this.throwable = throwable;
        this.argArray = argArray;
    }

    public String getMessage()
    {
        return message;
    }

    public Object[] getArgArray()
    {
        return argArray;
    }

    public Throwable getThrowable()
    {
        return throwable;
    }

    public static FormattingTuple NULL = new FormattingTuple(null);
    private final String message;
    private final Throwable throwable;
    private final Object argArray[];

}
