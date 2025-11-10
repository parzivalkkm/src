// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AccessorException.java

package com.sun.xml.bind.api;


public final class AccessorException extends Exception
{

    public AccessorException()
    {
    }

    public AccessorException(String message)
    {
        super(message);
    }

    public AccessorException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public AccessorException(Throwable cause)
    {
        super(cause);
    }
}
