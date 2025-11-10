// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectiveFunction.java

package org.apache.commons.math3.optim.nonlinear.scalar;

import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.optim.OptimizationData;

public class ObjectiveFunction
    implements OptimizationData
{

    public ObjectiveFunction(MultivariateFunction f)
    {
        function = f;
    }

    public MultivariateFunction getObjectiveFunction()
    {
        return function;
    }

    private final MultivariateFunction function;
}
