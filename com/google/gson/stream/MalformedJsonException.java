// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MalformedJsonException.java

package com.google.gson.stream;

import java.io.IOException;

public final class MalformedJsonException extends IOException
{

    public MalformedJsonException(String msg)
    {
        super(msg);
    }

    public MalformedJsonException(String msg, Throwable throwable)
    {
        super(msg);
        initCause(throwable);
    }

    public MalformedJsonException(Throwable throwable)
    {
        initCause(throwable);
    }

    private static final long serialVersionUID = 1L;
}
