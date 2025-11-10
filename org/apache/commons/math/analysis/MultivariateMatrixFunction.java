// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateMatrixFunction.java

package org.apache.commons.math.analysis;

import org.apache.commons.math.FunctionEvaluationException;

public interface MultivariateMatrixFunction
{

    public abstract double[][] value(double ad[])
        throws FunctionEvaluationException, IllegalArgumentException;
}
