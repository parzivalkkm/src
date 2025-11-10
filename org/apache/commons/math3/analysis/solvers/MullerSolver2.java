// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MullerSolver2.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            AbstractUnivariateSolver

public class MullerSolver2 extends AbstractUnivariateSolver
{

    public MullerSolver2()
    {
        this(9.9999999999999995E-007D);
    }

    public MullerSolver2(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
    }

    public MullerSolver2(double relativeAccuracy, double absoluteAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy);
    }

    protected double doSolve()
        throws TooManyEvaluationsException, NumberIsTooLargeException, NoBracketingException
    {
        double min = getMin();
        double max = getMax();
        verifyInterval(min, max);
        double relativeAccuracy = getRelativeAccuracy();
        double absoluteAccuracy = getAbsoluteAccuracy();
        double functionValueAccuracy = getFunctionValueAccuracy();
        double x0 = min;
        double y0 = computeObjectiveValue(x0);
        if(FastMath.abs(y0) < functionValueAccuracy)
            return x0;
        double x1 = max;
        double y1 = computeObjectiveValue(x1);
        if(FastMath.abs(y1) < functionValueAccuracy)
            return x1;
        if(y0 * y1 > 0.0D)
            throw new NoBracketingException(x0, x1, y0, y1);
        double x2 = 0.5D * (x0 + x1);
        double y2 = computeObjectiveValue(x2);
        double oldx = (1.0D / 0.0D);
        do
        {
            double q = (x2 - x1) / (x1 - x0);
            double a = q * ((y2 - (1.0D + q) * y1) + q * y0);
            double b = ((2D * q + 1.0D) * y2 - (1.0D + q) * (1.0D + q) * y1) + q * q * y0;
            double c = (1.0D + q) * y2;
            double delta = b * b - 4D * a * c;
            double denominator;
            if(delta >= 0.0D)
            {
                double dplus = b + FastMath.sqrt(delta);
                double dminus = b - FastMath.sqrt(delta);
                denominator = FastMath.abs(dplus) <= FastMath.abs(dminus) ? dminus : dplus;
            } else
            {
                denominator = FastMath.sqrt(b * b - delta);
            }
            double x;
            if(denominator != 0.0D)
            {
                for(x = x2 - (2D * c * (x2 - x1)) / denominator; x == x1 || x == x2; x += absoluteAccuracy);
            } else
            {
                x = min + FastMath.random() * (max - min);
                oldx = (1.0D / 0.0D);
            }
            double y = computeObjectiveValue(x);
            double tolerance = FastMath.max(relativeAccuracy * FastMath.abs(x), absoluteAccuracy);
            if(FastMath.abs(x - oldx) <= tolerance || FastMath.abs(y) <= functionValueAccuracy)
                return x;
            x0 = x1;
            y0 = y1;
            x1 = x2;
            y1 = y2;
            x2 = x;
            y2 = y;
            oldx = x;
        } while(true);
    }

    private static final double DEFAULT_ABSOLUTE_ACCURACY = 9.9999999999999995E-007D;
}
