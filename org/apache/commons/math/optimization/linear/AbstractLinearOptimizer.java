// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractLinearOptimizer.java

package org.apache.commons.math.optimization.linear;

import java.util.Collection;
import org.apache.commons.math.MaxIterationsExceededException;
import org.apache.commons.math.optimization.*;

// Referenced classes of package org.apache.commons.math.optimization.linear:
//            LinearOptimizer, LinearObjectiveFunction

public abstract class AbstractLinearOptimizer
    implements LinearOptimizer
{

    protected AbstractLinearOptimizer()
    {
        setMaxIterations(100);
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

    protected void incrementIterationsCounter()
        throws OptimizationException
    {
        if(++iterations > maxIterations)
            throw new OptimizationException(new MaxIterationsExceededException(maxIterations));
        else
            return;
    }

    public RealPointValuePair optimize(LinearObjectiveFunction f, Collection constraints, GoalType goalType, boolean restrictToNonNegative)
        throws OptimizationException
    {
        function = f;
        linearConstraints = constraints;
        goal = goalType;
        nonNegative = restrictToNonNegative;
        iterations = 0;
        return doOptimize();
    }

    protected abstract RealPointValuePair doOptimize()
        throws OptimizationException;

    public static final int DEFAULT_MAX_ITERATIONS = 100;
    protected LinearObjectiveFunction function;
    protected Collection linearConstraints;
    protected GoalType goal;
    protected boolean nonNegative;
    private int maxIterations;
    private int iterations;
}
