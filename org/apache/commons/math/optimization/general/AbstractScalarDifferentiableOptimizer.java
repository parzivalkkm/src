// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractScalarDifferentiableOptimizer.java

package org.apache.commons.math.optimization.general;

import org.apache.commons.math.*;
import org.apache.commons.math.analysis.DifferentiableMultivariateRealFunction;
import org.apache.commons.math.analysis.MultivariateVectorialFunction;
import org.apache.commons.math.optimization.*;

public abstract class AbstractScalarDifferentiableOptimizer
    implements DifferentiableMultivariateRealOptimizer
{

    protected AbstractScalarDifferentiableOptimizer()
    {
        setConvergenceChecker(new SimpleScalarValueChecker());
        setMaxIterations(100);
        setMaxEvaluations(0x7fffffff);
    }

    public void setMaxIterations(int maxIterations)
    {
        this.maxIterations = maxIterations;
    }

    public int getMaxIterations()
    {
        return maxIterations;
    }

    public int getIterations()
    {
        return iterations;
    }

    public void setMaxEvaluations(int maxEvaluations)
    {
        this.maxEvaluations = maxEvaluations;
    }

    public int getMaxEvaluations()
    {
        return maxEvaluations;
    }

    public int getEvaluations()
    {
        return evaluations;
    }

    public int getGradientEvaluations()
    {
        return gradientEvaluations;
    }

    public void setConvergenceChecker(RealConvergenceChecker convergenceChecker)
    {
        checker = convergenceChecker;
    }

    public RealConvergenceChecker getConvergenceChecker()
    {
        return checker;
    }

    protected void incrementIterationsCounter()
        throws OptimizationException
    {
        if(++iterations > maxIterations)
            throw new OptimizationException(new MaxIterationsExceededException(maxIterations));
        else
            return;
    }

    protected double[] computeObjectiveGradient(double evaluationPoint[])
        throws FunctionEvaluationException
    {
        gradientEvaluations++;
        return gradient.value(evaluationPoint);
    }

    protected double computeObjectiveValue(double evaluationPoint[])
        throws FunctionEvaluationException
    {
        if(++evaluations > maxEvaluations)
            throw new FunctionEvaluationException(new MaxEvaluationsExceededException(maxEvaluations), evaluationPoint);
        else
            return function.value(evaluationPoint);
    }

    public RealPointValuePair optimize(DifferentiableMultivariateRealFunction f, GoalType goalType, double startPoint[])
        throws FunctionEvaluationException, OptimizationException, IllegalArgumentException
    {
        iterations = 0;
        evaluations = 0;
        gradientEvaluations = 0;
        function = f;
        gradient = f.gradient();
        goal = goalType;
        point = (double[])startPoint.clone();
        return doOptimize();
    }

    protected abstract RealPointValuePair doOptimize()
        throws FunctionEvaluationException, OptimizationException, IllegalArgumentException;

    public static final int DEFAULT_MAX_ITERATIONS = 100;
    protected RealConvergenceChecker checker;
    protected GoalType goal;
    protected double point[];
    private int maxIterations;
    private int iterations;
    private int maxEvaluations;
    private int evaluations;
    private int gradientEvaluations;
    private DifferentiableMultivariateRealFunction function;
    private MultivariateVectorialFunction gradient;
}
