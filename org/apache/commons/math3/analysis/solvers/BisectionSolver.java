// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BisectionSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            AbstractUnivariateSolver, UnivariateSolverUtils

public class BisectionSolver extends AbstractUnivariateSolver
{

    public BisectionSolver()
    {
        this(9.9999999999999995E-007D);
    }

    public BisectionSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
    }

    public BisectionSolver(double relativeAccuracy, double absoluteAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy);
    }

    protected double doSolve()
        throws TooManyEvaluationsException
    {
        double min = getMin();
        double max = getMax();
        verifyInterval(min, max);
        double absoluteAccuracy = getAbsoluteAccuracy();
        double m;
        do
        {
            m = UnivariateSolverUtils.midpoint(min, max);
            double fmin = computeObjectiveValue(min);
            double fm = computeObjectiveValue(m);
            if(fm * fmin > 0.0D)
                min = m;
            else
                max = m;
        } while(FastMath.abs(max - min) > absoluteAccuracy);
        m = UnivariateSolverUtils.midpoint(min, max);
        return m;
    }

    private static final double DEFAULT_ABSOLUTE_ACCURACY = 9.9999999999999995E-007D;
}
