// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnboundedSolutionException.java

package org.apache.commons.math.optimization.linear;

import org.apache.commons.math.optimization.OptimizationException;

public class UnboundedSolutionException extends OptimizationException
{

    public UnboundedSolutionException()
    {
        super("unbounded solution", new Object[0]);
    }

    private static final long serialVersionUID = 0xd0d77b0886ff87bL;
}
