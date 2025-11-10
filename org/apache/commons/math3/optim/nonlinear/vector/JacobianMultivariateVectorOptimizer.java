// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JacobianMultivariateVectorOptimizer.java

package org.apache.commons.math3.optim.nonlinear.vector;

import org.apache.commons.math3.analysis.MultivariateMatrixFunction;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.optim.*;

// Referenced classes of package org.apache.commons.math3.optim.nonlinear.vector:
//            MultivariateVectorOptimizer, ModelFunctionJacobian

/**
 * @deprecated Class JacobianMultivariateVectorOptimizer is deprecated
 */

public abstract class JacobianMultivariateVectorOptimizer extends MultivariateVectorOptimizer
{

    protected JacobianMultivariateVectorOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    protected double[][] computeJacobian(double params[])
    {
        return jacobian.value(params);
    }

    public transient PointVectorValuePair optimize(OptimizationData optData[])
        throws TooManyEvaluationsException, DimensionMismatchException
    {
        return super.optimize(optData);
    }

    protected transient void parseOptimizationData(OptimizationData optData[])
    {
        super.parseOptimizationData(optData);
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        int i$ = 0;
        do
        {
            if(i$ >= len$)
                break;
            OptimizationData data = arr$[i$];
            if(data instanceof ModelFunctionJacobian)
            {
                jacobian = ((ModelFunctionJacobian)data).getModelFunctionJacobian();
                break;
            }
            i$++;
        } while(true);
    }

    public volatile Object optimize(OptimizationData x0[])
    {
        return optimize(x0);
    }

    private MultivariateMatrixFunction jacobian;
}
