// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PiecewiseBicubicSplineInterpolatingFunction.java

package org.apache.commons.math3.analysis.interpolation;

import java.util.Arrays;
import org.apache.commons.math3.analysis.BivariateFunction;
import org.apache.commons.math3.analysis.polynomials.PolynomialSplineFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            AkimaSplineInterpolator

public class PiecewiseBicubicSplineInterpolatingFunction
    implements BivariateFunction
{

    public PiecewiseBicubicSplineInterpolatingFunction(double x[], double y[], double f[][])
        throws DimensionMismatchException, NullArgumentException, NoDataException, NonMonotonicSequenceException
    {
        if(x == null || y == null || f == null || f[0] == null)
            throw new NullArgumentException();
        int xLen = x.length;
        int yLen = y.length;
        if(xLen == 0 || yLen == 0 || f.length == 0 || f[0].length == 0)
            throw new NoDataException();
        if(xLen < 5 || yLen < 5 || f.length < 5 || f[0].length < 5)
            throw new InsufficientDataException();
        if(xLen != f.length)
            throw new DimensionMismatchException(xLen, f.length);
        if(yLen != f[0].length)
        {
            throw new DimensionMismatchException(yLen, f[0].length);
        } else
        {
            MathArrays.checkOrder(x);
            MathArrays.checkOrder(y);
            xval = (double[])x.clone();
            yval = (double[])y.clone();
            fval = (double[][])f.clone();
            return;
        }
    }

    public double value(double x, double y)
        throws OutOfRangeException
    {
        AkimaSplineInterpolator interpolator = new AkimaSplineInterpolator();
        int offset = 2;
        int count = 5;
        int i = searchIndex(x, xval, 2, 5);
        int j = searchIndex(y, yval, 2, 5);
        double xArray[] = new double[5];
        double yArray[] = new double[5];
        double zArray[] = new double[5];
        double interpArray[] = new double[5];
        for(int index = 0; index < 5; index++)
        {
            xArray[index] = xval[i + index];
            yArray[index] = yval[j + index];
        }

        for(int zIndex = 0; zIndex < 5; zIndex++)
        {
            for(int index = 0; index < 5; index++)
                zArray[index] = fval[i + index][j + zIndex];

            PolynomialSplineFunction spline = interpolator.interpolate(xArray, zArray);
            interpArray[zIndex] = spline.value(x);
        }

        PolynomialSplineFunction spline = interpolator.interpolate(yArray, interpArray);
        double returnValue = spline.value(y);
        return returnValue;
    }

    public boolean isValidPoint(double x, double y)
    {
        return x >= xval[0] && x <= xval[xval.length - 1] && y >= yval[0] && y <= yval[yval.length - 1];
    }

    private int searchIndex(double c, double val[], int offset, int count)
    {
        int r = Arrays.binarySearch(val, c);
        if(r == -1 || r == -val.length - 1)
            throw new OutOfRangeException(Double.valueOf(c), Double.valueOf(val[0]), Double.valueOf(val[val.length - 1]));
        if(r < 0)
            r = -r - offset - 1;
        else
            r -= offset;
        if(r < 0)
            r = 0;
        if(r + count >= val.length)
            r = val.length - count;
        return r;
    }

    private static final int MIN_NUM_POINTS = 5;
    private final double xval[];
    private final double yval[];
    private final double fval[][];
}
