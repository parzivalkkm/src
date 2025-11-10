// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BicubicInterpolatingFunction.java

package org.apache.commons.math3.analysis.interpolation;

import java.util.Arrays;
import org.apache.commons.math3.analysis.BivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            BicubicFunction

public class BicubicInterpolatingFunction
    implements BivariateFunction
{

    public BicubicInterpolatingFunction(double x[], double y[], double f[][], double dFdX[][], double dFdY[][], double d2FdXdY[][])
        throws DimensionMismatchException, NoDataException, NonMonotonicSequenceException
    {
        int xLen = x.length;
        int yLen = y.length;
        if(xLen == 0 || yLen == 0 || f.length == 0 || f[0].length == 0)
            throw new NoDataException();
        if(xLen != f.length)
            throw new DimensionMismatchException(xLen, f.length);
        if(xLen != dFdX.length)
            throw new DimensionMismatchException(xLen, dFdX.length);
        if(xLen != dFdY.length)
            throw new DimensionMismatchException(xLen, dFdY.length);
        if(xLen != d2FdXdY.length)
            throw new DimensionMismatchException(xLen, d2FdXdY.length);
        MathArrays.checkOrder(x);
        MathArrays.checkOrder(y);
        xval = (double[])x.clone();
        yval = (double[])y.clone();
        int lastI = xLen - 1;
        int lastJ = yLen - 1;
        splines = new BicubicFunction[lastI][lastJ];
        for(int i = 0; i < lastI; i++)
        {
            if(f[i].length != yLen)
                throw new DimensionMismatchException(f[i].length, yLen);
            if(dFdX[i].length != yLen)
                throw new DimensionMismatchException(dFdX[i].length, yLen);
            if(dFdY[i].length != yLen)
                throw new DimensionMismatchException(dFdY[i].length, yLen);
            if(d2FdXdY[i].length != yLen)
                throw new DimensionMismatchException(d2FdXdY[i].length, yLen);
            int ip1 = i + 1;
            double xR = xval[ip1] - xval[i];
            for(int j = 0; j < lastJ; j++)
            {
                int jp1 = j + 1;
                double yR = yval[jp1] - yval[j];
                double xRyR = xR * yR;
                double beta[] = {
                    f[i][j], f[ip1][j], f[i][jp1], f[ip1][jp1], dFdX[i][j] * xR, dFdX[ip1][j] * xR, dFdX[i][jp1] * xR, dFdX[ip1][jp1] * xR, dFdY[i][j] * yR, dFdY[ip1][j] * yR, 
                    dFdY[i][jp1] * yR, dFdY[ip1][jp1] * yR, d2FdXdY[i][j] * xRyR, d2FdXdY[ip1][j] * xRyR, d2FdXdY[i][jp1] * xRyR, d2FdXdY[ip1][jp1] * xRyR
                };
                splines[i][j] = new BicubicFunction(computeSplineCoefficients(beta));
            }

        }

    }

    public double value(double x, double y)
        throws OutOfRangeException
    {
        int i = searchIndex(x, xval);
        int j = searchIndex(y, yval);
        double xN = (x - xval[i]) / (xval[i + 1] - xval[i]);
        double yN = (y - yval[j]) / (yval[j + 1] - yval[j]);
        return splines[i][j].value(xN, yN);
    }

    public boolean isValidPoint(double x, double y)
    {
        return x >= xval[0] && x <= xval[xval.length - 1] && y >= yval[0] && y <= yval[yval.length - 1];
    }

    private int searchIndex(double c, double val[])
    {
        int r = Arrays.binarySearch(val, c);
        if(r == -1 || r == -val.length - 1)
            throw new OutOfRangeException(Double.valueOf(c), Double.valueOf(val[0]), Double.valueOf(val[val.length - 1]));
        if(r < 0)
            return -r - 2;
        int last = val.length - 1;
        if(r == last)
            return last - 1;
        else
            return r;
    }

    private double[] computeSplineCoefficients(double beta[])
    {
        double a[] = new double[16];
        for(int i = 0; i < 16; i++)
        {
            double result = 0.0D;
            double row[] = AINV[i];
            for(int j = 0; j < 16; j++)
                result += row[j] * beta[j];

            a[i] = result;
        }

        return a;
    }

    private static final int NUM_COEFF = 16;
    private static final double AINV[][] = {
        {
            1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D
        }, {
            -3D, 3D, 0.0D, 0.0D, -2D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D
        }, {
            2D, -2D, 0.0D, 0.0D, 1.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -3D, 3D, 
            0.0D, 0.0D, -2D, -1D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 2D, -2D, 
            0.0D, 0.0D, 1.0D, 1.0D, 0.0D, 0.0D
        }, {
            -3D, 0.0D, 3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, 
            -1D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, -3D, 0.0D, 3D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, -2D, 0.0D, -1D, 0.0D
        }, {
            9D, -9D, -9D, 9D, 6D, 3D, -6D, -3D, 6D, -6D, 
            3D, -3D, 4D, 2D, 2D, 1.0D
        }, {
            -6D, 6D, 6D, -6D, -3D, -3D, 3D, 3D, -4D, 4D, 
            -2D, 2D, -2D, -2D, -1D, -1D
        }, {
            2D, 0.0D, -2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 
            1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 2D, 0.0D, -2D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 1.0D, 0.0D, 1.0D, 0.0D
        }, {
            -6D, 6D, 6D, -6D, -4D, -2D, 4D, 2D, -3D, 3D, 
            -3D, 3D, -2D, -1D, -2D, -1D
        }, {
            4D, -4D, -4D, 4D, 2D, 2D, -2D, -2D, 2D, -2D, 
            2D, -2D, 1.0D, 1.0D, 1.0D, 1.0D
        }
    };
    private final double xval[];
    private final double yval[];
    private final BicubicFunction splines[][];

}
