// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RiddersSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.exception.NoBracketingException;
import org.apache.commons.math3.exception.TooManyEvaluationsException;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            AbstractUnivariateSolver

public class RiddersSolver extends AbstractUnivariateSolver
{

    public RiddersSolver()
    {
        this(9.9999999999999995E-007D);
    }

    public RiddersSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
    }

    public RiddersSolver(double relativeAccuracy, double absoluteAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy);
    }

    protected double doSolve()
        throws TooManyEvaluationsException, NoBracketingException
    {
        double min = getMin();
        double max = getMax();
        double x1 = min;
        double y1 = computeObjectiveValue(x1);
        double x2 = max;
        double y2 = computeObjectiveValue(x2);
        if(y1 == 0.0D)
            return min;
        if(y2 == 0.0D)
            return max;
        verifyBracketing(min, max);
        double absoluteAccuracy = getAbsoluteAccuracy();
        double functionValueAccuracy = getFunctionValueAccuracy();
        double relativeAccuracy = getRelativeAccuracy();
        double oldx = (1.0D / 0.0D);
        do
        {
            double x3 = 0.5D * (x1 + x2);
            double y3 = computeObjectiveValue(x3);
            if(FastMath.abs(y3) <= functionValueAccuracy)
                return x3;
            double delta = 1.0D - (y1 * y2) / (y3 * y3);
            double correction = (FastMath.signum(y2) * FastMath.signum(y3) * (x3 - x1)) / FastMath.sqrt(delta);
            double x = x3 - correction;
            double y = computeObjectiveValue(x);
            double tolerance = FastMath.max(relativeAccuracy * FastMath.abs(x), absoluteAccuracy);
            if(FastMath.abs(x - oldx) <= tolerance)
                return x;
            if(FastMath.abs(y) <= functionValueAccuracy)
                return x;
            if(correction > 0.0D)
            {
                if(FastMath.signum(y1) + FastMath.signum(y) == 0.0D)
                {
                    x2 = x;
                    y2 = y;
                } else
                {
                    x1 = x;
                    x2 = x3;
                    y1 = y;
                    y2 = y3;
                }
            } else
            if(FastMath.signum(y2) + FastMath.signum(y) == 0.0D)
            {
                x1 = x;
                y1 = y;
            } else
            {
                x1 = x3;
                x2 = x;
                y1 = y3;
                y2 = y;
            }
            oldx = x;
        } while(true);
    }

    private static final double DEFAULT_ABSOLUTE_ACCURACY = 9.9999999999999995E-007D;
}
