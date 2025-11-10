// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PolynomialFunctionLagrangeForm.java

package org.apache.commons.math3.analysis.polynomials;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathArrays;

public class PolynomialFunctionLagrangeForm
    implements UnivariateFunction
{

    public PolynomialFunctionLagrangeForm(double x[], double y[])
        throws DimensionMismatchException, NumberIsTooSmallException, NonMonotonicSequenceException
    {
        this.x = new double[x.length];
        this.y = new double[y.length];
        System.arraycopy(x, 0, this.x, 0, x.length);
        System.arraycopy(y, 0, this.y, 0, y.length);
        coefficientsComputed = false;
        if(!verifyInterpolationArray(x, y, false))
        {
            MathArrays.sortInPlace(this.x, new double[][] {
                this.y
            });
            verifyInterpolationArray(this.x, this.y, true);
        }
    }

    public double value(double z)
    {
        return evaluateInternal(x, y, z);
    }

    public int degree()
    {
        return x.length - 1;
    }

    public double[] getInterpolatingPoints()
    {
        double out[] = new double[x.length];
        System.arraycopy(x, 0, out, 0, x.length);
        return out;
    }

    public double[] getInterpolatingValues()
    {
        double out[] = new double[y.length];
        System.arraycopy(y, 0, out, 0, y.length);
        return out;
    }

    public double[] getCoefficients()
    {
        if(!coefficientsComputed)
            computeCoefficients();
        double out[] = new double[coefficients.length];
        System.arraycopy(coefficients, 0, out, 0, coefficients.length);
        return out;
    }

    public static double evaluate(double x[], double y[], double z)
        throws DimensionMismatchException, NumberIsTooSmallException, NonMonotonicSequenceException
    {
        if(verifyInterpolationArray(x, y, false))
        {
            return evaluateInternal(x, y, z);
        } else
        {
            double xNew[] = new double[x.length];
            double yNew[] = new double[y.length];
            System.arraycopy(x, 0, xNew, 0, x.length);
            System.arraycopy(y, 0, yNew, 0, y.length);
            MathArrays.sortInPlace(xNew, new double[][] {
                yNew
            });
            verifyInterpolationArray(xNew, yNew, true);
            return evaluateInternal(xNew, yNew, z);
        }
    }

    private static double evaluateInternal(double x[], double y[], double z)
    {
        int nearest = 0;
        int n = x.length;
        double c[] = new double[n];
        double d[] = new double[n];
        double min_dist = (1.0D / 0.0D);
        for(int i = 0; i < n; i++)
        {
            c[i] = y[i];
            d[i] = y[i];
            double dist = FastMath.abs(z - x[i]);
            if(dist < min_dist)
            {
                nearest = i;
                min_dist = dist;
            }
        }

        double value = y[nearest];
        for(int i = 1; i < n; i++)
        {
            for(int j = 0; j < n - i; j++)
            {
                double tc = x[j] - z;
                double td = x[i + j] - z;
                double divider = x[j] - x[i + j];
                double w = (c[j + 1] - d[j]) / divider;
                c[j] = tc * w;
                d[j] = td * w;
            }

            if((double)nearest < 0.5D * (double)((n - i) + 1))
            {
                value += c[nearest];
            } else
            {
                nearest--;
                value += d[nearest];
            }
        }

        return value;
    }

    protected void computeCoefficients()
    {
        int n = degree() + 1;
        coefficients = new double[n];
        for(int i = 0; i < n; i++)
            coefficients[i] = 0.0D;

        double c[] = new double[n + 1];
        c[0] = 1.0D;
        for(int i = 0; i < n; i++)
        {
            for(int j = i; j > 0; j--)
                c[j] = c[j - 1] - c[j] * x[i];

            c[0] *= -x[i];
            c[i + 1] = 1.0D;
        }

        double tc[] = new double[n];
        for(int i = 0; i < n; i++)
        {
            double d = 1.0D;
            for(int j = 0; j < n; j++)
                if(i != j)
                    d *= x[i] - x[j];

            double t = y[i] / d;
            tc[n - 1] = c[n];
            coefficients[n - 1] += t * tc[n - 1];
            for(int j = n - 2; j >= 0; j--)
            {
                tc[j] = c[j + 1] + tc[j + 1] * x[i];
                coefficients[j] += t * tc[j];
            }

        }

        coefficientsComputed = true;
    }

    public static boolean verifyInterpolationArray(double x[], double y[], boolean abort)
        throws DimensionMismatchException, NumberIsTooSmallException, NonMonotonicSequenceException
    {
        if(x.length != y.length)
            throw new DimensionMismatchException(x.length, y.length);
        if(x.length < 2)
            throw new NumberIsTooSmallException(LocalizedFormats.WRONG_NUMBER_OF_POINTS, Integer.valueOf(2), Integer.valueOf(x.length), true);
        else
            return MathArrays.checkOrder(x, org.apache.commons.math3.util.MathArrays.OrderDirection.INCREASING, true, abort);
    }

    private double coefficients[];
    private final double x[];
    private final double y[];
    private boolean coefficientsComputed;
}
