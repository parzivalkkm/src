// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Logistic.java

package org.apache.commons.math3.analysis.function;

import org.apache.commons.math3.analysis.*;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.FastMath;

public class Logistic
    implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{
    public static class Parametric
        implements ParametricUnivariateFunction
    {

        public transient double value(double x, double param[])
            throws NullArgumentException, DimensionMismatchException, NotStrictlyPositiveException
        {
            validateParameters(param);
            return Logistic.value(param[1] - x, param[0], param[2], param[3], param[4], 1.0D / param[5]);
        }

        public transient double[] gradient(double x, double param[])
            throws NullArgumentException, DimensionMismatchException, NotStrictlyPositiveException
        {
            validateParameters(param);
            double b = param[2];
            double q = param[3];
            double mMinusX = param[1] - x;
            double oneOverN = 1.0D / param[5];
            double exp = FastMath.exp(b * mMinusX);
            double qExp = q * exp;
            double qExp1 = qExp + 1.0D;
            double factor1 = ((param[0] - param[4]) * oneOverN) / FastMath.pow(qExp1, oneOverN);
            double factor2 = -factor1 / qExp1;
            double gk = Logistic.value(mMinusX, 1.0D, b, q, 0.0D, oneOverN);
            double gm = factor2 * b * qExp;
            double gb = factor2 * mMinusX * qExp;
            double gq = factor2 * exp;
            double ga = Logistic.value(mMinusX, 0.0D, b, q, 1.0D, oneOverN);
            double gn = factor1 * FastMath.log(qExp1) * oneOverN;
            return (new double[] {
                gk, gm, gb, gq, ga, gn
            });
        }

        private void validateParameters(double param[])
            throws NullArgumentException, DimensionMismatchException, NotStrictlyPositiveException
        {
            if(param == null)
                throw new NullArgumentException();
            if(param.length != 6)
                throw new DimensionMismatchException(param.length, 6);
            if(param[5] <= 0.0D)
                throw new NotStrictlyPositiveException(Double.valueOf(param[5]));
            else
                return;
        }

        public Parametric()
        {
        }
    }


    public Logistic(double k, double m, double b, double q, double a, double n)
        throws NotStrictlyPositiveException
    {
        if(n <= 0.0D)
        {
            throw new NotStrictlyPositiveException(Double.valueOf(n));
        } else
        {
            this.k = k;
            this.m = m;
            this.b = b;
            this.q = q;
            this.a = a;
            oneOverN = 1.0D / n;
            return;
        }
    }

    public double value(double x)
    {
        return value(m - x, k, b, q, a, oneOverN);
    }

    /**
     * @deprecated Method derivative is deprecated
     */

    public UnivariateFunction derivative()
    {
        return FunctionUtils.toDifferentiableUnivariateFunction(this).derivative();
    }

    private static double value(double mMinusX, double k, double b, double q, 
            double a, double oneOverN)
    {
        return a + (k - a) / FastMath.pow(1.0D + q * FastMath.exp(b * mMinusX), oneOverN);
    }

    public DerivativeStructure value(DerivativeStructure t)
    {
        return t.negate().add(m).multiply(b).exp().multiply(q).add(1.0D).pow(oneOverN).reciprocal().multiply(k - a).add(a);
    }

    private final double a;
    private final double k;
    private final double b;
    private final double oneOverN;
    private final double q;
    private final double m;

}
