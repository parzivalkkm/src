// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BicubicInterpolatingFunction.java

package org.apache.commons.math3.analysis.interpolation;

import org.apache.commons.math3.analysis.BivariateFunction;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.util.MathArrays;

class BicubicFunction
    implements BivariateFunction
{

    public BicubicFunction(double coeff[])
    {
        for(int j = 0; j < 4; j++)
        {
            double aJ[] = a[j];
            for(int i = 0; i < 4; i++)
                aJ[i] = coeff[i * 4 + j];

        }

    }

    public double value(double x, double y)
    {
        if(x < 0.0D || x > 1.0D)
            throw new OutOfRangeException(Double.valueOf(x), Integer.valueOf(0), Integer.valueOf(1));
        if(y < 0.0D || y > 1.0D)
        {
            throw new OutOfRangeException(Double.valueOf(y), Integer.valueOf(0), Integer.valueOf(1));
        } else
        {
            double x2 = x * x;
            double x3 = x2 * x;
            double pX[] = {
                1.0D, x, x2, x3
            };
            double y2 = y * y;
            double y3 = y2 * y;
            double pY[] = {
                1.0D, y, y2, y3
            };
            return apply(pX, pY, a);
        }
    }

    private double apply(double pX[], double pY[], double coeff[][])
    {
        double result = 0.0D;
        for(int i = 0; i < 4; i++)
        {
            double r = MathArrays.linearCombination(coeff[i], pY);
            result += r * pX[i];
        }

        return result;
    }

    private static final short N = 4;
    private final double a[][] = new double[4][4];
}
