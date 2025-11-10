// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractScalarDifferentiableOptimizer.java

package org.apache.commons.math3.optimization.general;

import org.apache.commons.math3.analysis.*;
import org.apache.commons.math3.analysis.differentiation.MultivariateDifferentiableFunction;
import org.apache.commons.math3.optimization.*;
import org.apache.commons.math3.optimization.direct.BaseAbstractMultivariateOptimizer;

/**
 * @deprecated Class AbstractScalarDifferentiableOptimizer is deprecated
 */

public abstract class AbstractScalarDifferentiableOptimizer extends BaseAbstractMultivariateOptimizer
    implements DifferentiableMultivariateOptimizer
{

    /**
     * @deprecated Method AbstractScalarDifferentiableOptimizer is deprecated
     */

    protected AbstractScalarDifferentiableOptimizer()
    {
    }

    protected AbstractScalarDifferentiableOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    protected double[] computeObjectiveGradient(double evaluationPoint[])
    {
        return gradient.value(evaluationPoint);
    }

    protected PointValuePair optimizeInternal(int maxEval, DifferentiableMultivariateFunction f, GoalType goalType, double startPoint[])
    {
        gradient = f.gradient();
        return super.optimizeInternal(maxEval, f, goalType, startPoint);
    }

    public PointValuePair optimize(int maxEval, MultivariateDifferentiableFunction f, GoalType goalType, double startPoint[])
    {
        return optimizeInternal(maxEval, FunctionUtils.toDifferentiableMultivariateFunction(f), goalType, startPoint);
    }

    protected volatile PointValuePair optimizeInternal(int x0, MultivariateFunction x1, GoalType x2, double x3[])
    {
        return optimizeInternal(x0, (DifferentiableMultivariateFunction)x1, x2, x3);
    }

    private MultivariateVectorFunction gradient;
}
