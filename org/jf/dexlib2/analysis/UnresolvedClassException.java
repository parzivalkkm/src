// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnresolvedClassException.java

package org.jf.dexlib2.analysis;

import org.jf.util.ExceptionWithContext;

public class UnresolvedClassException extends ExceptionWithContext
{

    public UnresolvedClassException(Throwable cause)
    {
        super(cause);
    }

    public transient UnresolvedClassException(Throwable cause, String message, Object formatArgs[])
    {
        super(cause, message, formatArgs);
    }

    public transient UnresolvedClassException(String message, Object formatArgs[])
    {
        super(message, formatArgs);
    }
}
