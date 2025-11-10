// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContinuedFraction.java

package org.apache.commons.math3.util;

import org.apache.commons.math3.exception.ConvergenceException;
import org.apache.commons.math3.exception.MaxCountExceededException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

// Referenced classes of package org.apache.commons.math3.util:
//            Precision, FastMath

public abstract class ContinuedFraction
{

    protected ContinuedFraction()
    {
    }

    protected abstract double getA(int i, double d);

    protected abstract double getB(int i, double d);

    public double evaluate(double x)
        throws ConvergenceException
    {
        return evaluate(x, 1E-008D, 0x7fffffff);
    }

    public double evaluate(double x, double epsilon)
        throws ConvergenceException
    {
        return evaluate(x, epsilon, 0x7fffffff);
    }

    public double evaluate(double x, int maxIterations)
        throws ConvergenceException, MaxCountExceededException
    {
        return evaluate(x, 1E-008D, maxIterations);
    }

    public double evaluate(double x, double epsilon, int maxIterations)
        throws ConvergenceException, MaxCountExceededException
    {
        double small = 1E-050D;
        double hPrev = getA(0, x);
        if(Precision.equals(hPrev, 0.0D, 1E-050D))
            hPrev = 1E-050D;
        int n = 1;
        double dPrev = 0.0D;
        double cPrev = hPrev;
        double hN = hPrev;
        do
        {
            if(n >= maxIterations)
                break;
            double a = getA(n, x);
            double b = getB(n, x);
            double dN = a + b * dPrev;
            if(Precision.equals(dN, 0.0D, 1E-050D))
                dN = 1E-050D;
            double cN = a + b / cPrev;
            if(Precision.equals(cN, 0.0D, 1E-050D))
                cN = 1E-050D;
            dN = 1.0D / dN;
            double deltaN = cN * dN;
            hN = hPrev * deltaN;
            if(Double.isInfinite(hN))
                throw new ConvergenceException(LocalizedFormats.CONTINUED_FRACTION_INFINITY_DIVERGENCE, new Object[] {
                    Double.valueOf(x)
                });
            if(Double.isNaN(hN))
                throw new ConvergenceException(LocalizedFormats.CONTINUED_FRACTION_NAN_DIVERGENCE, new Object[] {
                    Double.valueOf(x)
                });
            if(FastMath.abs(deltaN - 1.0D) < epsilon)
                break;
            dPrev = dN;
            cPrev = cN;
            hPrev = hN;
            n++;
        } while(true);
        if(n >= maxIterations)
            throw new MaxCountExceededException(LocalizedFormats.NON_CONVERGENT_CONTINUED_FRACTION, Integer.valueOf(maxIterations), new Object[] {
                Double.valueOf(x)
            });
        else
            return hN;
    }

    private static final double DEFAULT_EPSILON = 1E-008D;
}
