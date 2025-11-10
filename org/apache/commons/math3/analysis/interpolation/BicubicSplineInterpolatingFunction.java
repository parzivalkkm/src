// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BicubicSplineInterpolatingFunction.java

package org.apache.commons.math3.analysis.interpolation;

import java.util.Arrays;
import org.apache.commons.math3.analysis.BivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            BicubicSplineFunction

/**
 * @deprecated Class BicubicSplineInterpolatingFunction is deprecated
 */

public class BicubicSplineInterpolatingFunction
    implements BivariateFunction
{

    public BicubicSplineInterpolatingFunction(double x[], double y[], double f[][], double dFdX[][], double dFdY[][], double d2FdXdY[][])
        throws DimensionMismatchException, NoDataException, NonMonotonicSequenceException
    {
        this(x, y, f, dFdX, dFdY, d2FdXdY, false);
    }

    public BicubicSplineInterpolatingFunction(double x[], double y[], double f[][], double dFdX[][], double dFdY[][], double d2FdXdY[][], boolean initializeDerivatives)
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
        splines = new BicubicSplineFunction[lastI][lastJ];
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
            for(int j = 0; j < lastJ; j++)
            {
                int jp1 = j + 1;
                double beta[] = {
                    f[i][j], f[ip1][j], f[i][jp1], f[ip1][jp1], dFdX[i][j], dFdX[ip1][j], dFdX[i][jp1], dFdX[ip1][jp1], dFdY[i][j], dFdY[ip1][j], 
                    dFdY[i][jp1], dFdY[ip1][jp1], d2FdXdY[i][j], d2FdXdY[ip1][j], d2FdXdY[i][jp1], d2FdXdY[ip1][jp1]
                };
                splines[i][j] = new BicubicSplineFunction(computeSplineCoefficients(beta), initializeDerivatives);
            }

        }

        if(initializeDerivatives)
        {
            partialDerivatives = new BivariateFunction[5][lastI][lastJ];
            for(int i = 0; i < lastI; i++)
            {
                for(int j = 0; j < lastJ; j++)
                {
                    BicubicSplineFunction bcs = splines[i][j];
                    partialDerivatives[0][i][j] = bcs.partialDerivativeX();
                    partialDerivatives[1][i][j] = bcs.partialDerivativeY();
                    partialDerivatives[2][i][j] = bcs.partialDerivativeXX();
                    partialDerivatives[3][i][j] = bcs.partialDerivativeYY();
                    partialDerivatives[4][i][j] = bcs.partialDerivativeXY();
                }

            }

        } else
        {
            partialDerivatives = (BivariateFunction[][][])null;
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

    public double partialDerivativeX(double x, double y)
        throws OutOfRangeException
    {
        return partialDerivative(0, x, y);
    }

    public double partialDerivativeY(double x, double y)
        throws OutOfRangeException
    {
        return partialDerivative(1, x, y);
    }

    public double partialDerivativeXX(double x, double y)
        throws OutOfRangeException
    {
        return partialDerivative(2, x, y);
    }

    public double partialDerivativeYY(double x, double y)
        throws OutOfRangeException
    {
        return partialDerivative(3, x, y);
    }

    public double partialDerivativeXY(double x, double y)
        throws OutOfRangeException
    {
        return partialDerivative(4, x, y);
    }

    private double partialDerivative(int which, double x, double y)
        throws OutOfRangeException
    {
        int i = searchIndex(x, xval);
        int j = searchIndex(y, yval);
        double xN = (x - xval[i]) / (xval[i + 1] - xval[i]);
        double yN = (y - yval[j]) / (yval[j + 1] - yval[j]);
        return partialDerivatives[which][i][j].value(xN, yN);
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
    private final BicubicSplineFunction splines[][];
    private final BivariateFunction partialDerivatives[][][];

}
