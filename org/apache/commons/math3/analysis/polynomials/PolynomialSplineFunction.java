// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolynomialSplineFunction.java

package org.apache.commons.math3.analysis.polynomials;

import java.util.Arrays;
import org.apache.commons.math3.analysis.DifferentiableUnivariateFunction;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.differentiation.DerivativeStructure;
import org.apache.commons.math3.analysis.differentiation.UnivariateDifferentiableFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.analysis.polynomials:
//            PolynomialFunction

public class PolynomialSplineFunction
    implements UnivariateDifferentiableFunction, DifferentiableUnivariateFunction
{

    public PolynomialSplineFunction(double knots[], PolynomialFunction polynomials[])
        throws NullArgumentException, NumberIsTooSmallException, DimensionMismatchException, NonMonotonicSequenceException
    {
        if(knots == null || polynomials == null)
            throw new NullArgumentException();
        if(knots.length < 2)
            throw new NumberIsTooSmallException(LocalizedFormats.NOT_ENOUGH_POINTS_IN_SPLINE_PARTITION, Integer.valueOf(2), Integer.valueOf(knots.length), false);
        if(knots.length - 1 != polynomials.length)
        {
            throw new DimensionMismatchException(polynomials.length, knots.length);
        } else
        {
            MathArrays.checkOrder(knots);
            n = knots.length - 1;
            this.knots = new double[n + 1];
            System.arraycopy(knots, 0, this.knots, 0, n + 1);
            this.polynomials = new PolynomialFunction[n];
            System.arraycopy(polynomials, 0, this.polynomials, 0, n);
            return;
        }
    }

    public double value(double v)
    {
        if(v < knots[0] || v > knots[n])
            throw new OutOfRangeException(Double.valueOf(v), Double.valueOf(knots[0]), Double.valueOf(knots[n]));
        int i = Arrays.binarySearch(knots, v);
        if(i < 0)
            i = -i - 2;
        if(i >= polynomials.length)
            i--;
        return polynomials[i].value(v - knots[i]);
    }

    public UnivariateFunction derivative()
    {
        return polynomialSplineDerivative();
    }

    public PolynomialSplineFunction polynomialSplineDerivative()
    {
        PolynomialFunction derivativePolynomials[] = new PolynomialFunction[n];
        for(int i = 0; i < n; i++)
            derivativePolynomials[i] = polynomials[i].polynomialDerivative();

        return new PolynomialSplineFunction(knots, derivativePolynomials);
    }

    public DerivativeStructure value(DerivativeStructure t)
    {
        double t0 = t.getValue();
        if(t0 < knots[0] || t0 > knots[n])
            throw new OutOfRangeException(Double.valueOf(t0), Double.valueOf(knots[0]), Double.valueOf(knots[n]));
        int i = Arrays.binarySearch(knots, t0);
        if(i < 0)
            i = -i - 2;
        if(i >= polynomials.length)
            i--;
        return polynomials[i].value(t.subtract(knots[i]));
    }

    public int getN()
    {
        return n;
    }

    public PolynomialFunction[] getPolynomials()
    {
        PolynomialFunction p[] = new PolynomialFunction[n];
        System.arraycopy(polynomials, 0, p, 0, n);
        return p;
    }

    public double[] getKnots()
    {
        double out[] = new double[n + 1];
        System.arraycopy(knots, 0, out, 0, n + 1);
        return out;
    }

    public boolean isValidPoint(double x)
    {
        return x >= knots[0] && x <= knots[n];
    }

    private final double knots[];
    private final PolynomialFunction polynomials[];
    private final int n;
}
