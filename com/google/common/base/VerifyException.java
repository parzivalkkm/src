// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VerifyException.java

package com.google.common.base;


public class VerifyException extends RuntimeException
{

    public VerifyException()
    {
    }

    public VerifyException(String message)
    {
        super(message);
    }

    public VerifyException(Throwable cause)
    {
        super(cause);
    }

    public VerifyException(String message, Throwable cause)
    {
        super(message, cause);
    }
}
