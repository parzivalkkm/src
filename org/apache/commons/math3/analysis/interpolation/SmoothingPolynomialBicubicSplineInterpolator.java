// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SmoothingPolynomialBicubicSplineInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import org.apache.commons.math3.analysis.BivariateFunction;
import org.apache.commons.math3.analysis.polynomials.PolynomialFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.fitting.PolynomialFitter;
import org.apache.commons.math3.optim.SimpleVectorValueChecker;
import org.apache.commons.math3.optim.nonlinear.vector.jacobian.GaussNewtonOptimizer;
import org.apache.commons.math3.util.MathArrays;
import org.apache.commons.math3.util.Precision;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            BicubicSplineInterpolator, BicubicSplineInterpolatingFunction

/**
 * @deprecated Class SmoothingPolynomialBicubicSplineInterpolator is deprecated
 */

public class SmoothingPolynomialBicubicSplineInterpolator extends BicubicSplineInterpolator
{

    public SmoothingPolynomialBicubicSplineInterpolator()
    {
        this(3);
    }

    public SmoothingPolynomialBicubicSplineInterpolator(int degree)
        throws NotPositiveException
    {
        this(degree, degree);
    }

    public SmoothingPolynomialBicubicSplineInterpolator(int xDegree, int yDegree)
        throws NotPositiveException
    {
        if(xDegree < 0)
            throw new NotPositiveException(Integer.valueOf(xDegree));
        if(yDegree < 0)
        {
            throw new NotPositiveException(Integer.valueOf(yDegree));
        } else
        {
            this.xDegree = xDegree;
            this.yDegree = yDegree;
            double safeFactor = 100D;
            SimpleVectorValueChecker checker = new SimpleVectorValueChecker(100D * Precision.EPSILON, 100D * Precision.SAFE_MIN);
            xFitter = new PolynomialFitter(new GaussNewtonOptimizer(false, checker));
            yFitter = new PolynomialFitter(new GaussNewtonOptimizer(false, checker));
            return;
        }
    }

    public BicubicSplineInterpolatingFunction interpolate(double xval[], double yval[], double fval[][])
        throws NoDataException, NullArgumentException, DimensionMismatchException, NonMonotonicSequenceException
    {
        if(xval.length == 0 || yval.length == 0 || fval.length == 0)
            throw new NoDataException();
        if(xval.length != fval.length)
            throw new DimensionMismatchException(xval.length, fval.length);
        int xLen = xval.length;
        int yLen = yval.length;
        for(int i = 0; i < xLen; i++)
            if(fval[i].length != yLen)
                throw new DimensionMismatchException(fval[i].length, yLen);

        MathArrays.checkOrder(xval);
        MathArrays.checkOrder(yval);
        PolynomialFunction yPolyX[] = new PolynomialFunction[yLen];
        for(int j = 0; j < yLen; j++)
        {
            xFitter.clearObservations();
            for(int i = 0; i < xLen; i++)
                xFitter.addObservedPoint(1.0D, xval[i], fval[i][j]);

            yPolyX[j] = new PolynomialFunction(xFitter.fit(new double[xDegree + 1]));
        }

        double fval_1[][] = new double[xLen][yLen];
        for(int j = 0; j < yLen; j++)
        {
            PolynomialFunction f = yPolyX[j];
            for(int i = 0; i < xLen; i++)
                fval_1[i][j] = f.value(xval[i]);

        }

        PolynomialFunction xPolyY[] = new PolynomialFunction[xLen];
        for(int i = 0; i < xLen; i++)
        {
            yFitter.clearObservations();
            for(int j = 0; j < yLen; j++)
                yFitter.addObservedPoint(1.0D, yval[j], fval_1[i][j]);

            xPolyY[i] = new PolynomialFunction(yFitter.fit(new double[yDegree + 1]));
        }

        double fval_2[][] = new double[xLen][yLen];
        for(int i = 0; i < xLen; i++)
        {
            PolynomialFunction f = xPolyY[i];
            for(int j = 0; j < yLen; j++)
                fval_2[i][j] = f.value(yval[j]);

        }

        return super.interpolate(xval, yval, fval_2);
    }

    public volatile BivariateFunction interpolate(double x0[], double x1[], double x2[][])
        throws NoDataException, DimensionMismatchException, NonMonotonicSequenceException, NumberIsTooSmallException
    {
        return interpolate(x0, x1, x2);
    }

    private final PolynomialFitter xFitter;
    private final int xDegree;
    private final PolynomialFitter yFitter;
    private final int yDegree;
}
