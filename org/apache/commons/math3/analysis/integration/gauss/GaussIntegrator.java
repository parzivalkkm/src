// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GaussIntegrator.java

package org.apache.commons.math3.analysis.integration.gauss;

import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.NonMonotonicSequenceException;
import org.apache.commons.math3.util.MathArrays;
import org.apache.commons.math3.util.Pair;

public class GaussIntegrator
{

    public GaussIntegrator(double points[], double weights[])
        throws NonMonotonicSequenceException, DimensionMismatchException
    {
        if(points.length != weights.length)
        {
            throw new DimensionMismatchException(points.length, weights.length);
        } else
        {
            MathArrays.checkOrder(points, org.apache.commons.math3.util.MathArrays.OrderDirection.INCREASING, true, true);
            this.points = (double[])points.clone();
            this.weights = (double[])weights.clone();
            return;
        }
    }

    public GaussIntegrator(Pair pointsAndWeights)
        throws NonMonotonicSequenceException
    {
        this((double[])pointsAndWeights.getFirst(), (double[])pointsAndWeights.getSecond());
    }

    public double integrate(UnivariateFunction f)
    {
        double s = 0.0D;
        double c = 0.0D;
        for(int i = 0; i < points.length; i++)
        {
            double x = points[i];
            double w = weights[i];
            double y = w * f.value(x) - c;
            double t = s + y;
            c = t - s - y;
            s = t;
        }

        return s;
    }

    public int getNumberOfPoints()
    {
        return points.length;
    }

    public double getPoint(int index)
    {
        return points[index];
    }

    public double getWeight(int index)
    {
        return weights[index];
    }

    private final double points[];
    private final double weights[];
}
