// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MullerSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            AbstractUnivariateSolver

public class MullerSolver extends AbstractUnivariateSolver
{

    public MullerSolver()
    {
        this(9.9999999999999995E-007D);
    }

    public MullerSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
    }

    public MullerSolver(double relativeAccuracy, double absoluteAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy);
    }

    protected double doSolve()
        throws TooManyEvaluationsException, NumberIsTooLargeException, NoBracketingException
    {
        double min = getMin();
        double max = getMax();
        double initial = getStartValue();
        double functionValueAccuracy = getFunctionValueAccuracy();
        verifySequence(min, initial, max);
        double fMin = computeObjectiveValue(min);
        if(FastMath.abs(fMin) < functionValueAccuracy)
            return min;
        double fMax = computeObjectiveValue(max);
        if(FastMath.abs(fMax) < functionValueAccuracy)
            return max;
        double fInitial = computeObjectiveValue(initial);
        if(FastMath.abs(fInitial) < functionValueAccuracy)
            return initial;
        verifyBracketing(min, max);
        if(isBracketing(min, initial))
            return solve(min, initial, fMin, fInitial);
        else
            return solve(initial, max, fInitial, fMax);
    }

    private double solve(double min, double max, double fMin, double fMax)
        throws TooManyEvaluationsException
    {
        double relativeAccuracy = getRelativeAccuracy();
        double absoluteAccuracy = getAbsoluteAccuracy();
        double functionValueAccuracy = getFunctionValueAccuracy();
        double x0 = min;
        double y0 = fMin;
        double x2 = max;
        double y2 = fMax;
        double x1 = 0.5D * (x0 + x2);
        double y1 = computeObjectiveValue(x1);
        double oldx = (1.0D / 0.0D);
        do
        {
            double d01 = (y1 - y0) / (x1 - x0);
            double d12 = (y2 - y1) / (x2 - x1);
            double d012 = (d12 - d01) / (x2 - x0);
            double c1 = d01 + (x1 - x0) * d012;
            double delta = c1 * c1 - 4D * y1 * d012;
            double xplus = x1 + (-2D * y1) / (c1 + FastMath.sqrt(delta));
            double xminus = x1 + (-2D * y1) / (c1 - FastMath.sqrt(delta));
            double x = isSequence(x0, xplus, x2) ? xplus : xminus;
            double y = computeObjectiveValue(x);
            double tolerance = FastMath.max(relativeAccuracy * FastMath.abs(x), absoluteAccuracy);
            if(FastMath.abs(x - oldx) <= tolerance || FastMath.abs(y) <= functionValueAccuracy)
                return x;
            boolean bisect = x < x1 && x1 - x0 > 0.94999999999999996D * (x2 - x0) || x > x1 && x2 - x1 > 0.94999999999999996D * (x2 - x0) || x == x1;
            if(!bisect)
            {
                x0 = x >= x1 ? x1 : x0;
                y0 = x >= x1 ? y1 : y0;
                x2 = x <= x1 ? x1 : x2;
                y2 = x <= x1 ? y1 : y2;
                x1 = x;
                y1 = y;
                oldx = x;
            } else
            {
                double xm = 0.5D * (x0 + x2);
                double ym = computeObjectiveValue(xm);
                if(FastMath.signum(y0) + FastMath.signum(ym) == 0.0D)
                {
                    x2 = xm;
                    y2 = ym;
                } else
                {
                    x0 = xm;
                    y0 = ym;
                }
                x1 = 0.5D * (x0 + x2);
                y1 = computeObjectiveValue(x1);
                oldx = (1.0D / 0.0D);
            }
        } while(true);
    }

    private static final double DEFAULT_ABSOLUTE_ACCURACY = 9.9999999999999995E-007D;
}
