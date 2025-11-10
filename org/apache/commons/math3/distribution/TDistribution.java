// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TDistribution.java

package org.apache.commons.math3.distribution;

import org.apache.commons.math3.exception.NotStrictlyPositiveException;
import org.apache.commons.math3.exception.util.LocalizedFormats;
import org.apache.commons.math3.random.RandomGenerator;
import org.apache.commons.math3.random.Well19937c;
import org.apache.commons.math3.special.Beta;
import org.apache.commons.math3.special.Gamma;
import org.apache.commons.math3.util.FastMath;

// Referenced classes of package org.apache.commons.math3.distribution:
//            AbstractRealDistribution

public class TDistribution extends AbstractRealDistribution
{

    public TDistribution(double degreesOfFreedom)
        throws NotStrictlyPositiveException
    {
        this(degreesOfFreedom, 1.0000000000000001E-009D);
    }

    public TDistribution(double degreesOfFreedom, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        this(((RandomGenerator) (new Well19937c())), degreesOfFreedom, inverseCumAccuracy);
    }

    public TDistribution(RandomGenerator rng, double degreesOfFreedom)
        throws NotStrictlyPositiveException
    {
        this(rng, degreesOfFreedom, 1.0000000000000001E-009D);
    }

    public TDistribution(RandomGenerator rng, double degreesOfFreedom, double inverseCumAccuracy)
        throws NotStrictlyPositiveException
    {
        super(rng);
        if(degreesOfFreedom <= 0.0D)
        {
            throw new NotStrictlyPositiveException(LocalizedFormats.DEGREES_OF_FREEDOM, Double.valueOf(degreesOfFreedom));
        } else
        {
            this.degreesOfFreedom = degreesOfFreedom;
            solverAbsoluteAccuracy = inverseCumAccuracy;
            double n = degreesOfFreedom;
            double nPlus1Over2 = (n + 1.0D) / 2D;
            factor = Gamma.logGamma(nPlus1Over2) - 0.5D * (FastMath.log(3.1415926535897931D) + FastMath.log(n)) - Gamma.logGamma(n / 2D);
            return;
        }
    }

    public double getDegreesOfFreedom()
    {
        return degreesOfFreedom;
    }

    public double density(double x)
    {
        return FastMath.exp(logDensity(x));
    }

    public double logDensity(double x)
    {
        double n = degreesOfFreedom;
        double nPlus1Over2 = (n + 1.0D) / 2D;
        return factor - nPlus1Over2 * FastMath.log(1.0D + (x * x) / n);
    }

    public double cumulativeProbability(double x)
    {
        double ret;
        if(x == 0.0D)
        {
            ret = 0.5D;
        } else
        {
            double t = Beta.regularizedBeta(degreesOfFreedom / (degreesOfFreedom + x * x), 0.5D * degreesOfFreedom, 0.5D);
            if(x < 0.0D)
                ret = 0.5D * t;
            else
                ret = 1.0D - 0.5D * t;
        }
        return ret;
    }

    protected double getSolverAbsoluteAccuracy()
    {
        return solverAbsoluteAccuracy;
    }

    public double getNumericalMean()
    {
        double df = getDegreesOfFreedom();
        return df <= 1.0D ? (0.0D / 0.0D) : 0.0D;
    }

    public double getNumericalVariance()
    {
        double df = getDegreesOfFreedom();
        if(df > 2D)
            return df / (df - 2D);
        return df <= 1.0D || df > 2D ? (0.0D / 0.0D) : (1.0D / 0.0D);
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
    private static final long serialVersionUID = 0xaec7555076e5bbf2L;
    private final double degreesOfFreedom;
    private final double solverAbsoluteAccuracy;
    private final double factor;
}
