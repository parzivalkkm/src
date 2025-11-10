// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KryoBufferUnderflowException.java

package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.KryoException;

public class KryoBufferUnderflowException extends KryoException
{

    public KryoBufferUnderflowException()
    {
    }

    public KryoBufferUnderflowException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public KryoBufferUnderflowException(String message)
    {
        super(message);
    }

    public KryoBufferUnderflowException(Throwable cause)
    {
        super(cause);
    }
}
