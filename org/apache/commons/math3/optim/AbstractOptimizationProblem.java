// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AbstractOptimizationProblem.java

package org.apache.commons.math3.optim;

import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.exception.TooManyIterationsException;
import org.apache.commons.math3.util.Incrementor;

// Referenced classes of package org.apache.commons.math3.optim:
//            OptimizationProblem, ConvergenceChecker

public abstract class AbstractOptimizationProblem
    implements OptimizationProblem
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


    protected AbstractOptimizationProblem(int maxEvaluations, int maxIterations, ConvergenceChecker checker)
    {
        this.maxEvaluations = maxEvaluations;
        this.maxIterations = maxIterations;
        this.checker = checker;
    }

    public Incrementor getEvaluationCounter()
    {
        return new Incrementor(maxEvaluations, MAX_EVAL_CALLBACK);
    }

    public Incrementor getIterationCounter()
    {
        return new Incrementor(maxIterations, MAX_ITER_CALLBACK);
    }

    public ConvergenceChecker getConvergenceChecker()
    {
        return checker;
    }

    private static final MaxEvalCallback MAX_EVAL_CALLBACK = new MaxEvalCallback();
    private static final MaxIterCallback MAX_ITER_CALLBACK = new MaxIterCallback();
    private final int maxEvaluations;
    private final int maxIterations;
    private final ConvergenceChecker checker;

}
