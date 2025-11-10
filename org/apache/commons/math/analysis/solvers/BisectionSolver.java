// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BisectionSolver.java

package org.apache.commons.math.analysis.solvers;

import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.MaxIterationsExceededException;
import org.apache.commons.math.analysis.UnivariateRealFunction;

// Referenced classes of package org.apache.commons.math.analysis.solvers:
//            UnivariateRealSolverImpl, UnivariateRealSolverUtils

public class BisectionSolver extends UnivariateRealSolverImpl
{

    /**
     * @deprecated Method BisectionSolver is deprecated
     */

    public BisectionSolver(UnivariateRealFunction f)
    {
        super(f, 100, 9.9999999999999995E-007D);
    }

    public BisectionSolver()
    {
        super(100, 9.9999999999999995E-007D);
    }

    /**
     * @deprecated Method solve is deprecated
     */

    public double solve(double min, double max, double initial)
        throws MaxIterationsExceededException, FunctionEvaluationException
    {
        return solve(f, min, max);
    }

    /**
     * @deprecated Method solve is deprecated
     */

    public double solve(double min, double max)
        throws MaxIterationsExceededException, FunctionEvaluationException
    {
        return solve(f, min, max);
    }

    public double solve(UnivariateRealFunction f, double min, double max, double initial)
        throws MaxIterationsExceededException, FunctionEvaluationException
    {
        return solve(min, max);
    }

    public double solve(UnivariateRealFunction f, double min, double max)
        throws MaxIterationsExceededException, FunctionEvaluationException
    {
        clearResult();
        verifyInterval(min, max);
        for(int i = 0; i < maximalIterationCount; i++)
        {
            double m = UnivariateRealSolverUtils.midpoint(min, max);
            double fmin = f.value(min);
            double fm = f.value(m);
            if(fm * fmin > 0.0D)
                min = m;
            else
                max = m;
            if(Math.abs(max - min) <= absoluteAccuracy)
            {
                m = UnivariateRealSolverUtils.midpoint(min, max);
                setResult(m, i);
                return m;
            }
        }

        throw new MaxIterationsExceededException(maximalIterationCount);
    }
}
