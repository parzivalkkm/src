// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KryoBufferOverflowException.java

package com.esotericsoftware.kryo.io;

import com.esotericsoftware.kryo.KryoException;

public class KryoBufferOverflowException extends KryoException
{

    public KryoBufferOverflowException()
    {
    }

    public KryoBufferOverflowException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public KryoBufferOverflowException(String message)
    {
        super(message);
    }

    public KryoBufferOverflowException(Throwable cause)
    {
        super(cause);
    }
}
