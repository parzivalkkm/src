// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnivariateOptimizer.java

package org.apache.commons.math3.optim.univariate;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.exception.TooManyIterationsException;
import org.apache.commons.math3.optim.*;
import org.apache.commons.math3.optim.nonlinear.scalar.GoalType;

// Referenced classes of package org.apache.commons.math3.optim.univariate:
//            UnivariatePointValuePair, SearchInterval, UnivariateObjectiveFunction

public abstract class UnivariateOptimizer extends BaseOptimizer
{

    protected UnivariateOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    public transient UnivariatePointValuePair optimize(OptimizationData optData[])
        throws TooManyEvaluationsException
    {
        return (UnivariatePointValuePair)super.optimize(optData);
    }

    public GoalType getGoalType()
    {
        return goal;
    }

    protected transient void parseOptimizationData(OptimizationData optData[])
    {
        super.parseOptimizationData(optData);
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            OptimizationData data = arr$[i$];
            if(data instanceof SearchInterval)
            {
                SearchInterval interval = (SearchInterval)data;
                min = interval.getMin();
                max = interval.getMax();
                start = interval.getStartValue();
                continue;
            }
            if(data instanceof UnivariateObjectiveFunction)
            {
                function = ((UnivariateObjectiveFunction)data).getObjectiveFunction();
                continue;
            }
            if(data instanceof GoalType)
                goal = (GoalType)data;
        }

    }

    public double getStartValue()
    {
        return start;
    }

    public double getMin()
    {
        return min;
    }

    public double getMax()
    {
        return max;
    }

    protected double computeObjectiveValue(double x)
    {
        super.incrementEvaluationCount();
        return function.value(x);
    }

    public volatile Object optimize(OptimizationData x0[])
        throws TooManyEvaluationsException, TooManyIterationsException
    {
        return optimize(x0);
    }

    private UnivariateFunction function;
    private GoalType goal;
    private double start;
    private double min;
    private double max;
}
