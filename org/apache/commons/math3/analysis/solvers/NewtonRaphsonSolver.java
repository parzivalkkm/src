// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NewtonRaphsonSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.exception.MathIllegalArgumentException;
import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            AbstractUnivariateDifferentiableSolver, UnivariateSolverUtils

public class NewtonRaphsonSolver extends AbstractUnivariateDifferentiableSolver
{

    public NewtonRaphsonSolver()
    {
        this(9.9999999999999995E-007D);
    }

    public NewtonRaphsonSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
    }

    public double solve(int maxEval, UnivariateDifferentiableFunction f, double min, double max)
        throws TooManyEvaluationsException
    {
        return super.solve(maxEval, f, UnivariateSolverUtils.midpoint(min, max));
    }

    protected double doSolve()
        throws TooManyEvaluationsException
    {
        double startValue = getStartValue();
        double absoluteAccuracy = getAbsoluteAccuracy();
        double x0 = startValue;
        do
        {
            DerivativeStructure y0 = computeObjectiveValueAndDerivative(x0);
            double x1 = x0 - y0.getValue() / y0.getPartialDerivative(new int[] {
                1
            });
            if(FastMath.abs(x1 - x0) <= absoluteAccuracy)
                return x1;
            x0 = x1;
        } while(true);
    }

    public volatile double solve(int x0, UnivariateFunction x1, double x2, double x3)
        throws MathIllegalArgumentException, TooManyEvaluationsException
    {
        return solve(x0, (UnivariateDifferentiableFunction)x1, x2, x3);
    }

    private static final double DEFAULT_ABSOLUTE_ACCURACY = 9.9999999999999995E-007D;
}
