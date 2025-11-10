// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IntegratorException.java

package org.apache.commons.math.ode;

import org.apache.commons.math.MathException;

public class IntegratorException extends MathException
{

    public transient IntegratorException(String specifier, Object parts[])
    {
        super(specifier, parts);
    }

    public IntegratorException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 0xe9b0b25e17a307c4L;
}
