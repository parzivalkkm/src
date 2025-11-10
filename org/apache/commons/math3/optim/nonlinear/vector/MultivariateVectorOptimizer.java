// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateVectorOptimizer.java

package org.apache.commons.math3.optim.nonlinear.vector;

import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.optim.*;

// Referenced classes of package org.apache.commons.math3.optim.nonlinear.vector:
//            ModelFunction, Target, Weight

/**
 * @deprecated Class MultivariateVectorOptimizer is deprecated
 */

public abstract class MultivariateVectorOptimizer extends BaseMultivariateOptimizer
{

    protected MultivariateVectorOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    protected double[] computeObjectiveValue(double params[])
    {
        super.incrementEvaluationCount();
        return model.value(params);
    }

    public transient PointVectorValuePair optimize(OptimizationData optData[])
        throws TooManyEvaluationsException, DimensionMismatchException
    {
        return (PointVectorValuePair)super.optimize(optData);
    }

    public RealMatrix getWeight()
    {
        return weightMatrix.copy();
    }

    public double[] getTarget()
    {
        return (double[])target.clone();
    }

    public int getTargetSize()
    {
        return target.length;
    }

    protected transient void parseOptimizationData(OptimizationData optData[])
    {
        super.parseOptimizationData(optData);
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            OptimizationData data = arr$[i$];
            if(data instanceof ModelFunction)
            {
                model = ((ModelFunction)data).getModelFunction();
                continue;
            }
            if(data instanceof Target)
            {
                target = ((Target)data).getTarget();
                continue;
            }
            if(data instanceof Weight)
                weightMatrix = ((Weight)data).getWeight();
        }

        checkParameters();
    }

    private void checkParameters()
    {
        if(target.length != weightMatrix.getColumnDimension())
            throw new DimensionMismatchException(target.length, weightMatrix.getColumnDimension());
        else
            return;
    }

    public volatile Object optimize(OptimizationData x0[])
    {
        return optimize(x0);
    }

    private double target[];
    private RealMatrix weightMatrix;
    private MultivariateVectorFunction model;
}
