// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DividedDifferenceInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import java.io.Serializable;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.polynomials.PolynomialFunctionLagrangeForm;
import org.apache.commons.math3.analysis.polynomials.PolynomialFunctionNewtonForm;
import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            UnivariateInterpolator

public class DividedDifferenceInterpolator
    implements UnivariateInterpolator, Serializable
{

    public DividedDifferenceInterpolator()
    {
    }

    public PolynomialFunctionNewtonForm interpolate(double x[], double y[])
        throws DimensionMismatchException, NumberIsTooSmallException, NonMonotonicSequenceException
    {
        PolynomialFunctionLagrangeForm.verifyInterpolationArray(x, y, true);
        double c[] = new double[x.length - 1];
        System.arraycopy(x, 0, c, 0, c.length);
        double a[] = computeDividedDifference(x, y);
        return new PolynomialFunctionNewtonForm(a, c);
    }

    protected static double[] computeDividedDifference(double x[], double y[])
        throws DimensionMismatchException, NumberIsTooSmallException, NonMonotonicSequenceException
    {
        PolynomialFunctionLagrangeForm.verifyInterpolationArray(x, y, true);
        double divdiff[] = (double[])y.clone();
        int n = x.length;
        double a[] = new double[n];
        a[0] = divdiff[0];
        for(int i = 1; i < n; i++)
        {
            for(int j = 0; j < n - i; j++)
            {
                double denominator = x[j + i] - x[j];
                divdiff[j] = (divdiff[j + 1] - divdiff[j]) / denominator;
            }

            a[i] = divdiff[0];
        }

        return a;
    }

    public volatile UnivariateFunction interpolate(double x0[], double x1[])
        throws MathIllegalArgumentException, DimensionMismatchException
    {
        return interpolate(x0, x1);
    }

    private static final long serialVersionUID = 0x17c50f88a3a43fdL;
}
