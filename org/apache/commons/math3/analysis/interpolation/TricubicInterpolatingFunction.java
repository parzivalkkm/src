// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TricubicInterpolatingFunction.java

package org.apache.commons.math3.analysis.interpolation;

import org.apache.commons.math3.analysis.TrivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.util.MathArrays;

// Referenced classes of package org.apache.commons.math3.analysis.interpolation:
//            TricubicFunction

public class TricubicInterpolatingFunction
    implements TrivariateFunction
{

    public TricubicInterpolatingFunction(double x[], double y[], double z[], double f[][][], double dFdX[][][], double dFdY[][][], double dFdZ[][][], 
            double d2FdXdY[][][], double d2FdXdZ[][][], double d2FdYdZ[][][], double d3FdXdYdZ[][][])
        throws NoDataException, DimensionMismatchException, NonMonotonicSequenceException
    {
        int xLen = x.length;
        int yLen = y.length;
        int zLen = z.length;
        if(xLen == 0 || yLen == 0 || z.length == 0 || f.length == 0 || f[0].length == 0)
            throw new NoDataException();
        if(xLen != f.length)
            throw new DimensionMismatchException(xLen, f.length);
        if(xLen != dFdX.length)
            throw new DimensionMismatchException(xLen, dFdX.length);
        if(xLen != dFdY.length)
            throw new DimensionMismatchException(xLen, dFdY.length);
        if(xLen != dFdZ.length)
            throw new DimensionMismatchException(xLen, dFdZ.length);
        if(xLen != d2FdXdY.length)
            throw new DimensionMismatchException(xLen, d2FdXdY.length);
        if(xLen != d2FdXdZ.length)
            throw new DimensionMismatchException(xLen, d2FdXdZ.length);
        if(xLen != d2FdYdZ.length)
            throw new DimensionMismatchException(xLen, d2FdYdZ.length);
        if(xLen != d3FdXdYdZ.length)
            throw new DimensionMismatchException(xLen, d3FdXdYdZ.length);
        MathArrays.checkOrder(x);
        MathArrays.checkOrder(y);
        MathArrays.checkOrder(z);
        xval = (double[])x.clone();
        yval = (double[])y.clone();
        zval = (double[])z.clone();
        int lastI = xLen - 1;
        int lastJ = yLen - 1;
        int lastK = zLen - 1;
        splines = new TricubicFunction[lastI][lastJ][lastK];
        for(int i = 0; i < lastI; i++)
        {
            if(f[i].length != yLen)
                throw new DimensionMismatchException(f[i].length, yLen);
            if(dFdX[i].length != yLen)
                throw new DimensionMismatchException(dFdX[i].length, yLen);
            if(dFdY[i].length != yLen)
                throw new DimensionMismatchException(dFdY[i].length, yLen);
            if(dFdZ[i].length != yLen)
                throw new DimensionMismatchException(dFdZ[i].length, yLen);
            if(d2FdXdY[i].length != yLen)
                throw new DimensionMismatchException(d2FdXdY[i].length, yLen);
            if(d2FdXdZ[i].length != yLen)
                throw new DimensionMismatchException(d2FdXdZ[i].length, yLen);
            if(d2FdYdZ[i].length != yLen)
                throw new DimensionMismatchException(d2FdYdZ[i].length, yLen);
            if(d3FdXdYdZ[i].length != yLen)
                throw new DimensionMismatchException(d3FdXdYdZ[i].length, yLen);
            int ip1 = i + 1;
            double xR = xval[ip1] - xval[i];
            for(int j = 0; j < lastJ; j++)
            {
                if(f[i][j].length != zLen)
                    throw new DimensionMismatchException(f[i][j].length, zLen);
                if(dFdX[i][j].length != zLen)
                    throw new DimensionMismatchException(dFdX[i][j].length, zLen);
                if(dFdY[i][j].length != zLen)
                    throw new DimensionMismatchException(dFdY[i][j].length, zLen);
                if(dFdZ[i][j].length != zLen)
                    throw new DimensionMismatchException(dFdZ[i][j].length, zLen);
                if(d2FdXdY[i][j].length != zLen)
                    throw new DimensionMismatchException(d2FdXdY[i][j].length, zLen);
                if(d2FdXdZ[i][j].length != zLen)
                    throw new DimensionMismatchException(d2FdXdZ[i][j].length, zLen);
                if(d2FdYdZ[i][j].length != zLen)
                    throw new DimensionMismatchException(d2FdYdZ[i][j].length, zLen);
                if(d3FdXdYdZ[i][j].length != zLen)
                    throw new DimensionMismatchException(d3FdXdYdZ[i][j].length, zLen);
                int jp1 = j + 1;
                double yR = yval[jp1] - yval[j];
                double xRyR = xR * yR;
                for(int k = 0; k < lastK; k++)
                {
                    int kp1 = k + 1;
                    double zR = zval[kp1] - zval[k];
                    double xRzR = xR * zR;
                    double yRzR = yR * zR;
                    double xRyRzR = xR * yRzR;
                    double beta[] = {
                        f[i][j][k], f[ip1][j][k], f[i][jp1][k], f[ip1][jp1][k], f[i][j][kp1], f[ip1][j][kp1], f[i][jp1][kp1], f[ip1][jp1][kp1], dFdX[i][j][k] * xR, dFdX[ip1][j][k] * xR, 
                        dFdX[i][jp1][k] * xR, dFdX[ip1][jp1][k] * xR, dFdX[i][j][kp1] * xR, dFdX[ip1][j][kp1] * xR, dFdX[i][jp1][kp1] * xR, dFdX[ip1][jp1][kp1] * xR, dFdY[i][j][k] * yR, dFdY[ip1][j][k] * yR, dFdY[i][jp1][k] * yR, dFdY[ip1][jp1][k] * yR, 
                        dFdY[i][j][kp1] * yR, dFdY[ip1][j][kp1] * yR, dFdY[i][jp1][kp1] * yR, dFdY[ip1][jp1][kp1] * yR, dFdZ[i][j][k] * zR, dFdZ[ip1][j][k] * zR, dFdZ[i][jp1][k] * zR, dFdZ[ip1][jp1][k] * zR, dFdZ[i][j][kp1] * zR, dFdZ[ip1][j][kp1] * zR, 
                        dFdZ[i][jp1][kp1] * zR, dFdZ[ip1][jp1][kp1] * zR, d2FdXdY[i][j][k] * xRyR, d2FdXdY[ip1][j][k] * xRyR, d2FdXdY[i][jp1][k] * xRyR, d2FdXdY[ip1][jp1][k] * xRyR, d2FdXdY[i][j][kp1] * xRyR, d2FdXdY[ip1][j][kp1] * xRyR, d2FdXdY[i][jp1][kp1] * xRyR, d2FdXdY[ip1][jp1][kp1] * xRyR, 
                        d2FdXdZ[i][j][k] * xRzR, d2FdXdZ[ip1][j][k] * xRzR, d2FdXdZ[i][jp1][k] * xRzR, d2FdXdZ[ip1][jp1][k] * xRzR, d2FdXdZ[i][j][kp1] * xRzR, d2FdXdZ[ip1][j][kp1] * xRzR, d2FdXdZ[i][jp1][kp1] * xRzR, d2FdXdZ[ip1][jp1][kp1] * xRzR, d2FdYdZ[i][j][k] * yRzR, d2FdYdZ[ip1][j][k] * yRzR, 
                        d2FdYdZ[i][jp1][k] * yRzR, d2FdYdZ[ip1][jp1][k] * yRzR, d2FdYdZ[i][j][kp1] * yRzR, d2FdYdZ[ip1][j][kp1] * yRzR, d2FdYdZ[i][jp1][kp1] * yRzR, d2FdYdZ[ip1][jp1][kp1] * yRzR, d3FdXdYdZ[i][j][k] * xRyRzR, d3FdXdYdZ[ip1][j][k] * xRyRzR, d3FdXdYdZ[i][jp1][k] * xRyRzR, d3FdXdYdZ[ip1][jp1][k] * xRyRzR, 
                        d3FdXdYdZ[i][j][kp1] * xRyRzR, d3FdXdYdZ[ip1][j][kp1] * xRyRzR, d3FdXdYdZ[i][jp1][kp1] * xRyRzR, d3FdXdYdZ[ip1][jp1][kp1] * xRyRzR
                    };
                    splines[i][j][k] = new TricubicFunction(computeCoefficients(beta));
                }

            }

        }

    }

    public double value(double x, double y, double z)
        throws OutOfRangeException
    {
        int i = searchIndex(x, xval);
        if(i == -1)
            throw new OutOfRangeException(Double.valueOf(x), Double.valueOf(xval[0]), Double.valueOf(xval[xval.length - 1]));
        int j = searchIndex(y, yval);
        if(j == -1)
            throw new OutOfRangeException(Double.valueOf(y), Double.valueOf(yval[0]), Double.valueOf(yval[yval.length - 1]));
        int k = searchIndex(z, zval);
        if(k == -1)
        {
            throw new OutOfRangeException(Double.valueOf(z), Double.valueOf(zval[0]), Double.valueOf(zval[zval.length - 1]));
        } else
        {
            double xN = (x - xval[i]) / (xval[i + 1] - xval[i]);
            double yN = (y - yval[j]) / (yval[j + 1] - yval[j]);
            double zN = (z - zval[k]) / (zval[k + 1] - zval[k]);
            return splines[i][j][k].value(xN, yN, zN);
        }
    }

    public boolean isValidPoint(double x, double y, double z)
    {
        return x >= xval[0] && x <= xval[xval.length - 1] && y >= yval[0] && y <= yval[yval.length - 1] && z >= zval[0] && z <= zval[zval.length - 1];
    }

    private int searchIndex(double c, double val[])
    {
        if(c < val[0])
            return -1;
        int max = val.length;
        for(int i = 1; i < max; i++)
            if(c <= val[i])
                return i - 1;

        return -1;
    }

    private double[] computeCoefficients(double beta[])
    {
        int sz = 64;
        double a[] = new double[64];
        for(int i = 0; i < 64; i++)
        {
            double result = 0.0D;
            double row[] = AINV[i];
            for(int j = 0; j < 64; j++)
                result += row[j] * beta[j];

            a[i] = result;
        }

        return a;
    }

    private static final double AINV[][] = {
        {
            1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            -3D, 3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, -1D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            2D, -2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -3D, 3D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, -2D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 2D, -2D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 1.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            -3D, 0.0D, 3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, -1D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -3D, 0.0D, 
            3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, -2D, 0.0D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            9D, -9D, -9D, 9D, 0.0D, 0.0D, 0.0D, 0.0D, 6D, 3D, 
            -6D, -3D, 0.0D, 0.0D, 0.0D, 0.0D, 6D, -6D, 3D, -3D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 4D, 2D, 2D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            -6D, 6D, 6D, -6D, 0.0D, 0.0D, 0.0D, 0.0D, -3D, -3D, 
            3D, 3D, 0.0D, 0.0D, 0.0D, 0.0D, -4D, 4D, -2D, 2D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, -2D, -2D, -1D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            2D, 0.0D, -2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 1.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 2D, 0.0D, 
            -2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 1.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            -6D, 6D, 6D, -6D, 0.0D, 0.0D, 0.0D, 0.0D, -4D, -2D, 
            4D, 2D, 0.0D, 0.0D, 0.0D, 0.0D, -3D, 3D, -3D, 3D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, -2D, -1D, -2D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            4D, -4D, -4D, 4D, 0.0D, 0.0D, 0.0D, 0.0D, 2D, 2D, 
            -2D, -2D, 0.0D, 0.0D, 0.0D, 0.0D, 2D, -2D, 2D, -2D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 1.0D, 1.0D, 1.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, -3D, 3D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            -2D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 2D, -2D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            1.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -3D, 3D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, -1D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 2D, -2D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, -3D, 0.0D, 3D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, 
            -1D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            -3D, 0.0D, 3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, -1D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 9D, -9D, -9D, 9D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            6D, 3D, -6D, -3D, 0.0D, 0.0D, 0.0D, 0.0D, 6D, -6D, 
            3D, -3D, 0.0D, 0.0D, 0.0D, 0.0D, 4D, 2D, 2D, 1.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, -6D, 6D, 6D, -6D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            -3D, -3D, 3D, 3D, 0.0D, 0.0D, 0.0D, 0.0D, -4D, 4D, 
            -2D, 2D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, -2D, -1D, -1D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 2D, 0.0D, -2D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 
            1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            2D, 0.0D, -2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 1.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, -6D, 6D, 6D, -6D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            -4D, -2D, 4D, 2D, 0.0D, 0.0D, 0.0D, 0.0D, -3D, 3D, 
            -3D, 3D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, -1D, -2D, -1D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 4D, -4D, -4D, 4D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            2D, 2D, -2D, -2D, 0.0D, 0.0D, 0.0D, 0.0D, 2D, -2D, 
            2D, -2D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 1.0D, 1.0D, 1.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            -3D, 0.0D, 0.0D, 0.0D, 3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, 0.0D, 0.0D, -1D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -3D, 0.0D, 
            0.0D, 0.0D, 3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            -2D, 0.0D, 0.0D, 0.0D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            9D, -9D, 0.0D, 0.0D, -9D, 9D, 0.0D, 0.0D, 6D, 3D, 
            0.0D, 0.0D, -6D, -3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 6D, -6D, 0.0D, 0.0D, 3D, -3D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            4D, 2D, 0.0D, 0.0D, 2D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            -6D, 6D, 0.0D, 0.0D, 6D, -6D, 0.0D, 0.0D, -3D, -3D, 
            0.0D, 0.0D, 3D, 3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, -4D, 4D, 0.0D, 0.0D, -2D, 2D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            -2D, -2D, 0.0D, 0.0D, -1D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -3D, 0.0D, 0.0D, 0.0D, 
            3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, 
            0.0D, 0.0D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, -3D, 0.0D, 0.0D, 0.0D, 3D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, 0.0D, 0.0D, 
            -1D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 9D, -9D, 0.0D, 0.0D, 
            -9D, 9D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 6D, 3D, 0.0D, 0.0D, -6D, -3D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 6D, -6D, 
            0.0D, 0.0D, 3D, -3D, 0.0D, 0.0D, 4D, 2D, 0.0D, 0.0D, 
            2D, 1.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -6D, 6D, 0.0D, 0.0D, 
            6D, -6D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, -3D, -3D, 0.0D, 0.0D, 3D, 3D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -4D, 4D, 
            0.0D, 0.0D, -2D, 2D, 0.0D, 0.0D, -2D, -2D, 0.0D, 0.0D, 
            -1D, -1D, 0.0D, 0.0D
        }, {
            9D, 0.0D, -9D, 0.0D, -9D, 0.0D, 9D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 6D, 0.0D, 3D, 0.0D, 
            -6D, 0.0D, -3D, 0.0D, 6D, 0.0D, -6D, 0.0D, 3D, 0.0D, 
            -3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 4D, 0.0D, 
            2D, 0.0D, 2D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 9D, 0.0D, 
            -9D, 0.0D, -9D, 0.0D, 9D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 6D, 0.0D, 3D, 0.0D, -6D, 0.0D, -3D, 0.0D, 
            6D, 0.0D, -6D, 0.0D, 3D, 0.0D, -3D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 4D, 0.0D, 2D, 0.0D, 
            2D, 0.0D, 1.0D, 0.0D
        }, {
            -27D, 27D, 27D, -27D, 27D, -27D, -27D, 27D, -18D, -9D, 
            18D, 9D, 18D, 9D, -18D, -9D, -18D, 18D, -9D, 9D, 
            18D, -18D, 9D, -9D, -18D, 18D, 18D, -18D, -9D, 9D, 
            9D, -9D, -12D, -6D, -6D, -3D, 12D, 6D, 6D, 3D, 
            -12D, -6D, 12D, 6D, -6D, -3D, 6D, 3D, -12D, 12D, 
            -6D, 6D, -6D, 6D, -3D, 3D, -8D, -4D, -4D, -2D, 
            -4D, -2D, -2D, -1D
        }, {
            18D, -18D, -18D, 18D, -18D, 18D, 18D, -18D, 9D, 9D, 
            -9D, -9D, -9D, -9D, 9D, 9D, 12D, -12D, 6D, -6D, 
            -12D, 12D, -6D, 6D, 12D, -12D, -12D, 12D, 6D, -6D, 
            -6D, 6D, 6D, 6D, 3D, 3D, -6D, -6D, -3D, -3D, 
            6D, 6D, -6D, -6D, 3D, 3D, -3D, -3D, 8D, -8D, 
            4D, -4D, 4D, -4D, 2D, -2D, 4D, 4D, 2D, 2D, 
            2D, 2D, 1.0D, 1.0D
        }, {
            -6D, 0.0D, 6D, 0.0D, 6D, 0.0D, -6D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -3D, 0.0D, -3D, 0.0D, 
            3D, 0.0D, 3D, 0.0D, -4D, 0.0D, 4D, 0.0D, -2D, 0.0D, 
            2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, 
            -2D, 0.0D, -1D, 0.0D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -6D, 0.0D, 
            6D, 0.0D, 6D, 0.0D, -6D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, -3D, 0.0D, -3D, 0.0D, 3D, 0.0D, 3D, 0.0D, 
            -4D, 0.0D, 4D, 0.0D, -2D, 0.0D, 2D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, -2D, 0.0D, 
            -1D, 0.0D, -1D, 0.0D
        }, {
            18D, -18D, -18D, 18D, -18D, 18D, 18D, -18D, 12D, 6D, 
            -12D, -6D, -12D, -6D, 12D, 6D, 9D, -9D, 9D, -9D, 
            -9D, 9D, -9D, 9D, 12D, -12D, -12D, 12D, 6D, -6D, 
            -6D, 6D, 6D, 3D, 6D, 3D, -6D, -3D, -6D, -3D, 
            8D, 4D, -8D, -4D, 4D, 2D, -4D, -2D, 6D, -6D, 
            6D, -6D, 3D, -3D, 3D, -3D, 4D, 2D, 4D, 2D, 
            2D, 1.0D, 2D, 1.0D
        }, {
            -12D, 12D, 12D, -12D, 12D, -12D, -12D, 12D, -6D, -6D, 
            6D, 6D, 6D, 6D, -6D, -6D, -6D, 6D, -6D, 6D, 
            6D, -6D, 6D, -6D, -8D, 8D, 8D, -8D, -4D, 4D, 
            4D, -4D, -3D, -3D, -3D, -3D, 3D, 3D, 3D, 3D, 
            -4D, -4D, 4D, 4D, -2D, -2D, 2D, 2D, -4D, 4D, 
            -4D, 4D, -2D, 2D, -2D, 2D, -2D, -2D, -2D, -2D, 
            -1D, -1D, -1D, -1D
        }, {
            2D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 2D, 0.0D, 
            0.0D, 0.0D, -2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            1.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            -6D, 6D, 0.0D, 0.0D, 6D, -6D, 0.0D, 0.0D, -4D, -2D, 
            0.0D, 0.0D, 4D, 2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, -3D, 3D, 0.0D, 0.0D, -3D, 3D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            -2D, -1D, 0.0D, 0.0D, -2D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            4D, -4D, 0.0D, 0.0D, -4D, 4D, 0.0D, 0.0D, 2D, 2D, 
            0.0D, 0.0D, -2D, -2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 2D, -2D, 0.0D, 0.0D, 2D, -2D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            1.0D, 1.0D, 0.0D, 0.0D, 1.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 2D, 0.0D, 0.0D, 0.0D, 
            -2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 
            0.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 2D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 
            1.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -6D, 6D, 0.0D, 0.0D, 
            6D, -6D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, -4D, -2D, 0.0D, 0.0D, 4D, 2D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -3D, 3D, 
            0.0D, 0.0D, -3D, 3D, 0.0D, 0.0D, -2D, -1D, 0.0D, 0.0D, 
            -2D, -1D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 4D, -4D, 0.0D, 0.0D, 
            -4D, 4D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 2D, 2D, 0.0D, 0.0D, -2D, -2D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 2D, -2D, 
            0.0D, 0.0D, 2D, -2D, 0.0D, 0.0D, 1.0D, 1.0D, 0.0D, 0.0D, 
            1.0D, 1.0D, 0.0D, 0.0D
        }, {
            -6D, 0.0D, 6D, 0.0D, 6D, 0.0D, -6D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -4D, 0.0D, -2D, 0.0D, 
            4D, 0.0D, 2D, 0.0D, -3D, 0.0D, 3D, 0.0D, -3D, 0.0D, 
            3D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, 
            -1D, 0.0D, -2D, 0.0D, -1D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -6D, 0.0D, 
            6D, 0.0D, 6D, 0.0D, -6D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, -4D, 0.0D, -2D, 0.0D, 4D, 0.0D, 2D, 0.0D, 
            -3D, 0.0D, 3D, 0.0D, -3D, 0.0D, 3D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, -2D, 0.0D, -1D, 0.0D, 
            -2D, 0.0D, -1D, 0.0D
        }, {
            18D, -18D, -18D, 18D, -18D, 18D, 18D, -18D, 12D, 6D, 
            -12D, -6D, -12D, -6D, 12D, 6D, 12D, -12D, 6D, -6D, 
            -12D, 12D, -6D, 6D, 9D, -9D, -9D, 9D, 9D, -9D, 
            -9D, 9D, 8D, 4D, 4D, 2D, -8D, -4D, -4D, -2D, 
            6D, 3D, -6D, -3D, 6D, 3D, -6D, -3D, 6D, -6D, 
            3D, -3D, 6D, -6D, 3D, -3D, 4D, 2D, 2D, 1.0D, 
            4D, 2D, 2D, 1.0D
        }, {
            -12D, 12D, 12D, -12D, 12D, -12D, -12D, 12D, -6D, -6D, 
            6D, 6D, 6D, 6D, -6D, -6D, -8D, 8D, -4D, 4D, 
            8D, -8D, 4D, -4D, -6D, 6D, 6D, -6D, -6D, 6D, 
            6D, -6D, -4D, -4D, -2D, -2D, 4D, 4D, 2D, 2D, 
            -3D, -3D, 3D, 3D, -3D, -3D, 3D, 3D, -4D, 4D, 
            -2D, 2D, -4D, 4D, -2D, 2D, -2D, -2D, -1D, -1D, 
            -2D, -2D, -1D, -1D
        }, {
            4D, 0.0D, -4D, 0.0D, -4D, 0.0D, 4D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 2D, 0.0D, 2D, 0.0D, 
            -2D, 0.0D, -2D, 0.0D, 2D, 0.0D, -2D, 0.0D, 2D, 0.0D, 
            -2D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 
            1.0D, 0.0D, 1.0D, 0.0D, 1.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D
        }, {
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 4D, 0.0D, 
            -4D, 0.0D, -4D, 0.0D, 4D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 2D, 0.0D, 2D, 0.0D, -2D, 0.0D, -2D, 0.0D, 
            2D, 0.0D, -2D, 0.0D, 2D, 0.0D, -2D, 0.0D, 0.0D, 0.0D, 
            0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 1.0D, 0.0D, 1.0D, 0.0D, 
            1.0D, 0.0D, 1.0D, 0.0D
        }, {
            -12D, 12D, 12D, -12D, 12D, -12D, -12D, 12D, -8D, -4D, 
            8D, 4D, 8D, 4D, -8D, -4D, -6D, 6D, -6D, 6D, 
            6D, -6D, 6D, -6D, -6D, 6D, 6D, -6D, -6D, 6D, 
            6D, -6D, -4D, -2D, -4D, -2D, 4D, 2D, 4D, 2D, 
            -4D, -2D, 4D, 2D, -4D, -2D, 4D, 2D, -3D, 3D, 
            -3D, 3D, -3D, 3D, -3D, 3D, -2D, -1D, -2D, -1D, 
            -2D, -1D, -2D, -1D
        }, {
            8D, -8D, -8D, 8D, -8D, 8D, 8D, -8D, 4D, 4D, 
            -4D, -4D, -4D, -4D, 4D, 4D, 4D, -4D, 4D, -4D, 
            -4D, 4D, -4D, 4D, 4D, -4D, -4D, 4D, 4D, -4D, 
            -4D, 4D, 2D, 2D, 2D, 2D, -2D, -2D, -2D, -2D, 
            2D, 2D, -2D, -2D, 2D, 2D, -2D, -2D, 2D, -2D, 
            2D, -2D, 2D, -2D, 2D, -2D, 1.0D, 1.0D, 1.0D, 1.0D, 
            1.0D, 1.0D, 1.0D, 1.0D
        }
    };
    private final double xval[];
    private final double yval[];
    private final double zval[];
    private final TricubicFunction splines[][][];

}
