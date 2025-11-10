// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractLinearOptimizer.java

package org.apache.commons.math3.optimization.linear;

import java.util.Collection;
import java.util.Collections;
import org.apache.commons.math3.exception.MathIllegalStateException;
import org.apache.commons.math3.exception.MaxCountExceededException;
import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.optimization.PointValuePair;

// Referenced classes of package org.apache.commons.math3.optimization.linear:
//            LinearOptimizer, LinearObjectiveFunction

/**
 * @deprecated Class AbstractLinearOptimizer is deprecated
 */

public abstract class AbstractLinearOptimizer
    implements LinearOptimizer
{

    protected AbstractLinearOptimizer()
    {
        setMaxIterations(100);
    }

    protected boolean restrictToNonNegative()
    {
        return nonNegative;
    }

    protected GoalType getGoalType()
    {
        return goal;
    }

    protected LinearObjectiveFunction getFunction()
    {
        return function;
    }

    protected Collection getConstraints()
    {
        return Collections.unmodifiableCollection(linearConstraints);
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
        throws MaxCountExceededException
    {
        if(++iterations > maxIterations)
            throw new MaxCountExceededException(Integer.valueOf(maxIterations));
        else
            return;
    }

    public PointValuePair optimize(LinearObjectiveFunction f, Collection constraints, GoalType goalType, boolean restrictToNonNegative)
        throws MathIllegalStateException
    {
        function = f;
        linearConstraints = constraints;
        goal = goalType;
        nonNegative = restrictToNonNegative;
        iterations = 0;
        return doOptimize();
    }

    protected abstract PointValuePair doOptimize()
        throws MathIllegalStateException;

    public static final int DEFAULT_MAX_ITERATIONS = 100;
    private LinearObjectiveFunction function;
    private Collection linearConstraints;
    private GoalType goal;
    private boolean nonNegative;
    private int maxIterations;
    private int iterations;
}
