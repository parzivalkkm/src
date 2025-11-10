// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractDifferentiableOptimizer.java

package org.apache.commons.math3.optimization.general;

import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.analysis.differentiation.GradientFunction;
import org.apache.commons.math3.analysis.differentiation.MultivariateDifferentiableFunction;
import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.optimization.*;
import org.apache.commons.math3.optimization.direct.BaseAbstractMultivariateOptimizer;

/**
 * @deprecated Class AbstractDifferentiableOptimizer is deprecated
 */

public abstract class AbstractDifferentiableOptimizer extends BaseAbstractMultivariateOptimizer
{

    protected AbstractDifferentiableOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    protected double[] computeObjectiveGradient(double evaluationPoint[])
    {
        return gradient.value(evaluationPoint);
    }

    /**
     * @deprecated Method optimizeInternal is deprecated
     */

    protected PointValuePair optimizeInternal(int maxEval, MultivariateDifferentiableFunction f, GoalType goalType, double startPoint[])
    {
        return optimizeInternal(maxEval, f, goalType, new OptimizationData[] {
            new InitialGuess(startPoint)
        });
    }

    protected transient PointValuePair optimizeInternal(int maxEval, MultivariateDifferentiableFunction f, GoalType goalType, OptimizationData optData[])
    {
        gradient = new GradientFunction(f);
        return super.optimizeInternal(maxEval, f, goalType, optData);
    }

    protected volatile PointValuePair optimizeInternal(int x0, MultivariateFunction x1, GoalType x2, OptimizationData x3[])
        throws TooManyEvaluationsException
    {
        return optimizeInternal(x0, (MultivariateDifferentiableFunction)x1, x2, x3);
    }

    protected volatile PointValuePair optimizeInternal(int x0, MultivariateFunction x1, GoalType x2, double x3[])
    {
        return optimizeInternal(x0, (MultivariateDifferentiableFunction)x1, x2, x3);
    }

    private MultivariateVectorFunction gradient;
}
