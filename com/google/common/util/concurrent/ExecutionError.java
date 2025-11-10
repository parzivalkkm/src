// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExecutionError.java

package com.google.common.util.concurrent;


public class ExecutionError extends Error
{

    protected ExecutionError()
    {
    }

    protected ExecutionError(String message)
    {
        super(message);
    }

    public ExecutionError(String message, Error cause)
    {
        super(message, cause);
    }

    public ExecutionError(Error cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 0L;
}
