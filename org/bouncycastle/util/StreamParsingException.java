// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.util;


public class StreamParsingException extends Exception
{

    public StreamParsingException(String s, Throwable throwable)
    {
        super(s);
        _e = throwable;
    }

    public Throwable getCause()
    {
        return _e;
    }

    Throwable _e;
}
