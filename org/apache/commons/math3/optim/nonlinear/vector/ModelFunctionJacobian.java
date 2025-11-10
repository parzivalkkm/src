// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ModelFunctionJacobian.java

package org.apache.commons.math3.optim.nonlinear.vector;

import org.apache.commons.math3.analysis.MultivariateMatrixFunction;
import org.apache.commons.math3.optim.OptimizationData;

/**
 * @deprecated Class ModelFunctionJacobian is deprecated
 */

public class ModelFunctionJacobian
    implements OptimizationData
{

    public ModelFunctionJacobian(MultivariateMatrixFunction j)
    {
        jacobian = j;
    }

    public MultivariateMatrixFunction getModelFunctionJacobian()
    {
        return jacobian;
    }

    private final MultivariateMatrixFunction jacobian;
}
