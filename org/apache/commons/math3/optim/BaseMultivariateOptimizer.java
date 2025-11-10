// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BaseMultivariateOptimizer.java

package org.apache.commons.math3.optim;

import org.apache.commons.math3.exception.*;

// Referenced classes of package org.apache.commons.math3.optim:
//            BaseOptimizer, InitialGuess, SimpleBounds, ConvergenceChecker, 
//            OptimizationData

public abstract class BaseMultivariateOptimizer extends BaseOptimizer
{

    protected BaseMultivariateOptimizer(ConvergenceChecker checker)
    {
        super(checker);
    }

    public transient Object optimize(OptimizationData optData[])
    {
        return super.optimize(optData);
    }

    protected transient void parseOptimizationData(OptimizationData optData[])
    {
        super.parseOptimizationData(optData);
        OptimizationData arr$[] = optData;
        int len$ = arr$.length;
        for(int i$ = 0; i$ < len$; i$++)
        {
            OptimizationData data = arr$[i$];
            if(data instanceof InitialGuess)
            {
                start = ((InitialGuess)data).getInitialGuess();
                continue;
            }
            if(data instanceof SimpleBounds)
            {
                SimpleBounds bounds = (SimpleBounds)data;
                lowerBound = bounds.getLower();
                upperBound = bounds.getUpper();
            }
        }

        checkParameters();
    }

    public double[] getStartPoint()
    {
        return start != null ? (double[])start.clone() : null;
    }

    public double[] getLowerBound()
    {
        return lowerBound != null ? (double[])lowerBound.clone() : null;
    }

    public double[] getUpperBound()
    {
        return upperBound != null ? (double[])upperBound.clone() : null;
    }

    private void checkParameters()
    {
        if(start != null)
        {
            int dim = start.length;
            if(lowerBound != null)
            {
                if(lowerBound.length != dim)
                    throw new DimensionMismatchException(lowerBound.length, dim);
                for(int i = 0; i < dim; i++)
                {
                    double v = start[i];
                    double lo = lowerBound[i];
                    if(v < lo)
                        throw new NumberIsTooSmallException(Double.valueOf(v), Double.valueOf(lo), true);
                }

            }
            if(upperBound != null)
            {
                if(upperBound.length != dim)
                    throw new DimensionMismatchException(upperBound.length, dim);
                for(int i = 0; i < dim; i++)
                {
                    double v = start[i];
                    double hi = upperBound[i];
                    if(v > hi)
                        throw new NumberIsTooLargeException(Double.valueOf(v), Double.valueOf(hi), true);
                }

            }
        }
    }

    private double start[];
    private double lowerBound[];
    private double upperBound[];
}
