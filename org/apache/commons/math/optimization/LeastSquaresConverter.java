// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LeastSquaresConverter.java

package org.apache.commons.math.optimization;

import org.apache.commons.math.FunctionEvaluationException;
import org.apache.commons.math.MathRuntimeException;
import org.apache.commons.math.analysis.MultivariateRealFunction;
import org.apache.commons.math.analysis.MultivariateVectorialFunction;
import org.apache.commons.math.linear.RealMatrix;

public class LeastSquaresConverter
    implements MultivariateRealFunction
{

    public LeastSquaresConverter(MultivariateVectorialFunction function, double observations[])
    {
        this.function = function;
        this.observations = (double[])observations.clone();
        weights = null;
        scale = null;
    }

    public LeastSquaresConverter(MultivariateVectorialFunction function, double observations[], double weights[])
        throws IllegalArgumentException
    {
        if(observations.length != weights.length)
        {
            throw MathRuntimeException.createIllegalArgumentException("dimension mismatch {0} != {1}", new Object[] {
                Integer.valueOf(observations.length), Integer.valueOf(weights.length)
            });
        } else
        {
            this.function = function;
            this.observations = (double[])observations.clone();
            this.weights = (double[])weights.clone();
            scale = null;
            return;
        }
    }

    public LeastSquaresConverter(MultivariateVectorialFunction function, double observations[], RealMatrix scale)
        throws IllegalArgumentException
    {
        if(observations.length != scale.getColumnDimension())
        {
            throw MathRuntimeException.createIllegalArgumentException("dimension mismatch {0} != {1}", new Object[] {
                Integer.valueOf(observations.length), Integer.valueOf(scale.getColumnDimension())
            });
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
        throws FunctionEvaluationException
    {
        double residuals[] = function.value(point);
        if(residuals.length != observations.length)
            throw new FunctionEvaluationException(point, "dimension mismatch {0} != {1}", new Object[] {
                Integer.valueOf(residuals.length), Integer.valueOf(observations.length)
            });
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

    private final MultivariateVectorialFunction function;
    private final double observations[];
    private final double weights[];
    private final RealMatrix scale;
}
