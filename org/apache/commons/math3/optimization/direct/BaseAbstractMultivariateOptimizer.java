// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseAbstractMultivariateOptimizer.java

package org.apache.commons.math3.optimization.direct;

import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.optimization.*;
import org.apache.commons.math3.util.Incrementor;

/**
 * @deprecated Class BaseAbstractMultivariateOptimizer is deprecated
 */

public abstract class BaseAbstractMultivariateOptimizer
    implements BaseMultivariateOptimizer
{

    /**
     * @deprecated Method BaseAbstractMultivariateOptimizer is deprecated
     */

    protected BaseAbstractMultivariateOptimizer()
    {
        this(((ConvergenceChecker) (new SimpleValueChecker())));
    }

    protected BaseAbstractMultivariateOptimizer(ConvergenceChecker checker)
    {
        evaluations = new Incrementor();
        this.checker = checker;
    }

    public int getMaxEvaluations()
    {
        return evaluations.getMaximalCount();
    }

    public int getEvaluations()
    {
        return evaluations.getCount();
    }

    public ConvergenceChecker getConvergenceChecker()
    {
        return checker;
    }

    protected double computeObjectiveValue(double point[])
    {
        try
        {
            evaluations.incrementCount();
        }
        catch(MaxCountExceededException e)
        {
            throw new TooManyEvaluationsException(e.getMax());
        }
        return function.value(point);
    }

    /**
     * @deprecated Method optimize is deprecated
     */

    public PointValuePair optimize(int maxEval, MultivariateFunction f, GoalType goalType, double startPoint[])
    {
        return optimizeInternal(maxEval, f, goalType, new OptimizationData[] {
            new InitialGuess(startPoint)
        });
    }

    public transient PointValuePair optimize(int maxEval, MultivariateFunction f, GoalType goalType, OptimizationData optData[])
    {
        return optimizeInternal(maxEval, f, goalType, optData);
    }

    /**
     * @deprecated Method optimizeInternal is deprecated
     */

    protected PointValuePair optimizeInternal(int maxEval, MultivariateFunction f, GoalType goalType, double startPoint[])
    {
        return optimizeInternal(maxEval, f, goalType, new OptimizationData[] {
            new InitialGuess(startPoint)
        });
    }

    protected transient PointValuePair optimizeInternal(int maxEval, MultivariateFunction f, GoalType goalType, OptimizationData optData[])
        throws TooManyEvaluationsException
    {
        evaluations.setMaximalCount(maxEval);
        evaluations.resetCount();
        function = f;
        goal = goalType;
        parseOptimizationData(optData);
        checkParameters();
        return doOptimize();
    }

    private transient void parseOptimizationData(OptimizationData optData[])
    {
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            OptimizationData data = arr$[i$];
            if(data instanceof InitialGuess)
            {
                start = ((InitialGuess)data).getInitialGuess();
                continue;
            }
            if(data instanceof SimpleBounds)
            {
                SimpleBounds bounds = (SimpleBounds)data;
                lowerBound = bounds.getLower();
                upperBound = bounds.getUpper();
            }
        }

    }

    public GoalType getGoalType()
    {
        return goal;
    }

    public double[] getStartPoint()
    {
        return start != null ? (double[])start.clone() : null;
    }

    public double[] getLowerBound()
    {
        return lowerBound != null ? (double[])lowerBound.clone() : null;
    }

    public double[] getUpperBound()
    {
        return upperBound != null ? (double[])upperBound.clone() : null;
    }

    protected abstract PointValuePair doOptimize();

    private void checkParameters()
    {
        if(start != null)
        {
            int dim = start.length;
            if(lowerBound != null)
            {
                if(lowerBound.length != dim)
                    throw new DimensionMismatchException(lowerBound.length, dim);
                for(int i = 0; i < dim; i++)
                {
                    double v = start[i];
                    double lo = lowerBound[i];
                    if(v < lo)
                        throw new NumberIsTooSmallException(Double.valueOf(v), Double.valueOf(lo), true);
                }

            }
            if(upperBound != null)
            {
                if(upperBound.length != dim)
                    throw new DimensionMismatchException(upperBound.length, dim);
                for(int i = 0; i < dim; i++)
                {
                    double v = start[i];
                    double hi = upperBound[i];
                    if(v > hi)
                        throw new NumberIsTooLargeException(Double.valueOf(v), Double.valueOf(hi), true);
                }

            }
            if(lowerBound == null)
            {
                lowerBound = new double[dim];
                for(int i = 0; i < dim; i++)
                    lowerBound[i] = (-1.0D / 0.0D);

            }
            if(upperBound == null)
            {
                upperBound = new double[dim];
                for(int i = 0; i < dim; i++)
                    upperBound[i] = (1.0D / 0.0D);

            }
        }
    }

    protected final Incrementor evaluations;
    private ConvergenceChecker checker;
    private GoalType goal;
    private double start[];
    private double lowerBound[];
    private double upperBound[];
    private MultivariateFunction function;
}
