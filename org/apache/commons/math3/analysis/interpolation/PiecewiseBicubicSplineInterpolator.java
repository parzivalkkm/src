// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PiecewiseBicubicSplineInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import org.apache.commons.math3.analysis.BivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            PiecewiseBicubicSplineInterpolatingFunction, BivariateGridInterpolator

public class PiecewiseBicubicSplineInterpolator
    implements BivariateGridInterpolator
{

    public PiecewiseBicubicSplineInterpolator()
    {
    }

    public PiecewiseBicubicSplineInterpolatingFunction interpolate(double xval[], double yval[], double fval[][])
        throws DimensionMismatchException, NullArgumentException, NoDataException, NonMonotonicSequenceException
    {
        if(xval == null || yval == null || fval == null || fval[0] == null)
            throw new NullArgumentException();
        if(xval.length == 0 || yval.length == 0 || fval.length == 0)
        {
            throw new NoDataException();
        } else
        {
            MathArrays.checkOrder(xval);
            MathArrays.checkOrder(yval);
            return new PiecewiseBicubicSplineInterpolatingFunction(xval, yval, fval);
        }
    }

    public volatile BivariateFunction interpolate(double x0[], double x1[], double x2[][])
        throws NoDataException, DimensionMismatchException, NonMonotonicSequenceException, NumberIsTooSmallException
    {
        return interpolate(x0, x1, x2);
    }
}
