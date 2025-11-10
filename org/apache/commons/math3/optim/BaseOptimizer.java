// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseOptimizer.java

package org.apache.commons.math3.optim;

import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.exception.TooManyIterationsException;
import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.optim:
//            MaxEval, MaxIter, ConvergenceChecker, OptimizationData

public abstract class BaseOptimizer
{
    private static class MaxIterCallback
        implements org.apache.commons.math3.util.Incrementor.MaxCountExceededCallback
    {

        public void trigger(int max)
        {
            throw new TooManyIterationsException(Integer.valueOf(max));
        }

        private MaxIterCallback()
        {
        }

    }

    private static class MaxEvalCallback
        implements org.apache.commons.math3.util.Incrementor.MaxCountExceededCallback
    {

        public void trigger(int max)
        {
            throw new TooManyEvaluationsException(Integer.valueOf(max));
        }

        private MaxEvalCallback()
        {
        }

    }


    protected BaseOptimizer(ConvergenceChecker checker)
    {
        this(checker, 0, 0x7fffffff);
    }

    protected BaseOptimizer(ConvergenceChecker checker, int maxEval, int maxIter)
    {
        this.checker = checker;
        evaluations = new Incrementor(maxEval, new MaxEvalCallback());
        iterations = new Incrementor(maxIter, new MaxIterCallback());
    }

    public int getMaxEvaluations()
    {
        return evaluations.getMaximalCount();
    }

    public int getEvaluations()
    {
        return evaluations.getCount();
    }

    public int getMaxIterations()
    {
        return iterations.getMaximalCount();
    }

    public int getIterations()
    {
        return iterations.getCount();
    }

    public ConvergenceChecker getConvergenceChecker()
    {
        return checker;
    }

    public transient Object optimize(OptimizationData optData[])
        throws TooManyEvaluationsException, TooManyIterationsException
    {
        parseOptimizationData(optData);
        evaluations.resetCount();
        iterations.resetCount();
        return doOptimize();
    }

    public Object optimize()
        throws TooManyEvaluationsException, TooManyIterationsException
    {
        evaluations.resetCount();
        iterations.resetCount();
        return doOptimize();
    }

    protected abstract Object doOptimize();

    protected void incrementEvaluationCount()
        throws TooManyEvaluationsException
    {
        evaluations.incrementCount();
    }

    protected void incrementIterationCount()
        throws TooManyIterationsException
    {
        iterations.incrementCount();
    }

    protected transient void parseOptimizationData(OptimizationData optData[])
    {
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            OptimizationData data = arr$[i$];
            if(data instanceof MaxEval)
            {
                evaluations.setMaximalCount(((MaxEval)data).getMaxEval());
                continue;
            }
            if(data instanceof MaxIter)
                iterations.setMaximalCount(((MaxIter)data).getMaxIter());
        }

    }

    protected final Incrementor evaluations;
    protected final Incrementor iterations;
    private final ConvergenceChecker checker;
}
