// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParametricRealFunction.java

package org.apache.commons.math.optimization.fitting;

import org.apache.commons.math.FunctionEvaluationException;

public interface ParametricRealFunction
{

    public abstract double value(double d, double ad[])
        throws FunctionEvaluationException;

    public abstract double[] gradient(double d, double ad[])
        throws FunctionEvaluationException;
}
