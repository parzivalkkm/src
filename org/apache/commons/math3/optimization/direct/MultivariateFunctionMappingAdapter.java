// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MultivariateFunctionMappingAdapter.java

package org.apache.commons.math3.optimization.direct;

import org.apache.commons.math3.analysis.MultivariateFunction;
import org.apache.commons.math3.analysis.UnivariateFunction;
import org.apache.commons.math3.analysis.function.Logit;
import org.apache.commons.math3.analysis.function.Sigmoid;
import org.apache.commons.math3.exception.DimensionMismatchException;
import org.apache.commons.math3.exception.NumberIsTooSmallException;
import org.apache.commons.math3.util.FastMath;
import org.apache.commons.math3.util.MathUtils;

/**
 * @deprecated Class MultivariateFunctionMappingAdapter is deprecated
 */

public class MultivariateFunctionMappingAdapter
    implements MultivariateFunction
{
    private static class LowerUpperBoundMapper
        implements Mapper
    {

        public double unboundedToBounded(double y)
        {
            return boundingFunction.value(y);
        }

        public double boundedToUnbounded(double x)
        {
            return unboundingFunction.value(x);
        }

        private final UnivariateFunction boundingFunction;
        private final UnivariateFunction unboundingFunction;

        public LowerUpperBoundMapper(double lower, double upper)
        {
            boundingFunction = new Sigmoid(lower, upper);
            unboundingFunction = new Logit(lower, upper);
        }
    }

    private static class UpperBoundMapper
        implements Mapper
    {

        public double unboundedToBounded(double y)
        {
            return upper - FastMath.exp(-y);
        }

        public double boundedToUnbounded(double x)
        {
            return -FastMath.log(upper - x);
        }

        private final double upper;

        public UpperBoundMapper(double upper)
        {
            this.upper = upper;
        }
    }

    private static class LowerBoundMapper
        implements Mapper
    {

        public double unboundedToBounded(double y)
        {
            return lower + FastMath.exp(y);
        }

        public double boundedToUnbounded(double x)
        {
            return FastMath.log(x - lower);
        }

        private final double lower;

        public LowerBoundMapper(double lower)
        {
            this.lower = lower;
        }
    }

    private static class NoBoundsMapper
        implements Mapper
    {

        public double unboundedToBounded(double y)
        {
            return y;
        }

        public double boundedToUnbounded(double x)
        {
            return x;
        }

        public NoBoundsMapper()
        {
        }
    }

    private static interface Mapper
    {

        public abstract double unboundedToBounded(double d);

        public abstract double boundedToUnbounded(double d);
    }


    public MultivariateFunctionMappingAdapter(MultivariateFunction bounded, double lower[], double upper[])
    {
        MathUtils.checkNotNull(lower);
        MathUtils.checkNotNull(upper);
        if(lower.length != upper.length)
            throw new DimensionMismatchException(lower.length, upper.length);
        for(int i = 0; i < lower.length; i++)
            if(upper[i] < lower[i])
                throw new NumberIsTooSmallException(Double.valueOf(upper[i]), Double.valueOf(lower[i]), true);

        this.bounded = bounded;
        mappers = new Mapper[lower.length];
        for(int i = 0; i < mappers.length; i++)
        {
            if(Double.isInfinite(lower[i]))
            {
                if(Double.isInfinite(upper[i]))
                    mappers[i] = new NoBoundsMapper();
                else
                    mappers[i] = new UpperBoundMapper(upper[i]);
                continue;
            }
            if(Double.isInfinite(upper[i]))
                mappers[i] = new LowerBoundMapper(lower[i]);
            else
                mappers[i] = new LowerUpperBoundMapper(lower[i], upper[i]);
        }

    }

    public double[] unboundedToBounded(double point[])
    {
        double mapped[] = new double[mappers.length];
        for(int i = 0; i < mappers.length; i++)
            mapped[i] = mappers[i].unboundedToBounded(point[i]);

        return mapped;
    }

    public double[] boundedToUnbounded(double point[])
    {
        double mapped[] = new double[mappers.length];
        for(int i = 0; i < mappers.length; i++)
            mapped[i] = mappers[i].boundedToUnbounded(point[i]);

        return mapped;
    }

    public double value(double point[])
    {
        return bounded.value(unboundedToBounded(point));
    }

    private final MultivariateFunction bounded;
    private final Mapper mappers[];
}
