// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjenesisException.java

package org.objenesis;


public class ObjenesisException extends RuntimeException
{

    public ObjenesisException(String msg)
    {
        super(msg);
    }

    public ObjenesisException(Throwable cause)
    {
        super(cause);
    }

    public ObjenesisException(String msg, Throwable cause)
    {
        super(msg, cause);
    }

    private static final long serialVersionUID = 0xdad8917c1aaa2ea8L;
}
