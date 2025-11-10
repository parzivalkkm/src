// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObjectiveFunctionGradient.java

package org.apache.commons.math3.optim.nonlinear.scalar;

import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.optim.OptimizationData;

public class ObjectiveFunctionGradient
    implements OptimizationData
{

    public ObjectiveFunctionGradient(MultivariateVectorFunction g)
    {
        gradient = g;
    }

    public MultivariateVectorFunction getObjectiveFunctionGradient()
    {
        return gradient;
    }

    private final MultivariateVectorFunction gradient;
}
