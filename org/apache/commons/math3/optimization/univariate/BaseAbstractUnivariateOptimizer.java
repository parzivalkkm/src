// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseAbstractUnivariateOptimizer.java

package org.apache.commons.math3.optimization.univariate;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.optimization.ConvergenceChecker;
import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.optimization.univariate:
//            UnivariateOptimizer, UnivariatePointValuePair

/**
 * @deprecated Class BaseAbstractUnivariateOptimizer is deprecated
 */

public abstract class BaseAbstractUnivariateOptimizer
    implements UnivariateOptimizer
{

    protected BaseAbstractUnivariateOptimizer(ConvergenceChecker checker)
    {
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

    public GoalType getGoalType()
    {
        return goal;
    }

    public double getMin()
    {
        return searchMin;
    }

    public double getMax()
    {
        return searchMax;
    }

    public double getStartValue()
    {
        return searchStart;
    }

    protected double computeObjectiveValue(double point)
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

    public UnivariatePointValuePair optimize(int maxEval, UnivariateFunction f, GoalType goalType, double min, double max, 
            double startValue)
    {
        if(f == null)
            throw new NullArgumentException();
        if(goalType == null)
        {
            throw new NullArgumentException();
        } else
        {
            searchMin = min;
            searchMax = max;
            searchStart = startValue;
            goal = goalType;
            function = f;
            evaluations.setMaximalCount(maxEval);
            evaluations.resetCount();
            return doOptimize();
        }
    }

    public UnivariatePointValuePair optimize(int maxEval, UnivariateFunction f, GoalType goalType, double min, double max)
    {
        return optimize(maxEval, f, goalType, min, max, min + 0.5D * (max - min));
    }

    public ConvergenceChecker getConvergenceChecker()
    {
        return checker;
    }

    protected abstract UnivariatePointValuePair doOptimize();

    private final ConvergenceChecker checker;
    private final Incrementor evaluations = new Incrementor();
    private GoalType goal;
    private double searchMin;
    private double searchMax;
    private double searchStart;
    private UnivariateFunction function;
}
