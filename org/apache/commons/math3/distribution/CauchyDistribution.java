// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CauchyDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.OutOfRangeException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class CauchyDistribution extends AbstractRealDistribution
{

    public CauchyDistribution()
    {
        this(0.0D, 1.0D);
    }

    public CauchyDistribution(double median, double scale)
    {
        this(median, scale, 1.0000000000000001E-009D);
    }

    public CauchyDistribution(double median, double scale, double inverseCumAccuracy)
    {
        this(((RandomGenerator) (new Well19937c())), median, scale, inverseCumAccuracy);
    }

    public CauchyDistribution(RandomGenerator rng, double median, double scale)
    {
        this(rng, median, scale, 1.0000000000000001E-009D);
    }

    public CauchyDistribution(RandomGenerator rng, double median, double scale, double inverseCumAccuracy)
    {
        super(rng);
        if(scale <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.SCALE, Double.valueOf(scale));
        } else
        {
            this.scale = scale;
            this.median = median;
            solverAbsoluteAccuracy = inverseCumAccuracy;
            return;
        }
    }

    public double cumulativeProbability(double x)
    {
        return 0.5D + FastMath.atan((x - median) / scale) / 3.1415926535897931D;
    }

    public double getMedian()
    {
        return median;
    }

    public double getScale()
    {
        return scale;
    }

    public double density(double x)
    {
        double dev = x - median;
        return 0.31830988618379069D * (scale / (dev * dev + scale * scale));
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        double ret;
        if(p == 0.0D)
            ret = (-1.0D / 0.0D);
        else
        if(p == 1.0D)
            ret = (1.0D / 0.0D);
        else
            ret = median + scale * FastMath.tan(3.1415926535897931D * (p - 0.5D));
        return ret;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double getNumericalMean()
    {
        return (0.0D / 0.0D);
    }

    public double getNumericalVariance()
    {
        return (0.0D / 0.0D);
    }

    public double getSupportLowerBound()
    {
        return (-1.0D / 0.0D);
    }

    public double getSupportUpperBound()
    {
        return (1.0D / 0.0D);
    }

    public boolean isSupportLowerBoundInclusive()
    {
        return false;
    }

    public boolean isSupportUpperBoundInclusive()
    {
        return false;
    }

    public boolean isSupportConnected()
    {
        return true;
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0x77342d30e8d1c6e4L;
    private final double median;
    private final double scale;
    private final double solverAbsoluteAccuracy;
}
