// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathRuntimeException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.ExceptionContextProvider;
import org.apache.commons.math3.exception.util.Localizable;

public class MathRuntimeException extends RuntimeException
    implements ExceptionContextProvider
{

    public transient MathRuntimeException(Localizable pattern, Object args[])
    {
        context.addMessage(pattern, args);
    }

    public ExceptionContext getContext()
    {
        return context;
    }

    public String getMessage()
    {
        return context.getMessage();
    }

    public String getLocalizedMessage()
    {
        return context.getLocalizedMessage();
    }

    private static final long serialVersionUID = 0x133055eL;
    private final ExceptionContext context = new ExceptionContext(this);
}
