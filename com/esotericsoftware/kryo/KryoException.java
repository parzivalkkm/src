// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   KryoException.java

package com.esotericsoftware.kryo;


public class KryoException extends RuntimeException
{

    public KryoException()
    {
    }

    public KryoException(String message, Throwable cause)
    {
        super(message, cause);
    }

    public KryoException(String message)
    {
        super(message);
    }

    public KryoException(Throwable cause)
    {
        super(cause);
    }

    public String getMessage()
    {
        if(trace == null)
            return super.getMessage();
        StringBuffer buffer = new StringBuffer(512);
        buffer.append(super.getMessage());
        if(buffer.length() > 0)
            buffer.append('\n');
        buffer.append("Serialization trace:");
        buffer.append(trace);
        return buffer.toString();
    }

    public void addTrace(String info)
    {
        if(info == null)
            throw new IllegalArgumentException("info cannot be null.");
        if(trace == null)
            trace = new StringBuffer(512);
        trace.append('\n');
        trace.append(info);
    }

    private StringBuffer trace;
}
