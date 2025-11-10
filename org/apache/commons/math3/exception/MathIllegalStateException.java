// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathIllegalStateException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.ExceptionContextProvider;
import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class MathIllegalStateException extends IllegalStateException
    implements ExceptionContextProvider
{

    public transient MathIllegalStateException(Localizable pattern, Object args[])
    {
        context = new ExceptionContext(this);
        context.addMessage(pattern, args);
    }

    public transient MathIllegalStateException(Throwable cause, Localizable pattern, Object args[])
    {
        super(cause);
        context = new ExceptionContext(this);
        context.addMessage(pattern, args);
    }

    public MathIllegalStateException()
    {
        this(((Localizable) (LocalizedFormats.ILLEGAL_STATE)), new Object[0]);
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

    private static final long serialVersionUID = 0xac633757fcbb3b02L;
    private final ExceptionContext context;
}
