// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DerivativeException.java

package org.apache.commons.math.ode;

import org.apache.commons.math.MathException;

public class DerivativeException extends MathException
{

    public transient DerivativeException(String specifier, Object parts[])
    {
        super(specifier, parts);
    }

    public DerivativeException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 0x4ea433706546e463L;
}
