// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SecantSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.exception.NoBracketingException;
import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            AbstractUnivariateSolver

public class SecantSolver extends AbstractUnivariateSolver
{

    public SecantSolver()
    {
        super(9.9999999999999995E-007D);
    }

    public SecantSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
    }

    public SecantSolver(double relativeAccuracy, double absoluteAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy);
    }

    protected final double doSolve()
        throws TooManyEvaluationsException, NoBracketingException
    {
        double x0 = getMin();
        double x1 = getMax();
        double f0 = computeObjectiveValue(x0);
        double f1 = computeObjectiveValue(x1);
        if(f0 == 0.0D)
            return x0;
        if(f1 == 0.0D)
            return x1;
        verifyBracketing(x0, x1);
        double ftol = getFunctionValueAccuracy();
        double atol = getAbsoluteAccuracy();
        double rtol = getRelativeAccuracy();
        do
        {
            double x = x1 - (f1 * (x1 - x0)) / (f1 - f0);
            double fx = computeObjectiveValue(x);
            if(fx == 0.0D)
                return x;
            x0 = x1;
            f0 = f1;
            x1 = x;
            f1 = fx;
            if(FastMath.abs(f1) <= ftol)
                return x1;
        } while(FastMath.abs(x1 - x0) >= FastMath.max(rtol * FastMath.abs(x1), atol));
        return x1;
    }

    protected static final double DEFAULT_ABSOLUTE_ACCURACY = 9.9999999999999995E-007D;
}
