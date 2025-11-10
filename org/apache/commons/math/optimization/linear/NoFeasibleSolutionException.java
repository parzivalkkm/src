// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NoFeasibleSolutionException.java

package org.apache.commons.math.optimization.linear;

import org.apache.commons.math.optimization.OptimizationException;

public class NoFeasibleSolutionException extends OptimizationException
{

    public NoFeasibleSolutionException()
    {
        super("no feasible solution", new Object[0]);
    }

    private static final long serialVersionUID = 0xd5c0a3735f2d5378L;
}
