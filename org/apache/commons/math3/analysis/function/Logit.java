// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Logit.java

package org.apache.commons.math3.analysis.function;

import org.apache.commons.math3.analysis.*;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;

public class Logit
    implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{
    public static class Parametric
        implements ParametricUnivariateFunction
    {

        public transient double value(double x, double param[])
            throws NullArgumentException, DimensionMismatchException
        {
            validateParameters(param);
            return Logit.value(x, param[0], param[1]);
        }

        public transient double[] gradient(double x, double param[])
            throws NullArgumentException, DimensionMismatchException
        {
            validateParameters(param);
            double lo = param[0];
            double hi = param[1];
            return (new double[] {
                1.0D / (lo - x), 1.0D / (hi - x)
            });
        }

        private void validateParameters(double param[])
            throws NullArgumentException, DimensionMismatchException
        {
            if(param == null)
                throw new NullArgumentException();
            if(param.length != 2)
                throw new DimensionMismatchException(param.length, 2);
            else
                return;
        }

        public Parametric()
        {
        }
    }


    public Logit()
    {
        this(0.0D, 1.0D);
    }

    public Logit(double lo, double hi)
    {
        this.lo = lo;
        this.hi = hi;
    }

    public double value(double x)
        throws OutOfRangeException
    {
        return value(x, lo, hi);
    }

    /**
     * @deprecated Method derivative is deprecated
     */

    public UnivariateFunction derivative()
    {
        return FunctionUtils.toDifferentiableUnivariateFunction(this).derivative();
    }

    private static double value(double x, double lo, double hi)
        throws OutOfRangeException
    {
        if(x < lo || x > hi)
            throw new OutOfRangeException(Double.valueOf(x), Double.valueOf(lo), Double.valueOf(hi));
        else
            return FastMath.log((x - lo) / (hi - x));
    }

    public DerivativeStructure value(DerivativeStructure t)
        throws OutOfRangeException
    {
        double x = t.getValue();
        if(x < lo || x > hi)
            throw new OutOfRangeException(Double.valueOf(x), Double.valueOf(lo), Double.valueOf(hi));
        double f[] = new double[t.getOrder() + 1];
        f[0] = FastMath.log((x - lo) / (hi - x));
        if(Double.isInfinite(f[0]))
        {
            if(f.length > 1)
                f[1] = (1.0D / 0.0D);
            for(int i = 2; i < f.length; i++)
                f[i] = f[i - 2];

        } else
        {
            double invL = 1.0D / (x - lo);
            double xL = invL;
            double invH = 1.0D / (hi - x);
            double xH = invH;
            for(int i = 1; i < f.length; i++)
            {
                f[i] = xL + xH;
                xL *= (double)(-i) * invL;
                xH *= (double)i * invH;
            }

        }
        return t.compose(f);
    }

    private final double lo;
    private final double hi;

}
