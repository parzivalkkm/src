// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UncheckedTimeoutException.java

package com.google.common.util.concurrent;


public class UncheckedTimeoutException extends RuntimeException
{

    public UncheckedTimeoutException()
    {
    }

    public UncheckedTimeoutException(String message)
    {
        super(message);
    }

    public UncheckedTimeoutException(Throwable cause)
    {
        super(cause);
    }

    public UncheckedTimeoutException(String message, Throwable cause)
    {
        super(message, cause);
    }

    private static final long serialVersionUID = 0L;
}
