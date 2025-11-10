// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewtonSolver.java

package org.apache.commons.math.analysis.solvers;

import org.apache.commons.math.*;
import org.apache.commons.math.analysis.DifferentiableUnivariateRealFunction;
import org.apache.commons.math.analysis.UnivariateRealFunction;

// Referenced classes of package org.apache.commons.math.analysis.solvers:
//            UnivariateRealSolverImpl, UnivariateRealSolverUtils

public class NewtonSolver extends UnivariateRealSolverImpl
{

    /**
     * @deprecated Method NewtonSolver is deprecated
     */

    public NewtonSolver(DifferentiableUnivariateRealFunction f)
    {
        super(f, 100, 9.9999999999999995E-007D);
    }

    public NewtonSolver()
    {
        super(100, 9.9999999999999995E-007D);
    }

    /**
     * @deprecated Method solve is deprecated
     */

    public double solve(double min, double max)
        throws MaxIterationsExceededException, FunctionEvaluationException
    {
        return solve(f, min, max);
    }

    /**
     * @deprecated Method solve is deprecated
     */

    public double solve(double min, double max, double startValue)
        throws MaxIterationsExceededException, FunctionEvaluationException
    {
        return solve(f, min, max, startValue);
    }

    public double solve(UnivariateRealFunction f, double min, double max)
        throws MaxIterationsExceededException, FunctionEvaluationException
    {
        return solve(f, min, max, UnivariateRealSolverUtils.midpoint(min, max));
    }

    public double solve(UnivariateRealFunction f, double min, double max, double startValue)
        throws MaxIterationsExceededException, FunctionEvaluationException
    {
        UnivariateRealFunction derivative;
        double x0;
        int i;
        derivative = ((DifferentiableUnivariateRealFunction)f).derivative();
        clearResult();
        verifySequence(min, startValue, max);
        x0 = startValue;
        i = 0;
_L1:
        double x1;
        if(i >= maximalIterationCount)
            break MISSING_BLOCK_LABEL_100;
        x1 = x0 - f.value(x0) / derivative.value(x0);
        if(Math.abs(x1 - x0) <= absoluteAccuracy)
        {
            setResult(x1, i);
            return x1;
        }
        x0 = x1;
        i++;
          goto _L1
        throw new MaxIterationsExceededException(maximalIterationCount);
        ClassCastException cce;
        cce;
        throw MathRuntimeException.createIllegalArgumentException("function is not differentiable", new Object[0]);
    }
}
