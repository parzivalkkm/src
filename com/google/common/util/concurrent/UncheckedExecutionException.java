// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UncheckedExecutionException.java

package com.google.common.util.concurrent;


public class UncheckedExecutionException extends RuntimeException
{

    protected UncheckedExecutionException()
    {
    }

    protected UncheckedExecutionException(String message)
    {
        super(message);
    }

    public UncheckedExecutionException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public UncheckedExecutionException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 0L;
}
