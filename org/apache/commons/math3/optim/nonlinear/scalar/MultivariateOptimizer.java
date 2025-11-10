// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateOptimizer.java

package org.apache.commons.math3.optim.nonlinear.scalar;

import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.optim.*;

// Referenced classes of package org.apache.commons.math3.optim.nonlinear.scalar:
//            GoalType, ObjectiveFunction

public abstract class MultivariateOptimizer extends BaseMultivariateOptimizer
{

    protected MultivariateOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    public transient PointValuePair optimize(OptimizationData optData[])
        throws TooManyEvaluationsException
    {
        return (PointValuePair)super.optimize(optData);
    }

    protected transient void parseOptimizationData(OptimizationData optData[])
    {
        super.parseOptimizationData(optData);
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            OptimizationData data = arr$[i$];
            if(data instanceof GoalType)
            {
                goal = (GoalType)data;
                continue;
            }
            if(data instanceof ObjectiveFunction)
                function = ((ObjectiveFunction)data).getObjectiveFunction();
        }

    }

    public GoalType getGoalType()
    {
        return goal;
    }

    public double computeObjectiveValue(double params[])
    {
        super.incrementEvaluationCount();
        return function.value(params);
    }

    public volatile Object optimize(OptimizationData x0[])
    {
        return optimize(x0);
    }

    private MultivariateFunction function;
    private GoalType goal;
}
