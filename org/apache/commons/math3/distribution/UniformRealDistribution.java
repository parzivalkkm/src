// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UniformRealDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NumberIsTooLargeException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class UniformRealDistribution extends AbstractRealDistribution
{

    public UniformRealDistribution()
    {
        this(0.0D, 1.0D);
    }

    public UniformRealDistribution(double lower, double upper)
        throws NumberIsTooLargeException
    {
        this(((RandomGenerator) (new Well19937c())), lower, upper);
    }

    /**
     * @deprecated Method UniformRealDistribution is deprecated
     */

    public UniformRealDistribution(double lower, double upper, double inverseCumAccuracy)
        throws NumberIsTooLargeException
    {
        this(((RandomGenerator) (new Well19937c())), lower, upper);
    }

    /**
     * @deprecated Method UniformRealDistribution is deprecated
     */

    public UniformRealDistribution(RandomGenerator rng, double lower, double upper, double inverseCumAccuracy)
    {
        this(rng, lower, upper);
    }

    public UniformRealDistribution(RandomGenerator rng, double lower, double upper)
        throws NumberIsTooLargeException
    {
        super(rng);
        if(lower >= upper)
        {
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_BOUND_NOT_BELOW_UPPER_BOUND, Double.valueOf(lower), Double.valueOf(upper), false);
        } else
        {
            this.lower = lower;
            this.upper = upper;
            return;
        }
    }

    public double density(double x)
    {
        if(x < lower || x > upper)
            return 0.0D;
        else
            return 1.0D / (upper - lower);
    }

    public double cumulativeProbability(double x)
    {
        if(x <= lower)
            return 0.0D;
        if(x >= upper)
            return 1.0D;
        else
            return (x - lower) / (upper - lower);
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        else
            return p * (upper - lower) + lower;
    }

    public double getNumericalMean()
    {
        return 0.5D * (lower + upper);
    }

    public double getNumericalVariance()
    {
        double ul = upper - lower;
        return (ul * ul) / 12D;
    }

    public double getSupportLowerBound()
    {
        return lower;
    }

    public double getSupportUpperBound()
    {
        return upper;
    }

    public boolean isSupportLowerBoundInclusive()
    {
        return true;
    }

    public boolean isSupportUpperBoundInclusive()
    {
        return true;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    public double sample()
    {
        double u = random.nextDouble();
        return u * upper + (1.0D - u) * lower;
    }

    /**
     * @deprecated Field DEFAULT_INVERSE_ABSOLUTE_ACCURACY is deprecated
     */
    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0x133022dL;
    private final double lower;
    private final double upper;
}
