// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.crypto.tls;


public class TlsRuntimeException extends RuntimeException
{

    public TlsRuntimeException(String s, Throwable throwable)
    {
        super(s);
        e = throwable;
    }

    public TlsRuntimeException(String s)
    {
        super(s);
    }

    public Throwable getCause()
    {
        return e;
    }

    Throwable e;
}
