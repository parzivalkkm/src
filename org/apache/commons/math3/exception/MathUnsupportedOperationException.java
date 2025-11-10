// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MathUnsupportedOperationException.java

package org.apache.commons.math3.exception;

import org.apache.commons.math3.exception.util.ExceptionContext;
import org.apache.commons.math3.exception.util.ExceptionContextProvider;
import org.apache.commons.math3.exception.util.Localizable;
import org.apache.commons.math3.exception.util.LocalizedFormats;

public class MathUnsupportedOperationException extends UnsupportedOperationException
    implements ExceptionContextProvider
{

    public MathUnsupportedOperationException()
    {
        this(((Localizable) (LocalizedFormats.UNSUPPORTED_OPERATION)), new Object[0]);
    }

    public transient MathUnsupportedOperationException(Localizable pattern, Object args[])
    {
        context = new ExceptionContext(this);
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

    private static final long serialVersionUID = 0xac633757fcbb3b02L;
    private final ExceptionContext context;
}
