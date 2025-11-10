// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.cms;


public class CMSRuntimeException extends RuntimeException
{

    public CMSRuntimeException(String s)
    {
        super(s);
    }

    public CMSRuntimeException(String s, Exception exception)
    {
        super(s);
        e = exception;
    }

    public Exception getUnderlyingException()
    {
        return e;
    }

    public Throwable getCause()
    {
        return e;
    }

    Exception e;
}
