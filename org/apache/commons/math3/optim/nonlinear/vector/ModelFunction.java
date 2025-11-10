// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModelFunction.java

package org.apache.commons.math3.optim.nonlinear.vector;

import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.optim.OptimizationData;

/**
 * @deprecated Class ModelFunction is deprecated
 */

public class ModelFunction
    implements OptimizationData
{

    public ModelFunction(MultivariateVectorFunction m)
    {
        model = m;
    }

    public MultivariateVectorFunction getModelFunction()
    {
        return model;
    }

    private final MultivariateVectorFunction model;
}
