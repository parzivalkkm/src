// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BicubicInterpolator.java

package org.apache.commons.math3.analysis.interpolation;

import org.apache.commons.math3.analysis.BivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            BivariateGridInterpolator, BicubicInterpolatingFunction

public class BicubicInterpolator
    implements BivariateGridInterpolator
{

    public BicubicInterpolator()
    {
    }

    public BicubicInterpolatingFunction interpolate(final double xval[], final double yval[], double fval[][])
        throws NoDataException, DimensionMismatchException, NonMonotonicSequenceException, NumberIsTooSmallException
    {
        if(xval.length == 0 || yval.length == 0 || fval.length == 0)
            throw new NoDataException();
        if(xval.length != fval.length)
            throw new DimensionMismatchException(xval.length, fval.length);
        MathArrays.checkOrder(xval);
        MathArrays.checkOrder(yval);
        int xLen = xval.length;
        int yLen = yval.length;
        double dFdX[][] = new double[xLen][yLen];
        double dFdY[][] = new double[xLen][yLen];
        double d2FdXdY[][] = new double[xLen][yLen];
        for(int i = 1; i < xLen - 1; i++)
        {
            int nI = i + 1;
            int pI = i - 1;
            double nX = xval[nI];
            double pX = xval[pI];
            double deltaX = nX - pX;
            for(int j = 1; j < yLen - 1; j++)
            {
                int nJ = j + 1;
                int pJ = j - 1;
                double nY = yval[nJ];
                double pY = yval[pJ];
                double deltaY = nY - pY;
                dFdX[i][j] = (fval[nI][j] - fval[pI][j]) / deltaX;
                dFdY[i][j] = (fval[i][nJ] - fval[i][pJ]) / deltaY;
                double deltaXY = deltaX * deltaY;
                d2FdXdY[i][j] = ((fval[nI][nJ] - fval[nI][pJ] - fval[pI][nJ]) + fval[pI][pJ]) / deltaXY;
            }

        }

        return new BicubicInterpolatingFunction(fval, dFdX, dFdY, d2FdXdY, xval, yval) {

            public boolean isValidPoint(double x, double y)
            {
                return x >= xval[1] && x <= xval[xval.length - 2] && y >= yval[1] && y <= yval[yval.length - 2];
            }

            final double val$xval[];
            final double val$yval[];
            final BicubicInterpolator this$0;

            
            {
                this$0 = BicubicInterpolator.this;
                xval = ad;
                yval = ad1;
                super(x0, x1, x2, x3, x4, x5);
            }
        }
;
    }

    public volatile BivariateFunction interpolate(double x0[], double x1[], double x2[][])
        throws NoDataException, DimensionMismatchException, NonMonotonicSequenceException, NumberIsTooSmallException
    {
        return interpolate(x0, x1, x2);
    }
}
