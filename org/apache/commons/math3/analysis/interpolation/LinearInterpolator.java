// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.polynomials.PolynomialFunction;
import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            UnivariateInterpolator

public class LinearInterpolator
    implements UnivariateInterpolator
{

    public LinearInterpolator()
    {
    }

    public PolynomialSplineFunction interpolate(double x[], double y[])
        throws DimensionMismatchException, NumberIsTooSmallException, NonMonotonicSequenceException
    {
        if(x.length != y.length)
            throw new DimensionMismatchException(x.length, y.length);
        if(x.length < 2)
            throw new NumberIsTooSmallException(LocalizedFormats.NUMBER_OF_POINTS, Integer.valueOf(x.length), Integer.valueOf(2), true);
        int n = x.length - 1;
        MathArrays.checkOrder(x);
        double m[] = new double[n];
        for(int i = 0; i < n; i++)
            m[i] = (y[i + 1] - y[i]) / (x[i + 1] - x[i]);

        PolynomialFunction polynomials[] = new PolynomialFunction[n];
        double coefficients[] = new double[2];
        for(int i = 0; i < n; i++)
        {
            coefficients[0] = y[i];
            coefficients[1] = m[i];
            polynomials[i] = new PolynomialFunction(coefficients);
        }

        return new PolynomialSplineFunction(x, polynomials);
    }

    public volatile UnivariateFunction interpolate(double x0[], double x1[])
        throws MathIllegalArgumentException, DimensionMismatchException
    {
        return interpolate(x0, x1);
    }
}
