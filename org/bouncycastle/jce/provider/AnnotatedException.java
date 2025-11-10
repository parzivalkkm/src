// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 

package org.bouncycastle.jce.provider;

import org.bouncycastle.jce.exception.ExtException;

public class AnnotatedException extends Exception
    implements ExtException
{

    AnnotatedException(String s, Throwable throwable)
    {
        super(s);
        _underlyingException = throwable;
    }

    AnnotatedException(String s)
    {
        this(s, null);
    }

    Throwable getUnderlyingException()
    {
        return _underlyingException;
    }

    public Throwable getCause()
    {
        return _underlyingException;
    }

    private Throwable _underlyingException;
}
