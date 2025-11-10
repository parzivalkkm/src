// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SecantSolver.java

package org.apache.commons.math.analysis.solvers;

import org.apache.commons.math.*;
import org.apache.commons.math.analysis.UnivariateRealFunction;

// Referenced classes of package org.apache.commons.math.analysis.solvers:
//            UnivariateRealSolverImpl

public class SecantSolver extends UnivariateRealSolverImpl
{

    /**
     * @deprecated Method SecantSolver is deprecated
     */

    public SecantSolver(UnivariateRealFunction f)
    {
        super(f, 100, 9.9999999999999995E-007D);
    }

    public SecantSolver()
    {
        super(100, 9.9999999999999995E-007D);
    }

    /**
     * @deprecated Method solve is deprecated
     */

    public double solve(double min, double max)
        throws ConvergenceException, FunctionEvaluationException
    {
        return solve(f, min, max);
    }

    /**
     * @deprecated Method solve is deprecated
     */

    public double solve(double min, double max, double initial)
        throws ConvergenceException, FunctionEvaluationException
    {
        return solve(f, min, max, initial);
    }

    public double solve(UnivariateRealFunction f, double min, double max, double initial)
        throws MaxIterationsExceededException, FunctionEvaluationException
    {
        return solve(f, min, max);
    }

    public double solve(UnivariateRealFunction f, double min, double max)
        throws MaxIterationsExceededException, FunctionEvaluationException
    {
        clearResult();
        verifyInterval(min, max);
        double x0 = min;
        double x1 = max;
        double y0 = f.value(x0);
        double y1 = f.value(x1);
        if(y0 * y1 >= 0.0D)
            throw MathRuntimeException.createIllegalArgumentException("function values at endpoints do not have different signs, endpoints: [{0}, {1}], values: [{2}, {3}]", new Object[] {
                Double.valueOf(min), Double.valueOf(max), Double.valueOf(y0), Double.valueOf(y1)
            });
        double x2 = x0;
        double y2 = y0;
        double oldDelta = x2 - x1;
        for(int i = 0; i < maximalIterationCount; i++)
        {
            if(Math.abs(y2) < Math.abs(y1))
            {
                x0 = x1;
                x1 = x2;
                x2 = x0;
                y0 = y1;
                y1 = y2;
                y2 = y0;
            }
            if(Math.abs(y1) <= functionValueAccuracy)
            {
                setResult(x1, i);
                return result;
            }
            if(Math.abs(oldDelta) < Math.max(relativeAccuracy * Math.abs(x1), absoluteAccuracy))
            {
                setResult(x1, i);
                return result;
            }
            double delta;
            if(Math.abs(y1) > Math.abs(y0))
            {
                delta = 0.5D * oldDelta;
            } else
            {
                delta = (x0 - x1) / (1.0D - y0 / y1);
                if(delta / oldDelta > 1.0D)
                    delta = 0.5D * oldDelta;
            }
            x0 = x1;
            y0 = y1;
            x1 += delta;
            y1 = f.value(x1);
            if((y1 > 0.0D) == (y2 > 0.0D))
            {
                x2 = x0;
                y2 = y0;
            }
            oldDelta = x2 - x1;
        }

        throw new MaxIterationsExceededException(maximalIterationCount);
    }
}
