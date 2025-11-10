// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseAbstractMultivariateSimpleBoundsOptimizer.java

package org.apache.commons.math3.optimization.direct;

import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.optimization.*;

// Referenced classes of package org.apache.commons.math3.optimization.direct:
//            BaseAbstractMultivariateOptimizer

/**
 * @deprecated Class BaseAbstractMultivariateSimpleBoundsOptimizer is deprecated
 */

public abstract class BaseAbstractMultivariateSimpleBoundsOptimizer extends BaseAbstractMultivariateOptimizer
    implements BaseMultivariateOptimizer, BaseMultivariateSimpleBoundsOptimizer
{

    /**
     * @deprecated Method BaseAbstractMultivariateSimpleBoundsOptimizer is deprecated
     */

    protected BaseAbstractMultivariateSimpleBoundsOptimizer()
    {
    }

    protected BaseAbstractMultivariateSimpleBoundsOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    public PointValuePair optimize(int maxEval, MultivariateFunction f, GoalType goalType, double startPoint[])
    {
        return super.optimizeInternal(maxEval, f, goalType, new OptimizationData[] {
            new InitialGuess(startPoint)
        });
    }

    public PointValuePair optimize(int maxEval, MultivariateFunction f, GoalType goalType, double startPoint[], double lower[], double upper[])
    {
        return super.optimizeInternal(maxEval, f, goalType, new OptimizationData[] {
            new InitialGuess(startPoint), new SimpleBounds(lower, upper)
        });
    }
}
