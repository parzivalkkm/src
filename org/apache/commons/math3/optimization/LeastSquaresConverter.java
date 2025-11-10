// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LeastSquaresConverter.java

package org.apache.commons.math3.optimization;

import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.analysis.MultivariateVectorFunction;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.linear.RealMatrix;

/**
 * @deprecated Class LeastSquaresConverter is deprecated
 */

public class LeastSquaresConverter
    implements MultivariateFunction
{

    public LeastSquaresConverter(MultivariateVectorFunction function, double observations[])
    {
        this.function = function;
        this.observations = (double[])observations.clone();
        weights = null;
        scale = null;
    }

    public LeastSquaresConverter(MultivariateVectorFunction function, double observations[], double weights[])
    {
        if(observations.length != weights.length)
        {
            throw new DimensionMismatchException(observations.length, weights.length);
        } else
        {
            this.function = function;
            this.observations = (double[])observations.clone();
            this.weights = (double[])weights.clone();
            scale = null;
            return;
        }
    }

    public LeastSquaresConverter(MultivariateVectorFunction function, double observations[], RealMatrix scale)
    {
        if(observations.length != scale.getColumnDimension())
        {
            throw new DimensionMismatchException(observations.length, scale.getColumnDimension());
        } else
        {
            this.function = function;
            this.observations = (double[])observations.clone();
            weights = null;
            this.scale = scale.copy();
            return;
        }
    }

    public double value(double point[])
    {
        double residuals[] = function.value(point);
        if(residuals.length != observations.length)
            throw new DimensionMismatchException(residuals.length, observations.length);
        for(int i = 0; i < residuals.length; i++)
            residuals[i] -= observations[i];

        double sumSquares = 0.0D;
        if(weights != null)
        {
            for(int i = 0; i < residuals.length; i++)
            {
                double ri = residuals[i];
                sumSquares += weights[i] * ri * ri;
            }

        } else
        if(scale != null)
        {
            double arr$[] = scale.operate(residuals);
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                double yi = arr$[i$];
                sumSquares += yi * yi;
            }

        } else
        {
            double arr$[] = residuals;
            int len$ = arr$.length;
            for(int i$ = 0; i$ < len$; i$++)
            {
                double ri = arr$[i$];
                sumSquares += ri * ri;
            }

        }
        return sumSquares;
    }

    private final MultivariateVectorFunction function;
    private final double observations[];
    private final double weights[];
    private final RealMatrix scale;
}
