// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NormalDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.*;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Erf;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class NormalDistribution extends AbstractRealDistribution
{

    public NormalDistribution()
    {
        this(0.0D, 1.0D);
    }

    public NormalDistribution(double mean, double sd)
        throws NotStrictlyPositiveException
    {
        this(mean, sd, 1.0000000000000001E-009D);
    }

    public NormalDistribution(double mean, double sd, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        this(((RandomGenerator) (new Well19937c())), mean, sd, inverseCumAccuracy);
    }

    public NormalDistribution(RandomGenerator rng, double mean, double sd)
        throws NotStrictlyPositiveException
    {
        this(rng, mean, sd, 1.0000000000000001E-009D);
    }

    public NormalDistribution(RandomGenerator rng, double mean, double sd, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        super(rng);
        if(sd <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.STANDARD_DEVIATION, Double.valueOf(sd));
        } else
        {
            this.mean = mean;
            standardDeviation = sd;
            logStandardDeviationPlusHalfLog2Pi = FastMath.log(sd) + 0.5D * FastMath.log(6.2831853071795862D);
            solverAbsoluteAccuracy = inverseCumAccuracy;
            return;
        }
    }

    public double getMean()
    {
        return mean;
    }

    public double getStandardDeviation()
    {
        return standardDeviation;
    }

    public double density(double x)
    {
        return FastMath.exp(logDensity(x));
    }

    public double logDensity(double x)
    {
        double x0 = x - mean;
        double x1 = x0 / standardDeviation;
        return -0.5D * x1 * x1 - logStandardDeviationPlusHalfLog2Pi;
    }

    public double cumulativeProbability(double x)
    {
        double dev = x - mean;
        if(FastMath.abs(dev) > 40D * standardDeviation)
            return dev >= 0.0D ? 1.0D : 0.0D;
        else
            return 0.5D * (1.0D + Erf.erf(dev / (standardDeviation * SQRT2)));
    }

    public double inverseCumulativeProbability(double p)
        throws OutOfRangeException
    {
        if(p < 0.0D || p > 1.0D)
            throw new OutOfRangeException(Double.valueOf(p), Integer.valueOf(0), Integer.valueOf(1));
        else
            return mean + standardDeviation * SQRT2 * Erf.erfInv(2D * p - 1.0D);
    }

    /**
     * @deprecated Method cumulativeProbability is deprecated
     */

    public double cumulativeProbability(double x0, double x1)
        throws NumberIsTooLargeException
    {
        return probability(x0, x1);
    }

    public double probability(double x0, double x1)
        throws NumberIsTooLargeException
    {
        if(x0 > x1)
        {
            throw new NumberIsTooLargeException(LocalizedFormats.LOWER_ENDPOINT_ABOVE_UPPER_ENDPOINT, Double.valueOf(x0), Double.valueOf(x1), true);
        } else
        {
            double denom = standardDeviation * SQRT2;
            double v0 = (x0 - mean) / denom;
            double v1 = (x1 - mean) / denom;
            return 0.5D * Erf.erf(v0, v1);
        }
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double getNumericalMean()
    {
        return getMean();
    }

    public double getNumericalVariance()
    {
        double s = getStandardDeviation();
        return s * s;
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

    public double sample()
    {
        return standardDeviation * random.nextGaussian() + mean;
    }

    public static final double DEFAULT_INVERSE_ABSOLUTE_ACCURACY = 1.0000000000000001E-009D;
    private static final long serialVersionUID = 0x77342d30e8d1c6e4L;
    private static final double SQRT2 = FastMath.sqrt(2D);
    private final double mean;
    private final double standardDeviation;
    private final double logStandardDeviationPlusHalfLog2Pi;
    private final double solverAbsoluteAccuracy;

}
