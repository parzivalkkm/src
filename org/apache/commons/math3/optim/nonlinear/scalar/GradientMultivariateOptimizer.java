// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GradientMultivariateOptimizer.java

package org.apache.commons.math3.optim.nonlinear.scalar;

import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.optim.*;

// Referenced classes of package org.apache.commons.math3.optim.nonlinear.scalar:
//            MultivariateOptimizer, ObjectiveFunctionGradient

public abstract class GradientMultivariateOptimizer extends MultivariateOptimizer
{

    protected GradientMultivariateOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    protected double[] computeObjectiveGradient(double params[])
    {
        return gradient.value(params);
    }

    public transient PointValuePair optimize(OptimizationData optData[])
        throws TooManyEvaluationsException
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
            if(data instanceof ObjectiveFunctionGradient)
            {
                gradient = ((ObjectiveFunctionGradient)data).getObjectiveFunctionGradient();
                break;
            }
            i$++;
        } while(true);
    }

    public volatile Object optimize(OptimizationData x0[])
    {
        return optimize(x0);
    }

    private MultivariateVectorFunction gradient;
}
