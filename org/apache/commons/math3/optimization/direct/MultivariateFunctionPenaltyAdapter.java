// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateFunctionPenaltyAdapter.java

package org.apache.commons.math3.optimization.direct;

import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

/**
 * @deprecated Class MultivariateFunctionPenaltyAdapter is deprecated
 */

public class MultivariateFunctionPenaltyAdapter
    implements MultivariateFunction
{

    public MultivariateFunctionPenaltyAdapter(MultivariateFunction bounded, double lower[], double upper[], double offset, double scale[])
    {
        MathUtils.checkNotNull(lower);
        MathUtils.checkNotNull(upper);
        MathUtils.checkNotNull(scale);
        if(lower.length != upper.length)
            throw new DimensionMismatchException(lower.length, upper.length);
        if(lower.length != scale.length)
            throw new DimensionMismatchException(lower.length, scale.length);
        for(int i = 0; i < lower.length; i++)
            if(upper[i] < lower[i])
                throw new NumberIsTooSmallException(Double.valueOf(upper[i]), Double.valueOf(lower[i]), true);

        this.bounded = bounded;
        this.lower = (double[])lower.clone();
        this.upper = (double[])upper.clone();
        this.offset = offset;
        this.scale = (double[])scale.clone();
    }

    public double value(double point[])
    {
        for(int i = 0; i < scale.length; i++)
            if(point[i] < lower[i] || point[i] > upper[i])
            {
                double sum = 0.0D;
                for(int j = i; j < scale.length; j++)
                {
                    double overshoot;
                    if(point[j] < lower[j])
                        overshoot = scale[j] * (lower[j] - point[j]);
                    else
                    if(point[j] > upper[j])
                        overshoot = scale[j] * (point[j] - upper[j]);
                    else
                        overshoot = 0.0D;
                    sum += FastMath.sqrt(overshoot);
                }

                return offset + sum;
            }

        return bounded.value(point);
    }

    private final MultivariateFunction bounded;
    private final double lower[];
    private final double upper[];
    private final double offset;
    private final double scale[];
}
