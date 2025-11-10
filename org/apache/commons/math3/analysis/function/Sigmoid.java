// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Sigmoid.java

package org.apache.commons.math3.analysis.function;

import java.util.Arrays;
import org.apache.commons.math3.analysis.*;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.NullArgumentException;
import org.apache.commons.math3.util.FastMath;

public class Sigmoid
    implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{
    public static class Parametric
        implements ParametricUnivariateFunction
    {

        public transient double value(double x, double param[])
            throws NullArgumentException, DimensionMismatchException
        {
            validateParameters(param);
            return Sigmoid.value(x, param[0], param[1]);
        }

        public transient double[] gradient(double x, double param[])
            throws NullArgumentException, DimensionMismatchException
        {
            validateParameters(param);
            double invExp1 = 1.0D / (1.0D + FastMath.exp(-x));
            return (new double[] {
                1.0D - invExp1, invExp1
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


    public Sigmoid()
    {
        this(0.0D, 1.0D);
    }

    public Sigmoid(double lo, double hi)
    {
        this.lo = lo;
        this.hi = hi;
    }

    /**
     * @deprecated Method derivative is deprecated
     */

    public UnivariateFunction derivative()
    {
        return FunctionUtils.toDifferentiableUnivariateFunction(this).derivative();
    }

    public double value(double x)
    {
        return value(x, lo, hi);
    }

    private static double value(double x, double lo, double hi)
    {
        return lo + (hi - lo) / (1.0D + FastMath.exp(-x));
    }

    public DerivativeStructure value(DerivativeStructure t)
        throws DimensionMismatchException
    {
        double f[] = new double[t.getOrder() + 1];
        double exp = FastMath.exp(-t.getValue());
        if(Double.isInfinite(exp))
        {
            f[0] = lo;
            Arrays.fill(f, 1, f.length, 0.0D);
        } else
        {
            double p[] = new double[f.length];
            double inv = 1.0D / (1.0D + exp);
            double coeff = hi - lo;
            for(int n = 0; n < f.length; n++)
            {
                double v = 0.0D;
                p[n] = 1.0D;
                for(int k = n; k >= 0; k--)
                {
                    v = v * exp + p[k];
                    if(k > 1)
                        p[k - 1] = (double)((n - k) + 2) * p[k - 2] - (double)(k - 1) * p[k - 1];
                    else
                        p[0] = 0.0D;
                }

                coeff *= inv;
                f[n] = coeff * v;
            }

            f[0] += lo;
        }
        return t.compose(f);
    }

    private final double lo;
    private final double hi;

}
