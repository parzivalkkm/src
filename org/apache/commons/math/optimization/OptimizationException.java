// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OptimizationException.java

package org.apache.commons.math.optimization;

import org.apache.commons.math.ConvergenceException;

public class OptimizationException extends ConvergenceException
{

    public transient OptimizationException(String specifier, Object parts[])
    {
        super(specifier, parts);
    }

    public OptimizationException(Throwable cause)
    {
        super(cause);
    }

    private static final long serialVersionUID = 0xfb093551e2b58038L;
}
