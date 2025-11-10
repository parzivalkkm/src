// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Gaussian.java

package org.apache.commons.math3.analysis.function;

import java.util.Arrays;
import org.apache.commons.math3.analysis.*;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.Precision;

public class Gaussian
    implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{
    public static class Parametric
        implements ParametricUnivariateFunction
    {

        public transient double value(double x, double param[])
            throws NullArgumentException, DimensionMismatchException, NotStrictlyPositiveException
        {
            validateParameters(param);
            double diff = x - param[1];
            double i2s2 = 1.0D / (2D * param[2] * param[2]);
            return Gaussian.value(diff, param[0], i2s2);
        }

        public transient double[] gradient(double x, double param[])
            throws NullArgumentException, DimensionMismatchException, NotStrictlyPositiveException
        {
            validateParameters(param);
            double norm = param[0];
            double diff = x - param[1];
            double sigma = param[2];
            double i2s2 = 1.0D / (2D * sigma * sigma);
            double n = Gaussian.value(diff, 1.0D, i2s2);
            double m = norm * n * 2D * i2s2 * diff;
            double s = (m * diff) / sigma;
            return (new double[] {
                n, m, s
            });
        }

        private void validateParameters(double param[])
            throws NullArgumentException, DimensionMismatchException, NotStrictlyPositiveException
        {
            if(param == null)
                throw new NullArgumentException();
            if(param.length != 3)
                throw new DimensionMismatchException(param.length, 3);
            if(param[2] <= 0.0D)
                throw new NotStrictlyPositiveException(Double.valueOf(param[2]));
            else
                return;
        }

        public Parametric()
        {
        }
    }


    public Gaussian(double norm, double mean, double sigma)
        throws NotStrictlyPositiveException
    {
        if(sigma <= 0.0D)
        {
            throw new NotStrictlyPositiveException(Double.valueOf(sigma));
        } else
        {
            this.norm = norm;
            this.mean = mean;
            is = 1.0D / sigma;
            i2s2 = 0.5D * is * is;
            return;
        }
    }

    public Gaussian(double mean, double sigma)
        throws NotStrictlyPositiveException
    {
        this(1.0D / (sigma * FastMath.sqrt(6.2831853071795862D)), mean, sigma);
    }

    public Gaussian()
    {
        this(0.0D, 1.0D);
    }

    public double value(double x)
    {
        return value(x - mean, norm, i2s2);
    }

    /**
     * @deprecated Method derivative is deprecated
     */

    public UnivariateFunction derivative()
    {
        return FunctionUtils.toDifferentiableUnivariateFunction(this).derivative();
    }

    private static double value(double xMinusMean, double norm, double i2s2)
    {
        return norm * FastMath.exp(-xMinusMean * xMinusMean * i2s2);
    }

    public DerivativeStructure value(DerivativeStructure t)
        throws DimensionMismatchException
    {
        double u = is * (t.getValue() - mean);
        double f[] = new double[t.getOrder() + 1];
        double p[] = new double[f.length];
        p[0] = 1.0D;
        double u2 = u * u;
        double coeff = norm * FastMath.exp(-0.5D * u2);
        if(coeff <= Precision.SAFE_MIN)
        {
            Arrays.fill(f, 0.0D);
        } else
        {
            f[0] = coeff;
            for(int n = 1; n < f.length; n++)
            {
                double v = 0.0D;
                p[n] = -p[n - 1];
                for(int k = n; k >= 0; k -= 2)
                {
                    v = v * u2 + p[k];
                    if(k > 2)
                    {
                        p[k - 2] = (double)(k - 1) * p[k - 1] - p[k - 3];
                        continue;
                    }
                    if(k == 2)
                        p[0] = p[1];
                }

                if((n & 1) == 1)
                    v *= u;
                coeff *= is;
                f[n] = coeff * v;
            }

        }
        return t.compose(f);
    }

    private final double mean;
    private final double is;
    private final double i2s2;
    private final double norm;

}
