// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateObjectiveFunction.java

package org.apache.commons.math3.optim.univariate;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.optim.OptimizationData;

public class UnivariateObjectiveFunction
    implements OptimizationData
{

    public UnivariateObjectiveFunction(UnivariateFunction f)
    {
        function = f;
    }

    public UnivariateFunction getObjectiveFunction()
    {
        return function;
    }

    private final UnivariateFunction function;
}
