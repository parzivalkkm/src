// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BrentSolver.java

package org.apache.commons.math3.analysis.solvers;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.analysis.solvers:
//            AbstractUnivariateSolver

public class BrentSolver extends AbstractUnivariateSolver
{

    public BrentSolver()
    {
        this(9.9999999999999995E-007D);
    }

    public BrentSolver(double absoluteAccuracy)
    {
        super(absoluteAccuracy);
    }

    public BrentSolver(double relativeAccuracy, double absoluteAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy);
    }

    public BrentSolver(double relativeAccuracy, double absoluteAccuracy, double functionValueAccuracy)
    {
        super(relativeAccuracy, absoluteAccuracy, functionValueAccuracy);
    }

    protected double doSolve()
        throws NoBracketingException, TooManyEvaluationsException, NumberIsTooLargeException
    {
        double min = getMin();
        double max = getMax();
        double initial = getStartValue();
        double functionValueAccuracy = getFunctionValueAccuracy();
        verifySequence(min, initial, max);
        double yInitial = computeObjectiveValue(initial);
        if(FastMath.abs(yInitial) <= functionValueAccuracy)
            return initial;
        double yMin = computeObjectiveValue(min);
        if(FastMath.abs(yMin) <= functionValueAccuracy)
            return min;
        if(yInitial * yMin < 0.0D)
            return brent(min, initial, yMin, yInitial);
        double yMax = computeObjectiveValue(max);
        if(FastMath.abs(yMax) <= functionValueAccuracy)
            return max;
        if(yInitial * yMax < 0.0D)
            return brent(initial, max, yInitial, yMax);
        else
            throw new NoBracketingException(min, max, yMin, yMax);
    }

    private double brent(double lo, double hi, double fLo, double fHi)
    {
        double a = lo;
        double fa = fLo;
        double b = hi;
        double fb = fHi;
        double c = a;
        double fc = fa;
        double d = b - a;
        double e = d;
        double t = getAbsoluteAccuracy();
        double eps = getRelativeAccuracy();
        do
        {
            do
            {
                if(FastMath.abs(fc) < FastMath.abs(fb))
                {
                    a = b;
                    b = c;
                    c = a;
                    fa = fb;
                    fb = fc;
                    fc = fa;
                }
                double tol = 2D * eps * FastMath.abs(b) + t;
                double m = 0.5D * (c - b);
                if(FastMath.abs(m) <= tol || Precision.equals(fb, 0.0D))
                    return b;
                if(FastMath.abs(e) < tol || FastMath.abs(fa) <= FastMath.abs(fb))
                {
                    d = m;
                    e = d;
                } else
                {
                    double s = fb / fa;
                    double p;
                    double q;
                    if(a == c)
                    {
                        p = 2D * m * s;
                        q = 1.0D - s;
                    } else
                    {
                        q = fa / fc;
                        double r = fb / fc;
                        p = s * (2D * m * q * (q - r) - (b - a) * (r - 1.0D));
                        q = (q - 1.0D) * (r - 1.0D) * (s - 1.0D);
                    }
                    if(p > 0.0D)
                        q = -q;
                    else
                        p = -p;
                    s = e;
                    e = d;
                    if(p >= 1.5D * m * q - FastMath.abs(tol * q) || p >= FastMath.abs(0.5D * s * q))
                    {
                        d = m;
                        e = d;
                    } else
                    {
                        d = p / q;
                    }
                }
                a = b;
                fa = fb;
                if(FastMath.abs(d) > tol)
                    b += d;
                else
                if(m > 0.0D)
                    b += tol;
                else
                    b -= tol;
                fb = computeObjectiveValue(b);
            } while((fb <= 0.0D || fc <= 0.0D) && (fb > 0.0D || fc > 0.0D));
            c = a;
            fc = fa;
            d = b - a;
            e = d;
        } while(true);
    }

    private static final double DEFAULT_ABSOLUTE_ACCURACY = 9.9999999999999995E-007D;
}
